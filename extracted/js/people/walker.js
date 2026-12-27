// Me, on foot: walking, running and jumping, getting out of the car and back in, and small gestures.
// The car stays where it was left, and stays solid for everyone.

import { Person, lookOf, B } from './crowd.js';
import { LAST, SLIDE, doorAt, standAt } from './board.js';
import { DOORS, WIDE } from '../vehicle/door.js';
import { MODELS } from '../vehicle/carModel.js';
import { makeBody } from '../crash.js';
import { LAKE_LEVEL, WORLD } from '../world/network.js';
import { approach, clamp, damp, lerp, smoothstep, wrapAngle } from '../util.js';

const WALK = 1.9, RUN = 5.4, R = 0.27, TALL = 1.8, GRAVITY = 11, HOP = 4.3; // m/s, metres
const STEP_UP = 0.42, DEEP = 0.95; // how high a foot goes up by itself; how deep one can wade
export const MOVES = [['wave', { upper: true }], ['dance', { loop: true }], ['clap', { upper: true, loop: true, for: 6 }], ['talk', { upper: true, loop: true, for: 8 }], ['phone', { upper: true, loop: true, for: 20 }]]; // what others are told by number, from 1

/** What it costs to be hit by a car at that speed: 22 at 10 m/s, 65 at 20, everything from 30 on. */
export const runOver = (v) => (v >= 29.5 ? 400 : Math.max(0, -0.04 * v * v + 5.5 * v - 29));

/** Round the corners of a car to a door, never through it; all in the car's own space. */
export function round(me, side, to, w, l) {
  const X = w + 0.42, Z = l + 0.42, path = [me]; if (side * me[0] < X - 0.12) { const z = me[1] > to[1] ? Z : -Z; let at = me; if (Math.abs(me[1]) < Z - 0.1) { at = [me[0] > 0 ? Math.max(me[0], X) : Math.min(me[0], -X), z]; path.push(at); } if (side * at[0] <= 0 || path.length === 1) path.push([side * X, z]); } path.push(to);
  let len = 0; const marks = path.map((q, i) => (len += i ? Math.hypot(q[0] - path[i - 1][0], q[1] - path[i - 1][1]) : 0)); return { path, marks, len, pace: clamp(len / 0.9, 2.2, 4.2) };
}

export class Walker {
  constructor(app) {
    this.app = app; const G = (this.game = app.game); this.me = new Person(G.crowd, lookOf(app.settings.v.person)); this.me.mine = true; this.on = false; this.change = null; this.x = this.y = this.z = this.yaw = 0; this.vx = this.vz = this.vy = 0; this.v = 0; this.ground = true; this.top = null; this.hurt = 0; this.actN = 0; this.actK = 0; this.stepAt = 0; this.near = null; this.place = null; this.g = { y: 0 }; this.p = { x: 0, y: 0, z: 0 }; this.look = 9; this.slideX = this.slideZ = 0;
    this.body = makeBody({ on: false, foot: true, me: true, len: 0.7, wide: 0.3, tall: TALL, mass: 80, hex: '#f0b323', name: '' }); this.left = makeBody({ on: false, left: true, me: true, hex: '#ffffff', name: '' }); // the car while nobody is in it
    this.box = { active: false, x: 0, z: 0, hx: 1, hz: 2, c: 1, s: 0, y0: 0, y1: 1.4, vx: 0, vz: 0, w: 0, mass: 1500, mine: true }; G.world.colliders.dynamic.push(this.box); this.state = { x: 0, y: 0, z: 0, yaw: 0, v: 0, parked: false, foot: true };
    this.ikR = { limb: [B.armR, B.foreR, B.handR], to: [0, 0, 0], pole: [0, -1, 0], w: 0 };
  }
  setLook(id) { this.me.look = lookOf(id); }
  /** Where one stands to use the door of that side: clear of its swing. */
  door(side = 1, more = 0) { const G = this.game, c = G.carState, at = standAt(G.spec.model, G.spec.width / 2), x = side * (at.x + more), z = at.z, s = Math.sin(c.yaw), k = Math.cos(c.yaw); return { x: c.x + x * k + z * s, z: c.z - x * s + z * k, side, lx: at.x + more, lz: at.z }; }
  /** How far the door of that side can open here, radians. */
  room(side) { const G = this.game, c = G.carState, D = DOORS[G.spec.model], C = G.world.colliders, s = Math.sin(c.yaw), k = Math.cos(c.yaw), len = D.hinge[1] - D.rear; let ok = 0; for (let a = 0.4; a <= WIDE + 0.01; a += 0.1) { let hit = false; for (const u of [0.6, 1]) { const x = side * (D.hinge[0] + Math.sin(a) * len * u), z = D.hinge[1] - Math.cos(a) * len * u; if (C.blocks(c.x + x * k + z * s, c.y + D.belt * 0.8, c.z - x * s + z * k, 0.04)) { hit = true; break; } } if (hit) break; ok = a; } return Math.min(ok, WIDE); }
  /** What the body needs to know to get in or out. */
  plan(side, d, open) { const G = this.game, c = G.car, M = c.meta; return { car: { p: c.root.position, q: c.root.quaternion }, model: G.spec.model, half: DOORS[G.spec.model].hinge[0] + 0.05, eye: M.eye, wheel: M.wheel, rim: c.rim, side, t: 0, end: { x: d.lx, z: d.lz, open }, yaw: G.carState.yaw, mine: true, under: (x, z, y) => this.under(x, z, y) }; }
  /** Height to stand on at a place, for somebody at height y. */
  under(x, z, y) { const W = this.game.world, g = W.ground.sample(x, z, y + 0.5, this.g), f = W.interiors?.floor(x, z, y); let h = f !== null && f !== undefined ? Math.max(f, g.y) : g.y; const t = W.colliders.topAt(x, z, y + STEP_UP, 0.12); this.stood = null; if (t !== null && t > h) { h = t; this.stood = W.colliders.under; } return h; }
  /** Out of walls, furniture, poles and cars. True when something was in the way. */
  clear(p, r = R) { const W = this.game.world, a = W.interiors?.push(p, r), b = W.colliders.walk(p, r, STEP_UP, TALL); return a || b; }

  // ---------------------------------------------------------------- in and out
  get close() { const d = this.door(), c = this.game.carState; if (Math.abs(c.y - this.y) > 2.2) return false; return Math.hypot(d.x - this.x, d.z - this.z) < 1.9 || Math.hypot(c.x - this.x, c.z - this.z) < this.game.spec.length / 2 + 0.7; }
  getOut(now = this.app.vr.on, force = false) {
    if (this.on || this.change || this.app.watch?.on) return false; const G = this.game, A = this.app, p = G.phys; if (force) { /* whatever the car is doing */ } else if (A.rounds?.noExit) { A.toast('You stay in your car in hide and seek', 2); return false; } else if (A.rounds?.held) return false; else if (A.trial.state !== 'off') { A.toast('Finish the timed run first'); return false; } else if (G.blast.wrecked) return false; else if (p.speed > (G.blast.burning ? 7 : 2.5)) { A.toast('Slow down first', 1.5); return false; } else if (p.uy < 0.5) A.toast('Out through the window', 2);
    const c = G.carState; let spot = null; this.box.active = false; for (const [side, more] of [[1, 0], [1, 0.3], [-1, 0], [-1, 0.3]]) { const d = this.door(side, more), open = this.room(side), q = (this.p = { x: d.x, y: this.under(d.x, d.z, c.y + 0.3), z: d.z }); if (open < 0.6 && !now) continue; if (q.y < LAKE_LEVEL - DEEP || Math.abs(q.y - c.y) > 1.4) continue; this.clear(q); if (Math.hypot(q.x - d.x, q.z - d.z) < 0.3) { spot = { x: d.x, y: q.y, z: d.z, side, d, open }; break; } }
    if (!spot && force) { const d = this.door(1, 0.3), q = { x: d.x, y: this.under(d.x, d.z, c.y + 0.6), z: d.z }; if (q.y < LAKE_LEVEL - DEEP || Math.abs(q.y - c.y) > 1.4) { q.x = c.x; q.z = c.z; q.y = c.y + G.spec.height; } spot = { ...q, side: 1, d, open: 0.6 }; }
    if (!spot) { A.toast('No room to open a door here', 2); return false; } this.setBox(); this.on = true; this.ground = true; this.vx = this.vz = this.vy = this.v = 0; this.hurt = 0; Object.assign(this, { x: spot.x, y: spot.y, z: spot.z, yaw: wrapAngle(c.yaw + spot.side * 0.45) }); const m = this.me; m.seat = null; m.acts.length = 0; m.speed = 0; m.moves = 0; m.airborne = false; m.tilt = 0; m.x = this.x; m.y = this.y; m.z = this.z; m.yaw = this.yaw; const B_ = this.plan(spot.side, spot.d, spot.open); B_.turn = G.car.steerAngle;
    if (!now && p.uy > 0.75) { B_.t = spot.side > 0 ? 0 : -SLIDE; m.board = B_; m.door = 0; this.change = { out: true }; } else if (p.uy > 0.75) this.show(1, spot.side);
    G.rig.step(c.yaw); G.input.throttle = G.input.brake = G.input.steer = 0; A.input.release(); A.footing(true); return true;
  }
  getIn(now) {
    if (!this.on || this.app.guns?.dead) return false; const G = this.game, A = this.app; if (this.change?.out === false && !now) return false; if (now || this.app.vr.on) { this.sit(); return true; } if (G.blast.stage) { A.toast('Not into a burning car', 1.6); return false; } if (this.change) return false; if (G.phys.uy < 0.75) { this.sit(); return true; } const c = G.carState, S = G.spec, me = this.local(this.x, this.z), dl = Math.hypot(me[0] - this.door(1).lx, me[1] - this.door(1).lz), dr = Math.hypot(me[0] + this.door(-1).lx, me[1] - this.door(-1).lz); this.box.active = false; let side = dl < dr + 1.2 ? 1 : -1, d = null, open = 0; for (const k of [side, -side]) { d = this.door(k); open = this.room(k); const q = { x: d.x, y: this.under(d.x, d.z, this.y), z: d.z }; this.clear(q); if (open >= 0.6 && Math.hypot(q.x - d.x, q.z - d.z) < 0.35) { side = k; break; } d = null; } this.setBox(); if (!d) { A.toast('No room to open a door here', 2); return false; }
    const { path, marks, len } = round(me, side, [side * d.lx, d.lz], S.width / 2, S.length / 2); this.change = { out: false, side, d, open, path, marks, len, walk: 0, pace: clamp(len / 0.9, 2.2, 4.2), from: this.yaw }; this.me.act(null); A.input.release(); return true;
  }
  /** A place in the car's own space: left, ahead. */
  local(x, z) { const c = this.game.carState, s = Math.sin(c.yaw), k = Math.cos(c.yaw), dx = x - c.x, dz = z - c.z; return [dx * k - dz * s, dx * s + dz * k]; }
  /** Let the door swing, and tell the others, when I am already in or out (in a headset). `kind`: 1 out, 2 in. */
  show(kind, side = 1) { this.told = { kind, side, t: kind === 1 ? 0 : LAST }; }
  /** The doors of my car, this frame. */
  // ---------------------------------------------------------------- climbing
  /** Something to climb in that direction: { edge, x, y, z, last } or null. Works for others too. */
  ledge(x, y, z, dx, dz) {
    const C = this.game.world.colliders; for (let d = 0.30; d < 1.05; d += 0.09) { const X = x + dx * d, Z = z + dz * d, h = C.topAt(X, Z, y + 2.3, 0.02); if (h === null || h - y < 0.5) { if (C.blocks(X, y + 1.2, Z, 0.02)) return null; continue; } for (const more of [0.42, 0.25, 0.10]) { const lx = X + dx * more, lz = Z + dz * more, l = C.topAt(lx, lz, h + 0.7, 0.05); if (l === null || l < h - 0.35 || C.blocks(lx, l + 1.05, lz, 0.18)) continue; if (C.blocks(x, Math.max(h, l) + 1, z, 0.15)) return null; return { edge: [X, h, Z], x: lx, y: l, z: lz, last: 0.62 + 0.42 * clamp((h - y - 0.5) / 1.6, 0, 1) }; } return null; } return null;
  }
  /** Jump at something: pull myself up onto it instead. */
  climb(dx, dz) { const g = this.ledge(this.x, this.y, this.z, dx, dz); if (!g) return false; this.stop(); this.yaw = Math.atan2(dx, dz); this.up = { ...g, t: 0, from: [this.x, this.y, this.z] }; this.me.climb = { edge: g.edge, t: 0, last: g.last }; this.perch = null; this.app.audio.shot('thump', 0.12, 1.6); return true; }
  climbing(dt) { const u = this.up, f = u.from, m = this.me; u.t += dt; const k = clamp(u.t / u.last, 0, 1), a = smoothstep(0.10, 0.72, k), b = smoothstep(0.42, 0.95, k); this.x = lerp(f[0], u.x, b); this.z = lerp(f[2], u.z, b); this.y = lerp(f[1], u.y, a) + 0.05 * Math.sin(Math.PI * k); this.vx = this.vz = this.vy = 0; if (k < 1) return; this.up = null; m.climb = null; this.ground = true; this.y = this.under(this.x, this.z, u.y + 0.1); this.settleOn(); this.app.audio.shot('thump', 0.1, 1.8); }
  /** Standing on a car, I go where it goes. */
  settleOn() { const b = this.ground ? this.stood : null; if (!b || !this.game.world.colliders.dynamic.includes(b)) { this.perch = null; return; } const dx = this.x - b.x, dz = this.z - b.z; this.perch = { b, g: b.guest, lx: dx * b.c - dz * b.s, lz: dx * b.s + dz * b.c, yaw: Math.atan2(b.s, b.c) }; }
  carry() { const P = this.perch; if (!P) return; const b = P.b; if (!b.active || b.guest !== P.g || Math.abs(b.y0 - this.y) > 4) { this.perch = null; return; } const yaw = Math.atan2(b.s, b.c); this.x = b.x + P.lx * b.c + P.lz * b.s; this.z = b.z - P.lx * b.s + P.lz * b.c; const d = wrapAngle(yaw - P.yaw); P.yaw = yaw; this.yaw = wrapAngle(this.yaw + d); this.game.rig.fy = wrapAngle(this.game.rig.fy + d); this.y = this.game.world.colliders.top(b, P.lx, P.lz); }
  doors(dt) { const c = this.game.car, B_ = this.me.board, s = this.told; if (s) { s.t += (s.kind === 1 ? 1 : -1) * dt * 1.25; if (s.t < 0 || s.t > LAST) this.told = null; } const side = B_ && !B_.guest ? B_.side : s ? s.side : 0, a = Math.max(B_ && !B_.guest ? doorAt(B_.t, B_.end.open) : 0, s ? doorAt(s.t) : 0), P = Math.max(this.pax || 0, this.fling ? doorAt(this.fling) : 0); this.pax = 0; if (this.fling && (this.fling += dt * 1.25) > LAST) this.fling = 0; /* a passenger's */ if (a > 0 || P > 0 || c.ajar) c.setDoors(side > 0 ? a : 0, Math.max(side < 0 ? a : 0, P)); }
  /** Behind the wheel again. */
  sit() { const A = this.app; A.guns?.rest(); if (!this.on) return; if (A.ride) { if (A.ride.on) { A.ride.on.g.rideOpen = 0; A.net.room.car({ car: 'up' }); } A.ride.on = A.ride.next = A.ride.ask = null; } this.up = this.perch = this.me.climb = this.me.strike = this.me.flinch = this.me.track = null; if (A.vr.on && this.close) this.show(2); this.on = false; this.change = null; this.me.board = null; this.me.fall = null; this.hurt = 0; this.me.acts.length = 0; this.me.tilt = 0; this.me.ik = null; this.box.active = false; this.near = null; this.actK = 0; this.game.rig.step(null); A.input.release(); A.footing(false); }
  /** The one button: in, out, or a word with whoever is there. */
  use() { const A = this.app; if (A.state !== 'drive') return; if (A.watch?.on) { A.watch.stop(); return; } if (!this.on) { this.getOut(); return; } if (A.ride.on) { A.ride.stop(); return; } if (A.guns?.dead || this.change || this.up || this.hurt > 0 || A.ride.next || A.ride.ask) return; const f = A.folk?.near; if (this.close && !(f && f.gap < 1.4)) { this.getIn(); return; } if (!(f && f.gap < 1.0) && A.ride.use()) return; if (f) { A.folk.talk(f); return; } A.toast(`Your car is ${Math.round(Math.hypot(this.game.carState.x - this.x, this.game.carState.z - this.z))} m away. ${A.input.name('reset')} brings it here`, 3); }
  gesture(k) { const m = MOVES[k - 1]; if (!m || !this.on || this.change || this.hurt > 0) return; if (this.me.doing === m[0]) { this.stop(); return; } this.me.act(m[0], m[1]); this.actK = k; this.actN = (this.actN + 1) % 100; }
  stop() { this.me.act(null); this.actK = 0; }
  jumpTo(x, z, yaw, y = null) { this.me.fall = null; this.hurt = 0; this.up = this.perch = this.me.climb = null; const g = this.game.world.ground.sample(x, z, y === null ? 900 : y + 0.5, this.g); this.x = x; this.z = z; this.y = y ?? g.y; this.yaw = yaw; this.vx = this.vz = this.vy = 0; this.game.rig.step(yaw); }
  /** My car is fetched to the road beside me. */
  fetch() { if (this.app.guns?.dead || this.app.ride.on || this.app.ride.next || this.app.ride.ask) return; if (this.app.rounds?.playing) { this.app.toast('Walk back to your car', 2); return; } const G = this.game, p = G.phys, S = this; const y = Math.max(this.y, G.world.ground.sample(this.x, this.z, this.y + 1, this.g).y); p.place(this.x, this.z, this.yaw, y + 1); G.resetToRoad(this.x, this.z, 5); G.rig.snap = false; void S; this.app.toast('Your car is here', 2); }
  setBox() { const G = this.game, c = G.carState, b = this.box, s = G.spec, D = G.world.colliders.dynamic; b.x = c.x; b.z = c.z; b.c = Math.cos(c.yaw); b.s = Math.sin(c.yaw); b.hx = s.width / 2 - 0.03; b.hz = s.length / 2 - 0.05; b.y0 = c.y + 0.1; b.y1 = c.y + s.height * 0.93; b.shape = MODELS.indexOf(s.model); b.active = true; void D; }
  /** What a thrown body can land on or hit. */
  get env() { const W = this.game.world, g = { y: 0 }; return (this._env ||= { colliders: W.colliders, interiors: W.interiors, floor: (x, z, y) => { const a = W.ground.sample(x, z, y + 0.6, g).y, f = W.interiors?.floor(x, z, y); return f !== null && f !== undefined ? Math.max(f, a) : a; } }); }
  /** Down: I am where the body is, until it stands. */
  lying(dt) { const m = this.me, F = m.fall, A = this.app; m.update(dt); if (F.bang > 2.2 && performance.now() - (this.banged || 0) > 130) { this.banged = performance.now(); A.audio.shot('thump', clamp(F.bang * 0.06, 0.1, 0.55), 1.0 + Math.random() * 0.4); } const x = this.x, z = this.z; this.x = clamp(F.px, WORLD.x0 + 5, WORLD.x1 - 5); this.z = clamp(F.pz, WORLD.z0 + 5, WORLD.z1 - 5); this.y = damp(this.y, this.env.floor(this.x, this.z, F.py), 12, dt); this.vx = (this.x - x) / dt; this.vz = (this.z - z) / dt; if (F.up >= 0) this.yaw = F.yaw; if (F.done) { this.hurt = 0; this.vx = this.vz = this.vy = 0; this.y = F.ground ?? this.y; this.ground = true; } }
  /** Thrown by a car or a blast. */
  knock(vx, vz, up = 2.2) { if (!this.on || this.hurt > 0 || this.change || this.app.ride.on) return; this.up = this.perch = this.me.climb = this.me.strike = this.me.flinch = null; if (!this.me.hit({ x: vx, y: up, z: vz }, this.env)) return; this.vx = vx; this.vz = vz; this.vy = 0; this.ground = true; this.hurt = 1; this.stop(); this.app.audio.shot('thump', 0.6, 0.9); this.game.rig.bump(0.8); }

  /** Down for good, whatever I was doing: walking, climbing, getting in or out, or lying there already. */
  perish(vx, vz, up) {
    const m = this.me; if (!this.on) return; this.change = null; m.board = m.seat = null; this.up = this.perch = m.climb = m.strike = m.flinch = null; this.stop(); if (m.fall?.up >= 0) m.fall = null; if (!m.fall) { m.x = this.x; m.y = this.y; m.z = this.z; m.yaw = this.yaw; m.hit({ x: vx, y: up, z: vz }, this.env); } if (m.fall) m.fall.stay = true; this.vx = vx; this.vz = vz; this.vy = 0; this.v = 0; this.ground = true; this.hurt = 1; this.near = null; this.app.audio.shot('thump', 0.6, 0.9); this.game.rig.bump(0.8);
  }

  // ---------------------------------------------------------------- every frame
  update(dt) {
    const G = this.game, m = this.me, I = this.app.input, gun = this.app.guns; if (gun?.dead) { I.walk.x = I.walk.y = 0; I.walk.run = I.walk.jump = false; } this.look += dt; this.backward = false; this.doors(dt); if (!this.on) { this.follow(dt); return; } this.setBox(); if (this.app.ride.on) { this.app.ride.sit(dt); if (this.app.ride.on) { m.speed = 0; this.follow(dt); return; } } if (!m.fall && !this.change && !this.up) this.carry();
    if (m.fall) { if (dt > 0) this.lying(dt); } else if (this.change) this.changing(dt); else if (this.up) this.climbing(dt); else {
      const w = I.walk, h = this.app.vr.on ? this.app.vr.facing : G.rig.fy, s = Math.sin(h), c = Math.cos(h); let x = c * -w.x + s * w.y, z = -s * -w.x + c * w.y; const l = Math.hypot(x, z), ok = this.hurt <= 0; let want = l < 0.05 || !ok ? 0 : (w.run ? RUN : lerp(WALK * 0.5, w.analog ? RUN * 0.8 : WALK, smoothstep(0.1, w.analog ? 1 : 0.6, l))); if (want && this.me.doing && !m.acts[m.acts.length - 1].upper) this.stop(); if (want && this.wade > 0.3) want *= 0.55; const raised = !!gun?.raised && ok; /* the gun points where I look, so I do too, whichever way I walk */ if (raised) { want = Math.min(want, this.aiming ? WALK : 3.4); if (this.me.doing) this.stop(); }
      if (l > 0.01) { x /= l; z /= l; } const k = this.ground ? (want ? 9 : 12) : 1.4; if (ok) { this.vx = damp(this.vx, x * want, k, dt); this.vz = damp(this.vz, z * want, k, dt); } else { this.hurt -= dt; if (this.ground) { this.vx = damp(this.vx, 0, 4, dt); this.vz = damp(this.vz, 0, 4, dt); } }
      if (want) { const to = Math.atan2(x, z); if (!raised) { this.yaw = wrapAngle(this.yaw + clamp(wrapAngle(to - this.yaw), -11 * dt, 11 * dt)); this.look2(dt, to); } else this.backward = Math.cos(to - h) < -0.2; } if (raised) this.yaw = wrapAngle(this.yaw + clamp(wrapAngle(h - this.yaw), -20 * dt, 20 * dt)); if (w.jump && this.ground && ok && !this.climb(...(l > 0.05 ? [x, z] : [Math.sin(this.app.vr.on || G.rig.first ? h : this.yaw), Math.cos(this.app.vr.on || G.rig.first ? h : this.yaw)]))) { this.perch = null; this.vy = HOP; this.ground = false; this.stop(); } w.jump = false; if (!want && this.app.vr.on && Math.abs(wrapAngle(h - this.yaw)) > 0.45) this.yaw = wrapAngle(this.yaw + clamp(wrapAngle(h - this.yaw), -4 * dt, 4 * dt)); if (!this.up) { this.go(dt); this.feet(dt); }
    }
    this.v = Math.hypot(this.vx, this.vz); m.speed = this.change ? m.speed : this.backward ? -this.v : this.v; m.airborne = !this.ground && this.hurt <= 0 && !this.up; if (this.app.vr.on) m.see(this.app.vr.body()); else m.track = null; m.tilt = 0; if (!m.doing) this.actK = 0; if (!m.fall) m.update(dt);
    if (!this.change) { m.x = this.x; m.y = this.y; m.z = this.z; m.yaw = this.yaw; m.cabin = 0; } const P = (this.place = G.world.interiors?.inside(this.x, this.z, this.y + 0.3) || null); m.indoor = damp(m.indoor, P ? 1 : 0, 5, dt); this.follow(dt);
  }
  /** The view swings round behind me when nobody turns it. */
  look2(dt, to) { const r = this.game.rig; if (this.look < 1.6 || r.first || this.app.vr.on) return; const d = wrapAngle(to - r.fy); if (Math.abs(d) < 2.2) r.fy = wrapAngle(r.fy + d * (1 - Math.exp(-0.9 * dt))); }
  go(dt) {
    const p = this.p, W = this.game.world, was = this.y, n = Math.max(1, Math.ceil((Math.hypot(this.vx, this.vz) * dt) / 0.18)), h = dt / n; for (let i = 0; i < n; i++) {
      const x0 = this.x, z0 = this.z; p.x = clamp(x0 + this.vx * h, WORLD.x0 + 5, WORLD.x1 - 5); p.z = clamp(z0 + this.vz * h, WORLD.z0 + 5, WORLD.z1 - 5); p.y = this.y; this.clear(p); let y = this.under(p.x, p.z, this.y); const run = Math.hypot(p.x - x0, p.z - z0), up = y - this.y;
      if (this.ground && ((up > STEP_UP + 0.15) || (run > 1e-4 && up > 0.02 && up / run > 1.6 && up > 0.3)) || y < LAKE_LEVEL - DEEP) { p.x = x0; p.z = z0; y = this.under(x0, z0, this.y); this.vx *= 0.2; this.vz *= 0.2; } const L = this.app.rounds?.leash; if (L) { const c = this.game.carState, d = Math.hypot(p.x - c.x, p.z - c.z); if (d > L && d > Math.hypot(x0 - c.x, z0 - c.z)) { p.x = x0; p.z = z0; this.vx *= 0.2; this.vz *= 0.2; if (performance.now() - (this.told || 0) > 3000) { this.told = performance.now(); this.app.toast(`Stay within ${L} m of your car`, 2); } } } this.x = p.x; this.z = p.z;
      if (this.ground) { if (y > this.y - 0.5) this.y = y > this.y ? Math.min(y, this.y + Math.max(0.02, 4.5 * h)) : Math.max(y, this.y - 5 * h); else { this.ground = false; this.vy = 0; } } else { this.vy -= GRAVITY * h; this.y += this.vy * h; if (this.y <= y && this.vy <= 0) { this.y = y; this.ground = true; if (this.vy < -3) this.app.audio.shot('thump', clamp(-this.vy * 0.02, 0.05, 0.35), 1.3); const hard = -this.vy; this.vy = 0; if (hard > 8.5) this.app.guns?.hurt((hard - 8.5) * 9, { k: 8, why: 'fall' }); } }
    }
    this.settleOn(); this.wade = LAKE_LEVEL - this.y; // cars that drive into me
    for (const b of W.colliders.dynamic) { if (!b.active || b.mine || Math.abs(b.y0 - this.y) > 2 || this.perch?.b === b) continue; const dx = this.x - b.x, dz = this.z - b.z, lx = dx * b.c - dz * b.s, lz = dx * b.s + dz * b.c; if (Math.abs(lx) > b.hx + R + 0.08 || Math.abs(lz) > b.hz + R + 0.08) continue; if (this.y > W.colliders.top(b, lx, lz) - 0.35) continue; const v = Math.hypot(b.vx, b.vz), to = (b.vx * dx + b.vz * dz) / (Math.hypot(dx, dz) || 1); if (v > 2.6 && to > 1.5) { const up = clamp(v * 0.13, 0.3, 3); this.app.guns?.hurt(runOver(v), { by: b.guest?.id || '', k: 8, dx: b.vx / v, dz: b.vz / v, why: 'car', fling: [b.vx * 0.85, b.vz * 0.85, up] }); this.knock(b.vx * 0.85, b.vz * 0.85, up); } }
    void was;
  }
  feet(dt) { if (!this.ground || this.v < 0.4) { this.stepAt = 0.2; return; } this.stepAt += (dt * this.v) / lerp(0.78, 1.35, smoothstep(2, 5, this.v)); if (this.stepAt >= 1) { this.stepAt -= 1; const g = this.game.world.ground.sample(this.x, this.z, this.y + 0.5, this.g), soft = !this.place && (g.surf === 1 || g.surf === 2 || g.surf === 3), wet = this.wade > 0.02; if (wet) this.app.audio.shot('splash', 0.12, 1.5 + Math.random() * 0.3); else this.app.audio.shot('thump', (soft ? 0.05 : 0.085) * lerp(0.8, 1.6, smoothstep(2, 5, this.v)), (soft ? 1.5 : 2.1) + Math.random() * 0.35); } }
  /** Getting in or out: up to the door on foot, then the movement in board.js, forwards or backwards. */
  changing(dt) {
    const C = this.change, m = this.me, A = this.app, G = this.game, c = G.carState, s = Math.sin(c.yaw), k = Math.cos(c.yaw), world = (x, z) => [c.x + x * k + z * s, c.z - x * s + z * k]; this.vx = this.vz = 0;
    if (!C.out && !m.board) { // walking round to it
      C.walk = Math.min(C.len, C.walk + C.pace * dt); let i = 1; while (i < C.path.length - 1 && C.marks[i] < C.walk) i++; const a = C.path[i - 1], b = C.path[i], u = clamp((C.walk - C.marks[i - 1]) / (C.marks[i] - C.marks[i - 1] || 1), 0, 1), [x, z] = world(lerp(a[0], b[0], u), lerp(a[1], b[1], u)), left = C.len - C.walk, end = c.yaw + C.side * 0.45, go = c.yaw + Math.atan2(b[0] - a[0], b[1] - a[1]), want = left < 0.45 || C.len < 0.5 ? end : go; this.x = x; this.z = z; this.y = damp(this.y, this.under(x, z, this.y), 14, dt); this.yaw = wrapAngle(this.yaw + clamp(wrapAngle(want - this.yaw), -9 * dt, 9 * dt)); m.x = x; m.y = this.y; m.z = z; m.yaw = this.yaw; m.speed = left > 0.02 ? C.pace : 0;
      if (left <= 0.001 && Math.abs(wrapAngle(end - this.yaw)) < 0.06) { this.yaw = end; m.board = this.plan(C.side, C.d, C.open); m.board.t = LAST; m.board.turn = G.car.steerAngle; m.speed = 0; } return;
    }
    const B_ = m.board, was = B_.t; m.speed = 0; m.moves = 0; B_.yaw = c.yaw; B_.t += (C.out ? 1 : -1.12) * dt; const over = (t) => (was - t) * (B_.t - t) <= 0 && was !== B_.t; if (over(0.12)) A.audio.shot('thump', C.out ? 0.22 : 0.5, C.out ? 1.7 : 1.0); if (over(2.07)) A.audio.shot('thump', C.out ? 0.5 : 0.22, C.out ? 1.0 : 1.7); m.yaw = c.yaw + B_.side * 0.45;
    if (C.out && B_.t >= LAST) { const [x, z] = world(B_.side * B_.end.x, B_.end.z); Object.assign(this, { x, z, y: this.under(x, z, this.y + 0.3), yaw: wrapAngle(c.yaw + B_.side * 0.45) }); m.board = null; this.change = null; } else if (!C.out && B_.t <= (B_.side > 0 ? 0 : -SLIDE)) this.sit();
  }
  /** What traffic, other players and the map are told. */
  follow() { const b = this.body, s = this.state, c = this.game.carState, l = this.left, S = this.game.spec; if (!this.on) return; b.x = s.x = this.x; b.y = s.y = this.y; b.z = s.z = this.z; b.yaw = s.yaw = this.yaw; b.v = s.v = this.v; b.cvx = this.vx; b.cvz = this.vz; l.x = c.x; l.y = c.y; l.z = c.z; l.yaw = c.yaw; l.v = c.v; l.len = S.length; l.wide = S.width / 2; l.tall = S.height; l.hex = this.game.car.color; }
  /** Where I am, in the car or not. */
  get at() { const w = this.app.watch; return w?.on ? w.spot : this.on ? this.state : this.game.carState; }
  /** Queue my own body for this picture. */
  draw() {
    const G = this.game, m = this.me, r = G.rig, C = G.crowd; if (this.app.watch?.on) return; if (this.on && this.app.ride.on) { m.noHead = false; C.add(m, 3); return; } if (this.on) { if (this.perch && !this.up && !m.fall) { this.carry(); m.x = this.x; m.y = this.y; m.z = this.z; m.yaw = this.yaw; } m.seat = null; const first = (r.first && !m.fall || this.app.vr.on) && !this.change; m.noHead = first; C.add(m, first ? 2 : 3); return; }
    if (G.showroom) { if (!this.shown) return; m.seat = null; m.noHead = false; const s = this.shown; m.x = s.x; m.y = s.y; m.z = s.z; m.yaw = s.yaw; m.speed = 0; m.indoor = 0; m.cabin = 0; C.add(m, 3); return; } if (this.app.vr.on) return; // gloves there
    const c = G.car, M = c.meta, q = (this.sitting ||= { p: null, q: null, eye: null, wheel: null, rim: 0.185, turn: 0, floor: 0, gas: 0 }); q.p = c.root.position; q.q = c.root.quaternion; q.eye = M.eye; q.wheel = M.wheel; q.rim = c.rim; q.turn = c.steerAngle; q.floor = G.spec.id === 'suv' ? 0.42 : 0.20; q.gas = G.phys.throttle; m.seat = q; m.x = q.p.x; m.y = q.p.y; m.z = q.p.z; m.indoor = 0; m.cabin = 1; m.board = null; m.noHead = r.inside; m.tilt = 0; if (m.doing !== 'sit' || m.acts.length !== 1) { m.acts.length = 0; m.act('sit', { loop: true, fade: 0.01 }); m.acts[0].w = 1; } C.add(m, r.inside ? 1 : 3);
  }
}
export { approach };
