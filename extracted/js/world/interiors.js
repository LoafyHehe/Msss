// Buildings you can walk into. Where people can stand, what they bump into and where the townspeople
// belong is known from the start; the geometry is made when somebody comes near and thrown away later.

import * as THREE from 'three';
import { roomMaterial, paneMaterial, openTo } from './static.js';
import { Builder } from './builder.js';
import { SIGN as R } from '../render/atlas.js';
import { Room } from './furniture.js';
import { SHOPS, L, shop, house, market, gas, hall } from './layouts.js';
import { clamp, damp } from '../util.js';

const RANGE = 36, KEEP = 95, CELL = 32, STEP = 0.55; // metres: rooms are seen up to RANGE, kept up to KEEP
const PLAN = { shop: (r, P) => shop(r, P, P.type), house, market, gas, hall }, FLOOR = { shop: 0.03, house: 0.432, market: 0.03, gas: 0.03, hall: 0.912 };
const STREETS = ['Main Street', 'Alder Street', 'Mill Road', 'Court Street'];

export class Interiors {
  constructor(shells, outside) {
    this.group = new THREE.Group(); this.mat = roomMaterial(); this.glass = paneMaterial(); this.outside = outside; this.range = RANGE; this.open = 0; this.eye = null; this.speed = 0; this.job = null; this.grid = new Map(); const count = {};
    this.places = shells.map((s, id) => {
      const k = s.kind, P = { id, kind: k, shell: s.shell, x: s.x, z: s.z, y: s.y, yaw: s.yaw, c: Math.cos(s.yaw), s: Math.sin(s.yaw), base: FLOOR[k], floor: s.y + FLOOR[k], type: k === 'shop' ? SHOPS[s.shell.k % 18][0] : k === 'house' ? 'living' : k === 'market' ? 'grocer' : k === 'gas' ? 'gas' : 'hall', name: k === 'shop' ? SHOPS[s.shell.k % 18][1] : k === 'market' ? 'Greenway Market' : k === 'gas' ? 'Fennec' : k === 'hall' ? 'Town Hall' : `${2 + 2 * (count[s.yaw] = (count[s.yaw] || 0) + 1)} ${STREETS[Math.abs(Math.round(s.yaw * 2 + s.z)) % 4]}`, mesh: null, leaves: null };
      const r = this.plan(P, false), o = P.out; P.solids = r.solids.filter((q) => !q.ghost); P.box = o.box; const [dx, dz] = this.world(P, ...o.door); P.door = { x: dx, z: dz, yaw: s.yaw }; P.spots = r.spots.map((q) => { const [x, z] = this.world(P, q.x, q.z), t = { x, y: P.floor, z, yaw: q.yaw + s.yaw, pose: q.pose }; if (q.pose === 'sit') t.seat = q.seat || 0.45; return t; });
      const spot = (q) => { const [x, z] = this.world(P, q.x, q.z); return { x, y: P.y + q.y, z, yaw: q.yaw + P.yaw }; }; P.loot = r.loots.slice(0, 8).map((q, i) => ({ key: P.id * 8 + i, ...spot(q), bed: q.bed })); P.sale = r.sales.map((q) => ({ ...spot(q), tilt: q.tilt, what: q.what })); // what can be found and bought: items.js
      P.decks = [[o.box.x0 - 0.3, o.box.x1 + 0.3, o.box.z0 - 0.3, o.box.z1 + 0.04, P.base], ...(o.porch || [])]; let R2 = 0; for (const q of [...P.solids, ...P.decks.map((d) => ({ x0: d[0], x1: d[1], z0: d[2], z1: d[3] }))]) for (const x of [q.x0, q.x1]) for (const z of [q.z0, q.z1]) R2 = Math.max(R2, Math.hypot(x, z)); P.r = R2; P.sides = o.doors.map(() => 0);
      for (let i = Math.floor((P.x - R2 - 1) / CELL); i <= Math.floor((P.x + R2 + 1) / CELL); i++) for (let j = Math.floor((P.z - R2 - 1) / CELL); j <= Math.floor((P.z + R2 + 1) / CELL); j++) { const key = i * 4096 + j; if (!this.grid.has(key)) this.grid.set(key, []); this.grid.get(key).push(P); }
      return P;
    });
  }
  plan(P, real) { const r = new Room(P, 7919 + P.id * 104729, real); r.put(0, 0, 0, () => { P.out = PLAN[P.kind](r, P); }, P.base); return r; }
  world(P, x, z) { return [P.x + x * P.c + z * P.s, P.z - x * P.s + z * P.c]; }
  local(P, x, z) { const a = x - P.x, b = z - P.z; return [a * P.c - b * P.s, a * P.s + b * P.c]; }
  near(x, z) { return this.grid.get(Math.floor(x / CELL) * 4096 + Math.floor(z / CELL)) || []; }

  /** The building that contains this point, or null. */
  inside(x, z, y = null) { for (const P of this.near(x, z)) { const [a, b] = this.local(P, x, z), B = P.box; if (a > B.x0 - 0.05 && a < B.x1 + 0.05 && b > B.z0 - 0.05 && b < B.z1 && (y === null || (y > P.floor - 1 && y < P.floor + 4))) return P; } return null; }
  /** Height of a floor, porch or step that somebody at height y can stand on here, or null. */
  floor(x, z, y = 1e3) { let best = null; for (const P of this.near(x, z)) { if (Math.abs(P.y - y) > 4 && y < 1e3) continue; const [a, b] = this.local(P, x, z); for (const d of P.decks) { const h = P.y + d[4]; if (a >= d[0] && a <= d[1] && b >= d[2] && b <= d[3] && h <= y + STEP && (best === null || h > best)) best = h; } } return best; }
  /** Move a walker of radius r out of walls and furniture. */
  push(p, r) {
    let hit = false; for (let pass = 0; pass < 2; pass++) { let again = false; for (const P of this.near(p.x, p.z)) {
      if (p.y < P.y - 1.5 || p.y > P.y + 3.2) continue; let [a, b] = this.local(P, p.x, p.z), moved = false;
      for (const s of P.solids) { if (a + r <= s.x0 || a - r >= s.x1 || b + r <= s.z0 || b - r >= s.z1) continue; const qx = clamp(a, s.x0, s.x1), qz = clamp(b, s.z0, s.z1); let ex = a - qx, ez = b - qz, d = ex * ex + ez * ez; if (d >= r * r) continue; if (d > 1e-9) { d = Math.sqrt(d); a = qx + (ex / d) * r; b = qz + (ez / d) * r; } else { const m = [a - s.x0, s.x1 - a, b - s.z0, s.z1 - b], k = m.indexOf(Math.min(...m)); if (k === 0) a = s.x0 - r; else if (k === 1) a = s.x1 + r; else if (k === 2) b = s.z0 - r; else b = s.z1 + r; } moved = true; }
      if (moved) { [p.x, p.z] = this.world(P, a, b); hit = again = true; }
    } if (!again) break; }
    return hit;
  }

  update(dt, eye, bodies = []) {
    const e = this.eye; if (e) { const v = Math.hypot(eye.x - e.x, eye.z - e.z) / Math.max(dt, 1e-3); this.speed = v > 90 ? 0 : damp(this.speed, v, 4, dt); } this.eye = { x: eye.x, z: eye.z };
    const want = this.speed < 11 ? this.range : this.speed < 15 ? Math.min(this.open, this.range) : 0; let limit = want, todo = null, best = 1e9;
    for (const P of this.places) {
      const [a, b] = this.local(P, eye.x, eye.z), B = P.box, dx = Math.max(B.x0 - a, 0, a - B.x1), dz = Math.max(B.z0 - b, 0, b - B.z1), d = Math.hypot(dx, dz), seen = P.kind === 'house' || b > B.z0; P.dist = d;
      if (!P.mesh) { if (seen && d < this.range + 16) { if (d < best) { best = d; todo = P; } } continue; } if (d > KEEP) { this.drop(P); continue; }
      const show = seen && d < this.range + 1 && (this.open > 1 || d < 0.5); P.mesh.visible = show; if (P.pane) P.pane.visible = show; P.mesh.renderOrder = d < 0.01 ? -1 : 2; this.doors(P, dt, show, bodies);
    }
    if (todo) limit = Math.min(limit, best - 2); if (this.job) this.work(best < 3 ? 8 : 2.5); else if (todo && (this.speed < 11 || best < 1)) this.job = { P: todo, it: this.build(todo) }; // one at a time and a little every frame, so that it never stops the picture
    this.open = limit < this.open ? Math.max(limit, this.open - (limit < 0 ? 1e3 : 70 * dt)) : Math.min(limit, this.open + 45 * dt); openTo.value.x = this.open > 0.5 ? this.open : -9;
  }
  /** Teleported or loading: build everything around at once. */
  ready(eye) { for (let i = 0; i < 40; i++) { let best = null, d0 = this.range + 6; for (const P of this.places) { if (P.mesh) continue; const [a, b] = this.local(P, eye.x, eye.z), B = P.box, d = Math.hypot(Math.max(B.x0 - a, 0, a - B.x1), Math.max(B.z0 - b, 0, b - B.z1)); if (d < d0) { d0 = d; best = P; } } if (!best) return; this.make(best); } }
  make(P) { if (this.job?.P === P) this.job = null; const it = this.build(P); while (!it.next().done); }
  work(ms) { const t = performance.now(); do { if (this.job.it.next().done) { this.job = null; return; } } while (performance.now() - t < ms); }
  *build(P) {
    const r = this.plan(P, true); yield; const g = yield* r.light(), m = new THREE.Mesh(g, this.mat); m.matrixAutoUpdate = false; m.updateMatrixWorld(); m.visible = false; m.renderOrder = 2; P.mesh = m; this.group.add(m); const w = r.windows.filter((q) => q.hw); P.pane = w.length ? new THREE.Mesh(this.panes(P, w), this.glass) : null; if (P.pane) { P.pane.visible = false; P.pane.renderOrder = 3; this.group.add(P.pane); }
    P.leaves = P.out.doors.flatMap((d, i) => (d.kind === 'slide' ? [-1, 1] : [d.dir]).map((k) => { const g = leaf(d, k), q = new THREE.Mesh(g, this.outside); q.visible = false; q.renderOrder = 1; q.userData = { d, i, k }; this.group.add(q); return q; }));
  }
  panes(P, list) {
    const pos = [], nor = [], idx = []; for (const w of list) { const x = w.x - w.nx * w.t, z = w.z - w.nz * w.t, n = pos.length / 3; for (const [k, y] of [[-1, w.y0], [1, w.y0], [1, w.y1], [-1, w.y1]]) { const [a, b] = this.world(P, x + k * w.nz * w.hw, z - k * w.nx * w.hw); pos.push(a, P.y + y, b); nor.push(w.nx * P.c + w.nz * P.s, 0, -w.nx * P.s + w.nz * P.c); } idx.push(n, n + 1, n + 2, n, n + 2, n + 3); }
    const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute(pos, 3)); g.setAttribute('normal', new THREE.Float32BufferAttribute(nor, 3)); g.setIndex(idx); return g;
  }
  drop(P) { this.group.remove(P.mesh); P.mesh.geometry.dispose(); P.mesh = null; if (P.pane) { this.group.remove(P.pane); P.pane.geometry.dispose(); P.pane = null; } for (const q of P.leaves) { this.group.remove(q); q.geometry.dispose(); } P.leaves = null; }
  doors(P, dt, show, bodies) {
    const near = P.dist < 30 && bodies.some((b) => Math.abs(b.y - P.floor) < 2.5 && (b.x - P.door.x) ** 2 + (b.z - P.door.z) ** 2 < (P.kind === 'market' || P.kind === 'gas' ? 12 : 5.3)); for (const q of P.leaves) {
      q.visible = show; const { d, i, k } = q.userData; if (q === P.leaves[0] || P.out.doors.length > 1) P.sides[i] = damp(P.sides[i], near ? 1 : 0, near ? 7 : 3.5, dt); const t = P.sides[i]; if (!show && q.userData.set) continue; q.userData.set = true;
      if (d.kind === 'slide') { const [x, z] = this.world(P, d.x + k * t * (d.w / 2) * 0.94, d.z); q.position.set(x, P.y + P.base - 0.01, z); q.rotation.y = P.yaw; } else { const [x, z] = this.world(P, d.x, d.z); q.position.set(x, P.y + P.base - 0.01, z); q.rotation.y = P.yaw + k * t * 1.62; }
    }
  }
}
/** A door leaf with its hinge at the origin, running along +x or -x. */
function leaf(d, k) {
  const b = new Builder(), slide = d.kind === 'slide', w = slide ? d.w / 2 : d.w, x0 = k > 0 ? 0 : -w, x1 = k > 0 ? w : 0, h = d.h; b.paint(d.col);
  if (d.kind === 'wood') { b.box(x0 + 0.002, 0.01, -0.045, x1 - 0.002, h, 0, L.plain, 'Zz'); b.picture([x0 + 0.002, 0.01, 0], [x1 - 0.002, 0.01, 0], [x1 - 0.002, h, 0], [x0 + 0.002, h, 0], R.door); b.picture([x1 - 0.002, 0.01, -0.045], [x0 + 0.002, 0.01, -0.045], [x0 + 0.002, h, -0.045], [x1 - 0.002, h, -0.045], R.door); }
  else { const f = slide ? 0.05 : 0.1, t = 0.045; b.box(x0 + 0.01, 0.01, -t, x0 + f, h, 0, L.plain, ''); b.box(x1 - f, 0.01, -t, x1 - 0.01, h, 0, L.plain, ''); b.box(x0 + f, h - f, -t, x1 - f, h, 0, L.plain, ''); b.box(x0 + f, 0.01, -t, x1 - f, slide ? 0.1 : 0.32, 0, L.plain, ''); if (!slide) b.box(x0 + f, 0.98, -t * 0.8, x1 - f, 1.03, -t * 0.2, L.plain, ''); }
  if (!slide) { const x = k > 0 ? x1 - 0.09 : x0 + 0.09; b.paint('#c9a24a'); for (const s of [1, -1]) { const z = s > 0 ? 0 : -0.045; b.box(x - 0.012, 0.98, Math.min(z, z + s * 0.05), x + 0.012, 1.0 + (d.kind === 'glass' ? 0.3 : 0.03), Math.max(z, z + s * 0.05), L.metal, ''); } }
  return b.geometry();
}
