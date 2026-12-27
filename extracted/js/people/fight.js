// Punches and kicks. The page of whoever hits decides that it landed; the page of whoever is hit decides
// what it does to them. In a headset the real hands do it: how fast they arrive is how hard it is.

import * as THREE from 'three';
import { buzz } from '../hands.js';
import { clamp, wrapAngle } from '../util.js';

const DOWN = 3; // this much in a short time, or at once, and one falls over
const KINDS = { 1: { reach: 1.25, at: 0.15, last: 0.42, wait: 0.30, power: 1 }, 2: { reach: 1.45, at: 0.27, last: 0.72, wait: 0.75, power: 2 }, 3: { reach: 1.9, at: 0.22, last: 0.6, wait: 0.55, power: 3.2 } }; // 1 punch, 2 kick, 3 a swing with the bat
const r2 = (v) => Math.round(v * 100) / 100, num = (v, lo, hi) => typeof v === 'number' && Number.isFinite(v) && v >= lo && v <= hi;

export class Fight {
  constructor(app) { this.app = app; this.game = app.game; this.seq = Math.floor(Math.random() * 1e6); this.say = null; this.queue = []; this.cool = 0; this.side = 0; this.sore = 0; this.due = null; this.hands = { left: { cool: 0, seen: false, p: new THREE.Vector3() }, right: { cool: 0, seen: false, p: new THREE.Vector3() } }; this.v = new THREE.Vector3(); this.u = new THREE.Vector3(); this.q = new THREE.Quaternion(); }
  get able() { const A = this.app, W = A.walker; return A.state === 'drive' && W.on && !W.change && !W.up && !(W.hurt > 0) && !A.guns?.dead && !A.ride.on && !A.watch.on && !A.admin.isOpen; }
  /** Everybody who can be hit: { x, y, z, who }. */
  targets() { const L = []; for (const f of this.app.folk.active) if (f.person && !f.person.fall) L.push({ x: f.person.x, y: f.person.y, z: f.person.z, f }); if (this.app.settings.v.online.solid) for (const g of this.app.net.shown) if (g.walking && !g.ride && g.person && !g.person.fall && !g.boarding) L.push({ x: g.foot.x, y: g.foot.y, z: g.foot.z, g }); for (const o of this.app.ride.out) if (!o.P.fall) L.push({ x: o.P.x, y: o.P.y, z: o.P.z, o }); return L; }
  tell(kind, side, id = '', power = 0, dx = 0, dz = 0) { this.queue.push([++this.seq % 1e9, kind, side, id, r2(power), r2(dx), r2(dz)]); if (this.queue.length > 6) this.queue.shift(); }
  /** One of them goes out with each report; the last one is repeated. */
  get report() { if (this.queue.length) { this.say = this.queue.shift(); this.sayT = performance.now() + 700; } return this.say && performance.now() < this.sayT ? this.say : null; }
  swing(kind) {
    const G_ = this.app.guns?.kind || 0; if (G_ > 1) return; /* both hands are busy */ if (G_ === 1 && kind === 1) kind = 3; else if (kind === 3 && G_ !== 1) return; if (!this.able || this.cool > 0 || this.app.vr.on) return; const K = KINDS[kind], W = this.app.walker, m = W.me; this.cool = K.wait; W.stop(); this.side ^= 1; let best = 2.3, to = null; const face = this.game.rig.first ? this.game.rig.fy : W.yaw; for (const t of this.targets()) { const d = Math.hypot(t.x - W.x, t.z - W.z); if (d < best && Math.abs(t.y - W.y) < 1 && Math.abs(wrapAngle(Math.atan2(t.x - W.x, t.z - W.z) - face)) < 1.3) { best = d; to = t; } } W.yaw = to ? Math.atan2(to.x - W.x, to.z - W.z) : this.game.rig.fy;
    m.strike = { k: kind, side: this.side, t: 0, last: K.last }; this.due = { t: K.at, K }; this.tell(kind, this.side); this.app.audio.shot('thump', kind === 3 ? 0.1 : 0.06, kind === 3 ? 2.0 : 2.6);
  }
  land(t, power, dx, dz) {
    const A = this.app; A.audio.shot('thump', clamp(0.25 + power * 0.09, 0.2, 0.7), 1.35 - power * 0.06); if (t.g) { t.g.person.flinch = { t: 0, x: dx, z: dz, s: clamp(power, 0.5, 2) }; this.tell(0, 0, t.g.id, power, dx, dz); return; } if (t.o) { this.fell(t.o.P, power, dx, dz); return; } A.folk.struckBy(t.f, power, dx, dz, () => this.fell(t.f.person, power, dx, dz));
  }
  fell(P, power, dx, dz) { return P.hit({ x: dx * (1.4 + power * 0.7), y: 0.4 + power * 0.28, z: dz * (1.4 + power * 0.7) }, this.app.walker.env); }
  /** I am the one who is hit. */
  taken(power, dx, dz, force, by = '') {
    const W = this.app.walker, l = Math.hypot(dx, dz) || 1; dx /= l; dz /= l; power = clamp(power, 0, 6); if (!W.on || W.change || W.hurt > 0 || this.app.ride.on) return; this.app.guns?.hurt(power * 8, { by, k: 8, dx, dz, fist: true }); if (this.app.guns?.dead) return; this.sore += power; if (this.sore >= DOWN || force) { this.sore = 0; W.up = null; W.knock(dx * (1.4 + power * 0.7), dz * (1.4 + power * 0.7), 0.4 + power * 0.28); return; } W.me.flinch = { t: 0, x: dx, z: dz, s: clamp(power, 0.5, 2) }; W.vx += dx * power; W.vz += dz * power; this.game.rig.bump(0.35); this.app.audio.shot('thump', 0.35, 1.2);
  }
  /** Another player's page says what they did. */
  heard(g, h) {
    if (!Array.isArray(h) || !Number.isInteger(h[0]) || ![0, 1, 2, 3].includes(h[1])) return; const first = g.hitN === undefined; if (g.hitN === h[0]) return; g.hitN = h[0]; if (first && h[1]) { /* seen for the first time: play it anyway */ } if (h[1]) { if (g.person) g.person.strike = { k: h[1], side: h[2] ? 1 : 0, t: 0, last: KINDS[h[1]].last }; return; }
    if (!num(h[4], 0, 9) || !num(h[5], -1.1, 1.1) || !num(h[6], -1.1, 1.1)) return; const N = this.app.net; if (h[3] !== N.me) { const o = N.guests.get(h[3]); if (o?.person) o.person.flinch = { t: 0, x: h[5], z: h[6], s: clamp(h[4], 0.5, 2) }; return; }
    const W = this.app.walker, s = g.steps[g.steps.length - 1]; if (this.app.state !== 'drive' || !this.app.settings.v.online.solid || !s || Math.hypot(s[1] - W.x, s[3] - W.z) > 4 || performance.now() - (g.hitT || 0) < 200) return; g.hitT = performance.now(); this.taken(h[4], h[5], h[6], false, g.id);
  }
  update(dt) {
    this.cool -= dt; this.sore = Math.max(0, this.sore - dt * 0.45); const W = this.app.walker, d = this.due; if (d && (d.t -= dt) <= 0) { this.due = null; if (this.able) { let best = d.K.reach, to = null; for (const t of this.targets()) { const l = Math.hypot(t.x - W.x, t.z - W.z); if (l < best && Math.abs(t.y - W.y) < 1.1 && Math.abs(wrapAngle(Math.atan2(t.x - W.x, t.z - W.z) - W.yaw)) < 0.95) { best = l; to = t; } } if (to) this.land(to, d.K.power, Math.sin(W.yaw), Math.cos(W.yaw)); } } this.fists(dt);
  }
  /** Real hands. Speed is measured in the room, so walking does not count as punching. */
  fists(dt) {
    const V = this.app.vr, H = this.hands; if (!V.on || V.at !== 'foot' || !this.able || dt <= 0) { H.left.seen = H.right.seen = false; return; } let T = null; const bat = this.app.guns?.kind === 1; if (this.app.guns?.kind > 1) { H.right.seen = false; } for (const r of V.rows) {
      if (r.side === 'right' && this.app.guns?.kind > 1) continue; const h = H[r.side]; h.cool -= dt; if (!r.matrix) { h.seen = false; continue; } this.v.setFromMatrixPosition(r.matrix); const long = bat && r.side === 'right' && r.ray; if (long) { const e = r.ray.elements; this.v.x -= e[8] * 0.6; this.v.y -= e[9] * 0.6; this.v.z -= e[10] * 0.6; } if (!h.seen) { h.seen = true; h.p.copy(this.v); continue; } const u = this.u.copy(this.v).sub(h.p).divideScalar(dt), v = u.length(); h.p.copy(this.v); if (v < (long ? 2.4 : 1.5) || v > (long ? 40 : 25) || h.cool > 0) continue; u.applyQuaternion(this.q.setFromRotationMatrix(V.stand.matrixWorld)); this.v.applyMatrix4(V.stand.matrixWorld); T ||= this.targets();
      for (const t of T) { const dx = t.x - this.v.x, dz = t.z - this.v.z, l = Math.hypot(dx, dz); if (l > 0.36 || this.v.y < t.y + 0.5 || this.v.y > t.y + 1.95) continue; const w = Math.hypot(u.x, u.z) || 1, W = this.app.walker; if (u.x * (t.x - W.x) + u.z * (t.z - W.z) < 0 && w > 1) continue; h.cool = 0.35; const power = long ? clamp((v - 1) * 0.6, 1, 6) : clamp((v - 1) * 0.85, 0.5, 5); buzz(r.pad, 1, 70); this.land(t, power, u.x / w, u.z / w); break; }
    }
  }
}
