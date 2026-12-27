// Other drivers. A fixed pool of cars follows prepared routes, keeps its distance, obeys
// signals, gives way at junctions, and reacts to the player. Cars appear and vanish out of sight.
//
// With other players about, everyone sees the same cars. Each car is driven by one page only, that of
// the nearest player (`owner` null = this page), and shown by the rest from what that page reports. A car
// changes hands when somebody else gets closer, hits it, or its page stops: `turn` counts the changes, and the
// highest turn is right. Looks and temper follow from the car's id, so they never need sending.

import * as THREE from 'three';
import { TOWN, KIND } from './world/network.js';
import { MODELS } from './vehicle/carModel.js';
import { makeBody, makeBox, syncBox, strike, settle, tumble, clash } from './crash.js';
import { clamp, lerp, makeRng, wrapAngle, damp } from './util.js';

const STEP = 3;
const T = TOWN;
const POOL = 100, REACH = 760, SHARE = 900, BY_HAND = 20; // cars at once; metres round a player with traffic; metres at which another player is told of a car; cars one player can put on the map by hand
const BRAKE = 1, DEAD = 2, HONK = 4, LEFT = 8, RIGHT = 16, CRASH = 32, FAST = 64, AIR = 128;
const r2 = (v) => Math.round(v * 100) / 100, r3 = (v) => Math.round(v * 1000) / 1000;

// ---------------------------------------------------------------- signals
const G0 = 19, G1 = 11, AMBER = 3.2, CLEAR = 1.6, CYCLE = G0 + G1 + 2 * (AMBER + CLEAR);
export class Signals {
  constructor(list) {
    this.t = 0; this.list = list; // {x,y,z,yaw,group,lamp,id}
    const g = new THREE.CircleGeometry(0.105, 14); this.mesh = new THREE.InstancedMesh(g, new THREE.MeshBasicMaterial({ color: 0xffffff, toneMapped: false }), list.length); this.mesh.frustumCulled = false; this.mesh.renderOrder = 4;
    const m = new THREE.Matrix4(); list.forEach((l, i) => { m.makeRotationY(l.yaw).setPosition(l.x, l.y, l.z); this.mesh.setMatrixAt(i, m); this.mesh.setColorAt(i, new THREE.Color(0, 0, 0)); }); this.last = ''; this.col = new THREE.Color();
  }
  /** 0 red, 1 amber, 2 green. group 0 = Main Street, 1 = side streets. */
  state(id, group) { let t = (this.t + (id === -800 ? 0 : id === -600 ? 13 : 26)) % CYCLE; if (group === 0) return t < G0 ? 2 : t < G0 + AMBER ? 1 : 0; t -= G0 + AMBER + CLEAR; return t < 0 ? 0 : t < G1 ? 2 : t < G1 + AMBER ? 1 : 0; }
  /** `clock`: seconds shared by all players, if there is one. */
  update(dt, night, clock = null) {
    this.t = clock === null ? this.t + dt : clock % (CYCLE * 1000); const k = [-800, -600, -400].map((i) => `${this.state(i, 0)}${this.state(i, 1)}`).join('') + Math.round(night * 8); if (k === this.last) return; this.last = k; const gain = lerp(11, 3.4, night);
    this.list.forEach((l, i) => { const s = this.state(l.id, l.group), on = s === l.lamp; // lamp 0 red, 1 amber, 2 green
      const c = this.col; if (l.lamp === 0) c.setRGB(1, 0.035, 0.02); else if (l.lamp === 1) c.setRGB(1, 0.42, 0.02); else c.setRGB(0.04, 1, 0.42); c.multiplyScalar(on ? gain : 0.018); this.mesh.setColorAt(i, c); }); if (this.mesh.instanceColor) this.mesh.instanceColor.needsUpdate = true;
  }
}

// ---------------------------------------------------------------- routes
class Route {
  constructor(name, weight) { this.name = name; this.weight = weight; this.pts = []; this.marks = []; }
  add(x, y, z, limit, left = 0) { this.pts.push([x, y, z, limit, left]); }
  /** Follow a road at the right-hand lane. dir -1 runs against the road's own direction. */
  follow(r, s0, s1, dir, limit) {
    const L = r.length; let d = dir > 0 ? s1 - s0 : s0 - s1; if (r.closed && d <= 0) d += L; const n = Math.max(1, Math.round(d / STEP)), p = {};
    for (let k = 0; k < n; k++) { const s = s0 + (dir * d * k) / n, m = r.oneWay ? 0.05 : r.lerpAt(r.med, s) + r.lerpAt(r.shIn, s), lw = r.lerpAt(r.laneW, s), nl = r.oneWay ? 1 : r.lerpAt(r.lanes, s), o = r.oneWay ? 0.05 : dir * (m + lw * (nl - 0.5)); r.at(s, o, p); const kind = r.kind[Math.floor((((s % L) + L) % L) / r.ds) % r.n]; this.add(p.x, p.y, p.z, limit || (kind === KIND.TOWN ? 11 : kind === KIND.HIGHWAY ? 27.5 : kind === KIND.BRIDGE ? 21 : 18.5), lw * (nl - 1)); }
    return this;
  }
  straight(x0, z0, x1, z1, limit = 9.5) { const n = Math.max(1, Math.round(Math.hypot(x1 - x0, z1 - z0) / STEP)); for (let k = 0; k <= n; k++) this.add(lerp(x0, x1, k / n), T.y, lerp(z0, z1, k / n), limit); return this; }
  turn(side) { this.pts.push({ turn: side }); return this; }
  /** Smooth curves where a turn was asked for, then even spacing, headings and speeds. */
  finish() {
    const q = [], P = this.pts, n = P.length, get = (i) => P[((i % n) + n) % n];
    for (let i = 0; i < n; i++) {
      if (!P[i].turn) { q.push([...P[i], 0]); continue; }
      const a = get(i - 1), a0 = get(i - 2), b = get(i + 1), b1 = get(i + 2), D = Math.hypot(b[0] - a[0], b[2] - a[2]), h = (u, v) => { const l = Math.hypot(v[0] - u[0], v[2] - u[2]) || 1; return [(v[0] - u[0]) / l, (v[2] - u[2]) / l]; }, t0 = h(a0, a), t1 = h(b, b1), k = D * 0.62, m = Math.max(3, Math.round(D / 2)); for (let j = 1; j < m; j++) { const t = j / m, t2 = t * t, t3 = t2 * t, A = 2 * t3 - 3 * t2 + 1, B = t3 - 2 * t2 + t, C = 3 * t2 - 2 * t3, E = t3 - t2; q.push([A * a[0] + B * k * 1.6 * t0[0] + C * b[0] + E * k * 1.6 * t1[0], lerp(a[1], b[1], t), A * a[2] + B * k * 1.6 * t0[1] + C * b[2] + E * k * 1.6 * t1[1], 6.0, 0, P[i].turn]); }
    }
    // Resample.
    const m = q.length, cum = [0]; for (let i = 0; i < m; i++) { const a = q[i], b = q[(i + 1) % m]; cum.push(cum[i] + Math.hypot(b[0] - a[0], b[2] - a[2])); } const L = cum[m], N = (this.n = Math.round(L / STEP)); this.length = L; this.ds = L / N;
    for (const k of ['x', 'y', 'z', 'yaw', 'pitch', 'limit', 'left', 'v']) this[k] = new Float32Array(N); this.blink = new Int8Array(N); let k = 0;
    for (let i = 0; i < N; i++) { const s = i * this.ds; while (cum[k + 1] < s) k++; const a = q[k], b = q[(k + 1) % m], t = (s - cum[k]) / (cum[k + 1] - cum[k] || 1); this.x[i] = lerp(a[0], b[0], t); this.y[i] = lerp(a[1], b[1], t); this.z[i] = lerp(a[2], b[2], t); this.limit[i] = Math.min(a[3], b[3]); this.left[i] = lerp(a[4], b[4], t); if (a[5]) for (let j = -14; j <= 0; j++) this.blink[(i + j + N) % N] = a[5]; }
    for (let i = 0; i < N; i++) { const a = (i + N - 1) % N, b = (i + 1) % N; this.yaw[i] = Math.atan2(this.x[b] - this.x[a], this.z[b] - this.z[a]); this.pitch[i] = -Math.atan((this.y[b] - this.y[a]) / (2 * this.ds)); }
    for (let i = 0; i < N; i++) { const a = (i + N - 2) % N, b = (i + 2) % N, kap = Math.abs(wrapAngle(this.yaw[b] - this.yaw[a])) / (4 * this.ds); this.v[i] = Math.min(this.limit[i], Math.sqrt(2.5 / Math.max(kap, 1e-4))); }
    for (let pass = 0; pass < 2; pass++) for (let i = N - 1; i >= 0; i--) this.v[i] = Math.min(this.v[i], Math.sqrt(this.v[(i + 1) % N] ** 2 + 2 * 1.6 * this.ds)); // brake early for bends
    // Signals on this route: the stop line before each crossing of Main Street.
    this.sig = []; for (const X of T.crossX) for (let i = 0; i < N; i++) { const j = (i + 1) % N, near = 4.6, mh = T.mainHalf + near, ch = T.crossHalf + near; const x0 = this.x[i] - X, x1 = this.x[j] - X, z0 = this.z[i] - T.mainZ, z1 = this.z[j] - T.mainZ; if (Math.abs(this.y[i] - T.y) > 0.6) continue; if (Math.abs(z0) < 5 && Math.abs(x0) > ch && Math.abs(x1) <= ch) this.sig.push({ i, id: X, group: 0 }); else if (Math.abs(x0) < 4.6 && Math.abs(z0) > mh && Math.abs(z1) <= mh) this.sig.push({ i, id: X, group: 1 }); }
    delete this.pts; return this;
  }
  /** Stop or give-way line nearest to a map point. */
  yieldAt(x, z, cx, cz, r, stop) { let b = 1e9, bi = 0; for (let i = 0; i < this.n; i++) { const d = Math.hypot(this.x[i] - x, this.z[i] - z); if (d < b) { b = d; bi = i; } } this.marks.push({ i: bi, cx, cz, r, stop }); return this; }
}

function buildRoutes(net) {
  const m = net.main, c = net.connector, z = m.zones, X = T.crossX, zM = T.mainZ, L = m.length, R = [], cx = c.sNear(0, -622), wL = 1.7, side = 1.6;
  const at = (x) => m.sNear(x, zM);
  R.push(new Route('loop clockwise', 5).follow(m, 0, L - 0.01, 1).finish()); R.push(new Route('loop anticlockwise', 5).follow(m, L - 0.01, 0, -1).finish());
  // Town -> Mill Road -> highway east -> bridge -> town.
  const eN = at(X[1] + 9), rampIn = net.rampS.crossS;
  { const r = new Route('Mill Road out', 2.2); r.follow(m, m.sNear(...laneEnd(m, z.onS + 60, 1)), eN, 1); r.turn(1); r.straight(X[1] + side, zM - 9.5, X[1] + side, 488); r.follow(c, 6, cx - 9, 1, 17); r.turn(1); r.follow(net.rampS, rampIn + 10, net.rampS.length - 45, 1, 17); r.turn(-1); r.finish(); r.yieldAt(1.8, -610, 0, -622, 16, true); R.push(r); }
  // Highway west -> exit -> overpass -> town -> east.
  { const r = new Route('Mill Road in', 2.2); r.follow(m, at(X[1] + 11), m.sNear(...laneEnd(m, z.onS + 40, 1)), -1); r.turn(1); r.follow(net.rampN, 45, net.rampN.crossS - 9, 1, 17); r.turn(-1); r.follow(c, c.length - 10, 6, -1, 17); r.straight(X[1] - side, 486, X[1] - side, zM - 9.5); r.turn(-1); r.finish(); r.yieldAt(10, -852, 0, -850, 14, true); r.yieldAt(-1.8, -634, 0, -622, 16, true); R.push(r); }
  // Two circuits of the back streets.
  { const N = T.backN, S = T.backS, W = X[0], E = X[2], q = 8, o = 1.5; const a = new Route('back streets', 1.6); a.straight(W + o, S - q, W + o, N + q).turn(1).straight(W + q, N + o, E - q, N + o).turn(1); a.straight(E - o, N + q, E - o, S - q).turn(1).straight(E - q, S - o, W + q, S - o).turn(1); a.finish(); a.yieldAt(-608, 491.5, -600, 490, 9, true); R.push(a); const b = new Route('back streets, reversed', 1.4); b.straight(W - o, N + q, W - o, S - q).turn(-1).straight(W + q, S + o, E - q, S + o).turn(-1).straight(E + o, S - q, E + o, N + q).turn(-1).straight(E - q, N - o, W + q, N - o).turn(-1); b.finish(); b.yieldAt(-592, 488.5, -600, 490, 9, true); R.push(b); }
  return R;
}
const laneEnd = (r, s, d) => { const p = r.at(s, 0, {}); return [p.x, p.z]; };

const COLORS = ['#c9cbcc', '#8d9296', '#1a1c1e', '#e8e8e4', '#e8e8e4', '#5c6063', '#2d4763', '#7a1f20', '#3c4a3e', '#a8977a', '#254a63', '#6b2b23', '#c9cbcc', '#101214'].map((h) => { const c = new THREE.Color(h); return [Math.sqrt(c.r), Math.sqrt(c.g), Math.sqrt(c.b)]; });
const PICK = [0, 0, 1, 1, 1, 2, 2, 3, 4]; // model mix

const MASS = [1450, 1250, 2050, 2300, 1400];
const SOOT = 0x0e0d0c;
const newId = () => 1 + Math.floor(Math.random() * 2147483646);

export class Traffic {
  constructor(net, view, colliders, signals, library, ground) {
    this.net = net; this.view = view; this.solids = colliders; this.signals = signals; this.lib = library; this.ground = ground; this.routes = buildRoutes(net); this.total = this.routes.reduce((a, r) => a + r.weight, 0); this.rng = makeRng(99); this.cars = []; this.loose = []; this.guests = []; /* other players' cars */ this.walkers = []; /* players on foot, and my own car while I am out of it */ this.target = 0; this.parked = []; this.frustum = new THREE.Frustum(); this.m4 = new THREE.Matrix4(); this.sphere = new THREE.Sphere(new THREE.Vector3(), 4); this.events = { near: null, bang: 0 }; this.time = 0; this.wet = this.soil = 0; this.mist = 0; this.dents = true; this.drivers = []; /* other players driving right now: { id, x, z, yaw } */ this.watchers = []; /* the same, and those who paused */ this.hold = 0; this.made = 0; this.me = null;
    const hit = (c, ...args) => this.hit(c, ...args);
    for (let i = 0; i < POOL; i++) {
      const car = makeBody({ on: false, i, id: 0, turn: 0, owner: null, soft: false, sig: 0, route: null, s: 0, off: 0, shift: 0, wantShift: 0, dodge: 0, brake: 0, waited: 0, pace: 1, blockT: 0, committed: -1, honk: 0, color: COLORS[0], nerve: 0.5, react: 0, pass: 0, back: 0, dead: false, wander: 0, lost: 0 });
      colliders.dynamic.push(makeBox(car, hit)); this.cars.push(car);
    }
    // A few spare bodies for parked cars that get hit hard enough to move.
    for (let i = 0; i < 16; i++) { const p = makeBody({ on: false, id: 0, turn: 0, owner: null, soft: false, color: COLORS[0], spot: null }); colliders.dynamic.push(makeBox(p, hit)); this.loose.push(p); }
    this.every = [...this.cars, ...this.loose];
  }
  setParked(list, colliders) {
    const r = this.rng;
    for (const p of list) { const model = r.pick([0, 0, 1, 1, 2, 2, 3, 4]), M = this.lib.meta[MODELS[model]], spot = { ...p, model, color: r.pick(COLORS), gone: false, id: -1 - this.parked.length, turn: 0, box: null }; this.parked.push(spot); spot.wide = M.half; spot.len = M.L[1] - M.L[0]; spot.tall = M.h; colliders.addBox(p.x, p.z, M.half, (M.L[1] - M.L[0]) / 2, p.yaw, p.y - 0.5, p.y + 1.5, { bounce: 0.15, rub: 0.35, spot, shape: model, base: p.y, onHit: (car, box) => this.release(spot, box) }); }
  }
  /** Somebody ran into a parked car: from now on it can move. */
  release(spot, box = this.solids.list.find((b) => b.spot === spot)) {
    let p = this.loose.find((q) => !q.on); if (!p) return false; const M = this.lib.meta[MODELS[spot.model]]; Object.assign(p, { on: true, id: spot.id, turn: ++spot.turn, owner: null, soft: false, spot, x: spot.x, y: spot.y, z: spot.z, yaw: spot.yaw, pitch: 0, roll: 0, v: 0, cvx: 0, cvz: 0, cw: 0, vy: 0, crash: 1, sunk: 0, custom: 0, air: false, dentA: 0, dentD: 0, dentB: 0, dentE: 0, hurt: 0, spin: 0, steer: 0, model: spot.model, color: spot.color, len: M.L[1] - M.L[0], wide: M.half, tall: M.h, mass: MASS[spot.model], solid: box, life: spot.life ?? 100 }); box.off = true; spot.gone = true; syncBox(p); return true;
  }
  /** Cars that other players look after cannot be taken off the road, so those are passed through instead. */
  clearNear(x, z, r) { for (const c of this.cars) if (c.on && Math.hypot(c.x - x, c.z - z) < r) if (c.owner) c.soft = true; else this.remove(c); }
  setDensity(n) { this.target = Math.min(60, n); let k = 0; for (const c of this.cars) if (c.on && !c.owner && !c.byHand && ++k > this.target && !this.needed(c.x, c.z)) this.remove(c); }
  /** Somebody took this car. It drops out of the world, and stays known just long enough for every page to hear of it. */
  steal(c) { if (c.owner) this.take(c); c.turn++; if (c.spot) c.spot.turn = c.turn; Object.assign(c, { sunk: 3, y: -400, soft: true, crash: 1, dead: true, v: 0, cvx: 0, cvz: 0, cw: 0, vy: 0, air: false, brake: 0, honk: 0 }); c.box.active = false; }
  /** A car somebody left standing. `at`: { x, y, z, yaw }. */
  leave(model, hex, at, dents) {
    let c = this.cars.find((q) => !q.on); if (!c) for (const q of this.cars) if (!q.owner && !q.byHand && q.dist > 150 && (!c || q.dist > c.dist)) c = q; if (!c) return null; if (c.on) this.remove(c); let r = null, i = 0, best = 1e9; for (const q of this.routes) for (let k = 0; k < q.n; k++) { const d = Math.hypot(q.x[k] - at.x, q.z[k] - at.z); if (d < best) { best = d; r = q; i = k; } }
    this.dress(c, newId()); Object.assign(c, { on: true, route: r, s: i * r.ds, a: 0, shift: 0, wantShift: 0, dodge: 0, crash: 1, waited: 0, blockT: 0, committed: -1, honk: 0, react: 0, pass: 0, back: 0, dead: true, lost: 0, jam: 0, retreat: 0, cvx: 0, cvz: 0, cw: 0, v: 0, vy: 0, air: false, dentA: dents[0], dentD: dents[1], dentB: dents[2], dentE: dents[3], hurt: 0, steer: 0, lean: 0, pitch: 0, roll: 0, x: at.x, y: at.y, z: at.z, yaw: at.yaw, off: 0, dist: 0 }); this.paint(c, model * 16777216 + parseInt(hex.slice(1), 16)); syncBox(c); return c;
  }
  /** A model and a colour that did not come from the car's number. */
  paint(c, n) { c.custom = n; const model = Math.floor(n / 16777216), M = this.lib.meta[MODELS[model]], q = new THREE.Color(n % 16777216); Object.assign(c, { model, color: [Math.sqrt(q.r), Math.sqrt(q.g), Math.sqrt(q.b)], len: M.L[1] - M.L[0], wide: M.half, tall: M.h, mass: MASS[model] }); }
  remove(c) { c.sunk = 0; c.on = false; c.owner = null; c.soft = false; c.box.active = false; }
  /** Take a parked car that was hit off the road and put it back where it stood. */
  putBack(p) { this.remove(p); p.spot.gone = false; p.spot.life = 100; p.solid.off = false; }
  /** Could another player notice this spot? */
  needed(x, z, near = 250, far = REACH) { for (const d of this.watchers) { const dx = x - d.x, dz = z - d.z, l = Math.hypot(dx, dz); if (l < near || (l < far && dx * Math.sin(d.yaw) + dz * Math.cos(d.yaw) > l * 0.2)) return true; } return false; }

  // ---------------------------------------------------------------- the same cars for every player
  /** I have just started driving among others: their cars are on the road already, so mine go. */
  joinIn(x, z) { if (!this.drivers.some((d) => Math.hypot(d.x - x, d.z - z) < REACH + SHARE)) return; this.hold = 1.2; for (const c of this.cars) if (!c.owner) this.remove(c); for (const p of this.loose) if (p.on && !p.owner) this.putBack(p); }
  /** I am alone from here on: the cars around stay, as new ones that nobody else knows. */
  goPrivate() { for (const c of this.cars) if (c.on) { if (c.owner) this.take(c); this.dress(c, newId()); } for (const p of this.loose) if (p.on) this.putBack(p); }
  /** This page drives the car from now on. */
  take(c) {
    c.owner = null; c.turn++; if (c.spot) { c.spot.turn = c.turn; return; } Object.assign(c, { a: 0, waited: 0, blockT: 0, react: 0, pass: 0, passed: null, back: 0, lost: 0, jam: 0, retreat: 0, committed: -1, sigT: 0, nextShift: c.wantShift, laneT: 0 }); if (c.crash > 0) c.crash = 2.2; this.track(c, 12);
  }
  /** What the others need to know about the cars I drive. */
  report() {
    const out = []; for (const c of this.every) {
      if (!c.on || c.owner || !this.watchers.some((d) => (d.x - c.x) ** 2 + (d.z - c.z) ** 2 < SHARE * SHARE)) continue; const b = c.spot ? 0 : this.blinker(c), hit = c.crash > 0, w = hit ? c.cw : (c.v * Math.tan(c.steer)) / (c.len * 0.6);
      const e = [c.id, c.turn, c.spot ? -1 : this.routes.indexOf(c.route), c.spot ? 0 : Math.round(c.s), r2(c.x), r2(c.y), r2(c.z), r3(c.yaw), r2(c.v), r3(w), r3(c.steer), (c.brake > 0.2 ? BRAKE : 0) | (c.dead ? DEAD : 0) | (c.honk > 0 ? HONK : 0) | (b === 1 || b === 2 ? LEFT : 0) | (b === -1 || b === 2 ? RIGHT : 0) | (hit ? CRASH : 0) | (c.wantShift ? FAST : 0) | (c.air ? AIR : 0), r2(c.shift || 0), r2(c.dodge || 0)];
      if (hit || c.dentD || c.dentE || c.custom) e.push(r2(c.cvx), r2(c.cvz), r2(c.dentA), r3(c.dentD), r2(c.dentB), r3(c.dentE)); if (c.custom) e.push(c.custom); out.push(e);
    } return out;
  }
  /** The full list of cars another player looks after. `age` is how old it is in ms, `me` my own id. */
  hear(list, from, me, age, px, pz) {
    const had = new Set(); for (const e of list.slice(0, POOL)) {
      if (!Array.isArray(e) || (e.length !== 14 && e.length !== 20 && !(e.length === 21 && Number.isInteger(e[20]) && e[20] >= 0 && e[20] < 5 * 16777216)) || !e.every((v) => typeof v === 'number' && Number.isFinite(v)) || !Number.isInteger(e[0]) || !e[0] || Math.abs(e[0]) > 2 ** 31 || !Number.isInteger(e[1]) || e[1] < 0 || e[1] > 1e9 || Math.abs(e[4]) > 2e4 || Math.abs(e[5]) > 1e3 || Math.abs(e[6]) > 2e4 || Math.abs(e[8]) > 90 || Math.abs(e[9]) > 9 || Math.abs(e[10]) > 1) continue;
      const parked = e[0] < 0, r = this.routes[e[2]]; if (parked ? !this.parked[-1 - e[0]] : !r || e[3] < 0 || e[3] > r.length + 1) continue; had.add(e[0]); let c = this.every.find((q) => q.on && q.id === e[0]);
      if (c && c.owner !== from && (c.turn > e[1] || (c.turn === e[1] && (c.owner || me) < from))) continue; // somebody has taken it over since
      const far = Math.hypot(e[4] - px, e[6] - pz) > SHARE + 100; if (!c) {
        if (far) continue; if (parked) { const spot = this.parked[-1 - e[0]]; if (spot.gone || !this.release(spot)) continue; c = this.loose.find((q) => q.on && q.spot === spot); }
        else { const twin = this.cars.find((q) => q.on && !q.owner && (q.x - e[4]) ** 2 + (q.z - e[6]) ** 2 < 81); if (twin) { if (twin.id < e[0]) continue; this.remove(twin); } // two pages had each put a car here: the lower id stays
          c = this.cars.find((q) => !q.on); if (!c) continue; this.dress(c, e[0]); Object.assign(c, { on: true, pitch: r.pitch[Math.floor(e[3] / r.ds) % r.n], roll: 0, vy: 0, a: 0, lean: 0, crash: 0, honk: 0 }); }
        c.x = e[4]; c.y = e[5]; c.z = e[6]; c.yaw = e[7]; c.ex = c.ez = c.ew = 0; c.soft = Math.hypot(c.x - px, c.z - pz) < 7;
      } else if (far) { if (parked) this.putBack(c); else this.remove(c); continue; }
      c.owner = from; c.turn = e[1]; if (c.spot) c.spot.turn = e[1]; else { c.route = r; c.s = e[3] % r.length; } const f = e[11]; c.told = e; c.age = clamp(age, 0, 600) / 1000; c.crash = f & CRASH ? 1 : 0; c.dead = !!(f & DEAD); c.brake = f & BRAKE ? 1 : 0; c.honk = f & HONK ? 0.3 : 0; c.air = !!(f & AIR); c.sig = f & LEFT ? (f & RIGHT ? 2 : 1) : f & RIGHT ? -1 : 0; c.wantShift = f & FAST ? 1 : 0; c.shift = clamp(e[12], 0, 1); c.dodge = clamp(e[13], -5, 5); c.cw = c.crash ? e[9] : 0;
      const more = e.length >= 20; if (e.length === 21 && !c.spot && c.custom !== e[20]) this.paint(c, e[20]); c.sunk = e[5] < -200 ? 3 : 0; c.cvx = more ? clamp(e[14], -90, 90) : 0; c.cvz = more ? clamp(e[15], -90, 90) : 0; c.dentA = more ? e[16] : 0; c.dentD = more && this.dents ? clamp(e[17], 0, 0.44) : 0; c.dentB = more ? e[18] : 0; c.dentE = more && this.dents ? clamp(e[19], 0, 0.44) : 0;
      // Where it is shown now against where it should be: the difference fades away instead of jumping.
      const q = this.ahead(c); c.ex = c.x - q.x; c.ez = c.z - q.z; c.ew = wrapAngle(c.yaw - q.yaw); if (Math.hypot(c.ex, c.ez) > 14) c.ex = c.ez = c.ew = 0;
    }
    for (const c of this.every) if (c.on && c.owner === from && !had.has(c.id)) if (c.spot) this.putBack(c); else this.remove(c);
  }
  /** Where a reported car has got to by now. */
  ahead(c) {
    const e = c.told, t = Math.min(c.age, 0.7), q = (this._q ||= { x: 0, z: 0, yaw: 0 }); q.yaw = e[7] + e[9] * t; if (c.crash > 0) { q.x = e[4] + c.cvx * t; q.z = e[6] + c.cvz * t; } else { const m = e[7] + e[9] * t * 0.5; q.x = e[4] + Math.sin(m) * e[8] * t; q.z = e[6] + Math.cos(m) * e[8] * t; } return q;
  }
  /** Move the cars that other pages drive, and take over those that are mine to drive now. `active`: I am on the road. */
  follow(dt, x, z, me, active) {
    const mine = (c) => Math.hypot(c.x - x, c.z - z); for (const c of this.every) {
      if (!c.on || !c.owner) continue; c.age += dt; const q = this.ahead(c), k = Math.exp(-dt * 7); c.ex *= k; c.ez *= k; c.ew *= k; c.x = q.x + c.ex; c.z = q.z + c.ez; c.yaw = wrapAngle(q.yaw + c.ew); c.v = c.told[8]; c.steer = damp(c.steer, c.told[10], 10, dt); c.spin = (c.spin + (c.v / 0.33) * dt) % 1e4;
      if (c.air || Math.abs(c.y - c.told[5]) > 3) { c.y = damp(c.y, c.told[5], 15, dt); if (Math.abs(c.y - c.told[5]) > 3) c.y = c.told[5]; } else { c.vy = 0; settle(c, this.ground, dt, mine(c) < 150); }
      const d = mine(c); if (c.soft && d > 7) c.soft = false; syncBox(c, !c.soft);
      let boss = null, best = 1e9; for (const o of this.drivers) { const l = Math.hypot(c.x - o.x, c.z - o.z); if (o.id === c.owner) boss = l; if (l < best || (l === best && o.id < me)) best = l; }
      if (active && !c.sunk && d < best && (boss === null || d + 60 < boss)) this.take(c); else if (boss === null && (c.orphan = (c.orphan || 0) + dt) > 3 && this.drivers.length) { if (c.spot) this.putBack(c); else this.remove(c); } if (boss !== null || !c.owner) c.orphan = 0;
    }
  }
  /** 1 left, -1 right, 2 both, 0 none. */
  blinker(c) { if (c.owner) return c.sig; const r = c.route, i = Math.floor(c.s / r.ds) % r.n; return c.crash > 0 || c.lost > 1.5 ? 2 : c.pass ? 1 : c.changing || (r.blink[i] ? -r.blink[i] : 0); }
  /** Everything about a car and its driver that never changes. */
  dress(c, id) {
    const rng = makeRng(id), n = rng(), model = PICK[Math.floor(rng() * PICK.length)], M = this.lib.meta[MODELS[model]]; // Nerve runs from careful (0) to impatient (1) and sets speed, distance and patience together.
    Object.assign(c, { id, life: 100, sunk: 0, custom: 0, turn: 0, owner: null, soft: false, byHand: 0, model, color: COLORS[Math.floor(rng() * COLORS.length)], nerve: n, pace: lerp(0.86, 1.13, n) * rng.range(0.98, 1.02), wander: rng() * 100, len: M.L[1] - M.L[0], wide: M.half, tall: M.h, mass: MASS[model] });
  }
  /** Put every parked car back and straighten all bodywork. */
  repair() { for (const p of this.loose) if (p.on && !p.owner) this.putBack(p); for (const c of this.cars) if (!c.owner) { c.dentD = c.dentE = 0; c.hurt = 0; } }
  /** Put a car on the map by hand, for player `p`. `moving`: on the nearest road, driving. Otherwise it stands in front, hazards on. */
  summon(model, p, moving) {
    const hand = this.cars.filter((c) => c.on && !c.owner && c.byHand).sort((a, b) => a.byHand - b.byHand); if (hand.length >= BY_HAND) this.remove(hand[0]);
    let c = this.cars.find((q) => !q.on); if (!c) for (const q of this.cars) if (!q.owner && !q.byHand && q.dist > 150 && (!c || q.dist > c.dist)) c = q; if (!c) return false;
    const free = (x, z, y, yaw) => { const sn = Math.sin(yaw), cs = Math.cos(yaw), near = (o) => { const dx = o.x - x, dz = o.z - z; return Math.abs(o.y - y) < 4 && Math.abs(dx * sn + dz * cs) < 6.5 && Math.abs(dx * cs - dz * sn) < 2.8; }; return !near(p) && !this.every.some((o) => o !== c && o.on && near(o)) && !this.guests.some(near) && !this.parked.some((o) => !o.gone && near(o)); };
    // The nearest lane, going my way if there is one.
    let r = null, i = 0, best = 1e9; for (const q of this.routes) for (let k = 0; k < q.n; k++) { const d = Math.hypot(q.x[k] - p.x, q.z[k] - p.z) + Math.abs(q.y[k] - p.y) * 3 + (Math.cos(q.yaw[k] - p.yaw) < 0.3 ? 12 : 0); if (d < best) { best = d; r = q; i = k; } }
    let x = 0, y = 0, z = 0, yaw = p.yaw, ok = false; const go = Math.cos(r.yaw[i] - p.yaw) < 0 ? -1 : 1, near = moving && best < 60;
    for (let k = 0; k < 40 && !ok; k++) { if (near) { i = (((i + go * (k ? 4 : Math.round(16 / r.ds))) % r.n) + r.n) % r.n; x = r.x[i]; y = r.y[i]; z = r.z[i]; yaw = r.yaw[i]; } else { const f = 9 + Math.floor(k / 3) * 7, l = [0, 3.4, -3.4][k % 3]; x = p.x + p.fx * f + p.fz_ * l; z = p.z + p.fz_ * f - p.fx * l; y = this.ground.sample(x, z, p.y + 1.5, (this._g ||= {})).y; if (Math.abs(y - p.y) > 5) continue; } ok = free(x, z, y, yaw); if (ok && !near) { const t = { x, z, y, yaw, wide: 1.05, tall: 1.6, len: 5 }; syncBox(Object.assign(t, { box: { active: false }, crash: 0, v: 0, mass: 1 }), false); this.solids.against(t, (this._o ||= {}), () => { ok = false; }); } }
    if (!ok) return false; if (c.on) this.remove(c); for (let k = 0; k < 400; k++) { this.dress(c, newId()); if (c.model === model) break; }
    Object.assign(c, { on: true, byHand: ++this.made, route: r, s: i * r.ds, a: 0, shift: 0, wantShift: 0, dodge: 0, crash: near ? 0 : 1, waited: 0, blockT: 0, committed: -1, honk: 0, react: 0, pass: 0, back: 0, dead: !near, lost: 0, jam: 0, retreat: 0, cvx: 0, cvz: 0, cw: 0, vy: 0, air: false, dentA: 0, dentD: 0, dentB: 0, dentE: 0, hurt: 0, steer: 0, lean: 0, pitch: 0, roll: 0, x, y, z, yaw, off: 0, dist: 0 });
    c.v = near ? Math.min(r.v[i] * c.pace, go > 0 ? Math.max(4, p.speed) : 8) : 0; syncBox(c); return true;
  }
  /** Every car off the road for a while, whoever put it there and whoever looks after it. Net tells the other pages to do the same, or they would report theirs again. */
  sweepAway() { for (const c of this.cars) if (c.on) this.remove(c); for (const p of this.loose) if (p.on) this.putBack(p); this.hold = 20; }
  visible(x, y, z) { this.sphere.center.set(x, y + 1, z); return this.frustum.intersectsSphere(this.sphere); }

  spawn(c, px, pz, first) {
    for (let t = 0; t < 7; t++) {
      let w = this.rng() * this.total, r = this.routes[0]; for (const q of this.routes) { w -= q.weight; if (w <= 0) { r = q; break; } } const i = Math.floor(this.rng() * r.n), x = r.x[i], z = r.z[i], d = Math.hypot(x - px, z - pz), seen = this.visible(x, r.y[i], z); if (first ? d < 45 || d > 620 : seen ? d < 470 || d > 680 : d < 130 || d > 560) continue; if (this.needed(x, z, 130, 470)) continue;
      let ok = true; for (const o of this.cars) if (o.on && (o.x - x) ** 2 + (o.z - z) ** 2 < 24 * 24) { ok = false; break; } if (!ok) continue; for (const s of r.sig) if (Math.abs(s.i - i) < 5) ok = false; if (!ok) continue;
      const rng = this.rng; this.dress(c, newId());
      Object.assign(c, { on: true, route: r, s: i * r.ds, a: 0, shift: 0, dodge: 0, crash: 0, waited: 0, blockT: 0, committed: -1, honk: 0, react: 0, pass: 0, back: 0, dead: false, lost: 0, jam: 0, retreat: 0, cvx: 0, cvz: 0, cw: 0, vy: 0, air: false, dentA: 0, dentD: 0, dentB: 0, dentE: 0, hurt: 0, steer: 0, lean: 0, pitch: r.pitch[i], roll: 0 });
      c.v = r.v[i] * c.pace * 0.95; c.shift = c.wantShift = r.left[i] > 2 && rng.chance(0.4) ? 1 : 0; const o = c.shift * r.left[i]; c.off = o; c.yaw = r.yaw[i]; c.x = x + Math.cos(c.yaw) * o; c.z = z - Math.sin(c.yaw) * o; c.y = r.y[i]; syncBox(c); return true;
    }
    return false;
  }
  /** Shot at, or caught in a blast: a car stands 100 of it. Returns the car that is done for, once, or null. A parked one is let go of first. */
  wear(c, d) {
    const parked = c.gone !== undefined && c.on === undefined; if ((parked && c.gone) || (!parked && (!c.on || c.sunk)) || this.burnt(c)) return null; c.life = (c.life ?? 100) - d; if (c.life > 0) return null; if (parked) { if (!this.release(c)) { c.life = 1; return null; } c = this.loose.find((p) => p.on && p.spot === c); } return c;
  }
  /** Blown up already. */
  burnt(c) { return c.life <= 0 || (c.custom > 0 && c.custom % 16777216 === SOOT); }
  /** It goes up: black, thrown, and nobody drives it again. The bang itself is blast.js's. */
  wreck(c) {
    if (c.owner) this.take(c); if (!c.crash) { c.cvx = Math.sin(c.yaw) * c.v; c.cvz = Math.cos(c.yaw) * c.v; } c.life = 0; c.dead = true; c.crash = 7; c.pass = c.dodge = c.honk = 0; c.cw = clamp((c.cw || 0) + (Math.random() - 0.5) * 3, -5, 5); c.vy = 4.4; c.air = true; if (this.dents) { c.dentA = 0.3; c.dentB = -2.6; c.dentD = c.dentE = 0.34; } if (c.spot) c.color = [0.23, 0.225, 0.22]; else this.paint(c, c.model * 16777216 + SOOT); syncBox(c);
  }
  /** The player, or something the player pushed, hit this car. */
  hit(c, jx, jz, px, pz, dx, dz) {
    if (c.owner) this.take(c); // I felt it, so I work out what happens to it
    const dv = strike(c, jx, jz, px, pz, dx, dz, this.dents); this.shock(c, dv); syncBox(c);
  }
  /** Something blew up here: throw the cars this page looks after away from it. `hot`: a weapon's blast, which also wears them down; called for every car that is done for. */
  blast(x, y, z, reach, hot = null) {
    if (hot) { const gone = []; for (const L of [this.every, this.parked]) for (const c of L) { if ((L === this.every ? !c.on || c.owner : c.gone) || Math.abs(c.y - y) > 4) continue; const l = Math.hypot(c.x - x, c.z - z); if (l > reach) continue; const q = this.wear(c, 125 * (1 - l / reach)); if (q) gone.push(q); } for (const q of gone) hot(q); }
    for (const c of this.every) { if (!c.on || c.owner || Math.abs(c.y - y) > 4) continue; const dx = c.x - x, dz = c.z - z, l = Math.hypot(dx, dz) || 1; if (l > reach) continue; const dv = 9 * (1 - l / reach), j = dv * c.mass; if (dv < 0.5) continue; const wide = Math.min(1, l) * 0.7; const v = strike(c, (dx / l) * j, (dz / l) * j, c.x - (dx / l) * wide, c.z - (dz / l) * wide, 0, 0, this.dents); c.crash = Math.max(c.crash, 1); if (!c.spot) this.shock(c, v); c.vy = Math.max(c.vy, dv * 0.3); syncBox(c); }
  }
  /** How the driver takes it: a tap makes them stop and look, a real crash ends the trip. */
  shock(c, dv) { if (dv < 0.35 && c.crash < 0.1) { c.crash = 0; return; } c.crash = Math.max(c.crash, dv > 2.2 ? 7 : 2.2); c.pass = c.dodge = 0; if (c.nerve !== undefined) { if (dv > 1 && dv < 6) c.honk = Math.max(c.honk, 0.5); if (dv > 7 || c.hurt > 11) c.dead = true; } }

  update(dt, camera, player, night, active = true) {
    this.time += dt; this.m4.multiplyMatrices(camera.projectionMatrix, camera.matrixWorldInverse); this.frustum.setFromProjectionMatrix(this.m4); const px = player.x, pz = player.z, cam = camera.position, cars = this.cars; this.events.near = null; let best = 60, budget = 2, count = 0; if (dt <= 0) return; this.hold = Math.max(0, this.hold - dt);
    if (!this.seeded) { this.seeded = true; for (let i = 0; i < this.target; i++) this.spawn(cars[i], px, pz, true); }
    for (const c of cars) {
      if (!c.on) continue;
      c.dist = Math.hypot(c.x - cam.x, c.z - cam.z); const dp = Math.hypot(c.x - px, c.z - pz); if (dp < REACH) count++; if (c.owner) { if (dp < best) { best = dp; this.events.near = c; } continue; } if (c.sunk) { if ((c.sunk -= dt) <= 0) this.remove(c); continue; } if (c.soft && dp > 7) c.soft = false; const seen = dp < 60 || this.visible(c.x, c.y, c.z); if (dp > 760 || (dp > 250 && !seen) || ((c.dead || c.lost > 12) && dp > 90 && !seen)) if (!this.needed(c.x, c.z, c.dead || c.lost > 12 ? 90 : 250)) { this.remove(c); continue; }
      if (c.crash > 0) this.crashed(c, dt); else this.drive(c, dt, player); if (!c.on) continue; c.spin += (c.v / 0.33) * dt; if (Math.abs(c.spin) > 1e4) c.spin = 0;
      if (c.dist < 330 || c.crash > 0) settle(c, this.ground, dt, c.dist < 130 || c.crash > 0); else { const u = c.s / c.route.ds, k = Math.floor(u) % c.route.n, j = (k + 1) % c.route.n; c.y = lerp(c.route.y[k], c.route.y[j], u - Math.floor(u)); c.pitch = c.route.pitch[k]; c.roll = 0; }
      syncBox(c, active && !c.soft); if (dp < best) { best = dp; this.events.near = c; }
    }
    for (const c of cars) { if (count >= this.target || budget <= 0 || this.hold > 0) break; if (!c.on) { budget--; if (this.spawn(c, px, pz, false)) count++; } }
    for (const p of this.loose) { if (!p.on) continue; p.dist = Math.hypot(p.x - cam.x, p.z - cam.z); if (p.owner) continue; if (p.dist > 420 && !this.visible(p.x, p.y, p.z) && !this.needed(p.x, p.z, 420)) { this.putBack(p); continue; } if (p.sunk) continue; if (Math.hypot(p.cvx, p.cvz) + Math.abs(p.cw) > 0.05 || p.air || p.vy) { p.crash = 1; tumble(p, dt, this.ground, this.solids, this.wet, this.soil); settle(p, this.ground, dt, true); } else p.cvx = p.cvz = p.cw = p.v = 0; syncBox(p, active); }
    this.pileUps();
  }
  /** Moving wrecks hit whatever is near them; nobody passes through anybody. */
  pileUps() {
    const all = this.every; for (const a of all) { if (!a.on || a.sunk || a.owner || a.crash <= 0 || Math.hypot(a.cvx, a.cvz) + Math.abs(a.cw) < 0.2) continue;
      for (const b of all) { if (b === a || !b.on || b.sunk) continue; const v = clash(a, b, this.solids, this.dents); if (v > 0.4) { if (b.owner) this.take(b); if (b.nerve !== undefined) this.shock(b, v * 0.5); else b.crash = 1; this.events.bang = Math.max(this.events.bang, a.dist < 120 ? v : 0); } }
    }
  }
  /** Sliding, then sitting there for a moment, then driving on if the car still can. */
  crashed(c, dt) {
    const sp = tumble(c, dt, this.ground, this.solids, this.wet, this.soil); c.brake = 1; c.a = 0; c.lean = 0; if (sp > 0.35 || c.air || Math.abs(c.cw) > 0.2) return; c.cvx = c.cvz = c.cw = 0; c.v = 0; c.crash -= dt; if (c.dead) { c.crash = Math.max(c.crash, 0.5); return; }
    if (c.crash <= 0) { c.crash = 0; this.track(c, 30); if (Math.abs(c.off) > 9) { c.dead = true; c.crash = 1; } c.react = 0; c.waited = 0; }
  }
  /** Where the car is along its route, and how far to the left of it. */
  track(c, reach = 5) {
    const r = c.route, from = Math.floor(c.s / r.ds); let b = 1e9, bs = c.s; for (let q = -reach; q <= reach + 2; q++) { const i = (((from + q) % r.n) + r.n) % r.n, j = (i + 1) % r.n, ex = r.x[j] - r.x[i], ez = r.z[j] - r.z[i], l = ex * ex + ez * ez || 1, f = clamp(((c.x - r.x[i]) * ex + (c.z - r.z[i]) * ez) / l, 0, 1), dx = c.x - r.x[i] - ex * f, dz = c.z - r.z[i] - ez * f, d = dx * dx + dz * dz; if (d < b) { b = d; bs = (i + f) * r.ds; c.off = Math.sign(dx * Math.cos(r.yaw[i]) - dz * Math.sin(r.yaw[i])) * Math.sqrt(d); } } c.s = bs % r.length;
  }
  /** Turn the wheel towards a point down the road and move the way a car moves. */
  steerCar(c, dt) {
    const r = c.route, L = c.len * 0.6, look = clamp(3.4 + Math.abs(c.v) * 0.62, 4.2, 26), u = ((c.s + look) % r.length) / r.ds, i = Math.floor(u) % r.n, j = (i + 1) % r.n, f = u - Math.floor(u), yaw = r.yaw[i] + wrapAngle(r.yaw[j] - r.yaw[i]) * f; const sway = Math.sin(this.time * 0.37 + c.wander) * 0.10 + Math.sin(this.time * 0.83 + c.wander * 2) * 0.05, off = c.shift * lerp(r.left[i], r.left[j], f) + c.dodge + sway;
    const dx = lerp(r.x[i], r.x[j], f) + Math.cos(yaw) * off - c.x, dz = lerp(r.z[i], r.z[j], f) - Math.sin(yaw) * off - c.z, sn = Math.sin(c.yaw), cs = Math.cos(c.yaw), ahead = dx * sn + dz * cs, left = dx * cs - dz * sn, D = Math.max(9, dx * dx + dz * dz); let want = Math.atan((2 * left * L) / D);
    // Facing the wrong way after a spin: back up on opposite lock until the road is in front again.
    const wrong = Math.abs(Math.atan2(left, ahead)); if (wrong > 1.15 && Math.abs(c.v) < 3) c.back = Math.max(c.back, 1.2); if (c.back > 0) { c.back = wrong < 0.5 ? 0 : c.back - dt; want = -Math.sign(left) * 0.55; } else if (c.v < -0.1) want = 0;
    want = clamp(want, -0.6, 0.6); const rate = lerp(1.5, 0.5, clamp(Math.abs(c.v) / 28, 0, 1)); c.steer += clamp(want - c.steer, -rate * dt, rate * dt); const beta = Math.atan(0.5 * Math.tan(c.steer)), turn = (c.v * Math.cos(beta) * Math.tan(c.steer)) / L; c.yaw = wrapAngle(c.yaw + turn * dt); c.x += Math.sin(c.yaw + beta) * c.v * dt; c.z += Math.cos(c.yaw + beta) * c.v * dt; c.lean = damp(c.lean, clamp(turn * c.v * -0.0055, -0.05, 0.05), 5, dt);
    this.track(c); if (Math.abs(c.off - c.shift * r.left[Math.floor(c.s / r.ds) % r.n] - c.dodge) > 2.2) { if (Math.abs(c.v) > 0.5) c.lost += dt; this.solids.against(c, this._o || (this._o = {}), (o) => { c.x += o.nx * o.pen; c.z += o.nz * o.pen; c.v *= 0.5; c.lost += dt * 3; }); if (c.lost > 14) { c.dead = true; c.crash = 1; } } else c.lost = Math.max(0, c.lost - dt * 3);
  }
  /** Distance to the nearest thing ahead on this car's own line. Leaves what it is in `blocker`. */
  gapAhead(c, look) {
    const r = c.route, i0 = Math.floor(c.s / r.ds); let gap = look, vOther = 99, who = null; const cs = Math.cos(c.yaw), sn = Math.sin(c.yaw);
    const test = (o, halfLen, width) => {
      const dx = o.x - c.x, dz = o.z - c.z, d2 = dx * dx + dz * dz; if (d2 > (look + 8) * (look + 8) || Math.abs(o.y - c.y) > 3) return; const along = dx * sn + dz * cs; if (along < -1) return; const n = Math.min(Math.ceil(look / r.ds) + 1, 34);
      for (let k = 0; k <= n; k++) { const i = (i0 + k) % r.n, side = c.shift * r.left[i] + c.dodge, qx = r.x[i] + Math.cos(r.yaw[i]) * side - o.x, qz = r.z[i] - Math.sin(r.yaw[i]) * side - o.z, l = Math.abs(qx * Math.cos(r.yaw[i]) - qz * Math.sin(r.yaw[i])), e = Math.abs(qx * Math.sin(r.yaw[i]) + qz * Math.cos(r.yaw[i])); if (l < width && e < r.ds) { const g = k * r.ds - (c.s / r.ds - i0) * r.ds - halfLen - c.len / 2; if (g < gap && along > 0) { gap = Math.max(0.1, g); vOther = o.v * Math.cos(wrapAngle(o.yaw - r.yaw[i])); who = o; } return; } }
    };
    for (let q = 0; q < this.cars.length; q++) { const o = this.cars[q]; if (o !== c && o.on) test(o, o.len / 2, o.crash > 0 ? 2.1 : 1.7); } for (const o of this.loose) if (o.on) test(o, o.len / 2, 1.9); for (const g of this.guests) test(g, 2.4, 1.95); for (const g of this.walkers) test(g, g.foot ? 0.9 : g.len / 2, g.foot ? 1.45 : 1.95); const p = this.player; if (p) test(p, p.foot ? 0.9 : 2.4, p.foot ? 1.45 : 1.95); if (this.me && this.me !== p) test(this.me, this.me.foot ? 0.9 : 2.4, this.me.foot ? 1.45 : 1.95); this.blocker = who; this.gapV = vOther; return gap;
  }
  /** Somebody close behind, so backing up is no option. */
  behind(c) { const sn = Math.sin(c.yaw), cs = Math.cos(c.yaw), near = (o) => { const dx = o.x - c.x, dz = o.z - c.z, al = dx * sn + dz * cs; return al < 0 && al > -13 && Math.abs(dx * cs - dz * sn) < 2.2; }; for (let q = 0; q < this.cars.length; q++) if (this.cars[q] !== c && this.cars[q].on && near(this.cars[q])) return true; for (const g of this.guests) if (near(g)) return true; for (const g of this.walkers) if (near(g)) return true; return (!!this.player && near(this.player)) || (!!this.me && near(this.me)); }
  /** Is the other side of the road empty for long enough to go round something? */
  canPass(c, dist, except = this.blocker) {
    const r = c.route, i0 = Math.floor(c.s / r.ds), n = r.n; if (Math.abs(wrapAngle(r.yaw[(i0 + Math.ceil(Math.min(dist, 60) / r.ds)) % n] - r.yaw[i0 % n])) > 0.7) return false;
    const inWay = (o) => { // measured along the road, so bends do not hide anyone
      if (o === c || o === except || Math.abs(o.y - c.y) > 6) return false; const reach = Math.min(190, dist + Math.min(110, o.v * (dist / 8))); if ((o.x - c.x) ** 2 + (o.z - c.z) ** 2 > (reach + 8) ** 2) return false;
      for (let k = -4; k * r.ds < reach; k++) { const i = (((i0 + k) % n) + n) % n, dx = o.x - r.x[i], dz = o.z - r.z[i], sn = Math.sin(r.yaw[i]), cs = Math.cos(r.yaw[i]); if (Math.abs(dx * sn + dz * cs) > r.ds) continue; const la = dx * cs - dz * sn; if (la > 1.3 && la < 6) return k * r.ds < dist || Math.cos(wrapAngle(o.yaw - r.yaw[i])) < 0; } return false;
    };
    for (let q = 0; q < this.cars.length; q++) if (this.cars[q].on && inWay(this.cars[q])) return false; for (const o of this.loose) if (o.on && inWay(o)) return false; for (const g of this.guests) if (inWay(g)) return false; for (const g of this.walkers) if (inWay(g)) return false; return !(this.player && inWay(this.player)) && !(this.me && inWay(this.me));
  }
  drive(c, dt, player) {
    if (player?.parked) player = null; // behind the menus the car stands out of the way
    this.me = player; let close = player ? (player.x - c.x) ** 2 + (player.z - c.z) ** 2 : 1e12; for (const g of this.guests) { const d = (g.x - c.x) ** 2 + (g.z - c.z) ** 2; if (d < close) { close = d; player = g; } } // it minds whichever player is nearest
    this.player = player; const r = c.route, i = Math.floor(c.s / r.ds) % r.n, n = c.nerve; if (c.back > 0 || c.retreat > 0) { if (c.retreat > 0) c.retreat -= dt; c.v = Math.max(-1.9, c.v - 2.2 * dt); c.a = 0; c.brake = 0; this.steerCar(c, dt); return; } if (c.v < 0) c.v = Math.min(0, c.v + 4 * dt);
    const v = Math.max(0, c.v), A = lerp(1.5, 2.7, n), B = lerp(2.2, 3.4, n), space = lerp(1.9, 1.05, n) * (1 + 0.35 * this.wet + 0.5 * this.mist); let v0 = Math.max(2, r.v[i] * c.pace * (1 - 0.12 * this.wet - 0.28 * this.mist)); if (c.lost > 0.3) v0 = Math.min(v0, 5.5); if (c.pass) v0 = c.pass === 1 ? Math.min(v0, 6.5) : v0 * 1.12;
    let a = Math.max(A * (1 - Math.pow(v / v0, 4)), -2.4); if (v > r.v[(i + 2) % r.n] * c.pace + 0.4) a = Math.min(a, -1.8);
    const look = clamp(12 + v * 3.2, 16, 100), gap = this.gapAhead(c, look), gv = this.gapV, who = this.blocker, isP = who !== null && who === player, stuck = who !== null && gap < 15 && gv < 1.2 && (isP || who.crash > 0 || who.dead || who.spot !== undefined);
    const facing = who !== null && !c.pass && who.pass > 0 && Math.cos(wrapAngle(who.yaw - c.yaw)) < -0.3; // someone coming the other way on our side: leave them room to get back in
    const follow = (g, vl, rest = 2.4) => { const s = rest + Math.max(0, v * space + (v * (v - vl)) / (2 * Math.sqrt(A * B))); return A * (1 - Math.pow(v / v0, 4) - (s / Math.max(g, 0.3)) ** 2); }; if (gap < look) a = Math.min(a, follow(gap, Math.max(gv, -2), stuck ? 6.5 : facing ? 17 : 2.4)); if (facing && gap < 45 && v > 3) c.honk = Math.max(c.honk, 0.4);
    // Signals: stop unless already too close to do so gently.
    let red = false; for (const s of r.sig) { let d = (s.i - c.s / r.ds) * r.ds; if (d < -r.length / 2) d += r.length; d -= c.len / 2; if (d < -1.5 || d > 80) continue; const st = this.signals.state(s.id, s.group); if (d < 40) red = red || st !== 2; if (st === 2) continue; if (st === 1 && (v * v) / (2 * lerp(2.6, 4, n)) > d) continue; if (st === 0 && d < -0.2) continue; a = Math.min(a, follow(Math.max(d, 0.05) + 2.0, 0)); }
    // Stop signs: halt, look, go when the junction is clear.
    for (const m of r.marks) { let d = (m.i - c.s / r.ds) * r.ds; if (d < -r.length / 2) d += r.length; if (d < -3 || d > 70) { if (c.committed === m.i && d < -3) c.committed = -1; continue; } if (c.committed === m.i) continue; a = Math.min(a, follow(Math.max(d - c.len / 2, 0.05) + 1.6, 0)); if (d < c.len / 2 + 3.5 && v < 0.5) { c.waited += dt; let clear = c.waited > lerp(2.0, 0.9, n); if (clear) for (let q = 0; q < this.cars.length && clear; q++) { const o = this.cars[q]; if (o === c || !o.on) continue; const D = Math.hypot(o.x - m.cx, o.z - m.cz); if (D < m.r && o.v > 0.6 && o.committed !== -1) clear = false; if (D < 42 && o.v > 4 && (m.cx - o.x) * Math.sin(o.yaw) + (m.cz - o.z) * Math.cos(o.yaw) > 0 && Math.abs(o.y - c.y) < 3 && o.route !== r) clear = false; } if (clear && player && Math.hypot(player.x - m.cx, player.z - m.cz) < m.r + 4 + player.v * 1.6 && Math.abs(player.y - c.y) < 3) clear = false; if (clear || c.waited > 14) { c.committed = m.i; c.waited = 0; } } }
    // Highway: signal first, then move left round slower cars, and drift back afterwards.
    const wide = r.left[i] > 2.4; if (wide && r.left[(i + 30) % r.n] > 2.4) { c.laneT = (c.laneT || 0) - dt; if (c.sigT > 0) { c.sigT -= dt; if (c.sigT <= 0) { if (this.sideFree(c, c.nextShift)) { c.wantShift = c.nextShift; c.laneT = c.nextShift ? 5 : 7; } else c.nextShift = c.wantShift; } } else if (c.laneT <= 0) { const slow = gap < 25 + v * 1.1 && gv < v0 - lerp(4, 1.5, n); if (c.wantShift === 0 && slow && this.sideFree(c, 1)) { c.nextShift = 1; c.sigT = 1.2; } else if (c.wantShift === 1 && !slow && this.rng.chance(0.5) && this.sideFree(c, 0)) { c.nextShift = 0; c.sigT = 1.2; } c.laneT = 0.7; } } else { c.sigT = 0; c.nextShift = c.wantShift; if (r.left[(i + 45) % r.n] < 2) c.wantShift = c.nextShift = 0; }
    c.shift += clamp(c.wantShift - c.shift, -dt * 0.40, dt * 0.40); c.changing = c.sigT > 0 ? (c.nextShift > c.wantShift ? 1 : -1) : Math.abs(c.wantShift - c.shift) > 0.08 ? (c.wantShift > c.shift ? 1 : -1) : 0;
    // Something stands or crawls in the lane: wait, lose patience, then go round when the other side is clear.
    if (!wide) {
      const crawl = isP && gap < 30 && v0 > 9 && gv > 0.5 && gv < v0 * 0.45 && !red, patience = lerp(5.5, 1.8, n); if (!c.pass) { if (stuck && v < 1.5 && !red) c.blockT += dt; else if (crawl) c.blockT += dt * 0.55; else c.blockT = Math.max(0, c.blockT - dt * 2); if (isP && stuck && v < 1 && c.blockT > patience * 0.7 && c.honk <= 0 && this.rng() < dt * 0.45) c.honk = 0.3 + n * 0.4; if (c.blockT > patience && this.canPass(c, crawl ? 95 + v0 * 4 : 48)) { c.pass = crawl ? 2 : 1; c.passed = who; c.passT = crawl ? 16 : 11; c.blockT = 0; } }
      else { c.passT -= dt; const o = c.passed, al = (o.x - c.x) * Math.sin(c.yaw) + (o.z - c.z) * Math.cos(c.yaw); if (al > c.len * 0.95 && !this.canPass(c, 34, o)) { c.pass = 0; c.passed = null; c.blockT = patience * 0.5; } // somebody is coming after all: tuck back in
        else if (v < 0.4 && gap < 9) c.jam = (c.jam || 0) + dt; else c.jam = 0; if (c.jam > 2.2 + n && !this.behind(c)) { c.jam = 0; c.pass = 0; c.passed = null; c.retreat = 3.2; c.blockT = -3; } else if (c.passT <= 0 || al < -(c.len * 0.5 + (o.len || 4.6) * 0.5 + 1.8)) { c.pass = 0; c.passed = null; } }
    } else if (c.pass) c.pass = 0;
    // The player head-on: hug the edge, brake, complain.
    let aside = c.pass ? 3.5 : 0; if (player && !c.pass) { const dx = player.x - c.x, dz = player.z - c.z, al = dx * Math.sin(c.yaw) + dz * Math.cos(c.yaw), lat = dx * Math.cos(c.yaw) - dz * Math.sin(c.yaw), opp = Math.cos(wrapAngle(player.yaw - c.yaw)) < -0.3; if (al > 0 && al < 20 + (v + player.v) * 1.9 && opp && Math.abs(lat) < 2.7 && Math.abs(player.y - c.y) < 3 && player.v > 4) { aside = -1.7; a = Math.min(a, -5.5); c.honk = Math.max(c.honk, al < 60 ? 0.6 : 0); } } c.dodge += clamp(aside - c.dodge, -(0.8 + v * 0.16) * dt, (0.8 + v * 0.16) * dt); c.honk = Math.max(0, c.honk - dt);
    // Nobody reacts at once: pulling away takes a moment, harder braking comes on over a few tenths.
    if (v < 0.2) { if (a > 0.1) { c.react += dt; if (c.react < lerp(1.1, 0.35, n)) a = Math.min(a, 0); } else c.react = 0; }
    a = clamp(a, -7.8, 2.8); c.a += clamp(a - c.a, -(a < -4 ? 26 : 9) * dt, 5 * dt); c.v = v + c.a * dt; if (c.v < 0 || (a <= 0 && c.v < 0.08)) { c.v = 0; c.a = Math.max(c.a, -0.5); } c.brake = c.a < -0.7 || c.v < 0.15 ? 1 : c.brake > 0 ? Math.max(0, c.brake - dt * 4) : 0; this.steerCar(c, dt);
  }
  sideFree(c, to) { const r = c.route, i = Math.floor(c.s / r.ds) % r.n, w = r.left[i], tx = c.x + Math.cos(c.yaw) * (to ? w : -w), tz = c.z - Math.sin(c.yaw) * (to ? w : -w), sn = Math.sin(c.yaw), cs = Math.cos(c.yaw); const near = (x, z) => { const dx = x - tx, dz = z - tz, al = dx * sn + dz * cs, la = Math.abs(dx * cs - dz * sn); return la < 2.2 && al > -20 && al < 16; }; for (let q = 0; q < this.cars.length; q++) { const o = this.cars[q]; if (o !== c && o.on && near(o.x, o.z)) return false; } for (const g of this.guests) if (near(g.x, g.z)) return false; return !(this.me && near(this.me.x, this.me.z)); }

  /** Send everything visible to the renderer. */
  draw(camera, night) {
    const V = this.view, e = camera.position, t = this.time; V.begin(); const lamps = night > 0.25 || this.lampsOn ? 1 : 0, blink = t % 0.9 < 0.48;
    for (const g of this.guests) { const d = Math.hypot(g.x - e.x, g.z - e.z); if (d > 40 && !this.visible(g.x, g.y, g.z)) continue; V.add(g.model, g.x, g.y, g.z, g.yaw, g.pitch, g.roll, g.color, ((g.lamps ? 1 : 0) | (g.brake ? 2 : 0)) + (g.open || 0) * 32 + (g.see ? 131072 : 0), g.spin, g.steer, d, g.lamps, g.dentA, g.dentD, g.dentB, g.dentE, g.mud); }
    for (const c of this.cars) { if (!c.on) continue; const d = Math.hypot(c.x - e.x, c.z - e.z), seen = this.visible(c.x, c.y, c.z); if (c.shownAs !== c.id) { c.shownAs = c.id; c.since = t; } const gone = Math.max(1 - (t - c.since) / 0.9, (d - 690) / 70); /* new and far ones fade */ if (gone >= 1 || (!seen && d > 40)) continue; const b = this.blinker(c); let f = lamps | (c.brake > 0.2 ? 2 : 0); if (blink) { if (b === 2) f |= 12; else if (b === 1) f |= 4; else if (b === -1) f |= 8; } V.add(c.model, c.x, c.y, c.z, c.yaw, c.pitch, c.roll, c.color, f, c.spin, c.steer, d, lamps && seen && !c.dead && gone < 0.5, c.dentA, c.dentD, c.dentB, c.dentE, 0, gone); }
    for (const p of this.parked) { if (p.gone) continue; const d = Math.hypot(p.x - e.x, p.z - e.z); if (d > 480 || (d > 25 && !this.visible(p.x, p.y, p.z))) continue; V.add(p.model, p.x, p.y, p.z, p.yaw, 0, 0, p.color, 16, 0, 0, d, false, 0, 0, 0, 0, 0, (d - 390) / 90); }
    for (const p of this.loose) { if (!p.on) continue; const d = Math.hypot(p.x - e.x, p.z - e.z); if (d > 480 || (d > 25 && !this.visible(p.x, p.y, p.z))) continue; V.add(p.model, p.x, p.y, p.z, p.yaw, p.pitch, p.roll, p.color, blink ? 12 : 16, 0, p.steer, d, false, p.dentA, p.dentD, p.dentB, p.dentE, 0, (d - 390) / 90); }
    V.end();
  }
}
