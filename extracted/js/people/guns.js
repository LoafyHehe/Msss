// Weapons: what I carry, shooting, what a shot meets, explosions, health, dying and coming back.
// The page of whoever shoots decides what was hit; the page of whoever is hit decides what it does to them.

import * as THREE from 'three';
import { HOLD, WEAPONS } from './armory.js';
import { LAKE_LEVEL } from '../world/network.js';
import { clamp, damp, lerp, wrapAngle } from '../util.js';
import { buzz } from '../hands.js';

const KEY = 'kestrel-lake.arms.v1', START = 500, MOST = 999; // where it is kept; cash to begin with; rounds of one kind
const RAISED = 1.2, HEAL_AFTER = 8, HEAL_TO = 60, LIE = 3.8, JOIN = 100; // seconds the gun stays up after a shot; seconds without a hit before health comes back, and how far; seconds on the ground; ms of hits told in one message
const HEAD = 1.52, TALL = 1.8, FLIGHT = 240; // where a head begins, how tall people are; metres a second for a rocket
const BLAST = 9, OTHER = 8; // numbers for what is not a weapon: an explosion; fists, cars and falls
const IN_CAR = [2, 3], TRACERS = 24, BACKLOG = 16;
const r1 = (v) => Math.round(v * 10) / 10, r2 = (v) => Math.round(v * 100) / 100, num = (v, lo, hi) => typeof v === 'number' && Number.isFinite(v) && v >= lo && v <= hi, whole = (v, lo, hi) => Number.isInteger(v) && v >= lo && v <= hi;
const rnd = (a, b) => a + Math.random() * (b - a);

/** Where a line enters an upright round post, or -1. */
function post(ox, oy, oz, dx, dy, dz, x, y0, y1, z, r, max) {
  const X = ox - x, Z = oz - z; let a = -Infinity, e = max; if (Math.abs(dy) < 1e-9) { if (oy < y0 || oy > y1) return -1; } else { const p = (y0 - oy) / dy, q = (y1 - oy) / dy; a = Math.min(p, q); e = Math.min(e, Math.max(p, q)); }
  const A = dx * dx + dz * dz, B = X * dx + Z * dz, C = X * X + Z * Z - r * r; if (A < 1e-12) { if (C > 0) return -1; } else { const D = B * B - A * C; if (D < 0) return -1; const q = Math.sqrt(D); a = Math.max(a, (-B - q) / A); e = Math.min(e, (-B + q) / A); } return a <= e && a > 0 ? a : -1;
}
/** Somebody upright, feet at (x, y, z), `k` of their full height: { t, head } or null. */
export function rayPerson(ox, oy, oz, dx, dy, dz, x, y, z, k = 1, max = 400) { const b = post(ox, oy, oz, dx, dy, dz, x, y, y + HEAD * k, z, 0.27, max), h = post(ox, oy, oz, dx, dy, dz, x, y + HEAD * k, y + TALL * k, z, 0.15, max); return h >= 0 && (b < 0 || h < b) ? { t: h, head: true } : b >= 0 ? { t: b, head: false } : null; }
/** The nearest wall, floor or piece of furniture inside the buildings along a line, in metres, or -1. What the line starts inside of does not count. */
export function rayRooms(places, ox, oy, oz, dx, dy, dz, max) {
  let best = max, hit = -1; const flat = Math.hypot(dx, dz); for (const P of places || []) {
    const px = P.x - ox, pz = P.z - oz, al = flat > 1e-6 ? clamp((px * dx + pz * dz) / (flat * flat), 0, best) : 0; if ((px - dx * al) ** 2 + (pz - dz * al) ** 2 > (P.r + 0.5) ** 2) continue; const lx = -px * P.c + pz * P.s, lz = -px * P.s - pz * P.c, ux = dx * P.c - dz * P.s, uz = dx * P.s + dz * P.c;
    const box = (x0, x1, y0, y1, z0, z1) => { let a = -Infinity, e = best; for (const [o, d, lo, hi] of [[lx, ux, x0, x1], [oy, dy, y0, y1], [lz, uz, z0, z1]]) { if (Math.abs(d) < 1e-9) { if (o < lo || o > hi) return; continue; } const p = (lo - o) / d, q = (hi - o) / d; a = Math.max(a, Math.min(p, q)); e = Math.min(e, Math.max(p, q)); if (a > e) return; } if (a > 0 && a < best) best = hit = a; };
    for (const s of P.solids) box(s.x0, s.x1, P.y - 0.5, s.h >= 2.9 ? Math.max(P.floor + s.h, P.y + 3.3) : P.floor + s.h, s.z0, s.z1); for (const d of P.decks) box(d[0], d[1], P.y - 1, P.y + d[4], d[2], d[3]);
  } return hit;
}
/** Where a line goes into the ground or the lake, in metres, or -1. `at(x, z, y)` is the height of the ground for somebody at height y. */
export function rayGround(at, ox, oy, oz, dx, dy, dz, max) {
  const over = (t, y) => { const Y = oy + dy * t; return Y - Math.max(LAKE_LEVEL, at(ox + dx * t, oz + dz * t, Math.max(Y, y) - 1)); }; let t = 0, h = over(0, oy); if (h <= 0) return -1;
  for (let n = 0; n < 400 && t < max; n++) { const was = t; t = Math.min(max, t + clamp(h * 0.65, 0.35, 14)); h = over(t, oy + dy * was); if (h > 0) continue; let lo = was, hi = t; for (let k = 0; k < 7; k++) { const m = (lo + hi) / 2; if (over(m, oy + dy * lo) > 0) lo = m; else hi = m; } return hi; } return -1;
}

/** The streaks shots leave in the air: one mesh for all of them. */
class Tracers {
  constructor(scene) {
    this.list = Array.from({ length: TRACERS }, () => ({ on: false, x: 0, y: 0, z: 0, dx: 0, dy: 0, dz: 1, len: 0, at: 0 })); this.next = 0; const g = new THREE.BufferGeometry(), n = TRACERS * 4; this.p = new THREE.BufferAttribute(new Float32Array(n * 3), 3).setUsage(THREE.DynamicDrawUsage); this.d = new THREE.BufferAttribute(new Float32Array(n * 4), 4).setUsage(THREE.DynamicDrawUsage); const I = []; for (let i = 0; i < TRACERS; i++) { const k = i * 4; I.push(k, k + 1, k + 2, k + 2, k + 1, k + 3); } g.setAttribute('position', this.p); g.setAttribute('aD', this.d); g.setIndex(I); g.setDrawRange(0, 0);
    this.mesh = new THREE.Mesh(g, new THREE.ShaderMaterial({ transparent: true, depthWrite: false, side: THREE.DoubleSide, blending: THREE.AdditiveBlending, vertexShader: 'attribute vec4 aD; varying float vS, vE; void main() { vec4 a = viewMatrix * vec4(position, 1.0); vec3 d = mat3(viewMatrix) * aD.xyz, s = cross(d, normalize(a.xyz)); float l = length(s); vS = sign(aD.w); vE = abs(aD.w) - 1.0; a.xyz += s / max(l, 0.05) * vS * (0.006 + 0.0011 * -a.z); gl_Position = projectionMatrix * a; }', fragmentShader: 'varying float vS, vE; void main() { float a = (1.0 - vS * vS) * vE; gl_FragColor = vec4(vec3(1.0, 0.72, 0.34) * 7.0 * a, a * 0.8); }' })); this.mesh.frustumCulled = false; this.mesh.matrixAutoUpdate = false; this.mesh.renderOrder = 81; scene.add(this.mesh); this.fresh = 3;
  }
  add(x, y, z, X, Y, Z) { const l = Math.hypot(X - x, Y - y, Z - z); if (l < 3) return; const q = this.list[this.next]; this.next = (this.next + 1) % TRACERS; q.on = true; q.x = x; q.y = y; q.z = z; q.dx = (X - x) / l; q.dy = (Y - y) / l; q.dz = (Z - z) / l; q.len = l; q.at = rnd(2, 9); }
  update(dt) {
    let n = 0; const p = this.p.array, d = this.d.array; for (const q of this.list) { if (!q.on) continue; const a = Math.max(0, q.at - 9), b = Math.min(q.len, q.at); if (a >= q.len) { q.on = false; continue; } for (let k = 0; k < 4; k++) { const t = k < 2 ? a : b, i = n * 4 + k; p[i * 3] = q.x + q.dx * t; p[i * 3 + 1] = q.y + q.dy * t; p[i * 3 + 2] = q.z + q.dz * t; d[i * 4] = q.dx; d[i * 4 + 1] = q.dy; d[i * 4 + 2] = q.dz; d[i * 4 + 3] = (k & 1 ? 1 : -1) * (k < 2 ? 1.02 : 2); } n++; q.at += dt * 420; }
    const m = this.mesh; m.geometry.setDrawRange(0, n * 6); if (this.fresh > 0) this.fresh--; m.visible = n > 0 || this.fresh > 0; if (n) this.p.needsUpdate = this.d.needsUpdate = true;
  }
}

export class Guns {
  constructor(app) {
    this.app = app; this.game = app.game; this.own = {}; this.held = 0; this.cash = START; this.spare = 0; /* packs of rounds without a gun for them */ this.hp = 100; this.armor = 0; this.dead = false; this.deadT = 0; this.deadBy = ''; this.aiming = false; this.reloading = 0; this.up = 0; this.cool = 0; this.bloom = 0; this.wide = 0; this.hitAt = this.killAt = this.painAt = -1e9; this.hitHead = false; this.painFrom = null; this.quiet = 99; this.was = false; this.dry = false;
    this.n = 1 + Math.floor(Math.random() * 1e5); this.queue = []; this.joined = new Map(); this.shells = []; this.fires = []; this.dirty = 0; this.grip = null; this.V = [new THREE.Vector3(), new THREE.Vector3(), new THREE.Vector3(), new THREE.Vector3()]; this.M = new THREE.Matrix4(); this.g = { y: 0 }; this.at = (x, z, y) => this.game.world.ground.sample(x, z, y, this.g).y; this.trace = new Tracers(this.game.engine.scene); this.game.engine.hideForProbe?.push(this.trace.mesh); this.load(); globalThis.addEventListener?.('pagehide', () => { if (this.dirty) this.save(); });
  }

  // ---------------------------------------------------------------- what I have
  load() {
    let v = null; try { v = JSON.parse(localStorage.getItem(KEY)); } catch { /* start afresh */ } if (!v || typeof v !== 'object') return; if (num(v.cash, 0, 1e7)) this.cash = Math.floor(v.cash); if (whole(v.spare, 0, 99)) this.spare = v.spare;
    if (v.own && typeof v.own === 'object') for (let k = 1; k < WEAPONS.length; k++) { const o = v.own[k]; if (Array.isArray(o) && whole(o[0], 0, 1e4) && whole(o[1], 0, 1e4)) this.own[k] = { mag: Math.min(o[0], WEAPONS[k].mag), ammo: Math.min(o[1], MOST) }; }
  }
  save() { this.dirty = 0; const own = {}; for (const k in this.own) own[k] = [this.own[k].mag, this.own[k].ammo]; try { localStorage.setItem(KEY, JSON.stringify({ cash: this.cash, spare: this.spare, own })); } catch { /* it still counts for this visit */ } }
  /** Playing, and neither in a round, a timed run, watching nor in a headset's car seat. */
  get able() { const A = this.app; return A.state === 'drive' && !A.rounds?.playing && A.trial.state === 'off' && !A.watch?.on && !(A.vr?.on && A.vr.at !== 'foot'); }
  /** The weapon that is really in my hand now, 0 for none: from a car only the small ones. */
  get kind() { const k = this.held; if (!k || this.dead || !this.own[k] || !this.able) return 0; const W = this.app.walker, R = this.app.ride.on; if (W.on && !R) return W.change ? 0 : k; if (!IN_CAR.includes(k) || (R ? !R.in || R.out || W.me.board : this.game.blast.wrecked)) return 0; return k; }
  get drawn() { return this.kind > 0; }
  /** Held up, so that I look and turn where it points. In a headset the hand does that by itself. */
  get raised() { return !this.app.vr?.on && this.kind > 1 && (this.aiming || this.up > 0) && !this.app.walker.up; }
  get name() { return WEAPONS[this.held]?.name || ''; }
  get mag() { return this.own[this.held]?.mag ?? 0; }
  get ammo() { return this.own[this.held]?.ammo ?? 0; }
  /** How far the reload has got, 0 to 1. */
  get reloadK() { return this.reloading > 0 ? 1 - this.reloading / WEAPONS[this.held].reload : 0; }
  get line() { const k = this.kind, w = WEAPONS[k]; if (!this.able || (!k && this.hp >= 100 && !this.armor)) return ''; return [w ? (w.melee ? w.name : `${w.name} ${this.reloading > 0 ? 'reloading' : `${this.mag} / ${this.ammo}`}`) : '', `Health ${Math.ceil(this.hp)}`, this.armor > 0 ? `Armor ${Math.ceil(this.armor)}` : '', `$${this.cash}`].filter(Boolean).join('  '); }
  get any() { return Object.keys(this.own).length > 0; }
  /** The next one I own; after the last one, empty hands. */
  next(d = 1) { if (this.dead || !this.able) return; const car = !this.app.walker.on || this.app.ride.on, L = [0]; for (let k = 1; k < WEAPONS.length; k++) if (this.own[k] && (!car || IN_CAR.includes(k))) L.push(k); if (L.length < 2) { if (this.any) this.app.toast('Only small guns can be used from a car', 1.6); return; } const i = Math.max(0, L.indexOf(this.held)); this.pick(L[(i + (d < 0 ? -1 : 1) + L.length) % L.length]); this.app.toast(this.held ? this.name : 'Put away', 0.9); }
  pick(k) { if (!whole(k, 0, WEAPONS.length - 1) || (k && !this.own[k]) || k === this.held) return; this.held = k; this.reloading = 0; this.up = 0; this.bloom = 0; this.cool = Math.max(this.cool, 0.3); this.was = true; if (k) this.app.audio.shot('click', 0.35, 0.9); }
  /** what: weapon number (amount = rounds), 'cash', 'ammo' (rounds for the gun in hand), 'aid', 'armor'. */
  give(what, amount) {
    if (amount !== undefined && !num(amount, 0, 1e6)) return false; const put = (k, n) => { const o = this.own[k]; o.ammo = Math.min(MOST, o.ammo + Math.round(n)); };
    if (whole(what, 1, WEAPONS.length - 1)) { const w = WEAPONS[what], n = Math.round(amount ?? w.start); if (this.own[what]) put(what, n); else { const mag = Math.min(w.mag, n); this.own[what] = { mag, ammo: Math.min(MOST, n - mag) }; if (this.spare && w.pack) { put(what, this.spare * w.pack); this.spare = 0; } if (!this.held || !this.reloading) this.pick(what); } }
    else if (what === 'cash') this.cash = Math.min(1e7, this.cash + Math.round(amount ?? 0)); else if (what === 'aid') this.hp = this.dead ? 0 : Math.min(100, this.hp + (amount ?? 100)); else if (what === 'armor') this.armor = Math.min(100, this.armor + (amount ?? 100));
    else if (what === 'ammo') { const k = WEAPONS[this.held]?.pack ? this.held : Number(Object.keys(this.own).reverse().find((q) => WEAPONS[q].pack)) || 0; if (k) put(k, amount ?? WEAPONS[k].pack); else this.spare = Math.min(99, this.spare + 1); } else return false; this.save(); return true;
  }
  pay(price) { if (!num(price, 0, 1e7) || this.cash < price) return false; this.cash -= Math.round(price); this.save(); return true; }
  /** True when it began, or is under way. */
  reload() { const k = this.kind, w = WEAPONS[k], o = this.own[k]; if (!w || !w.mag) return false; if (this.reloading > 0) return true; if (o.mag >= w.mag || !o.ammo) return false; this.reloading = w.reload; this.app.audio.shot('click', 0.5, 0.8); return true; }
  loaded() { const w = WEAPONS[this.held], o = this.own[this.held]; this.reloading = 0; if (!w || !o) return; const n = Math.min(w.mag - o.mag, o.ammo); o.mag += n; o.ammo -= n; this.dirty ||= 1; this.app.audio.shot('click', 0.55, 1.15); }

  // ---------------------------------------------------------------- what a line meets
  /** `o` from, `d` direction of length 1. Gives { t, x, y, z, kind: 'wall' | 'ground' | 'car' | 'folk' | 'guest' | 'me' | 'none', f, g, c, b, head }. Options: `me`: I can be hit too; `not`: a townsperson to leave out; `people`: false for things only. */
  cast(o, d, max, { me = false, not = null, people = true } = {}) {
    const A = this.app, W = A.walker, R = A.ride.on, [ox, oy, oz] = o, [dx, dy, dz] = d, H = { t: max, x: 0, y: 0, z: 0, kind: 'none', f: null, g: null, c: null, b: null, o: null, head: false }; const skip = R && !R.walk ? (b) => b.guest === R.g : null, w = this.game.world, hit = w.colliders.ray(ox, oy, oz, dx, dy, dz, max, skip);
    if (hit) { const b = hit.b; H.t = hit.t; H.b = b; H.kind = b.guest || b.spot || b.mine || b.car ? 'car' : 'wall'; if (b.guest) H.g = b.guest; else H.c = b.spot || b.car || null; } const thing = (t) => { H.t = t; H.b = H.g = H.c = null; }; const r = rayRooms(w.interiors?.places, ox, oy, oz, dx, dy, dz, H.t); if (r >= 0) { thing(r); H.kind = 'wall'; }
    if (people) {
      const test = (x, y, z, k, kind, who, key, fall) => { const px = x - ox, pz = z - oz, al = px * dx + pz * dz; if (px * px + pz * pz - al * al / (dx * dx + dz * dz || 1) > 1.2) return; let h = null; if (fall) { const t = post(ox, oy, oz, dx, dy, dz, fall.px, fall.py - 0.25, fall.py + 0.25, fall.pz, 0.42, H.t); if (t >= 0) h = { t, head: false }; } else h = rayPerson(ox, oy, oz, dx, dy, dz, x, y, z, k, H.t); if (h && h.t < H.t) { thing(h.t); H.f = H.o = null; H.kind = kind; H.head = h.head; if (key) H[key] = who; } };
      for (const f of A.folk?.active || []) { const P = f.person; if (!P || f === not || this.gone(f)) continue; test(P.x, P.y, P.z, P.base === 'sit' || P.base === 'table' ? 0.74 : 1, 'folk', f, 'f', P.fall); } for (const q of A.ride.out) test(q.P.x, q.P.y, q.P.z, 1, 'folk', q, 'o', q.P.fall);
      if (this.open) for (const g of A.net.shown) if (g.walking && !g.ride && !g.soft && g.state === 1 && g.q?.[4] !== 0) test(g.foot.x, g.foot.y, g.foot.z, 1, 'guest', g, 'g', g.person?.fall); if (me && !this.dead && W.on && !R) test(W.x, W.y, W.z, 1, 'me', null, null, W.me.fall);
    }
    const t = rayGround(this.at, ox, oy, oz, dx, dy, dz, H.t); if (t >= 0) { thing(t); H.f = H.o = null; H.head = false; H.kind = 'ground'; } H.x = ox + dx * H.t; H.y = oy + dy * H.t; H.z = oz + dz * H.t; return H;
  }
  /** Lying there for good, until folk.js brings them back. */
  gone(f) { return !!f.dead || f.hp <= 0; }
  /** Other players can be touched, and touch me: the setting for bumping into each other. */
  get open() { return this.app.settings.v.online.on && this.app.settings.v.online.solid; }
  /** The middle of my chest, wherever I am. */
  chest(o = [0, 0, 0]) { const A = this.app, W = A.walker, c = W.on ? (A.ride.on && !A.ride.on.walk ? A.ride.on.g.body : null) : this.game.carState; if (c) { o[0] = c.x; o[1] = c.y + 1.0; o[2] = c.z; } else { o[0] = W.x; o[1] = W.y + (W.me.fall ? 0.4 : 1.3); o[2] = W.z; } return o; }
  /** Is there nothing solid between two places? */
  clear(x, y, z, X, Y, Z) { const l = Math.hypot(X - x, Y - y, Z - z); return l < 0.6 || this.cast([x, y, z], [(X - x) / l, (Y - y) / l, (Z - z) / l], l - 0.45, { people: false }).kind === 'none'; }
  /** Could that townsperson shoot me from where they stand? Asked often, so an answer is good for a moment. */
  sees(f) { const P = f?.person; if (!P || this.dead || !this.able) return false; const now = performance.now(); if (now - (f.sawAt || -1e9) < 120) return f.saw; f.sawAt = now; const c = this.chest((this.c1 ||= [0, 0, 0])); return (f.saw = Math.hypot(c[0] - P.x, c[2] - P.z) < 90 && this.clear(P.x, P.y + 1.45, P.z, c[0], c[1], c[2])); }

  // ---------------------------------------------------------------- shooting
  /** Where the barrel ends: in the picture if it is being drawn, or else about there. */
  muzzle(P, k, x, y, z, yaw) { const m = P?.gun?.m, h = HOLD[k]?.muzzle; if (m && h && !P.fall && P.gun.at === this.game.crowd.time) { const v = this.V[3].set(0, h[0], h[1]).applyMatrix4(m); if (Number.isFinite(v.x) && Math.hypot(v.x - x, v.y - y - 1.2, v.z - z) < 2.2) return [v.x, v.y, v.z]; } return [x + Math.sin(yaw) * 0.6 - Math.cos(yaw) * 0.15, y + 1.42, z + Math.cos(yaw) * 0.6 + Math.sin(yaw) * 0.15]; }
  /** Where my shot starts, where it goes, and where it is seen to start: { o, d, from }. */
  aim(reach = 0) {
    const A = this.app, G = this.game, W = A.walker, V = A.vr, cam = G.engine.camera, k = this.kind, range = reach || WEAPONS[k]?.range || 60, [p, q] = this.V, out = (this.line3 ||= { o: [0, 0, 0], d: [0, 0, 1], from: [0, 0, 0] });
    if (V?.on) { const r = V.rows.find((q_) => q_.side === 'right'), m = r?.ray || r?.matrix; if (!m) return null; this.M.multiplyMatrices(V.stand.matrixWorld, m); const e = this.M.elements, l = Math.hypot(e[8], e[9], e[10]) || 1; out.d = [-e[8] / l, -e[9] / l, -e[10] / l]; out.o = [e[12], e[13], e[14]]; /* a hand pushed through a wall shoots from this side of it */ const c = this.chest(this.c2 ||= [0, 0, 0]); if (!this.clear(c[0], c[1], c[2], e[12], e[13], e[14])) out.o = [...c]; out.from = out.o.map((v, i) => v + out.d[i] * 0.3); return out; }
    const foot = W.on && !A.ride.on, I = A.input.arms || {}; p.setFromMatrixPosition(cam.matrixWorld); if (foot || I.pad || I.touch || !num(I.x, -1e5, 1e5) || !num(I.y, -1e5, 1e5)) cam.getWorldDirection(q); else q.set((I.x / innerWidth) * 2 - 1, 1 - (I.y / innerHeight) * 2, 0.5).unproject(cam).sub(p).normalize();
    const R = A.ride.on, b = R ? R.g.body : G.carState, spec = R ? R.g.spec : G.spec; if (foot) { const s = Math.sin(W.yaw), c = Math.cos(W.yaw); out.o = [W.x - c * 0.16, W.y + 1.44, W.z + s * 0.16]; } else { const e = G.lib?.meta?.[spec.model]?.eye || [0.36, 1.1, 0], s = Math.sin(b.yaw), c = Math.cos(b.yaw), ex = R && R.seat !== 2 ? -e[0] : e[0], ez = e[2] - (R?.seat > 1 ? 0.86 : 0); out.o = [b.x + ex * c + ez * s, b.y + e[1] + 0.05, b.z - ex * s + ez * c]; }
    // What the view shows, from beside me on: nothing between the camera and my back counts.
    const past = Math.max(0, (out.o[0] - p.x) * q.x + (out.o[1] - p.y) * q.y + (out.o[2] - p.z) * q.z), o = [p.x + q.x * past, p.y + q.y * past, p.z + q.z * past], h = this.cast(o, [q.x, q.y, q.z], range), dx = h.x - out.o[0], dy = h.y - out.o[1], dz = h.z - out.o[2], l = Math.hypot(dx, dy, dz); out.d = l > 0.9 && dx * q.x + dy * q.y + dz * q.z > 0 ? [dx / l, dy / l, dz / l] : [q.x, q.y, q.z];
    if (foot && G.rig.first) out.from = [p.x + out.d[0] * 0.9 - Math.cos(G.rig.fy) * 0.12, p.y + out.d[1] * 0.9 - 0.13, p.z + out.d[2] * 0.9 + Math.sin(G.rig.fy) * 0.12]; else if (foot) out.from = this.muzzle(W.me, k, W.x, W.y, W.z, W.yaw); else { const m = this.muzzle(W.me, k, out.o[0], out.o[1] - 1.42, out.o[2], Math.atan2(out.d[0], out.d[2])); out.from = m; } return out;
  }
  /** Can I shoot at this moment? */
  get ready() { const A = this.app, W = A.walker; return this.kind > 0 && !W.up && !(W.on && (W.hurt > 0 || W.me.fall)) && !A.admin?.isOpen && !A.vr?.dash?.open; }
  scatter(d, s) { if (s <= 0) return d; const a = Math.random() * 6.2832, r = Math.tan(s) * Math.sqrt(Math.random()), x = Math.cos(a) * r, y = Math.sin(a) * r, h = Math.hypot(d[0], d[2]) || 1e-6, rx = d[2] / h, rz = -d[0] / h, ux = -d[1] * d[0] / h, uy = h, uz = -d[1] * d[2] / h, X = d[0] + rx * x + ux * y, Y = d[1] + uy * y, Z = d[2] + rz * x + uz * y, l = Math.hypot(X, Y, Z); return [X / l, Y / l, Z / l]; }
  fire() {
    const k = this.kind, w = WEAPONS[k], o = this.own[k], A = this.app, G = this.game; if (!w || this.reloading > 0) return false; if (o.mag <= 0) { if (!this.reload() && !this.dry) { A.audio.shot('click', 0.5, 1.3); if (!o.ammo) A.toast('Out of rounds', 1.2); } this.dry = true; return false; } const L = this.aim(); if (!L) return false;
    o.mag--; this.dirty ||= 1; this.up = RAISED; const s = this.spread, me = A.walker.me; let end = null, shown = 0; if (this.grip) this.grip.kick = 1; if (me.doing && A.walker.on && !A.ride.on) A.walker.stop();
    if (w.blast) { const d = this.scatter(L.d, s), h = this.cast(L.o, d, w.range); end = h; this.shells.push({ x: L.from[0], y: L.from[1], z: L.from[2], X: h.x - d[0] * 0.15, Y: h.y - d[1] * 0.15, Z: h.z - d[2] * 0.15, t: 0, last: Math.max(0.02, h.t / FLIGHT), by: this.app.net.me || '', mine: true, h }); }
    else for (let i = 0; i < w.pellets; i++) { const d = this.scatter(L.d, s), h = this.cast(L.o, d, w.range); if (h.kind !== 'none') this.strike(h, d, k, w); this.mark(h, d, i < 4); if (!end) end = h; if (shown++ < 3) this.trace.add(...L.from, h.x, h.y, h.z); }
    if (!w.auto) this.flush(true); this.event(k, end.x, end.y, end.z); this.bang(k, ...L.from, 1); this.flash(L.from, L.d, k); this.bloom = Math.min(1, this.bloom + 0.12 + w.kick * 0.35); if (!A.vr?.on) { const n = w.kick * (this.aiming ? 0.7 : 1); if (A.walker.on && !A.ride.on) { const was = G.rig.fp; G.rig.fp = clamp(G.rig.fp - n * 0.03, -1.1, 1.25); this.climb = (this.climb || 0) + was - G.rig.fp; G.rig.fy = wrapAngle(G.rig.fy + rnd(-1, 1) * n * 0.008); } G.rig.bump(n * 0.3); } else buzz(A.vr.rows.find((r) => r.side === 'right')?.pad, 0.4 + w.kick * 0.6, 40 + w.kick * 60);
    this.alarm(L.o[0], L.o[2]); if (o.mag <= 0 && o.ammo) this.auto = 0.35; return true;
  }
  /** Half the opening of the cone shots go into, radians. */
  get spread() { const w = WEAPONS[this.kind]; if (!w || w.melee) return 0; const W = this.app.walker, v = W.on ? W.v : 0, a = this.app.vr?.on ? 1 : this.app.walker.on && !this.app.ride.on ? this.aimK || 0 : 0.35; return lerp(w.spread, w.aimed, a) * (1 + this.bloom * 0.9 + clamp(v / 6, 0, 1) * 0.6) + this.bloom * 0.004; }
  /** Whatever was hit takes it. */
  strike(h, d, k, w) {
    let n = w.damage * (h.t > w.range * 0.6 ? lerp(1, 0.5, (h.t / w.range - 0.6) / 0.4) : 1); if (h.head) n *= w.pellets > 1 ? 1.4 : 2.2; const now = performance.now(); if (h.kind === 'folk') { this.marked(h.head, now); if (h.o) { this.app.fight.fell(h.o.P, 1.5, d[0], d[2]); return; } this.wound(h.f, n, d[0], d[2], k); return; }
    if (h.kind === 'guest') { this.marked(h.head, now); if (h.g.person && !h.g.person.fall) h.g.person.flinch = { t: 0, x: d[0], z: d[2], s: clamp(n / 25, 0.5, 2) }; this.join(h.g.id, n, h.head, k, d, 0); return; } if (h.kind !== 'car') return;
    if (h.g) { const g = h.g; if (!this.open || g.soft || g.state !== 1) return; this.marked(false, now); this.join(this.seat(g, h, d) || g.id, g.out ? n : n * (h.y - g.body.y > 0.9 ? 0.75 : 0.4), false, k, d, 1); return; } if (h.b.mine) { this.game.blast.shot(n * 0.35, this.app.net.me || ''); return; } if (h.c) { const q = this.game.traffic.wear(h.c, n * 0.35); this.hurtCar(h.c.gone ? q || h.c : h.c); if (q) this.blowUp(q, this.app.net.me || ''); else if (h.c.nerve !== undefined && !h.c.owner && !h.c.dead) h.c.honk = Math.max(h.c.honk, 0.4); }
  }
  /** Who in that car is nearest to the line: the driver, or a passenger. */
  seat(g, h, d) { let best = g.out ? 9 : 0, id = g.out ? '' : g.id; const b = g.body, s = Math.sin(b.yaw), c = Math.cos(b.yaw), off = (k) => { const e = this.game.lib?.meta?.[g.spec.model]?.eye || [0.36, 1.1, 0], x = k === 1 || k === 3 ? -e[0] : e[0], z = e[2] - (k > 1 ? 0.86 : 0), px = b.x + x * c + z * s - h.x, py = b.y + e[1] - 0.15 - h.y, pz = b.z - x * s + z * c - h.z, t = px * d[0] + py * d[1] + pz * d[2]; return Math.hypot(px - d[0] * t, py - d[1] * t, pz - d[2] * t); }; if (!g.out) best = off(0); for (const o of this.app.net.guests.values()) if (o.ride?.id === g.id) { const l = off(o.ride.seat); if (l < best) { best = l; id = o.id; } } return id; }
  marked(head, now) { this.hitAt = now; this.hitHead = !!head; }
  /** Hits on another player are gathered for a moment: one message for one pull of the trigger. */
  join(id, d, head, k, dir, car) { let j = this.joined.get(id); if (j && (j.car !== car || j.k !== k)) { this.tell(id, j); j = null; } if (!j) this.joined.set(id, (j = { d: 0, head: false, k, car, t: performance.now() })); j.d += d; j.head ||= head; j.dx = dir[0]; j.dz = dir[2]; }
  tell(id, j) { this.joined.delete(id); this.app.net.room?.arms?.({ hurt: id, d: r1(clamp(j.d, 0, 150)), k: j.k, dx: r2(j.dx), dz: r2(j.dz), car: j.car, head: j.head ? 1 : 0 }); }
  flush(all) { const now = performance.now(); for (const [id, j] of [...this.joined]) if (all || now - j.t >= JOIN) this.tell(id, j); }
  /** The shots everybody else should see: each one goes out once, four with a report at most. */
  event(k, x, y, z, who) { const e = [(this.n = (this.n + 1) % 1e9), k, r1(x), r1(y), r1(z)]; if (who !== undefined) e.push(who); this.queue.push(e); if (this.queue.length > BACKLOG) { const i = this.queue.findIndex((q) => q[1] !== BLAST); this.queue.splice(Math.max(0, i), 1); } }
  /** For the network: [weapon, aiming, yaw, pitch, health, events], or null when there is nothing to say. */
  report() { if (!this.able) { this.queue.length = 0; return null; } const k = this.kind, g = this.grip; if (!k && this.hp >= 100 && !this.queue.length) return null; return [k, g?.aim ? 1 : 0, r2(wrapAngle(g?.yaw || 0)), r2(g?.pitch || 0), this.dead ? 0 : Math.max(1, Math.round(this.hp)), this.queue.splice(0, 4)]; }

  // ---------------------------------------------------------------- seen and heard
  bang(k, x, y, z, mine = 0) { const w = WEAPONS[k]; if (!w) return; const [name, vol, rate] = w.sound; this.noise(name, vol, rate * rnd(0.95, 1.05), x, y, z, mine ? 1e3 : 34); }
  /** A sound from a place: softer, duller and to its side the further it is. */
  noise(name, vol, rate, x, y, z, reach) { const e = this.game.engine.camera.matrixWorld.elements, dx = x - e[12], dy = y - e[13], dz = z - e[14], d = Math.hypot(dx, dy, dz); if (d > 500) return; this.app.audio.shot(name, vol / (1 + (d / reach) ** 1.3), rate * (1 - 0.18 * clamp(d / 300, 0, 1)), d > 2 ? clamp(((dx * e[0] + dy * e[1] + dz * e[2]) / d) * 0.8, -1, 1) : 0); }
  flash(p, d, k) { const P = this.game.particles, s = 0.05 + WEAPONS[k].kick * 0.09; for (let i = 0; i < 3; i++) P.emit(p[0] + d[0] * 0.12 * i, p[1] + d[1] * 0.12 * i, p[2] + d[2] * 0.12 * i, d[0] * 2, d[1] * 2, d[2] * 2, s * (1.3 - i * 0.3), 1.2, 0.07, 0.95, 3, 1, 0, 4); P.emit(p[0] + d[0] * 0.2, p[1] + d[1] * 0.2, p[2] + d[2] * 0.2, d[0] * 1.5, 0.4, d[2] * 1.5, 0.05, 0.6, 0.45, 0.14, 0.7, 0.7, 0.7, 1); }
  /** What it does where it lands. */
  mark(h, d, loud) {
    const P = this.game.particles, r = P.rng, x = h.x - d[0] * 0.04, y = h.y - d[1] * 0.04, z = h.z - d[2] * 0.04, puff = (n, s, a, c, kind, v = 1.2) => { for (let i = 0; i < n; i++) P.emit(x, y, z, -d[0] * v + r.range(-0.7, 0.7), r.range(0.1, 1.2), -d[2] * v + r.range(-0.7, 0.7), s, s * 5, r.range(0.25, 0.6), a, c[0], c[1], c[2], kind); }; if (h.kind === 'none') return;
    if (h.kind === 'folk' || h.kind === 'guest' || h.kind === 'me') { puff(4, 0.035, 0.4, [0.3, 0.03, 0.03], 1, 0.8); if (loud) this.noise('thump', 0.25, 1.9, x, y, z, 12); } else if (h.kind === 'car') { P.sparks(x, y, z, -d[0] * 3, -d[2] * 3, 4); if (loud) this.noise('ricochet', 0.22, rnd(0.6, 0.85), x, y, z, 16); } else if (h.kind === 'ground' && y < LAKE_LEVEL + 0.1) { puff(6, 0.06, 0.3, [0.9, 0.95, 1], 0, 0.2); if (loud) this.noise('splash', 0.2, 1.8, x, y, z, 14); } else { puff(4, 0.05, 0.3, h.kind === 'ground' ? [0.45, 0.38, 0.29] : [0.62, 0.6, 0.57], 2); if (h.kind === 'wall') { P.sparks(x, y, z, -d[0] * 2, -d[2] * 2, 2); if (loud && Math.random() < 0.3) this.noise('ricochet', 0.25, rnd(0.8, 1.3), x, y, z, 18); } }
  }
  /** Everybody around hears it. */
  alarm(x, z, mine = true) { const now = performance.now(), q = mine ? 'loudAt' : 'farAt'; if (now - (this[q] || -1e9) < 250) return; this[q] = now; this.app.folk?.alarm?.(x, z, mine); }
  /** Another player's report: play what is new in it, once. */
  seen(g, q) {
    if (!Array.isArray(q) || !Array.isArray(q[5]) || !this.able) return; const L = (g.shotsSeen ||= []); for (const e of q[5].slice(0, 4)) {
      if (!Array.isArray(e) || !whole(e[0], 0, 1e9) || !(whole(e[1], 1, WEAPONS.length - 1) || e[1] === BLAST) || !num(e[2], -1e4, 1e4) || !num(e[3], -500, 2000) || !num(e[4], -1e4, 1e4) || (e[5] !== undefined && e[5] !== null && !whole(e[5], 0, 2047)) || L.includes(e[0])) continue; L.push(e[0]); if (L.length > 48) L.shift(); const [, k, x, y, z, who] = e, s = g.out ? g.foot : g.body; if (Math.hypot(x - s.x, z - s.z) > 450) continue;
      if (k === BLAST) { const now = performance.now(); g.blasts = (g.blasts || []).filter((t) => now - t < 1000); if (g.blasts.length >= 8) continue; g.blasts.push(now); const free = this.open && !g.soft; this.spared = !free; this.game.blast.boom(x, y, z, 0, 0, false, free ? g.id : '', free, false); this.spared = false; continue; } if (WEAPONS[k].melee) continue;
      const f = whole(who, 0, 2047) ? this.app.folk?.all[who] : null, P = f ? f.person : g.person; if (f && !P) continue; const at = f ? P : s, d0 = Math.atan2(x - at.x, z - at.z), m = this.muzzle(P, k, at.x, at.y - (f || g.out ? 0 : 0.35), at.z, d0), l = Math.hypot(x - m[0], y - m[1], z - m[2]) || 1, d = [(x - m[0]) / l, (y - m[1]) / l, (z - m[2]) / l]; if (P?.gun) P.gun.kick = 1; this.bang(k, ...m); this.flash(m, d, k);
      if (WEAPONS[k].blast) this.shells.push({ x: m[0], y: m[1], z: m[2], X: x, Y: y, Z: z, t: 0, last: Math.max(0.02, l / FLIGHT), mine: false }); else { const n = Math.min(3, WEAPONS[k].pellets); for (let i = 0; i < n; i++) this.trace.add(...m, x + (i ? rnd(-0.03, 0.03) * l : 0), y + (i ? rnd(-0.02, 0.02) * l : 0), z + (i ? rnd(-0.03, 0.03) * l : 0)); this.mark({ kind: 'wall', x, y, z }, d, true); } if (!f) this.alarm(m[0], m[2], false);
    }
  }
  /** A townsperson of mine fires at me. Whether it hits, and what it costs, is up to folk.js. */
  foeShot(f, hit) {
    const P = f?.person, k = f?.armed; if (!P || !WEAPONS[k] || WEAPONS[k].melee) return; const c = this.chest(), yaw = Math.atan2(c[0] - P.x, c[2] - P.z), m = this.muzzle(P, k, P.x, P.y, P.z, yaw), s = hit ? 0.12 : 0.9, to = [c[0] + rnd(-s, s), c[1] + (hit ? rnd(-0.2, 0.2) : rnd(-0.2, 0.9)), c[2] + rnd(-s, s)], l = Math.hypot(to[0] - m[0], to[1] - m[1], to[2] - m[2]) || 1, d = [(to[0] - m[0]) / l, (to[1] - m[1]) / l, (to[2] - m[2]) / l], h = hit ? { kind: 'me', x: to[0], y: to[1], z: to[2] } : this.cast([P.x, P.y + 1.45, P.z], d, 80, { not: f }); if (P.gun) P.gun.kick = 1;
    this.bang(k, ...m); this.flash(m, d, k); this.trace.add(...m, h.x, h.y, h.z); if (h.kind !== 'folk' && h.kind !== 'guest') this.mark(h, d, true); if (!hit && l < 60) this.noise('ricochet', 0.12, rnd(1.1, 1.5), c[0], c[1], c[2], 20); this.event(k, h.x, h.y, h.z, f.k);
  }

  // ---------------------------------------------------------------- cars and explosions
  /** Keep an eye on a car that was hit: it smokes, and burns once it is done for. */
  hurtCar(c) { if (!this.fires.some((q) => q.c === c)) { this.fires.push({ c, t: 0 }); if (this.fires.length > 14) this.fires.shift(); } }
  /** A car goes up, and everybody hears of it. */
  blowUp(c, by = '') { const T = this.game.traffic; T.wreck(c); const x = c.x, y = c.y + 0.6, z = c.z; this.hurtCar(c); this.shells.push({ x, y, z, X: x, Y: y, Z: z, t: 0, last: rnd(0.12, 0.4), by, mine: true, c, still: true }); }
  /** Flying rockets, and cars about to go up. */
  fly(dt) { for (const s of [...this.shells]) { const a = clamp(s.t / s.last, 0, 1); s.t += dt; const b = clamp(s.t / s.last, 0, 1); if (!s.still) this.smoke(s, a, b); if (b < 1) continue; this.shells.splice(this.shells.indexOf(s), 1); if (!s.mine) continue; const x = s.c ? s.c.x : s.X, y = s.c ? s.c.y + 0.6 : s.Y, z = s.c ? s.c.z : s.Z; if (s.h?.c && !s.h.b?.mine) { const q = this.game.traffic.wear(s.h.c, 200); if (q) this.blowUp(q, s.by); } this.event(BLAST, x, y, z); this.game.blast.boom(x, y, z, s.c?.cvx || 0, s.c?.cvz || 0, false, s.by, true, true); this.alarm(x, z); } }
  smoke(s, a, b) { const P = this.game.particles, r = P.rng, l = Math.hypot(s.X - s.x, s.Y - s.y, s.Z - s.z) * (b - a), n = Math.min(40, Math.ceil(l / 0.7)); for (let i = 0; i < n; i++) { const t = a + ((b - a) * (i + 0.5)) / n; P.emit(lerp(s.x, s.X, t), lerp(s.y, s.Y, t), lerp(s.z, s.Z, t), r.range(-0.3, 0.3), r.range(0, 0.4), r.range(-0.3, 0.3), 0.09, 0.5, r.range(0.6, 1.3), 0.3, 0.72, 0.72, 0.74, 1); } P.emit(lerp(s.x, s.X, b), lerp(s.y, s.Y, b), lerp(s.z, s.Z, b), 0, 0, 0, 0.22, 0, 0.06, 0.95, 3, 1, 0, 4); }
  burn(dt) { const G = this.game, P = G.particles, r = P.rng; this.fires = this.fires.filter((q) => { const c = q.c, on = c.gone === undefined ? c.on && !c.sunk : !c.gone; if (!on || c.life >= 100) return false; if (c.life <= 0) { q.t += dt; if (q.t > 7) return false; G.blast.flames(c.x, c.y, c.z, c.cvx || 0, c.cvz || 0, c.yaw, { length: c.len, width: c.wide * 2, height: c.tall }, dt * 0.6, true); return true; } if (c.life < 40 && r() < dt * 12) { const z = c.len * 0.36; P.emit(c.x + Math.sin(c.yaw) * z + r.range(-0.3, 0.3), c.y + 0.95, c.z + Math.cos(c.yaw) * z + r.range(-0.3, 0.3), r.range(-0.3, 0.3), r.range(0.8, 1.7), r.range(-0.3, 0.3), 0.15, 1.1, r.range(1, 2), 0.28, 0.25, 0.25, 0.26, 1); } return true; }); }
  /** Called by blast.js: what the bang does to people. Behind a wall it does much less. */
  blasted(x, y, z, reach, { by = '', own = false, hot = false, mine = false } = {}) {
    const A = this.app, W = A.walker, cost = (d) => 145 * Math.max(0, 1 - d / reach) ** 1.5, near = (X, Y, Z) => { const d = Math.hypot(X - x, Y - y, Z - z); return d >= reach ? 0 : cost(d) * (this.clear(x, y + 0.5, z, X, Y, Z) ? 1 : 0.25); };
    if (own) for (const f of [...(A.folk?.active || [])]) { const P = f.person; if (!P || this.gone(f)) continue; const n = near(P.x, P.y + 1, P.z); if (n < 3) continue; const l = Math.hypot(P.x - x, P.z - z) || 1, dx = (P.x - x) / l, dz = (P.z - z) / l; this.wound(f, n, dx, dz, BLAST); if (!this.gone(f) && !P.fall && P.base !== 'sit' && P.base !== 'table') P.hit({ x: dx * n * 0.09, y: 1 + n * 0.03, z: dz * n * 0.09 }, W.env); }
    if (this.dead || !this.able || this.spared) return; const inside = !W.on || (A.ride.on && !A.ride.on.walk); if (inside && (mine || !hot)) return; /* a crash that ends in fire costs the car, not me */ const c = this.chest(), n = near(...c) * (inside ? 0.45 : 1); if (n < 2) return; const l = Math.hypot(c[0] - x, c[2] - z) || 1, k = 1 - Math.min(1, l / reach), dx = (c[0] - x) / l, dz = (c[2] - z) / l; this.hurt(n, { by, k: BLAST, dx, dz, fling: [dx * (2 + 7 * k), dz * (2 + 7 * k), 1.6 + 2.6 * k] });
  }

  // ---------------------------------------------------------------- health
  /** A townsperson is hit by me. Health is on `f.hp`; at 0 they stay down, on every page. */
  wound(f, d, dx, dz, k = OTHER) {
    const A = this.app, P = f?.person; if (!P || !(d > 0) || this.gone(f)) return false; f.hp = (f.hp ?? 100) - d; if (f.hp > 0) { if (k > 1 && k !== OTHER) { if (!P.fall) P.flinch = { t: 0, x: dx, z: dz, s: clamp(d / 25, 0.5, 2) }; A.folk.provoke?.(f, 'shot'); } return false; }
    f.hp = 0; this.killAt = performance.now(); const n = k === BLAST ? 8 : k === 4 || k === 6 ? 4.2 : 2.6, x = P.x, y = P.y, z = P.z; if (P.fall?.up >= 0) P.fall = null; if (!P.fall) P.hit({ x: dx * n, y: k === BLAST ? 4 : 0.8, z: dz * n }, A.walker.env); if (P.fall) P.fall.stay = true; A.folk.down?.(f, 75000); if (Number.isInteger(f.k)) A.net.room?.arms?.({ down: f.k, dx: r2(clamp(dx, -1, 1)), dz: r2(clamp(dz, -1, 1)) });
    A.items?.drop?.('cash', 20 + Math.floor(Math.random() * 71), x, y, z); if (f.armed && Math.random() < 0.55) A.items?.drop?.(f.armed, WEAPONS[f.armed]?.mag || 0, x + rnd(-0.6, 0.6), y, z + rnd(-0.6, 0.6)); return true;
  }
  /** I lose health. `by`: a player's id, a townsperson, or ''. `car`: it went into the car I sit in. `fling`: how I am thrown if that was it. */
  hurt(d, { by = '', k = OTHER, dx = 0, dz = 0, head = false, car = 0, fling = null, why = '', fist = false } = {}) {
    const A = this.app, W = A.walker; if (this.dead || !this.able || !(d > 0)) return false; const id = typeof by === 'string' ? by : ''; if (car && !(A.ride.on && !A.ride.on.walk)) { this.game.blast.shot(d * (W.on ? 0.35 : 0.6), id); if (W.on) return false; }
    const a = Math.min(this.armor, d * 0.6); this.armor -= a; this.hp -= d - a; this.quiet = 0; this.painAt = performance.now(); this.painFrom = dx || dz ? Math.atan2(-dx, -dz) : null; if (this.hp > 0) { if (!fist && !fling) { if (W.on && !W.me.fall && !W.change) W.me.flinch = { t: 0, x: dx, z: dz, s: clamp(d / 25, 0.5, 2) }; this.game.rig.bump(clamp(d / 50, 0.15, 0.8)); A.audio.shot('thump', 0.35, 1.5); } if (A.vr?.on) for (const r of A.vr.rows) buzz(r.pad, 0.6, 80); return true; }
    this.die(by, k, { dx, dz, fling, why, head }); return true;
  }
  die(by = '', k = OTHER, { dx = 0, dz = 0, fling = null, why = '' } = {}) {
    if (this.dead) return; const A = this.app, W = A.walker, G = this.game, me = A.net.me, id = typeof by === 'string' && by !== me ? by : '', who = typeof by === 'object' && by ? by.name || 'Somebody' : id ? A.net.guests.get(id)?.name || 'Somebody' : ''; this.hp = 0; this.dead = true; this.deadT = 0; this.reloading = this.up = 0; this.aiming = W.aiming = false; this.joined.clear();
    this.deadBy = who ? `${who} ${why === 'car' ? 'ran you over' : k === BLAST || k === 7 ? 'blew you up' : k === 1 ? 'got you with a bat' : k >= 2 && k <= 6 ? 'shot you' : 'knocked you out'}` : why === 'fall' ? 'That was too high' : why === 'car' ? 'You were run over' : k === BLAST || k === 7 ? (typeof by === 'string' && by && by === me ? 'You blew yourself up' : 'You were blown up') : 'You are out cold'; let vx = dx * 2.6, vz = dz * 2.6, up = 0.8; if (fling) [vx, vz, up] = fling;
    if (A.ride.on) { const b = A.ride.on.walk ? null : A.ride.on.g.body; if (b) { vx += b.cvx * 0.8; vz += b.cvz * 0.8; } A.ride.drop(); } else if (!W.on) { const p = G.phys; vx += p.vx * 0.7; vz += p.vz * 0.7; if (W.getOut(true, true)) { const s = W.told?.side || 1, c = G.carState; if (W.told) W.told.t = 0.35; vx += Math.cos(c.yaw) * s * 1.8; vz -= Math.sin(c.yaw) * s * 1.8; } } A.ride.next = A.ride.ask = null; const l = Math.hypot(vx, vz); if (l > 14) { vx *= 14 / l; vz *= 14 / l; }
    W.perish(vx, vz, up); W.me.gun = null; this.grip = null; A.input.release?.(); A.net.room?.arms?.({ died: id, k }); A.net.send?.(true); this.save();
  }
  /** On my feet again, outside the pharmacy that is nearest. */
  revive(here = false) {
    const A = this.app, W = A.walker, L = this.game.world.interiors?.places || []; this.dead = false; this.hp = 100; this.armor = 0; this.quiet = 99; this.deadBy = ''; this.painAt = -1e9; this.was = true; this.cash = Math.floor(this.cash * 0.9); this.save(); if (!W.on) return; let to = null, best = 1e9; if (!here) for (const type of ['pharmacy', 'hall']) { for (const P of L) if (P.type === type) { const d = Math.hypot(P.x - W.x, P.z - W.z); if (d < best) { best = d; to = P; } } if (to) break; }
    if (!to) { W.jumpTo(W.x, W.z, W.yaw, W.y); return; } const D = to.door, s = Math.sin(D.yaw), c = Math.cos(D.yaw), out = 2.2 + Math.random() * 0.8, side = rnd(-0.8, 0.8), p = { x: D.x + s * out + c * side, y: to.y + 0.2, z: D.z + c * out - s * side }; W.clear?.(p); W.jumpTo(p.x, p.z, D.yaw, W.under(p.x, p.z, to.y + 0.6)); if (A.vr?.on) A.vr.blink = 1; A.net.send?.(true);
  }
  /** Behind the wheel, or at the menu: whatever was going on with me is over. */
  rest() { const W = this.app.walker; this.game.rig.scope = false; this.climb = 0; if (this.dead) { this.dead = false; this.hp = 100; this.armor = 0; this.deadBy = ''; } this.painAt = -1e9; this.aiming = W.aiming = false; this.up = this.reloading = 0; this.grip = null; W.me.gun = null; this.was = true; if (this.dirty) this.save(); }
  /** What the server says. */
  told(m) {
    if (!m || typeof m !== 'object') return; const N = this.app.net; if (m.t === 'hurt') { const g = N.guests.get(m.by); if (!g || !this.open || !num(m.d, 0, 150) || !whole(m.k, 1, 9)) return; const l = num(m.dx, -1.1, 1.1) && num(m.dz, -1.1, 1.1); this.hurt(m.d, { by: g.id, k: m.k, dx: l ? m.dx : 0, dz: l ? m.dz : 0, head: !!m.head, car: m.car ? 1 : 0 }); return; }
    if (m.t === 'died' && m.by && m.by === N.me && m.id !== N.me) { this.killAt = performance.now(); this.give('cash', 100); this.app.toast(`You got ${N.guests.get(m.id)?.name || 'them'}. $100`, 2); }
  }

  // ---------------------------------------------------------------- every frame
  update(dt) {
    const A = this.app, W = A.walker, G = this.game, now = performance.now(), able = this.able; this.trace.update(dt); this.fly(dt); this.burn(dt); this.flush(false); if (this.dirty && (this.dirty += dt) > 3) this.save(); this.cool -= dt; this.up = Math.max(0, this.up - dt); this.bloom = Math.max(0, this.bloom - dt * 2.6);
    if (this.dead) { this.deadT += dt; if (this.deadT > LIE || !able) this.revive(!able); } else { this.quiet += dt; if (this.quiet > HEAL_AFTER && this.hp < HEAL_TO) this.hp = Math.min(HEAL_TO, this.hp + dt * 6); }
    const k = this.kind, w = WEAPONS[k], foot = W.on && !A.ride.on, vr = !!A.vr?.on, I = A.input.arms || {}, hand = vr ? A.vr.rows.find((r) => r.side === 'right') : null, pull = !!w && this.ready && (vr ? (hand?.trigger || 0) > (this.was ? 0.35 : 0.6) : !!I.fire); this.aiming = k > 1 && foot && (vr || !!I.aim) && this.ready; W.aiming = this.aiming && !vr; W.zoom = w?.fov || 1.25; this.aimK = damp(this.aimK || 0, this.aiming ? 1 : 0, 11, dt); if (W.aiming && W.me.doing) W.stop();
    if (!w) { this.reloading = 0; this.auto = 0; } else if (this.reloading > 0 && (this.reloading -= dt) <= 0) this.loaded(); if (this.auto > 0 && (this.auto -= dt) <= 0) { this.auto = 0; this.reload(); }
    if (pull && w.melee) { if (!vr && !this.was) { A.fight.swing(3); } } else if (pull) { if (!this.was) this.dry = false; if (!this.was) this.wish = now; if (w.auto) { for (let n = 0; n < 3 && this.cool <= 0; n++) { if (!this.fire()) { this.cool = 0; break; } this.cool = Math.max(this.cool, -dt) + w.wait; } } } this.was = pull;
    if (w && !w.melee && !w.auto && this.wish && this.cool <= 0 && this.ready) { if (now - this.wish < 220) { if (this.fire()) this.cool = w.wait; } this.wish = 0; } // a click just before the next shot is ready still counts
    if (this.climb > 1e-4) { const b = this.climb * (1 - Math.exp(-7 * dt)); this.climb -= b; if (foot && !vr) G.rig.fp = clamp(G.rig.fp + b * 0.9, -1.1, 1.25); } /* the view settles again after each shot */ G.rig.scope = k === 6 && W.aiming; this.hold(k, foot, vr); this.wide = w && !w.melee ? clamp(this.spread / 0.1, 0, 1) : 0; if (!foot && this.up <= 0 && this.grip) this.grip.aim = 0; void G;
  }
  /** Tell my own body what it holds and where it points. */
  hold(k, foot, vr) {
    const W = this.app.walker, P = W.me; if (!k || W.up) { P.gun = null; this.grip = null; return; } let g = this.grip; if (!g || g.k !== k) g = this.grip = { k, aim: 0, yaw: foot ? W.yaw : this.game.carState.yaw, pitch: 0, kick: 0 }; const car = !foot, on = vr || this.raised || (car && (this.up > 0 || !!this.app.input.arms?.fire)); g.aim = on ? 1 : 0; if (on && k > 1) { const L = this.aim(45); if (L) { g.yaw = Math.atan2(L.d[0], L.d[2]); g.pitch = Math.asin(clamp(L.d[1], -1, 1)); } } else if (vr) { const L = this.aim(); if (L) { g.yaw = Math.atan2(L.d[0], L.d[2]); g.pitch = Math.asin(clamp(L.d[1], -1, 1)); } } else { g.yaw = W.on && foot ? W.yaw : this.app.ride.on ? this.app.ride.on.g.body.yaw : this.game.carState.yaw; g.pitch = 0; } P.gun = g;
  }
}
