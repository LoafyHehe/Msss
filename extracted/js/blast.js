// When a car has taken more than it can stand: it burns, blows up, and is replaced by a fresh one.
// Everyone sees it. Each page works out the push on its own car and on the traffic it looks after.

import { clamp } from './util.js';
import { dent } from './crash.js';

const NOSE = 34, WHOLE = 62; // total change of speed in crashes, m/s: on the nose, and anywhere
const BURN = 1.8, WRECK = 3.4, REACH = 11; // seconds on fire; seconds as a wreck; metres that feel the blast
const SOOT = '#0e0d0c';

export class Blast {
  constructor(game) { this.game = game; this.stage = 0; this.t = 0; this.heard = []; this.warned = false; this.shots = 0; this.shotBy = null; }
  get burning() { return this.stage === 1; }
  get wrecked() { return this.stage === 2; }
  /** How close to the end the car is, 0 to 1. */
  get worn() { const D = this.game.car.damage; return clamp(Math.max(D.front / NOSE, D.total / WHOLE, this.shots / 100), 0, 1); }
  /** My car is shot at, or stood too close to a blast. It takes 100 of this. */
  shot(d, by = '') { const G = this.game; if (this.stage || G.showroom || !G.settings.v.play.damage || !(d > 0)) return; this.shots = Math.min(120, this.shots + d); this.shotBy = by; }
  /** Forget it all: another car, a repair, the menu. */
  clear() { const G = this.game; if (this.stage === 2) G.car.setColor(G.settings.v.colors[G.spec.id] || G.spec.colors[0][0]); this.stage = 0; this.t = 0; this.warned = false; this.shots = 0; this.shotBy = null; G.phys.dead = false; }
  update(dt) {
    const G = this.game, p = G.phys, c = G.carState; if (G.showroom || G.demo) return; this.t += dt;
    if (this.stage === 0) { if (!G.settings.v.play.damage) return; const k = this.worn; if (k >= 1) this.light(); else if (k > 0.72 && !this.warned) { this.warned = true; G.say?.(this.shots > 50 ? 'Your car is full of holes. It could blow up any moment.' : 'The engine is badly hurt. Another crash could blow it up.', 3.5); } return; }
    this.flames(c.x, c.y, c.z, p.vx, p.vz, c.yaw, G.spec, dt, this.stage === 2);
    if (this.stage === 1 && this.t > BURN) this.burst(); else if (this.stage === 2 && this.t > WRECK) this.replace();
  }
  light() { if (this.stage) return; this.stage = 1; this.t = 0; this.game.say?.('Fire!', BURN); }
  burst() {
    const G = this.game, p = G.phys, r = G.particles.rng, D = G.car.damage, hw = G.spec.width / 2, hl = G.spec.length / 2; this.stage = 2; this.t = 0; p.dead = true; p.vy += 5.2; p.wx += r.range(-1.3, 1.3); p.wy += r.range(-0.8, 0.8); p.wz += r.range(-1.3, 1.3);
    for (const [x, z, nx, nz] of [[0, hl, 0, -1], [hw, 0.4, -1, 0], [-hw, -0.4, 1, 0], [0, -hl, 0, 1]]) { D.add(x, G.spec.height * 0.45, z, nx, nz, 7, 0.9); dent(G.dents, Math.atan2(x, z), 6); }
    G.car.setColor(SOOT); G.rig.bump(1.4); const shot = this.shots >= 60, by = this.shotBy || ''; this.boom(p.x, p.y, p.z, p.vx, p.vz, true, by, shot); if (shot && !G.walker?.on) G.app?.guns?.hurt(400, { by, k: 9 });
  }
  replace() { const G = this.game; this.clear(); G.mend(); G.resetToRoad(); G.onFresh?.(); }

  /** The bang itself. `mine`: it is my own car. `by`: whose doing it is, a player's id. `hot`: from a weapon, so it also wears cars down. `own`: this page answers for the townspeople in it. */
  boom(x, y, z, vx, vz, mine, by = '', hot = false, own = mine) {
    const G = this.game, P = G.particles, r = P.rng, was = P.level, far = Math.hypot(x - G.carState.x, z - G.carState.z), at = G.walker?.at || G.carState, near = mine && !G.walker?.on ? 0 : Math.hypot(x - at.x, z - at.z); this.heard.push(near); if (near > 700) return; P.level = 1;
    const fling = (s) => { const a = r() * 6.283, e = r.range(0, 1.4), q = s * r.range(0.35, 1); return [vx * 0.4 + Math.cos(a) * Math.cos(e) * q, Math.sin(e) * q, vz * 0.4 + Math.sin(a) * Math.cos(e) * q]; };
    for (let i = 0; i < 34; i++) { const v = fling(7); P.emit(x + r.range(-0.8, 0.8), y + r.range(-0.2, 0.8), z + r.range(-0.8, 0.8), v[0], v[1] + 3, v[2], r.range(0.7, 1.3), r.range(1.6, 3.2), r.range(1.4, 3.6), 0.62, 0.045, 0.042, 0.04, 1); }
    for (let i = 0; i < 80; i++) { const v = fling(11); P.emit(x + r.range(-0.6, 0.6), y + r.range(0, 0.6), z + r.range(-0.6, 0.6), v[0], v[1] + 1.5, v[2], r.range(0.4, 1.0), r.range(1.5, 4), r.range(0.3, 0.95), 0.9, 3, r(), 0, 4); }
    for (let i = 0; i < 70; i++) { const v = fling(17); P.emit(x, y + 0.4, z, v[0], v[1] + 2, v[2], r.range(0.015, 0.04), 0, r.range(0.6, 1.7), 1, 2, 1, 0, 3); }
    P.level = was; if (!mine && far < REACH) G.shove(x, z, 8.5 * (1 - far / REACH)); const A = G.guns || G.app?.guns; if (hot && !mine && far < REACH && Math.abs(G.carState.y - y) < 4) this.shot(125 * (1 - far / REACH), by); G.traffic.blast(x, y, z, REACH, hot && A ? (c) => A.blowUp(c, by) : null); const w = G.walker; A?.blasted(x, y, z, REACH, { by, own, hot, mine }); if (w?.on) { const dx = w.x - x, dz = w.z - z, d = Math.hypot(dx, dz) || 1, k = 1 - d / REACH; if (k > 0) w.knock((dx / d) * (2 + 7 * k), (dz / d) * (2 + 7 * k), 1.6 + 2.6 * k); }
  }
  /** Fire and black smoke from under the hood, or from the whole car once it is a wreck. */
  flames(x, y, z, vx, vz, yaw, spec, dt, whole) {
    const P = this.game.particles, r = P.rng, s = Math.sin(yaw), c = Math.cos(yaw); const spot = () => { const l = whole ? r.range(-0.36, 0.36) * spec.length : spec.length * r.range(0.24, 0.42), w = r.range(-0.36, 0.36) * spec.width; return [x + s * l + c * w, y + spec.height * r.range(0.5, 0.75), z + c * l - s * w]; };
    for (let n = dt * (whole ? 75 : 48); n > 0; n--) if (r() < n) { const q = spot(); P.emit(q[0], q[1], q[2], vx * 0.8 + r.range(-0.4, 0.4), r.range(1.4, 3.4), vz * 0.8 + r.range(-0.4, 0.4), r.range(0.14, 0.30), r.range(0.1, 0.6), r.range(0.25, 0.65), 0.85, 3, r(), 0, 4); }
    if (r() < dt * (whole ? 22 : 13)) { const q = spot(); P.emit(q[0], q[1] + 0.4, q[2], vx * 0.6 + r.range(-0.5, 0.5), r.range(3.5, 6.5), vz * 0.6 + r.range(-0.5, 0.5), 0.35, r.range(0.9, 1.7), r.range(1.4, 3.0), 0.42, 0.05, 0.047, 0.045, 1); }
  }
}
