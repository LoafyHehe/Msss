// Spectating: the view follows another player instead of my own car, which is out of the world meanwhile.

import { damp } from './util.js';

export class Watch {
  constructor(app) { this.app = app; this.game = app.game; this.on = false; this.free = true; this.id = null; this.spot = { x: 0, y: 0, z: 0, yaw: 0, v: 0, foot: false, parked: false }; this.cut = true; this.gone = 0; this.name = ''; }
  /** Everybody there is to watch: the ones still in the round when there is one. */
  list() { const A = this.app, r = A.rounds, L = A.net.people.filter((g) => g.state && !g.gone && g.samples.length); const P = r?.live && r.mine ? L.filter((g) => r.r.who[g.id] && !r.r.who[g.id].out) : L; return P.length ? P : L; }
  /** `free`: may I stop when I like? Not while a round I am out of goes on. */
  start(id = null, free = true) {
    const A = this.app, L = this.list(); if (free && A.rounds?.playing) { A.toast('Not while you are playing', 2); return false; } if (!L.length) { A.toast('There is nobody to watch right now', 2.5); return false; } if (A.state === 'menu') A.drive(); else if (A.state !== 'drive') A.resume(); if (A.trial.state !== 'off') A.trial.stop(); A.walker.sit(); if (A.admin.isOpen) A.admin.close();
    const R = this.game.rig; if (!this.on) this.mode = R.mode; R.mode = 'chase'; this.on = true; this.free = free; A.input.watching = true; A.hud.clearHints(); document.body.classList.add('watch'); this.game.car.root.visible = false; this.pick(L.find((g) => g.id === id) || L.find((g) => g.id === A.rounds?.r?.it) || L[0]); A.touch.visible = true; A.net.send(true); return true;
  }
  pick(g) { this.id = g.id; this.name = g.name; this.cut = true; this.gone = 0; this.app.net.lastSent = ''; this.label(); }
  next(d = 1) { if (!this.on) return; const L = this.list(); if (!L.length) return; const i = L.findIndex((g) => g.id === this.id); this.pick(L[(i + d + L.length) % L.length]); this.app.toast(this.name, 1.4); }
  stop(force) { if (!this.on) return; if (!this.free && this.app.rounds?.live && !force) { this.app.toast('You can drive again when the round is over', 2); return; } const A = this.app, R = this.game.rig; this.on = false; this.free = true; A.input.watching = false; document.body.classList.remove('watch'); this.game.car.root.visible = true; R.mode = this.mode || 'chase'; R.foot = null; R.snap = true; R.glide = 0; A.input.release(); A.touch.visible = A.state === 'drive'; A.net.send(true); this.label(); }
  label() { const e = (this.el ||= document.getElementById('watching')); e.hidden = !this.on; if (!this.on) return; const A = this.app, d = A.input.device, K = (a) => `<kbd>${A.input.name(a)}</kbd>`; e.innerHTML = ''; const b = document.createElement('b'); b.textContent = `Watching ${this.name}`; const s = document.createElement('span'); s.innerHTML = d === 'touch' ? 'Tap Next to switch' : d === 'pad' ? 'LB and RB to switch, B to stop' : `${K('left')} ${K('right')} to switch${this.free ? `, ${K('use')} to stop` : ''}`; e.append(b, s); }
  /** Where the person being watched is, right now. */
  update(dt) {
    if (!this.on) return; const A = this.app, g = A.net.guests.get(this.id), s = this.spot; if (!g || !g.state || g.gone || !g.body.x || (A.rounds?.live && A.rounds.r.who[this.id]?.out)) { this.gone += dt; if (this.gone > 1.6) { const L = this.list(); if (L.length) this.pick(L[0]); else { A.toast('Nobody left to watch', 2); this.stop(true); } } return; } this.gone = 0;
    const b = g.walking ? g.foot : g.body, foot = !!g.walking; if (foot !== s.foot || Math.hypot(b.x - s.x, b.z - s.z) > 30) this.cut = true; s.foot = foot; s.x = b.x; s.z = b.z; s.y = this.cut ? b.y : damp(s.y, b.y, 16, dt); s.yaw = b.yaw; s.v = foot ? b.v : Math.hypot(b.cvx, b.cvz); s.len = b.len; s.tall = b.tall; s.travel = !foot && b.v > 3 ? Math.atan2(b.cvx, b.cvz) : b.yaw; s.place = foot ? this.game.world.interiors?.inside(b.x, b.z, b.y + 0.3) || null : null;
  }
  /** For the camera: a person on foot, as the walking view wants them. */
  get walker() { const s = this.spot, o = (this._w ||= { me: { phase: 0 }, hurt: 0, change: null }); o.x = s.x; o.y = s.y; o.z = s.z; o.v = s.v; o.place = s.place; return o; }
}
