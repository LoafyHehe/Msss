// The admin panel: press Z, then X, then C while driving, or right on a gamepad's D-pad. Puts cars on
// the road, looks after mine, and changes the time and the weather. Cars made here belong to the
// shared traffic (traffic.js), so everyone nearby sees them.

import { CARS } from '../vehicle/specs.js';
import { SCHEMA } from '../settings.js';
import { el, focusables, moveFocus } from './dom.js';
import { LOOKS } from '../people/crowd.js';
import { MOVES } from '../people/walker.js';
import { WEAPONS } from '../people/armory.js';

const CODE = ['KeyZ', 'KeyX', 'KeyC'], GAP = 1500; // ms between two keys of the code
const KINDS = ['Saloon', 'Hatchback', 'SUV', 'Van', 'Sports car'];
const HOURS = [['Dawn', 6.4], ['Noon', 12.5], ['Sunset', 19.2], ['Night', 23]];

export class Admin {
  constructor(app) {
    this.app = app; this.game = app.game; this.step = 0; this.at = 0; this.isOpen = false; this.many = 1; this.moving = true; this.shown = null; this.root = el('div', { id: 'admin', hidden: true, role: 'dialog', 'aria-label': 'Admin panel' }); document.getElementById('hud').after(this.root);
    addEventListener('keydown', (e) => this.key(e), { capture: true }); this.root.addEventListener('pointerdown', (e) => { if (e.target.closest('button')) e.preventDefault(); }); /* the keyboard stays with the car */ this.root.addEventListener('click', (e) => { const g = e.target.closest?.('section')?.dataset.g; if (app.rounds?.playing && ['Spawn cars', 'Traffic', 'My car', 'Weapons', 'Go to'].includes(g)) { e.stopImmediatePropagation(); app.toast('Not during a round', 1.6); } }, { capture: true }); app.settings.on(() => this.mark()); this.build();
  }
  key(e) {
    if (e.repeat || this.app.state !== 'drive' || e.target?.type === 'text' || e.metaKey || e.ctrlKey || e.altKey) return; if (this.isOpen && e.code === 'Escape') { e.preventDefault(); e.stopImmediatePropagation(); this.close(); return; }
    const now = performance.now(), i = CODE.indexOf(e.code); if (i < 0) return; if (i > 0 && (i !== this.step || now - this.at > GAP)) { this.step = 0; return; } this.step = i + 1; this.at = now; if (this.step < CODE.length) return; this.step = 0; e.preventDefault(); e.stopImmediatePropagation(); if (this.isOpen) this.close(); else this.open(); // the last key would change the camera otherwise
  }
  /** Gamepad: true when the button was meant for the panel. */
  pad(i) {
    if (this.app.state !== 'drive') return false; if (!this.isOpen) { if (i !== 15) return false; this.open(); focusables(this.root)[0]?.focus({ preventScroll: true }); return true; } const d = { 12: 'up', 13: 'down', 14: 'left', 15: 'right' }[i]; if (d) moveFocus(this.root, d); else if (i === 0) { if (this.root.contains(document.activeElement)) document.activeElement.click(); } else if (i === 1) this.close(); else return false; return true;
  }
  open() { if (this.app.state !== 'drive') return; if (this.app.trial.state !== 'off') { this.app.toast('Finish the timed run first'); return; } this.app.chat.close(); clearTimeout(this.free); this.isOpen = this.app.input.padBusy = true; this.root.hidden = false; this.people(); this.mark(); this.clock = setInterval(() => this.people(), 1000); }
  close() { if (!this.isOpen) return; this.isOpen = false; if (this.root.contains(document.activeElement)) document.activeElement.blur(); this.root.hidden = true; clearInterval(this.clock); this.free = setTimeout(() => { this.app.input.padBusy = false; }, 300); }

  build() {
    const A = this.app, G = this.game, S = A.settings; this.marks = []; const b = (text, fn, is) => { const e = el('button', { onclick: () => { fn(); this.mark(); } }, text); if (is) this.marks.push([e, is]); return e; }, group = (title, ...rows) => el('section', { 'data-g': title }, el('h3', null, title), rows.map((r) => (Array.isArray(r) ? el('div.row', null, r) : r)));
    this.near = el('div.row'); this.root.replaceChildren(el('header', null, el('b', null, 'Admin'), el('button', { 'aria-label': 'Close', onclick: () => this.close() }, 'Close')),
      group('Spawn cars', [b('Driving', () => { this.moving = true; }, () => this.moving), b('Standing still', () => { this.moving = false; }, () => !this.moving), ...[1, 3, 5].map((n) => b(`× ${n}`, () => { this.many = n; }, () => this.many === n))], [...KINDS.map((t, i) => b(t, () => this.spawn(i))), b('Surprise me', () => this.spawn(-1))]),
      group('Traffic', [b('Clear it', () => { G.traffic.sweepAway(); A.net.sweep(); A.toast('Every car cleared'); }), ...[['None', 0], ['Some', 40], ['Full', 100]].map(([t, n]) => b(t, () => S.set('graphics', 'traffic', n), () => S.v.graphics.traffic === n))]),
      group('My car', CARS.map((c) => b(c.name, () => A.pickCar(c.id), () => G.spec === c)), [b('Repair and wash', () => { G.repair(); A.toast('Good as new'); }), b('Fill the tank', () => { A.fuel.fill(); A.toast('Full tank'); }), b('Boost', () => this.push(14, 0)), b('Jump', () => this.push(0, 5.5)), b('Back to road', () => A.reset()), b('Blow it up', () => G.blast.light())]),
      group('On foot', [b('Get out', () => { if (!A.walker.on) { this.close(); A.walker.getOut(); } }, () => A.walker.on), b('Get in', () => { if (A.walker.on) { this.close(); A.walker.getIn(true); } }, () => !A.walker.on), b('Bring my car', () => { if (A.walker.on) A.walker.fetch(); else A.reset(); })], [...MOVES.map(([n], i) => b({ wave: 'Wave', dance: 'Dance', clap: 'Clap', talk: 'Talk', phone: 'Phone' }[n], () => A.walker.gesture(i + 1), () => A.walker.on && A.walker.me.doing === n))], LOOKS.map((l) => b(l.name, () => A.pickPerson(l.id), () => S.v.person === l.id))),
      group('Weapons', [b('All weapons', () => { for (let k = 1; k < WEAPONS.length; k++) A.guns.give(k); A.toast('Everything Harrow Arms has'); }), b('Ammo', () => { const w = WEAPONS[A.guns.held]; if (!w || w.melee) { A.toast('Take a gun in your hand first'); return; } A.guns.give('ammo', w.pack * 3); }), b('Armor', () => A.guns.give('armor', 100)), b('Heal', () => A.guns.give('aid', 100)), b('$1000', () => A.guns.give('cash', 1000))]),
      group('Games', [b('Tag', () => A.rounds.start('tag'), () => A.rounds?.r?.kind === 'tag'), b('Hide and seek', () => A.rounds.start('seek'), () => A.rounds?.r?.kind === 'seek'), b('Join', () => { this.close(); A.rounds.join(); }), b('Leave the round', () => A.rounds.leave()), b('Watch others', () => { if (A.watch.on) A.watch.stop(); else A.watch.start(); }, () => !!A.watch?.on)]),
      group('Go to', [b('Start', () => { A.walker.sit(); G.toStart(); if (A.net.crowded()) G.resetToRoad(); }), b('Main Street', () => { A.walker.sit(); const T = G.world.net.main; G.phys.place(-560, 601.8, Math.PI / 2, 14); G.resetToRoad(); void T; }), b('Lookout', () => { A.walker.sit(); G.toLookout(); })], this.near),
      group('Time and weather', HOURS.map(([t, h]) => b(t, () => A.setTime(h))), SCHEMA.play.weather.options.map(([v, t]) => b(t, () => S.set('play', 'weather', v), () => S.v.play.weather === v))));
  }
  mark() { for (const [e, is] of this.marks) e.setAttribute('aria-pressed', String(!!is())); }
  people() { const P = this.app.net.people.filter((g) => g.state), key = P.map((g) => `${g.id}${g.name}`).join(); if (key === this.shown) return; this.shown = key; this.near.replaceChildren(...P.map((g) => el('button', { onclick: () => this.app.net.visit(g) }, g.name))); }
  spawn(kind) {
    const G = this.game, T = G.traffic, p = G.phys; let n = 0; for (let k = 0; k < this.many; k++) if (T.summon(kind < 0 ? Math.floor(Math.random() * KINDS.length) : kind, p, this.moving)) n++; this.app.toast(n ? `${n === 1 ? 'One car' : `${n} cars`} ahead of you` : 'No room for a car here');
  }
  push(on, up) { const p = this.game.phys, k = p.speed > 80 ? 0 : on; p.vx += p.fx * k; p.vz += p.fz_ * k; if (up && p.airTime < 0.1) p.vy += up; }
}
