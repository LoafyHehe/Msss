// Other people's cars: taking one that stands there, pulling its driver out, sitting beside a friend who
// drives, and shoving somebody out. The server (src/index.js) decides who gets which seat and car; this page
// asks, and plays what it is told. Everybody always has one car: taking a friend's leaves them mine, taking one from the
// traffic leaves mine standing where it was.

import * as THREE from 'three';
import { Person, LOOKS } from './crowd.js';
import { LAST, doorAt, standAt } from './board.js';
import { round } from './walker.js';
import { DOORS, WIDE } from '../vehicle/door.js';
import { MODELS } from '../vehicle/carModel.js';
import { CARS } from '../vehicle/specs.js';
import { clamp, wrapAngle } from '../util.js';
import { buzz } from '../hands.js';

const SEATS = { sedan: 3, suv: 3, sports: 1 }; // besides the driver's
const SHOUT = ['Hey! That is my car!', 'Somebody stop that thief!', 'Not again!', 'I am calling the police!'];
const EU = new THREE.Euler(), RIM = { sports: 0.1718 };
const hexOf = (c) => `#${new THREE.Color().setRGB(c[0] * c[0], c[1] * c[1], c[2] * c[2]).getHexString()}`;
const WHY = { late: 'Somebody else was quicker', full: 'There is no free seat', far: 'Too far away, or too fast', held: 'Not right now', gone: 'They have left', busy: 'Not right now' }, BACK = 0.86; // metres from the front seats to the rear ones

export class Ride {
  constructor(app) { this.app = app; this.game = app.game; this.near = null; this.t = 0; this.out = []; this.ask = null; this.on = null; this.push = null; app.net.room.onCar = (m) => this.told(m); this.next = null; this.view = { spot: { x: 0, y: 0, z: 0, yaw: 0, v: 0, foot: false, tall: 1.5, travel: 0 }, cut: true }; }

  // ---------------------------------------------------------------- what is there to take
  /** The nearest car beside me that is not mine. */
  look() {
    const W = this.app.walker, T = this.game.traffic, N = this.app.net; if (!W.on || W.change || W.up || W.hurt > 0 || this.on || this.next || this.ask || W.me.fall) return null; let best = 1.0, got = null;
    const test = (c, wide, len, v, make) => { if (Math.abs(c.y - W.y) > 1.5 || W.y > c.y + 0.6 || v > 4) return; const dx = W.x - c.x, dz = W.z - c.z; if (dx * dx + dz * dz > 25) return; const s = Math.sin(c.yaw), k = Math.cos(c.yaw), d = Math.hypot(Math.max(0, Math.abs(dx * k - dz * s) - wide), Math.max(0, Math.abs(dx * s + dz * k) - len / 2)); if (d < best) { best = d; got = make(); } };
    for (const c of T.every) if (c.on && !c.sunk && !T.burnt(c) && DOORS[MODELS[c.model]]) test(c, c.wide, c.len, Math.hypot(c.cvx, c.cvz) + Math.abs(c.v), () => ({ kind: 'car', c, text: 'Take this car' }));
    for (const p of T.parked) if (!p.gone && DOORS[MODELS[p.model]]) test(p, 0.92, 4.6, 0, () => ({ kind: 'parked', c: p, text: 'Take this car' }));
    for (const g of N.shown) { if (!g.spec || g.state !== 1 || g.wreck || g.fire) continue; if (g.out) test(g.body, g.body.wide, g.body.len, 0, () => ({ kind: 'theirs', g, text: `Take ${g.name}'s car` })); else if (!g.ride && this.seat(g)) test(g.body, g.body.wide, g.body.len, Math.hypot(g.body.cvx, g.body.cvz), () => ({ kind: 'with', g, text: `Ride with ${g.name}` })); }
    return got;
  }
  /** The first free seat beside or behind somebody, or 0. */
  seat(g) { const n = SEATS[g.spec.model] || 0; for (let k = 1; k <= n; k++) if (![...this.app.net.guests.values()].some((o) => o.ride && o.ride.id === g.id && o.ride.seat === k)) return k; return 0; }
  use() {
    const q = this.look(), A = this.app, N = A.net; if (!q || A.guns?.dead) return false; if (A.trial.state !== 'off') return false; if (q.kind !== 'with' && this.game.blast.stage) { A.toast('Get clear of your own car first', 2); return true; }
    if (q.kind === 'with') return this.want('sit', { id: q.g.id }, q); if (q.kind === 'theirs') return this.want('take', { id: q.g.id }, q);
    if (!N.on || !N.linked) return this.grab(q); return this.want('npc', { key: q.c.id }, q);
  }
  /** Ask the server. It has to know where I am first. */
  want(what, more, q) { const N = this.app.net; if (this.ask) return true; N.send(true); if (!N.room.car({ car: what, ...more })) { this.app.toast('Not connected yet', 1.6); return true; } this.ask = { what, q, until: performance.now() + 3000 }; return true; }
  /** A car of the traffic, or a parked one, becomes mine. */
  grab(q) {
    let c = q.c; const A = this.app, W = A.walker, T = this.game.traffic; if (!W.on || W.change || W.hurt > 0 || this.game.blast.stage) return false; const driven = q.kind === 'car' && !c.spot && !c.dead; if (q.kind === 'parked') { if (c.gone || !T.release(c)) return false; c = T.loose.find((p) => p.on && p.spot === q.c); } if (!c || !c.on || c.sunk || Math.hypot(c.x - W.x, c.z - W.z) > 7) { A.toast('It got away', 1.5); return false; } const at = { x: c.x, y: c.y, z: c.z, yaw: c.yaw, dents: [c.dentA, c.dentD, c.dentB, c.dentE] }, spec = CARS.find((s) => s.model === MODELS[c.model]), hex = hexOf(c.color);
    this.leave(); T.steal(c); this.become(spec, hex, at); A.fuel.level = 0.3 + Math.random() * 0.65; if (driven) { this.tug(at); this.eject(); } this.enter(driven ? 0.7 : 0.05); return true;
  }
  /** Reach in and pull: seen by everyone. */
  tug(b) { const W = this.app.walker; W.stop(); W.yaw = Math.atan2(b.x - W.x, b.z - W.z); W.me.strike = { k: 1, side: 1, t: 0, last: 0.42 }; this.app.fight.tell(1, 1); }
  /** Mine stays behind as one of the cars on the road. */
  leave() { const G = this.game, c = G.carState, d = G.dents; G.traffic.leave(MODELS.indexOf(G.spec.model), G.car.color, c, [d.dentA, d.dentD, d.dentB, d.dentE]); }
  /** From now on this is my car, standing there. */
  become(spec, hex, at) {
    const G = this.game, p = G.phys, s = G.carState, snap = G.rig.snap; G.car.setDoors(0, 0); G.mend(); G.selectCar(spec.id, hex); p.place(at.x, at.z, at.yaw, at.y + 1); G.rig.snap = snap; s.x = at.x; s.y = at.y; s.z = at.z; s.yaw = at.yaw; s.v = 0; G.car.root.position.set(at.x, at.y, at.z); G.car.root.quaternion.setFromEuler(EU.set(0, at.yaw, 0)); G.particles.wheels && (G.lightsOn = null); this.app.audio.setEngine(spec.id); this.app.walker.setBox();
    const D = at.dents; if (D && G.settings.v.play.damage) for (const i of [0, 2]) if (D[i + 1] > 0.03) { const a = D[i], x = clamp(Math.sin(a) * 3, -1, 1) * spec.width / 2, z = clamp(Math.cos(a) * 3, -1, 1) * spec.length / 2, side = Math.abs(Math.sin(a)) > Math.abs(Math.cos(a)); G.car.damage.add(x, spec.height * 0.4, z, side ? -Math.sign(x) : 0, side ? 0 : -Math.sign(z), D[i + 1] * 26, 0.6); if (i) { G.dents.dentB = a; G.dents.dentE = D[3]; } else { G.dents.dentA = a; G.dents.dentD = D[1]; } }
  }
  enter(wait) { this.next = { t: this.app.vr.on ? Math.min(wait, 0.35) : wait }; }
  /** Out you go. */
  eject() {
    const G = this.game, W = this.app.walker, c = G.carState, lx = Math.cos(c.yaw), lz = -Math.sin(c.yaw), P = new Person(G.crowd, Math.floor(Math.random() * LOOKS.length)), h = G.spec.width / 2 + 0.28; P.x = c.x + lx * h + Math.sin(c.yaw) * 0.1; P.z = c.z + lz * h + Math.cos(c.yaw) * 0.1; P.y = W.under(P.x, P.z, c.y + 0.3); P.yaw = c.yaw + Math.PI / 2; W.show(1, 1); W.told.t = 0.35; W.setBox();
    if (P.hit({ x: lx * 2.2 - Math.sin(c.yaw) * 1.6, y: 0.5, z: lz * 2.2 - Math.cos(c.yaw) * 1.6 }, W.env)) { this.out.push({ P, t: 0 }); if (this.out.length > 4) this.out.shift(); this.app.audio.shot('thump', 0.5, 1); setTimeout(() => this.app.toast(`"${SHOUT[Math.floor(Math.random() * SHOUT.length)]}"`, 2.5), 900); }
  }

  // ---------------------------------------------------------------- shoving
  /** Whom I could shove out right now: { g, kind, text } or null. */
  victim() {
    const A = this.app, W = A.walker, N = A.net, G = this.game; if (A.state !== 'drive' || A.watch.on || A.trial.state !== 'off') return null; const can = (g) => g.state === 1 && !g.out && !g.wreck && !g.fire && !g.ghost && !g.soft && Math.hypot(g.body.cvx, g.body.cvz) < 4 && !(A.rounds.live && A.rounds.r.kind === 'seek' && A.rounds.r.who[g.id]);
    if (!W.on) { let to = null; for (const g of N.guests.values()) { const k = g.ride?.id === N.me ? g.ride.seat : g.boarding?.host === N.me && g.boarding.kind === 2 ? g.boarding.seat : 0; if (k && (!to || k < to.k)) to = { k, g }; } return to ? { g: to.g, seat: to.k, kind: 'rider', text: `Shove ${to.g.name} out` } : null; }
    if (this.on) return this.on.in && !this.on.out && can(this.on.g) ? { g: this.on.g, kind: 'driver', text: `Shove ${this.on.g.name} out` } : null; if (W.change || W.up || W.hurt > 0 || W.me.fall || this.next) return null; const q = this.near; void G; return q?.kind === 'with' && can(q.g) ? { g: q.g, kind: 'pull', text: `Pull ${q.g.name} out` } : null;
  }
  shove() { const v = this.victim(), now = performance.now(); if (!v) return false; if (now - (this.shoved || 0) < 600) return true; this.shoved = now; const N = this.app.net; if (v.kind === 'pull') N.send(true); if (!N.room.car({ car: 'shove', id: v.g.id })) this.app.toast('Not connected yet', 1.6); return true; }
  /** The arm of whoever does it. */
  arm(P, right, back) { P.push = { t: 0, last: 0.55, right, back }; }
  /** I am the one who goes: out through my own door, and onto the ground. */
  thrown(by) {
    const W = this.app.walker, G = this.game, p = G.phys, c = G.carState; if (W.on || this.app.state !== 'drive' || this.app.guns?.dead) return; p.vx = p.vz = 0; p.speed = 0; if (!W.getOut(true)) return; if (!W.told) W.show(1, 1); const side = W.told.side, lx = Math.cos(c.yaw) * side, lz = -Math.sin(c.yaw) * side; W.told.t = 0.35; const m = W.me; m.x = W.x; m.y = W.y; m.z = W.z; m.yaw = W.yaw; /* beside the car, not in it */ W.flung = side; W.knock(lx * 2.4 - Math.sin(c.yaw) * 0.8, lz * 2.4 - Math.cos(c.yaw) * 0.8, 0.5); this.app.toast(`${by} threw you out of your car`, 3); this.app.net.send(true);
  }

  // ---------------------------------------------------------------- what the server decided
  told(m) {
    const A = this.app, N = A.net, G = this.game, W = A.walker, me = N.me, who = (id) => (id === me ? W.me : N.guests.get(id)?.person), name = (id) => N.guests.get(id)?.name || 'Somebody', ask = this.ask;
    if (m.do === 'no') { if (ask && ask.what === m.what) this.ask = null; A.toast(WHY[m.why] || 'Not right now', 1.6); return; }
    if (m.do === 'npc') { if (ask?.what !== 'npc' || ask.q.c.id !== m.key) return; this.ask = null; this.grab(ask.q); return; }
    if (m.do === 'sit') { if (m.id !== me) { if (m.host === me) A.toast(`${name(m.id)} is getting in. ${A.vr.on ? 'Shove them with your hand' : A.input.name('shove')} to throw them out`, 3); return; } if (ask?.what === 'sit') this.ask = null; const g = N.guests.get(m.host); if (!g || !W.on || W.change || W.hurt > 0 || W.me.fall || this.on || ![1, 2, 3].includes(m.seat)) { N.room.car({ car: 'up' }); return; } this.join(g, m.seat); return; }
    if (m.do === 'out') {
      const o = N.guests.get(m.id), r = m.id === me ? this.on : null; if (m.why === 'shove' && m.by) { const P = who(m.by), seat = r ? r.seat : o?.ride?.seat || 1; if (P) this.arm(P, true, seat > 1); if (o) { o.boarding = null; o.ride = null; } if (seat === 1) { if (m.by === me) W.fling = 0.35; else { const h = N.guests.get(m.by); if (h) h.flung = { side: -1, t: 0.35, pax: true }; } } if (m.by === me || r) A.audio.shot('thump', 0.5, 1.1); } if (!r) return; if (m.why === 'left') return; // that was me
      const b = r.g.body, side = this.side(r.seat); if (!r.in && !W.me.board) { this.on = null; return; } this.drop(true); if (m.why === 'shove') { W.knock(b.cvx * 0.9 + Math.cos(b.yaw) * side * 2.6, b.cvz * 0.9 - Math.sin(b.yaw) * side * 2.6, 0.6); A.toast(`${name(m.by)} shoved you out`, 2.5); } else if (Math.hypot(b.cvx, b.cvz) > 3) W.knock(b.cvx * 0.9, b.cvz * 0.9, 0.6); N.send(true); return;
    }
    if (m.do === 'thrown') { const P = who(m.by), g = N.guests.get(m.by), sat = m.by === me ? !!this.on : !!g?.ride; if (P) { if (sat) this.arm(P, false, false); else P.strike = { k: 1, side: 1, t: 0, last: 0.42 }; } if (m.by === me && !sat) { const v = N.guests.get(m.id); if (v) W.yaw = Math.atan2(v.body.x - W.x, v.body.z - W.z); } if (m.by === me || m.id === me) A.audio.shot('thump', 0.5, 1); if (m.id === me) this.thrown(name(m.by)); return; }
    if (m.do === 'swap' && m.cars?.[me]) {
      const [c, hex, x, y, z, yaw, dents] = m.cars[me], spec = CARS[c], other = N.guests.get(m.by === me ? m.from : m.by); if (!spec) return; if (ask?.what === 'take') this.ask = null; this.next = null; if (W.change) { W.change = null; W.me.board = null; } if (this.on) this.drop(); G.blast.clear?.(); this.become(spec, hex, { x, y, z, yaw, dents: Array.isArray(dents) ? dents : null }); if (other) other.solid = false;
      if (m.by === me) this.enter(0.05); else A.toast(`${name(m.by)} took your car. Theirs is yours now: ${A.input.name('reset')} brings it here`, 5); N.send(true);
    }
  }

  // ---------------------------------------------------------------- riding along
  side(seat) { return seat === 2 ? 1 : -1; }
  /** Where that seat's door is stood at, in the car's own space. */
  spotOf(r) { const S = r.g.spec, at = standAt(S.model, S.width / 2); return [this.side(r.seat) * at.x, at.z - (r.seat > 1 ? BACK : 0)]; }
  world(b, x, z) { const s = Math.sin(b.yaw), k = Math.cos(b.yaw); return [b.x + x * k + z * s, b.z - x * s + z * k]; }
  /** The seat is mine: round the car to its door, then in. */
  join(g, seat) {
    const W = this.app.walker, b = g.body, S = g.spec, dx = W.x - b.x, dz = W.z - b.z, s = Math.sin(b.yaw), k = Math.cos(b.yaw), r = (this.on = { g, id: g.id, seat, in: false, out: false }), to = this.spotOf(r); W.stop(); W.perch = null; W.v = W.vx = W.vz = W.vy = 0; this.view.cut = true; W.me.seat = null; r.walk = { ...round([dx * k - dz * s, dx * s + dz * k], this.side(seat), to, S.width / 2, S.length / 2), at: 0 }; this.app.toast(`Riding with ${g.name}. ${this.app.input.name('use')} gets you out`, 3); this.app.net.send(true);
  }
  board(r, t) { const g = r.g, D = DOORS[g.spec.model], M = this.game.lib.meta[g.spec.model], at = standAt(g.spec.model, g.spec.width / 2), W = this.app.walker; W.me.seat = null; W.me.speed = 0; W.me.acts.length = 0; W.me.board = { car: { p: new THREE.Vector3(), q: new THREE.Quaternion() }, model: g.spec.model, half: D.hinge[0] + 0.05, eye: M.eye, wheel: M.wheel, rim: RIM[g.spec.model] || 0.1853, side: this.side(r.seat), end: { x: at.x, z: at.z }, turn: 0, t, guest: true, under: (x, z, y) => W.under(x, z, y) }; }
  /** Get out: on the move that is a jump. */
  stop() { const r = this.on, W = this.app.walker; if (!r || r.out) return; const b = r.g.body, v = Math.hypot(b.cvx, b.cvz), side = this.side(r.seat); if (!r.in && !W.me.board) { this.on = null; this.app.net.room.car({ car: 'up' }); return; } if (v > 3) { this.drop(); W.knock(b.cvx * 0.9 + Math.cos(b.yaw) * 1.5 * side, b.cvz * 0.9 - Math.sin(b.yaw) * 1.5 * side, 0.8); return; } r.out = true; r.in = false; if (!W.me.board) this.board(r, 0); this.app.net.send(true); }
  /** Beside the car, on my own feet. `told`: the server knows already. */
  drop(told) { const r = this.on, W = this.app.walker, G = this.game; if (!r) return; this.on = null; const b = r.g.body, m = W.me, side = this.side(r.seat); m.board = null; m.seat = null; m.acts.length = 0; r.g.rideOpen = 0; const [x, z] = this.world(b, ...this.spotOf(r)), p = { x, y: W.under(x, z, b.y + 0.4), z }; W.clear(p); W.x = m.x = p.x; W.z = m.z = p.z; W.y = m.y = W.under(p.x, p.z, b.y + 0.4); W.yaw = m.yaw = wrapAngle(b.yaw + side * 0.45); W.vx = W.vz = W.vy = 0; W.ground = true; G.rig.step(W.yaw); if (!told) this.app.net.room.car({ car: 'up' }); this.app.net.send(true); }
  /** Every frame, instead of walking. */
  sit(dt) {
    const r = this.on, W = this.app.walker, m = W.me, g = r.g, b = g.body, v = Math.hypot(b.cvx, b.cvz), s = this.view.spot; if (this.app.net.guests.get(r.id) !== g || g.out || g.state === 0 || g.gone || !b.on) { this.drop(); if (v > 3) W.knock(b.cvx * 0.9, b.cvz * 0.9, 0.6); return; } W.ground = true; W.hurt = 0; W.place = null; m.indoor = 0; const sd = this.side(r.seat), [ex, ez] = this.world(b, ...this.spotOf(r));
    if (r.walk) { // on foot, round the car
      const C = r.walk; if (v > 3.5) { this.on = null; this.app.net.room.car({ car: 'up' }); this.app.toast('They drove off', 1.6); return; } C.at = Math.min(C.len, C.at + C.pace * dt); let i = 1; while (i < C.path.length - 1 && C.marks[i] < C.at) i++; const a = C.path[i - 1], q = C.path[i], u = clamp((C.at - C.marks[i - 1]) / (C.marks[i] - C.marks[i - 1] || 1), 0, 1), [x, z] = this.world(b, a[0] + (q[0] - a[0]) * u, a[1] + (q[1] - a[1]) * u), left = C.len - C.at, end = b.yaw + sd * 0.45, want = left < 0.45 || C.len < 0.5 ? end : b.yaw + Math.atan2(q[0] - a[0], q[1] - a[1]); W.x = m.x = x; W.z = m.z = z; W.y = m.y = W.under(x, z, W.y); W.yaw = m.yaw = wrapAngle(W.yaw + clamp(wrapAngle(want - W.yaw), -9 * dt, 9 * dt)); W.v = m.speed = left > 0.02 ? C.pace : 0; W.vx = W.vz = 0; m.update(dt); if (left <= 0.001 && Math.abs(wrapAngle(end - W.yaw)) < 0.06) { r.walk = null; W.v = 0; this.board(r, LAST); }
    } else {
      const B_ = m.board; W.x = B_ ? ex : b.x; W.z = B_ ? ez : b.z; W.y = b.y; W.yaw = wrapAngle(b.yaw + (B_ ? sd * 0.45 : 0)); W.vx = b.cvx; W.vz = b.cvz; W.v = 0;
      if (B_) { const was = B_.t, back = r.seat > 1 ? BACK : 0; m.x = ex; m.z = ez; m.y = W.under(ex, ez, b.y + 0.4); m.yaw = W.yaw; B_.t += (r.out ? 1 : -1.12) * dt; B_.car.p.set(b.x - Math.sin(b.yaw) * back, b.y, b.z - Math.cos(b.yaw) * back); B_.car.q.setFromEuler(EU.set(b.pitch, b.yaw, b.roll, 'YXZ')); B_.yaw = b.yaw; const over = (t) => (was - t) * (B_.t - t) <= 0 && was !== B_.t; if (over(0.12)) this.app.audio.shot('thump', r.out ? 0.22 : 0.45, r.out ? 1.7 : 1.05); if (over(2.07)) this.app.audio.shot('thump', r.out ? 0.45 : 0.22, r.out ? 1.05 : 1.7); g.rideOpen = r.seat === 1 ? Math.round((doorAt(clamp(B_.t, 0, LAST)) / WIDE) * 63) * 64 : 0; if (r.out && B_.t >= LAST) { this.drop(); if (v > 3) W.knock(b.cvx * 0.9, b.cvz * 0.9, 0.5); return; } if (!r.out && B_.t <= 0) { m.board = null; g.rideOpen = 0; r.in = true; this.app.net.send(true); } }
      if (!m.board) this.place(m, r.seat, g.spec.model, b); m.update(dt);
    }
    if (Math.hypot(b.x - s.x, b.z - s.z) > 30) this.view.cut = true; s.x = b.x; s.y = b.y; s.z = b.z; s.yaw = b.yaw; s.v = v; s.tall = b.tall; s.travel = b.v > 3 ? Math.atan2(b.cvx, b.cvz) : b.yaw;
  }
  /** Seat a person in a car. `seat` 0 is the driver's; `b` says where the car is. */
  place(P, seat, model, b, turn = 0) {
    const M = this.game.lib.meta[model], e = M.eye, q = (P.chair ||= { p: new THREE.Vector3(), q: new THREE.Quaternion(), eye: [0, 0, 0] }); if (b.root) { q.p.copy(b.root.position); q.q.copy(b.root.quaternion); } else { q.p.set(b.x, b.y, b.z); q.q.setFromEuler(EU.set(b.pitch, b.yaw, b.roll, 'YXZ')); } q.eye[0] = seat === 1 || seat === 3 ? -e[0] : e[0]; q.eye[1] = e[1]; q.eye[2] = seat > 1 ? e[2] - 0.86 : e[2]; q.wheel = M.wheel; q.rim = RIM[model] || 0.1853; q.turn = turn; q.floor = model === 'suv' ? 0.42 : 0.20; q.gas = 0; q.idle = seat > 0; P.seat = q; P.x = q.p.x; P.y = q.p.y; P.z = q.p.z; P.yaw = b.yaw ?? 0; P.speed = P.moves = 0; P.board = null; P.tilt = 0; if (P.doing !== 'sit' || P.acts.length !== 1) { P.acts.length = 0; P.act('sit', { loop: true, fade: 0.01 }); P.acts[0].w = 1; }
  }

  // ---------------------------------------------------------------- every frame
  update(dt) {
    const W = this.app.walker, now = performance.now(); if ((this.t -= dt) <= 0) { this.t = 0.12; this.near = this.look(); this.prey = this.victim(); if (this.prey?.kind === 'rider' && this.prey.g.id !== this.preyId) this.preyT = now + 7000; this.preyId = this.prey?.kind === 'rider' ? this.prey.g.id : null; } const a = this.ask; if (a && now > a.until) { this.ask = null; this.app.toast('No answer from the server. Try again', 1.8); } this.hands(dt);
    const n = this.next; if (n) { if (!W.on || W.hurt > 0) this.next = null; else if ((n.t -= dt) <= 0) { this.next = null; W.getIn(); } }
    for (const o of this.out) { const P = o.P; o.t += dt; if (P.fall) { P.update(dt); if (!P.fall) o.run = 0; const F = P.fall; if (F) { P.x = F.px; P.z = F.pz; P.y = W.under(P.x, P.z, F.py); P.yaw = F.up >= 0 ? F.yaw : P.yaw; } continue; } o.run = (o.run || 0) + dt; const c = this.game.carState, away = Math.atan2(P.x - c.x, P.z - c.z); P.yaw = wrapAngle(P.yaw + clamp(wrapAngle(away + Math.sin(P.phase + o.t * 0.4) * 0.4 - P.yaw), -5 * dt, 5 * dt)); P.speed = o.run < 0.3 ? 0 : 4.2; const p = (o.p ||= { x: 0, y: 0, z: 0 }); p.x = P.x + Math.sin(P.yaw) * P.speed * dt; p.z = P.z + Math.cos(P.yaw) * P.speed * dt; p.y = P.y; W.clear(p); P.x = p.x; P.z = p.z; P.y = W.under(p.x, p.z, P.y); P.update(dt); } this.out = this.out.filter((o) => o.t < 25);
  }
  /** The hint is not in the way all the time: when somebody gets in, and whenever we stand still. */
  get hint() { const v = this.prey; return v && (v.kind !== 'rider' || performance.now() < this.preyT || this.game.phys.speed < 3) ? v.text : ''; }
  /** In a headset: push with a real hand. */
  hands(dt) {
    const V = this.app.vr, v = V.on && this.prey, L = (this.hand ||= {}); if (!v || v.kind === 'driver' || dt <= 0) { L.left = L.right = null; return; } for (const r of V.rows) { if (!r.matrix) { L[r.side] = null; continue; } const e = r.matrix.elements, x = e[12], y = e[13], z = e[14], w = L[r.side]; L[r.side] = [x, y, z]; if (!w) continue; const vx = (x - w[0]) / dt, l = Math.hypot(vx, (y - w[1]) / dt, (z - w[2]) / dt); if (l > 25) continue; if (v.kind === 'rider' ? x < -0.28 && vx < -1.8 : l > 2.4) { if (this.shove()) buzz(r.pad, 1, 80); return; } }
  }
  draw() { for (const o of this.out) this.game.crowd.add(o.P, 3); }
}
