// Talking to the other players: a small log beside the map, a line to type in, ready-made
// messages for gamepads and phones, and a bubble over the car of whoever spoke.

import { el } from './dom.js';
import { keyName } from '../input.js';

const QUICK = ['Hey!', 'Follow me', 'Wait up', 'Race?', 'Go go go!', 'Nice one', 'Sorry!', 'LOL', 'GG', 'Where are you?'];
const KEEP = 60, SHOWN = 6, STAY = 12000; // lines remembered; lines on screen; ms a line stays there while driving

export class Chat {
  constructor(app) {
    this.app = app; this.net = app.net; this.lines = []; this.muted = new Set(); this.pick = -1; this.isOpen = false; this.on = false;
    this.log = el('ol', { 'aria-live': 'polite' }); this.line = this.field(() => this.close()); this.chips = QUICK.map((t) => { const b = el('button', { tabIndex: -1, onclick: () => { this.net.say(t); this.close(); } }, t); b.addEventListener('pointerdown', (e) => e.preventDefault()); return b; }); // the text field keeps the focus
    this.tip = el('p'); this.root = el('div', { id: 'chat', hidden: true }, this.log, this.tip, el('div.chips', null, this.chips), this.line); document.getElementById('hud').after(this.root);
    this.line.addEventListener('blur', () => { if (this.isOpen) this.close(); }); app.input.on('chat', () => this.open()); app.input.onPad = (i) => this.pad(i); this.net.onSay = (m) => this.hear(m); setInterval(() => this.fade(), 500); this.render();
  }
  get enabled() { return this.net.on && this.app.settings.v.online.chat; }
  /** A text field that sends on Enter. Keys typed here never reach the car or the menus. */
  field(done) {
    const f = el('input', { type: 'text', maxlength: '140', placeholder: 'Say something', 'aria-label': 'Chat message', autocomplete: 'off', enterkeyhint: 'send' });
    f.addEventListener('keydown', (e) => { if (e.key === 'Escape' && !done) return; e.stopPropagation(); if (e.isComposing) return; if (e.key === 'Enter') { e.preventDefault(); const t = f.value; f.value = ''; if (t.trim()) this.net.say(t); done?.(); } else if (e.key === 'Escape') { e.preventDefault(); f.value = ''; done(); } }); return f;
  }
  /** Only while driving; the Players screen has the same log for when the game is paused. */
  set visible(v) { this.on = v; if (!v) this.close(); this.apply(); }
  apply() { this.root.hidden = !(this.on && this.enabled); if (!this.enabled) this.close(); }
  open() { if (!this.on || !this.enabled) return; this.pick = -1; this.isOpen = true; this.app.input.release(); this.render(); this.line.focus({ preventScroll: true }); }
  close() { if (!this.isOpen && this.pick < 0) return; this.isOpen = false; this.pick = -1; this.render(); this.line.blur(); }

  /** D-pad: down opens the ready-made messages, up and down choose, right sends, left closes. */
  pad(i) {
    if (!this.on || !this.enabled || this.isOpen) return false; const n = QUICK.length; if (this.pick < 0) { if (i !== 13) return false; this.pick = 0; } else if (i === 13) this.pick = (this.pick + 1) % n; else if (i === 12) this.pick = (this.pick + n - 1) % n; else if (i === 15) { this.net.say(QUICK[this.pick]); this.pick = -1; } else if (i === 14) this.pick = -1; else return false;
    clearTimeout(this.idle); this.idle = setTimeout(() => { this.pick = -1; this.render(); }, 6000); this.render(); return true;
  }
  /** m: { id, name, hex, text, mine, old }. Without an id it is a remark from the game itself. */
  hear(m) {
    if (this.muted.has(m.id)) return; m.at = m.old ? -1e9 : performance.now(); this.lines.push(m); if (this.lines.length > KEEP) this.lines.shift(); if (!m.old && !m.mine && m.id && this.enabled) this.app.audio.shot('chime', 0.18, 1.5); this.render(); this.app.menus.refresh();
  }
  mute(id) { if (this.muted.has(id)) this.muted.delete(id); else { this.muted.add(id); this.lines = this.lines.filter((l) => l.id !== id); } this.render(); this.app.menus.refresh(); }
  row(m) { return el(m.id ? 'li' : 'li.game', null, m.id ? el('b', { style: `--c:${m.hex}` }, m.name) : null, el('span', null, m.text)); }
  render() {
    const now = performance.now(), typing = this.isOpen, picking = this.pick >= 0, list = this.lines.slice(-SHOWN).filter((l) => typing || now - l.at < STAY); this.shown = list.length; this.log.replaceChildren(...list.map((l) => this.row(l)));
    this.root.classList.toggle('open', typing); this.root.classList.toggle('pick', picking); this.chips.forEach((b, i) => b.classList.toggle('on', i === this.pick)); this.line.hidden = !typing; this.tip.textContent = picking ? 'D-pad: up and down to choose, right to send' : '';
  }
  fade() { if (this.isOpen || !this.shown) return; const now = performance.now(); if (this.lines.slice(-SHOWN).filter((l) => now - l.at < STAY).length !== this.shown) this.render(); }
  /** The log and a text field for the Players screen. Returns the element and a function that brings it up to date. */
  panel() {
    const log = el('ol'), box = el('div.talk', null, log, this.field(null)); let last = null; const f = () => { box.hidden = !this.enabled; const l = this.lines.at(-1), key = `${this.lines.length}|${l?.at}|${this.muted.size}`; if (key === last) return; last = key; log.replaceChildren(...(this.lines.length ? this.lines.slice(-20).map((m) => this.row(m)) : [el('li.game', null, el('span', null, 'No messages yet'))])); log.scrollTop = 1e6; }; return [box, f];
  }
  /** What to tell a new driver about it. */
  hint(device, keys) { if (!this.enabled || !this.net.people.length || device === 'touch') return null; return device === 'pad' ? 'D-pad down for quick messages to the others.' : `<kbd>${keyName(keys.chat[0] || keys.chat[1]).replace(/</g, '&lt;')}</kbd> to chat with the others`; }
}
