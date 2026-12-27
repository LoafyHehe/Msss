// Driving together. Everyone who has this page open shares one room; each page keeps its own car's
// state current there and draws everybody else's. There is no host: a car is always decided by the
// page of the person driving it, and traffic by the page of whoever is nearest (see traffic.js). What arrives is other people's data, so it is checked field by field.

import * as THREE from 'three';
import { CARS } from './vehicle/specs.js';
import { MODELS } from './vehicle/carModel.js';
import { makeBody, makeBox } from './crash.js';
import { SCHEMA } from './settings.js';
import { Room } from './room.js';
import { WORLD } from './world/network.js';
import { LOOKS, Person, lookOf } from './people/crowd.js';
import { MOVES } from './people/walker.js';
import { LAST, SLIDE, doorAt, standAt } from './people/board.js';
import { DOORS, WIDE } from './vehicle/door.js';
import { clamp, lerp, wrapAngle } from './util.js';

const MAX = 24; // other players shown in full at once; more cars than that are drawn, but only as cars
const DELAY = 120, AHEAD = 280; // ms of smoothing; ms of guessing ahead
/** What a page sends and draws, by how many are in the lobby. Up to 5 nothing is held back. The server has the same steps (TIERS in src/index.js). */
export const TIERS = [
  { from: 0, rate: 1 / 20, cars: 2, full: MAX, inside: 4, traffic: 1, folk: 1, people: 1, marks: 140, tags: 900, most: null }, // seconds between sends; traffic goes with every so many; how many in full, how many with a view inside; share of traffic, townspeople and the distance people show at; metres for tyre marks and names; the most the graphics settings may ask for
  { from: 6, rate: 1 / 15, cars: 2, full: 16, inside: 3, traffic: 0.8, folk: 0.8, people: 0.85, marks: 100, tags: 700, most: { distance: 85, vegetation: 60 } },
  { from: 12, rate: 1 / 12, cars: 3, full: 18, inside: 2, traffic: 0.6, folk: 0.6, people: 0.7, marks: 70, tags: 500, most: { distance: 70, vegetation: 40, shadows: 'medium', reflections: 'medium', detail: false, shafts: false } },
  { from: 25, rate: 1 / 10, cars: 4, full: MAX, inside: 2, traffic: 0.4, folk: 0.35, people: 0.55, marks: 45, tags: 350, most: { distance: 55, vegetation: 20, shadows: 'low', reflections: 'low', detail: false, shafts: false, ao: 'off' } },
];
const APART = 6.5; // metres two cars must have been apart before they can touch
const EU = new THREE.Euler();
const MENU = 0, DRIVE = 1, PAUSE = 2, LAMPS = 1, BRAKE = 2, HORN = 4, GHOST = 8, FIRE = 16, WRECK = 32, AWAY = 64; // GHOST: in a timed run, touches nobody
const WEATHERS = SCHEMA.play.weather.options.map((o) => o[0]);
const FLOWS = SCHEMA.play.flow.options.map((o) => o[0]);
const num = (v, lo, hi) => typeof v === 'number' && Number.isFinite(v) && v >= lo && v <= hi, r2 = (v) => Math.round(v * 100) / 100, r3 = (v) => Math.round(v * 1000) / 1000;

const whole = (v, lo, hi) => Number.isInteger(v) && v >= lo && v <= hi, inWorld = (x, z, more = 0) => num(x, WORLD.x0 - more, WORLD.x1 + more) && num(z, WORLD.z0 - more, WORLD.z1 + more);
/** Another player's weapon and shots: [weapon, aiming, yaw, pitch, health, [[n, weapon, x, y, z, townsperson?], ...]], or null. */
function readGun(q) {
  if (!Array.isArray(q) || !whole(q[0], 0, 7) || (q[1] !== 0 && q[1] !== 1) || !num(q[2], -7, 7) || !num(q[3], -1.6, 1.6) || !num(q[4], 0, 100)) return null;
  const L = Array.isArray(q[5]) ? q[5].slice(0, 4).filter((e) => Array.isArray(e) && whole(e[0], 0, 9e15) && whole(e[1], 1, 9) && inWorld(e[2], e[4], 600) && num(e[3], -200, 1500) && (e[5] === undefined || e[5] === null || whole(e[5], 0, 2047))) : []; return [q[0], q[1], q[2], q[3], q[4], L];
}
/** Townspeople another player's page is fighting with: [[person, x, z, yaw, weapon], ...]. */
const readFoes = (z) => (Array.isArray(z) ? z.slice(0, 4).filter((e) => Array.isArray(e) && whole(e[0], 0, 2047) && inWorld(e[1], e[2]) && num(e[3], -7, 7) && whole(e[4], 0, 7)) : []);
const DEEDS = { 1: 'knocked out', 6: 'sniped', 7: 'blew up', 8: 'took out', 9: 'blew up' };

/** A name as plain, short, visible text. */
export function cleanName(s) { return typeof s === 'string' ? [...s.replace(/[\p{C}\p{Zl}\p{Zp}]/gu, '').replace(/\s+/g, ' ').trim()].slice(0, 16).join('') : ''; }

/** Another player's car as the wheel effects want it: like CarPhysics, but worked out from their reports. */
class Trail {
  constructor() { const last = () => [0, 1, 2, 3].map(() => ({ on: false, x0: 0, y0: 0, z0: 0, x1: 0, y1: 0, z1: 0, a: 0, px: 0, pz: 0 })); this.wheels = [0, 1, 2, 3].map(() => ({ contact: false, surf: 0, omega: 0, vlong: 0, vlat: 0, slideSpeed: 0, puddle: 0, px: 0, py: 0, pz: 0, fwx: 0, fwz: 1, sdx: 1, sdz: 0 })); this.due = [0, 0, 0, 0]; this.ruts = last(); this.skids = last(); this.wet = this.steam = 0; this.g = { y: 0, surf: 0 }; }
  set(b, spec, m, ground) {
    this.spec = spec; this.vx = b.cvx; this.vz = b.cvz; this.speed = Math.hypot(b.cvx, b.cvz); this.steam = m[3]; const s = Math.sin(b.yaw), c = Math.cos(b.yaw); this.x = b.x; this.y = b.y + spec.com[0]; this.z = b.z; this.fx = s; this.fy = -Math.sin(b.pitch); this.fz_ = c; this.ux = this.uz = 0; this.uy = 1;
    for (let i = 0; i < 4; i++) {
      const w = this.wheels[i], front = i < 2, lx = ((i & 1 ? -1 : 1) * (front ? spec.trackF : spec.trackR)) / 2, lz = ((front ? 1 : -1) * spec.wheelbase) / 2, rx = c * lx + s * lz, rz = c * lz - s * lx, a = b.yaw + (front ? b.steer : 0), g = ground.sample(b.x + rx, b.z + rz, b.y + 0.9, this.g); w.px = b.x + rx; w.pz = b.z + rz; w.py = g.y; w.surf = g.surf; w.contact = b.y - g.y < 0.35;
      w.fwx = Math.sin(a); w.fwz = Math.cos(a); w.sdx = w.fwz; w.sdz = -w.fwx; const vx = b.cvx + b.cw * rz, vz = b.cvz - b.cw * rx; w.vlong = vx * w.fwx + vz * w.fwz; w.vlat = vx * w.sdx + vz * w.sdz; const rim = m[front ? 1 : 2]; w.omega = rim / spec.radius; const slide = Math.hypot(w.vlong - rim, w.vlat); w.slideSpeed = slide > 1.2 ? slide : 0;
    } return this;
  }
}

/** Another player: the last few reports about their car, and the car as it is shown between them. */
class Guest {
  constructor(id, i) { this.id = id; this.samples = []; this.gap = 50; this.delay = DELAY; this.offset = null; this.name = ''; this.state = MENU; this.hex = ''; this.spec = null; this.joined = 0; this.sky = null; this.heard = 0; this.body = makeBody({ on: false, i, color: [0.7, 0.7, 0.7], honk: 0, brake: 0, lamps: false, dead: false, hex: '#ffffff', name: '', firm: false, mud: 0 }); this.trail = new Trail(); this.marks = [0, 0, 0, 0]; makeBox(this.body, () => {}); this.touched = this.pushed = -1e9; this.bumped = null; this.solid = false; this.known = false; this.line = ''; this.lineT = 0; this.steps = []; this.look = 0; this.out = false; this.person = null; this.act = 0; this.actN = -1; this.boarding = null; this.ride = this.arms = this.flung = null; this.soft = false; this.q = null; this.dead = false; this.paxOpen = 0; this.foot = makeBody({ on: false, foot: true, len: 0.7, wide: 0.3, tall: 1.8, mass: 80, hex: '#ffffff', name: '' }); }
  /** Take in a presence object. Returns false if it is not one of ours or makes no sense. */
  read(p, now) {
    if (!p || p.v !== 1 || !num(p.c, 0, CARS.length - 1) || !Number.isInteger(p.c) || typeof p.k !== 'string' || !/^#[0-9a-f]{6}$/i.test(p.k) || !num(p.t, 0, 9e15) || ![MENU, DRIVE, PAUSE].includes(p.s)) return false;
    this.name = cleanName(p.n) || 'Driver'; this.state = p.s; this.joined = p.t; const b = this.body; b.name = this.name;
    if (this.hex !== p.k) { this.hex = b.hex = p.k; const c = new THREE.Color(p.k); b.color = [Math.sqrt(c.r), Math.sqrt(c.g), Math.sqrt(c.b)]; }
    if (this.spec !== CARS[p.c]) { this.spec = CARS[p.c]; b.model = MODELS.indexOf(this.spec.model); b.mass = this.spec.mass; b.len = this.spec.length; b.wide = this.spec.width / 2; b.tall = this.spec.height; }
    this.sky = Array.isArray(p.w) && num(p.w[0], 0, 24) && WEATHERS.includes(p.w[1]) && FLOWS.includes(p.w[2]) && num(p.w[3], 0, Date.now() + 864e5) ? p.w : null;
    const d = p.d; if (Array.isArray(d) && num(d[0], -7, 7) && num(d[1], 0, 0.44) && num(d[2], -7, 7) && num(d[3], 0, 0.44)) { b.dentA = d[0]; b.dentD = d[1]; b.dentB = d[2]; b.dentE = d[3]; }
    const m = p.m; if (Array.isArray(m) && num(m[0], 0, 1) && num(m[1], -140, 140) && num(m[2], -140, 140) && num(m[3], 0, 1)) { this.marks = m; b.mud = m[0]; }
    const g = p.g, Q = this.boarding; if (Array.isArray(g) && g[0] === 3 && num(g[1], 0, 20) && num(g[2], -60, 60) && num(g[3], -60, 60) && num(g[4], -5, 12)) { if (this.fellAt === undefined || g[1] < this.fellAt) { if (g[1] < 1.5) { this.thrown = { x: g[2], y: g[4], z: g[3] }; if (g[5] === 1 || g[5] === -1) this.flung = { side: g[5], t: 0.35 }; } } this.fellAt = g[1]; this.boarding = null; } else this.fellAt = undefined; if (Array.isArray(g) && (g[0] === 1 || g[0] === 2) && num(g[1], -1, 3) && (g[2] === 1 || g[2] === -1)) { const host = typeof g[3] === 'string' && g[3] !== this.id && [1, 2, 3].includes(g[4]) ? g[3] : null; if (!Q || Q.kind !== g[0] || Q.host !== host) this.boarding = { kind: g[0], t: g[1], side: g[2], seen: now, host, seat: host ? g[4] : 0 }; else { Q.seen = now; const off = g[1] - Q.t; if (Math.abs(off) > 0.2) Q.t += off * 0.3; /* slow pages catch up */ } }
    const r = p.r; this.soft = p.u === 1; this.q = readGun(p.q); if (Array.isArray(r) && typeof r[0] === 'string' && r[0] !== this.id && [1, 2, 3].includes(r[1])) { this.ride = { id: r[0], seat: r[1] }; this.rideAt = now; } else if (this.ride && (now - this.rideAt > 400 || Array.isArray(g))) this.ride = null; /* shoved: a moment until they fall */ const w = p.a; this.arms = Array.isArray(w) && w.length === 18 && w.every((v) => typeof v === 'number' && Number.isFinite(v) && Math.abs(v) < 7) ? w : null;
    const f = p.f, T = this.steps; if (Array.isArray(f) && Number.isInteger(f[0]) && num(f[0], 0, LOOKS.length - 1)) { this.look = f[0]; const on = f[1] === 1 && Array.isArray(p.p) && num(p.p[0], 0, 9e15) && num(f[2], WORLD.x0, WORLD.x1) && num(f[3], -60, 900) && num(f[4], WORLD.z0, WORLD.z1) && num(f[5], -7, 7) && num(f[6], 0, 20) && Number.isInteger(f[7]) && num(f[7], 0, MOVES.length) && num(f[8], 0, 100) && num(f[9], 0, 3); if (on) { const l = T[T.length - 1]; if (l && (p.p[0] < l[0] - 5000 || Math.hypot(f[2] - l[1], f[4] - l[3]) > 14)) T.length = 0; if (!T.length || p.p[0] > T[T.length - 1][0]) T.push([p.p[0], f[2], f[3], f[4], f[5], f[6], f[9]]); if (T.length > 24) T.shift(); this.act = f[7]; if (this.actN !== f[8]) { this.fresh = this.actN >= 0; this.actN = f[8]; } } else T.length = 0; this.out = on; } else { this.out = false; T.length = 0; } b.left = this.out;
    const q = p.p, S = this.samples; if (!Array.isArray(q) || q.length < 12 || !q.every((v) => typeof v === 'number' && Number.isFinite(v)) || !num(q[1], WORLD.x0, WORLD.x1) || !num(q[3], WORLD.z0, WORLD.z1) || !num(q[2], -60, 900) || Math.hypot(q[7], q[8]) > 140 || Math.abs(q[5]) > 1.6 || Math.abs(q[6]) > 1.6) return true;
    const last = S[S.length - 1]; if (last && q[0] <= last[0]) { if (q[0] > last[0] - 5000) return true; S.length = 0; this.offset = null; } // an older report, or their page was reloaded
    // Their clock against ours: the quickest delivery is the best estimate, eased up in case the route got slower.
    const o = now - q[0]; this.offset = this.offset === null ? o : Math.min(this.offset + 0.4, o); this.heard = now;
    if (last) { const gap = (q[0] - last[0]) / 1000; if (Math.hypot(q[1] - last[1], q[3] - last[3]) > 10 + Math.hypot(last[7], last[8]) * gap * 2) { S.length = 0; this.solid = false; } } // put back on the road, or moved
    if (last && S.length) { const gap = q[0] - last[0]; if (gap < 1200) this.gap += (gap - this.gap) * 0.25; } S.push(q); if (S.length > 24) S.shift(); return true;
  }
  /** Where they are standing or walking right now. Their feet, not the car. */
  walk(now) {
    const T = this.steps, b = this.foot; if (!this.out || !T.length || this.offset === null) return false; const t = now - this.offset - this.delay; let i = T.length - 1; while (i > 0 && T[i][0] > t) i--; const a = T[i], n = T[i + 1] || a, u = n === a ? 0 : clamp((t - a[0]) / (n[0] - a[0]), 0, 1), late = n === a && this.state === DRIVE ? clamp(t - a[0], 0, AHEAD) / 1000 : 0; b.yaw = a[4] + wrapAngle(n[4] - a[4]) * u; b.v = this.state === DRIVE ? lerp(a[5], n[5], u) : 0; b.x = lerp(a[1], n[1], u) + Math.sin(b.yaw) * a[5] * late; b.y = lerp(a[2], n[2], u); b.z = lerp(a[3], n[3], u) + Math.cos(b.yaw) * a[5] * late; b.cvx = Math.sin(b.yaw) * b.v; b.cvz = Math.cos(b.yaw) * b.v; b.air = n[6] === 1; b.down = n[6] === 2; b.up = n[6] === 3; b.name = this.name; b.hex = this.hex; return true;
  }
  /** Work out where the car is right now. */
  pose(now, dt) {
    const S = this.samples, b = this.body; if (!S.length) return false; const want = this.gap < 58 ? DELAY : Math.min(900, this.gap * 1.5 + 75); this.delay += clamp(want - this.delay, -250 * dt, 250 * dt); /* reports that come less often need more smoothing */ const t = now - this.offset - this.delay; let i = S.length - 1; while (i > 0 && S[i][0] > t) i--; const a = S[i], n = S[i + 1]; let x, y, z, yaw, pitch, roll, vx, vz, w, steer;
    if (n && t >= a[0]) { // between two reports: a curve that also matches both speeds
      const T = (n[0] - a[0]) / 1000, u = clamp((t - a[0]) / (n[0] - a[0]), 0, 1), u2 = u * u, u3 = u2 * u, h0 = 2 * u3 - 3 * u2 + 1, h1 = u3 - 2 * u2 + u, h2 = 3 * u2 - 2 * u3, h3 = u3 - u2, near = T < 0.5, H = (p, v) => (near ? h0 * a[p] + h1 * T * a[v] + h2 * n[p] + h3 * T * n[v] : lerp(a[p], n[p], u));
      x = H(1, 7); z = H(3, 8); y = lerp(a[2], n[2], u); yaw = a[4] + wrapAngle(n[4] - a[4]) * u; pitch = lerp(a[5], n[5], u); roll = lerp(a[6], n[6], u); vx = lerp(a[7], n[7], u); vz = lerp(a[8], n[8], u); w = lerp(a[9], n[9], u); steer = lerp(a[10], n[10], u);
    } else { const late = clamp(t - a[0], 0, AHEAD) / 1000, go = t - a[0] < AHEAD && this.state === DRIVE ? 1 : 0; vx = a[7] * go; vz = a[8] * go; w = a[9] * go; x = a[1] + a[7] * late * (this.state === DRIVE ? 1 : 0); z = a[3] + a[8] * late * (this.state === DRIVE ? 1 : 0); y = a[2]; yaw = a[4] + a[9] * late * (this.state === DRIVE ? 1 : 0); pitch = a[5]; roll = a[6]; steer = a[10]; }
    b.x = x; b.y = y; b.z = z; b.yaw = wrapAngle(yaw); b.pitch = pitch; b.roll = roll; b.steer = steer; b.cvx = vx; b.cvz = vz; b.cw = w; b.v = vx * Math.sin(yaw) + vz * Math.cos(yaw); b.spin = (b.spin + (b.v / this.spec.radius) * dt) % (Math.PI * 200); const f = S[S.length - 1][11]; b.lamps = !!(f & LAMPS); b.brake = f & BRAKE ? 1 : 0; b.honk = f & HORN ? 1 : 0; this.ghost = !!(f & GHOST); this.fire = !!(f & FIRE); this.wreck = !!(f & WRECK); this.gone = !!(f & AWAY); return true;
  }
}

export class Net {
  constructor(app) {
    this.app = app; this.game = app.game; this.settings = app.settings; this.guests = new Map(); this.shown = []; this.room = null; this.status = 'wait'; this.linked = false; this.since = Date.now(); this.tag = 10 + Math.floor(Math.random() * 90); this.chosen = 0; this.adopting = false; this.push = null; this.seq = 0; this.me = null; this.wait = 0; this.q = new THREE.Vector3(); this.lastSent = ''; this.at = { x: 0, z: 0 }; this.was = { x: 0, z: 0 }; this.tick = 0;
    // One collision box for each car that can be on screen.
    this.boxes = Array.from({ length: MAX }, () => { const c = makeBody({}), b = makeBox(c, (_, jx, jz, px, pz) => this.felt(b, jx, jz, px, pz)); this.game.world.colliders.dynamic.push(b); return b; });
    this.inWorld = false; this.half = 0; this.tier = TIERS[0]; this.others = []; this.game.drawGuests = (dt) => this.draw(dt); this.game.clock = () => (this.on && this.linked ? this.room.time : null); this.connect();
  }
  get on() { return this.settings.v.online.on; }
  /** Somebody else getting in or out: the same movement as mine, run here from where theirs was. Returns true while it lasts. */
  board(g, dt) {
    if (g.boarding?.host) return this.boardHost(g, g.boarding, dt); const Q = g.boarding, c = g.body; if (!Q || !DOORS[g.spec?.model] || c.pitch === undefined) { c.open = 0; return false; } Q.t += (Q.kind === 1 ? 1 : -1.12) * dt; const last = Q.side > 0 ? 0 : -SLIDE; if (Q.t > LAST || Q.t < last) { if (performance.now() - Q.seen > 700) g.boarding = null; c.open = 0; if (g.person) { g.person.board = null; } return false; }
    const M = this.game.lib.meta[g.spec.model], P = (g.person ||= new Person(this.game.crowd, g.look)), D = DOORS[g.spec.model], at = standAt(g.spec.model, g.spec.width / 2); let B_ = Q.plan; if (!B_) B_ = Q.plan = { car: { p: new THREE.Vector3(), q: new THREE.Quaternion() }, model: g.spec.model, half: D.hinge[0] + 0.05, eye: M.eye, wheel: M.wheel, rim: g.spec.model === 'sports' ? 0.1718 : 0.1853, side: Q.side, end: { x: at.x, z: at.z }, turn: 0, under: (x, z, y) => this.app.walker.under(x, z, y) }; B_.car.p.set(c.x, c.y, c.z); B_.car.q.setFromEuler(EU.set(c.pitch, c.yaw, c.roll, 'YXZ')); B_.yaw = c.yaw; B_.t = Q.t; P.look = g.look; P.x = c.x; P.y = c.y; P.z = c.z; P.board = B_; P.acts.length = 0; P.speed = 0; P.moves = 0; P.tilt = 0; P.indoor = 0; if (dt) P.update(dt); const n = Math.round((doorAt(Q.t) / WIDE) * 63); c.open = Q.side > 0 ? n : n * 64; return true;
  }
  /** The same into somebody else's car, mine included, as a passenger. */
  boardHost(g, Q, dt) {
    const mine = Q.host === this.me, h = mine ? null : this.guests.get(Q.host), spec = mine ? this.game.spec : h?.spec, model = spec?.model; if (!DOORS[model] || (mine ? this.app.walker.on : !h.body.on)) { g.boarding = null; return false; } Q.t += (Q.kind === 1 ? 1 : -1.12) * dt; const P = (g.person ||= new Person(this.game.crowd, g.look)), late = performance.now() - Q.seen; P.look = g.look; P.fall = null;
    if (Q.t > LAST || Q.t < 0) { P.board = null; if (late > 700 || g.ride || Q.kind === 1) { if (late > 700 || g.ride) g.boarding = null; return false; } this.app.ride.place(P, Q.seat, model, mine ? this.game.car : h.body); if (dt) P.update(dt); return true; }
    const M = this.game.lib.meta[model], D = DOORS[model], at = standAt(model, spec.width / 2), B_ = (Q.plan ||= { car: { p: new THREE.Vector3(), q: new THREE.Quaternion() }, model, half: D.hinge[0] + 0.05, eye: M.eye, wheel: M.wheel, rim: model === 'sports' ? 0.1718 : 0.1853, side: Q.side, end: { x: at.x, z: at.z }, turn: 0, under: (x, z, y) => this.app.walker.under(x, z, y) }), c = mine ? this.game.carState : h.body, back = Q.seat > 1 ? 0.86 : 0;
    if (mine) { B_.car.p.copy(this.game.car.root.position); B_.car.q.copy(this.game.car.root.quaternion); } else { B_.car.p.set(c.x, c.y, c.z); B_.car.q.setFromEuler(EU.set(c.pitch, c.yaw, c.roll, 'YXZ')); } B_.car.p.x -= Math.sin(c.yaw) * back; B_.car.p.z -= Math.cos(c.yaw) * back; B_.yaw = c.yaw; B_.t = Q.t; P.seat = null; P.track = null; P.x = B_.car.p.x; P.y = B_.car.p.y; P.z = B_.car.p.z; P.board = B_; P.acts.length = 0; P.speed = P.moves = P.tilt = P.indoor = 0; if (dt) P.update(dt); if (Q.seat === 1) { const a = doorAt(Q.t); if (mine) this.app.walker.pax = a; else h.paxOpen = Math.round((a / WIDE) * 63) * 64; } return true;
  }
  /** A body for everyone who may get out of a car. */
  crowd() { this.ready = true; }
  draw(dt) {
    const C = this.game.crowd, still = this.game.frozen; const cam = this.game.engine.camera.position, R = this.app.ride, me = this.app.walker, small = !!this.game.headset; let shown = 0; for (const g of this.shown) { const b = g.body, d = Math.hypot(b.x - cam.x, b.z - cam.z), full = !g.out || R.on?.g === g; b.see = full && d < (small ? 14 : 24) && !!DOORS[g.spec.model] && shown < (small ? Math.ceil(this.tier.inside / 2) : this.tier.inside); if (b.see) shown++; }
    for (const g of this.shown) { const on = this.board(g, still ? 0 : dt); if (g.boarding?.host || !g.boarding) g.body.open = 0; const pax = g.rideOpen || g.paxOpen; g.paxOpen = 0; if (pax) g.body.open = (g.body.open || 0) % 64 + pax; const FL = g.flung; if (FL) { FL.t += dt * 1.25; if (FL.t > LAST || (!g.out && !FL.pax)) g.flung = null; else { const n = Math.round((doorAt(FL.t) / WIDE) * 63); g.body.open = FL.side > 0 ? n : n * 64; } } if (on) { g.person.gun = null; C.add(g.person, 3); continue; } const P = (g.person ||= new Person(C, g.look)); P.look = g.look; if (g.ride) { const h = g.ride.id === this.me ? null : this.guests.get(g.ride.id), car = h ? h.body : g.ride.id === this.me ? this.game.car : null, m = h ? h.spec?.model : this.game.spec.model; if (car && DOORS[m] && (h ? h.body.on : !me.on)) { P.track = null; P.fall = null; R.place(P, g.ride.seat, m, car); this.arm(g, P, dt, still); C.add(P, 3); } continue; } if (!g.walking) { if (g.body.see) { P.fall = null; R.place(P, 0, g.spec.model, g.body, g.body.steer * 7.5); P.see(g.arms); this.arm(g, P, dt, still); C.add(P, 1); } continue; } if (P.seat) { P.seat = null; P.acts.length = 0; } P.see(g.arms); const b = g.foot; P.look = g.look; P.x = b.x; P.y = b.y; P.z = b.z; P.yaw = b.yaw; P.speed = b.v; P.airborne = b.air; P.tilt = 0; if (g.thrown) { P.hit(g.thrown, this.app.walker.env); g.thrown = null; } this.arm(g, P, dt); this.lie(g, P); if (P.fall) P.fall.aim = b; if (b.up && !g.upWas) { const l = me.ledge(b.x, b.y, b.z, Math.sin(b.yaw), Math.cos(b.yaw)); if (l) P.climb = { edge: l.edge, t: 0, last: l.last }; } g.upWas = b.up; P.indoor = this.game.world.interiors?.inside(b.x, b.z, b.y + 0.3) ? 1 : 0; if (g.fresh || (g.act === 0) !== !P.doing) { g.fresh = false; const m = MOVES[g.act - 1]; if (!m) P.act(null); else if (P.doing !== m[0]) P.act(m[0], { ...m[1], loop: true, for: 0 }); } if (!still) P.update(dt); C.add(P, 3); }
  }
  /** What they hold, and where they point it. `still` is given for somebody in a seat, whose body does not move by itself. */
  arm(g, P, dt, still = true) {
    const q = g.q, k = q && q[4] > 0 && performance.now() - g.heard < 3000 ? q[0] : 0; if (!k) P.gun = null; else { const G = P.gun?.k === k ? P.gun : (P.gun = { k, aim: 0, yaw: q[2], pitch: q[3], kick: 0 }), u = 1 - Math.exp(-16 * dt); G.aim = q[1]; G.yaw = wrapAngle(G.yaw + wrapAngle(q[2] - G.yaw) * u); G.pitch += (q[3] - G.pitch) * u; }
    if (!still && dt && (P.gun || P.aimW > 0.01)) P.update(dt);
  }
  /** Without health they stay on the ground, until they are back on their feet somewhere else. */
  lie(g, P) { if (g.q && g.q[4] <= 0) { g.dead = true; if (!P.fall) P.hit({ x: 0, y: 0.5, z: 0 }, this.app.walker.env); if (P.fall) P.fall.stay = true; } else if (g.dead) { g.dead = false; P.fall = null; } }
  get name() { return cleanName(this.settings.v.online.name) || `Driver ${this.tag}`; }
  /** Everyone else who is in the game, menus included. */
  get people() { return [...this.guests.values()].filter((g) => g.known); }

  connect() {
    const room = (this.room = new Room()); this.status = 'on';
    room.onConnection((up) => { this.linked = up; this.lastSent = ''; this.resize(); this.changed(); });
    room.onSay = (m, old) => this.said(m, old); room.onArms = (m) => this.arms(m); room.onSweep = (id) => { if (!this.on || !this.inWorld) return; this.game.traffic.sweepAway(); const g = this.guests.get(id); if (g?.known) this.app.toast(`${g.name} cleared the road`, 2); };
    room.onLobby = (n, from) => { const moved = room.wish || from; room.wish = 0; if (moved && moved !== n && this.on) this.app.toast(`Lobby ${moved} is full. You are in lobby ${n}`, 4); };
    room.onPeers(({ peers, joined, updated, left }) => { this.me = room.me; for (const p of joined) this.hear(p); for (const p of updated) this.hear(p); for (const p of left) this.lose(p.peer); if (joined.length || left.length) this.resize(); }); this.changed();
  }
  /** The more there are, the less each of them costs. Your own settings stay as they are. */
  resize() {
    const n = this.on && this.settings.v.online.lean ? this.room.size : 0, t = TIERS.findLast((q) => n >= q.from); clearTimeout(this.easing); if (t === this.tier) return; const set = () => { this.tier = t; this.game.slim(t); };
    if (t.from > this.tier.from || !this.room.up || !this.settings.v.online.lean) set(); else this.easing = setTimeout(set, 8000); // back up only when it stays that way
  }
  /** Go to another lobby. */
  go(n) { const A = this.app; if (n === this.room.lobby) return; A.rounds?.leave(); A.watch?.stop(true); if (A.ride?.on) A.ride.drop(); this.room.go(n); }
  changed() { this.app.menus.refresh(); }
  sweep() { if (this.on) this.room.sweep(); }
  // ---------------------------------------------------------------- weapons
  /** What the server says about things taken, hits, and who fell. */
  arms(m) {
    if (!this.on) return; const A = this.app, me = this.room.me; if (m.t === 'arms') { A.items?.setTaken(Array.isArray(m.taken) ? m.taken : []); A.folk?.setDown?.(Array.isArray(m.downs) ? m.downs : []); return; }
    if (m.t === 'loot') { A.items?.taken(m.key, m.n, m.ms, m.by); return; } if (m.t === 'down') { if (m.by !== me) A.folk?.fallen?.(m.k, m.dx, m.dz, m.ms, m.by); return; }
    A.guns?.told(m); if (m.t === 'died') this.onSay?.({ text: this.fate(m, me) });
  }
  /** One line about it for the chat. */
  fate({ id, by, k }, me) { const who = (i) => (i === me ? 'You' : this.guests.get(i)?.name || 'Somebody'); return by ? `${who(by)} ${DEEDS[k] || 'shot'} ${id === me ? 'you' : who(id)}` : `${who(id)} died`; }
  // ---------------------------------------------------------------- chat
  say(text) { if (!this.on) return; if (this.lastSent === '') this.send(true); if (!this.room.say(text)) this.onSay?.({ text: 'Not connected. Your message was not sent.' }); }
  said(m, old) {
    if (!this.on) return; if (!m) { this.onSay?.({ text: 'Slow down a little. That message was not sent.' }); return; } if (typeof m.text !== 'string') return;
    const g = this.guests.get(m.id), text = m.text.slice(0, 280); if (g && !old && !this.app.chat?.muted.has(m.id)) { g.line = text; g.lineT = performance.now() + 4000 + text.length * 60; }
    this.onSay?.({ id: String(m.id), name: cleanName(m.n) || 'Driver', hex: /^#[0-9a-f]{6}$/i.test(m.k) ? m.k : '#ffffff', text, mine: m.id === this.me, old });
  }
  hear(p) {
    if (p.sameTab || p.kind !== 'viewer' || !this.on) return; let g = this.guests.get(p.peer); if (!g) { if (this.guests.size >= 64) return; this.guests.set(p.peer, (g = new Guest(p.peer, this.guests.size))); }
    const before = `${g.name}|${g.state}|${g.spec?.id}`; if (!g.read(p.presence, performance.now())) { if (g.known) this.lose(p.peer); return; } this.take(g, p.presence.b); this.app.fight?.heard(g, p.presence.h); if (g.q && g.state === DRIVE) this.app.guns?.seen(g, g.q); if (p.presence.z && g.state === DRIVE) { const z = readFoes(p.presence.z); if (z.length) this.app.folk?.heardFoes?.(g, z); } if (Array.isArray(p.cars) && this.inWorld && g.state === DRIVE && g.offset !== null && Array.isArray(p.presence.p)) { this.count(); const o = this.game.phys; this.game.traffic.hear(p.cars, g.id, this.me, performance.now() - g.offset - p.presence.p[0], o.x, o.z); } if (!g.known) { g.known = true; if (this.app.state !== 'menu') this.app.toast(`${g.name} is here`, 2.5); } if (before !== `${g.name}|${g.state}|${g.spec.id}`) this.changed();
  }
  lose(id) { const g = this.guests.get(id); this.guests.delete(id); if (g?.known) { if (this.app.state !== 'menu') this.app.toast(`${g.name} left`, 2.5); this.changed(); } }
  /** Called when a multiplayer setting changes. */
  configure(name) {
    this.lastSent = ''; this.resize(); if (name !== 'on' || !this.room) { this.changed(); return; }
    this.leaveWorld(); if (this.on) for (const p of this.room.peers()) this.hear(p); else { this.guests.clear(); this.room.presence({ v: null, n: null, c: null, k: null, s: null, t: null, p: null, d: null, w: null, b: null, m: null, f: null }).catch(() => {}); } this.changed();
  }
  /** The other players who are driving right now, for the traffic. */
  count() { const D = this.game.traffic.drivers, W = this.game.traffic.watchers, now = performance.now(); D.length = W.length = 0; if (this.on) for (const g of this.guests.values()) { const s = g.samples[g.samples.length - 1]; if (!g.known || g.state === MENU || !s || s[11] & AWAY) continue; const w = g.out && g.steps[g.steps.length - 1], d = w ? { id: g.id, x: w[1], z: w[3], yaw: w[4] } : { id: g.id, x: s[1], z: s[3], yaw: s[4] }; W.push(d); if (g.state === DRIVE && now - g.heard < 2500) D.push(d); } }
  leaveWorld() { if (this.inWorld) { this.inWorld = false; if (this.guests.size) this.game.traffic.goPrivate(); this.game.traffic.drivers.length = this.game.traffic.watchers.length = 0; } }
  /** Same traffic for everyone who is out on the road; behind the menus and in the graphics test it is my own. */
  traffic(dt) {
    const T = this.game.traffic, s = this.app.state, p = this.app.walker?.at || this.game.phys; if (!this.on || !(s === 'drive' || s === 'pause' || s === 'result')) { this.leaveWorld(); return; }
    this.count(); if (!this.inWorld) { this.inWorld = true; T.joinIn(p.x, p.z); } if (Math.hypot(p.x - this.was.x, p.z - this.was.z) > 60 && T.drivers.length) T.hold = Math.max(T.hold, 0.6); this.was.x = p.x; this.was.z = p.z; T.follow(dt, p.x, p.z, this.me || '', s === 'drive' && !this.app.watch?.on);
  }
  /** I set the time or the weather myself: everyone follows me now. */
  choose() { if (this.adopting) return; this.chosen = Date.now(); for (const g of this.guests.values()) if (g.sky && g.sky[3] >= this.chosen) this.chosen = g.sky[3] + 1; }

  // ---------------------------------------------------------------- my car
  send(force) {
    if (!this.room || !this.on) return; const G = this.game, A = this.app, S = A.state, p = G.phys, r = G.car.root, c = G.carState, s = S === 'drive' ? DRIVE : S === 'pause' || S === 'result' ? PAUSE : MENU, dent = G.dents;
    const f = this.q.set(0, 0, 1).applyQuaternion(r.quaternion), pitch = -Math.asin(clamp(f.y, -1, 1)), yaw = Math.atan2(f.x, f.z), l = this.q.set(1, 0, 0).applyQuaternion(r.quaternion), roll = Math.asin(clamp(l.y, -1, 1)), go = s === DRIVE ? 1 : 0;
    const say = { v: 1, n: this.name, c: CARS.indexOf(G.spec), k: G.car.color, s, t: this.since, d: [r2(dent.dentA), r3(dent.dentD), r2(dent.dentB), r3(dent.dentE)], w: [r3(G.hour % 24), this.settings.v.play.weather, this.settings.v.play.flow, this.chosen], b: this.push, m: [r2(G.mudLevel), 0, 0, r2(G.steaming)] }; const text = JSON.stringify([say.n, say.c, say.k, s, say.d, say.w, say.m, this.settings.v.person]);
    if (!go && !force && text === this.lastSent) return; this.lastSent = text; if (s !== MENU) say.p = [Math.round(performance.now()), r2(c.x), r2(c.y), r2(c.z), r3(yaw), r3(pitch), r3(roll), r2(p.vx * go), r2(p.vz * go), r3((p.wy || 0) * go), r3(p.wheels[0].steer), (G.headOn ? LAMPS : 0) | (G.lamps.brake ? BRAKE : 0) | (go && A.input.horn ? HORN : 0) | (A.trial.state !== 'off' ? GHOST : 0) | (G.blast.burning ? FIRE : 0) | (G.blast.wrecked ? WRECK : 0) | (A.watch?.on ? AWAY : 0)]; else say.p = null;
    const w = A.walker; say.f = w ? [lookOf(this.settings.v.person), w.on && s !== MENU ? 1 : 0] : [0, 0]; if (say.f[1]) say.f.push(r2(w.me.x), r2(w.me.y), r2(w.me.z), r3(wrapAngle(w.me.yaw)), r2(clamp(w.change ? w.me.speed : w.v, 0, 20) * go), w.actK, w.actN, w.hurt > 0.5 ? 2 : w.up ? 3 : w.ground ? 0 : 1); if (s !== MENU) { say.h = A.fight.report; if (!this.settings.v.online.solid) say.u = 1; const R = A.ride.on; if (R?.in && !w.me.board) say.r = [R.id, R.seat]; if (A.vr.on && go) say.a = A.vr.body(); if (A.watch?.on && A.watch.id) say.e = A.watch.id; }
    if (go) { const old = this.room.dirty && this.guests.size ? this.room.mine?.q?.[5] : null, q = A.guns?.report(), z = A.folk?.foes?.(); if (q) { say.q = q; if (old?.length) q[5] = [...old, ...(q[5] || [])].slice(-4); /* shots of a report that never went out */ } if (z?.length) say.z = z.slice(0, 4); }
    if (w && s !== MENU && w.me.fall) { const F = w.me.fall; say.g = [3, r2(Math.min(F.t, 20)), r2(F.v.x), r2(F.v.z), r2(F.v.y)]; if (w.flung) say.g.push(w.flung); } else if (w && s !== MENU) { w.flung = 0; const B_ = w.me.board, T = w.told, R = B_?.guest ? A.ride.on : null, k = B_ ? ((R ? R.out : w.change?.out) ? 1 : 2) : T ? T.kind : 0; if (k) { if (!say.f[1]) say.f.length = 2; say.g = [k, r2(clamp(B_ ? B_.t : T.t, -1, 3)), B_ ? B_.side : T.side]; if (k && R) say.g.push(R.id, R.seat); } } // getting out or in, and how far along
    if (go) { const R = p.spec.radius, W = p.wheels, rim = (a, b) => { const x = Math.abs(a.omega * R - a.vlong) > Math.abs(b.omega * R - b.vlong) ? a : b; return clamp(r2(x.omega * R), -140, 140); }; say.m[1] = rim(W[0], W[1]); say.m[2] = rim(W[2], W[3]); } const cars = go && this.inWorld && this.guests.size && (this.half = (this.half + 1) % this.tier.cars) === 1 ? G.traffic.report() : null;
    if (this.push) this.push.sent = true; this.room.presence(say, cars).catch(() => { /* dropped: the next one replaces it */ });
  }

  // ---------------------------------------------------------------- everybody else's
  update(dt) {
    const G = this.game, A = this.app, now = performance.now(), T = G.traffic, me = G.carState, list = this.shown; this.wait -= dt; if (this.wait <= 0) { this.wait = Math.max(this.wait + this.tier.rate, -this.tier.rate); this.send(); } list.length = 0; T.guests.length = T.walkers.length = 0; if (A.walker?.on) T.walkers.push(A.walker.left); this.traffic(dt);
    const live = this.on && this.guests.size > 0 && (A.state === 'drive' || A.state === 'pause' || A.state === 'result'), jumped = Math.hypot(me.x - this.at.x, me.z - this.at.z) > 9, my = A.walker?.at || me; this.at.x = me.x; this.at.z = me.z;
    if (live) for (const g of this.guests.values()) { g.body.on = false; if (!g.known || g.state === MENU || !g.pose(now, dt) || g.gone) { g.solid = g.walking = false; continue; } g.away = Math.hypot(g.body.x - me.x, g.body.z - me.z); g.walking = g.walk(now); if (g.walking && !g.ride) T.walkers.push(g.foot); g.far = Math.min(Math.hypot(g.body.x - my.x, g.body.z - my.z), g.walking ? Math.hypot(g.foot.x - my.x, g.foot.z - my.z) : 1e9); list.push(g); }
    const most = this.tier.full, rest = this.others; rest.length = 0; if (list.length > most) { const it = A.rounds?.live && A.rounds.r.it, host = A.ride?.on?.id, eye = A.watch?.on && A.watch.id; for (const g of list) if (g.id === it || g.id === host || g.id === eye || g.ride?.id === this.me) g.far = -1; list.sort((a, b) => a.far - b.far); for (const g of list.splice(most)) { g.solid = false; g.body.on = true; g.body.see = false; g.body.open = 0; g.body.firm = false; rest.push(g); } }
    for (let i = 0; i < MAX; i++) {
      const g = list[i], b = this.boxes[i]; b.active = false; b.guest = g || null; if (!g) continue; const c = g.body, fresh = now - g.heard < 1500; c.on = true; if (jumped && g.away < APART) g.solid = false; if (g.away > APART) g.solid = true; const touch = fresh && this.touching(g); c.firm = fresh && g.state === DRIVE; if (touch || g.away > 3) T.guests.push(c); /* never inside each other */ if (!touch) continue; // a paused or silent car can be driven through
      b.active = true; b.x = c.x; b.z = c.z; b.c = Math.cos(c.yaw); b.s = Math.sin(c.yaw); b.y0 = c.y + 0.1; b.y1 = c.y + c.tall; b.hx = c.wide; b.hz = c.len / 2; b.mass = c.mass; b.shape = c.model; b.vx = c.cvx; b.vz = c.cvz; b.w = c.cw;
    }
    for (const g of rest) if (g.away < 700) T.guests.push(g.body);
    for (const g of list) { const b = g.body, fresh = now - g.heard < 1000 && g.state === DRIVE; if (fresh && g.wreck && g.wreckWas === false) G.blast.boom(b.x, b.y + 0.6, b.z, b.cvx, b.cvz, false); g.wreckWas = g.wreck; if (fresh && !G.frozen && (g.fire || g.wreck) && g.away < 400) G.blast.flames(b.x, b.y, b.z, b.cvx, b.cvz, b.yaw, g.spec, dt, g.wreck); }
    for (const g of list) if (g.state === DRIVE && g.away < this.tier.marks && now - g.heard < 600) G.trail(g.trail.set(g.body, g.spec, g.marks, G.world.ground), dt);
    if ((this.tick -= dt) <= 0) { this.tick = 1; this.sky(live); }
  }
  /** Same hour and weather for everyone: whoever changed them last decides, or else whoever was here first. */
  sky(live) {
    if (!live || !this.settings.v.online.sky || this.app.menus.dragging) return; const G = this.game, S = this.settings; let r = this.chosen, t = this.since, n = this.name, lead = null;
    for (const g of this.guests.values()) { if (!g.known || g.state === MENU || !g.sky) continue; const q = g.sky[3]; if (q > r || (q === r && (g.joined < t || (g.joined === t && g.name < n)))) { lead = g; r = q; t = g.joined; n = g.name; } }
    if (!lead) return; this.adopting = true; S.set('play', 'weather', lead.sky[1]); S.set('play', 'flow', lead.sky[2]); this.adopting = false; const off = Math.abs(((lead.sky[0] - G.hour + 36) % 24) - 12); if (off > 0.08 && lead.state === DRIVE && performance.now() - lead.heard < 1000) G.setTime(lead.sky[0]);
  }
  // ---------------------------------------------------------------- bumps
  // Both pages may notice a crash, or only one, because each sees the other a moment late. Whoever
  // notices takes their own share and sends the other half; that is used only if the other page missed it.
  felt(box, jx, jz, px, pz) {
    const g = box.guest, now = performance.now(); if (!g) return; g.touched = now; if (now - g.pushed < 400) return; let p = this.push; if (!p || p[1] !== g.id || p.sent) { p = this.push = [++this.seq, g.id, 0, 0, r2(px - g.body.x), r2(pz - g.body.z)]; } p[2] = Math.round(p[2] + jx); p[3] = Math.round(p[3] + jz);
  }
  take(g, b) {
    if (g.bumped === null && !b) g.bumped = 0; if (!Array.isArray(b) || !num(b[0], 1, 9e15) || b[0] === g.bumped) return; const first = g.bumped === null; g.bumped = b[0]; const now = performance.now(), most = this.game.spec.mass * 14; if (first || b[1] !== this.me || this.app.state !== 'drive' || !this.touching(g) || now - g.touched < 400 || !num(b[2], -1e6, 1e6) || !num(b[3], -1e6, 1e6) || !num(b[4], -4, 4) || !num(b[5], -4, 4) || Math.hypot(g.body.x - this.game.phys.x, g.body.z - this.game.phys.z) > 16) return;
    const k = Math.min(1, most / Math.max(1, Math.hypot(b[2], b[3]))); g.pushed = now; this.game.knock(b[2] * k, b[3] * k, b[4], b[5]);
  }
  touching(g) { return this.settings.v.online.solid && this.app.trial.state === 'off' && !g.ghost && g.solid && g.state === DRIVE; }
  /** Is somebody already standing where I am about to start? */
  crowded() { const p = this.game.phys, L = this.game.traffic.guests; L.length = 0; for (const g of this.guests.values()) if (g.known && g.state !== MENU && g.pose(performance.now(), 0)) L.push(g.body); return L.some((c) => Math.hypot(c.x - p.x, c.z - p.z) < 7); }
  /** Put my car on the road just behind another player. */
  visit(g) {
    const w = g.out && g.steps[g.steps.length - 1], s = w || g.samples[g.samples.length - 1], A = this.app, G = this.game; if (!s || g.state === MENU) return; if (A.rounds?.playing) { A.toast('Not during a round'); return; } A.watch?.stop(); if (A.watch?.on) return; A.walker.sit(); A.drive(true); if (A.fresh) { G.repair(); A.fresh = false; } A.hud.clearHints(); this.crowded(); const sn = Math.sin(s[4]), cs = Math.cos(s[4]); G.phys.place(clamp(s[1] - sn * 14, WORLD.x0 + 10, WORLD.x1 - 10), clamp(s[3] - cs * 14, WORLD.z0 + 10, WORLD.z1 - 10), s[4], s[2] + 2); G.resetToRoad(s[1], s[3]);
  }
}

/** Names above the cars. */
export class NameTags {
  constructor(net, root) { this.net = net; this.v = new THREE.Vector3(); this.tags = Array.from({ length: MAX }, () => { const e = document.createElement('div'), n = document.createElement('span'), d = document.createElement('small'), s = document.createElement('p'); e.className = 'tag'; e.hidden = true; e.append(s, n, d); root.append(e); return { e, n, d, s, name: '', far: '', line: '' }; }); }
  update() {
    const list = this.net.shown, cam = this.net.game.engine.camera, W = innerWidth, H = innerHeight; for (let i = 0; i < MAX; i++) {
      const t = this.tags[i], g = list[i]; let show = false; if (g && !this.net.app.rounds?.hides(g) && !(g.ride && g.ride.id === this.net.me)) { const b = g.walking ? g.foot : g.body, v = this.v.set(b.x, b.y + b.tall + (g.walking ? 0.32 : 0.55), b.z), d = v.distanceTo(cam.position); v.project(cam); if (d < (b.mark ? 900 : this.net.tier.tags) && v.z < 1 && v.z > -1 && Math.abs(v.x) < 1.05 && Math.abs(v.y) < 1.05) { show = true; const far = g.state === PAUSE || performance.now() - g.heard > 3000 ? 'paused' : b.mark ? 'it' : d > 60 ? (d > 950 ? `${(d / 1000).toFixed(1)} km` : `${Math.round(d / 10) * 10} m`) : ''; if (t.name !== g.name) t.n.textContent = t.name = g.name; if (t.far !== far) t.d.textContent = t.far = far; const line = this.net.settings.v.online.chat && performance.now() < g.lineT ? g.line : ''; if (t.line !== line) t.s.textContent = t.line = line; if (t.hex !== (b.mark || g.hex)) t.e.style.setProperty('--c', (t.hex = b.mark || g.hex)); t.e.style.transform = `translate(${((v.x * 0.5 + 0.5) * W).toFixed(1)}px, ${((0.5 - v.y * 0.5) * H).toFixed(1)}px) translate(-50%, -100%) scale(${clamp(1.1 - d / 700, 0.72, 1).toFixed(2)})`; } }
      if (t.e.hidden === show) t.e.hidden = !show;
    }
  }
}
