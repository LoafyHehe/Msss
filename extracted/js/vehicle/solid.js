// The shape of a car as flying mud feels it. The outline is read from the car's own mesh: for every
// spot seen from above, the height where metal or glass starts and where it ends.

import * as THREE from 'three';
import { clamp } from '../util.js';

const CELL = 0.05, STEP = 0.04;

/** Lowest and highest surface over a fine grid, in car space (x left, y up, z ahead). */
export class CarShape {
  constructor(geometry, meta) {
    geometry.computeBoundingBox(); const b = geometry.boundingBox, p = geometry.attributes.position.array, id = geometry.index.array; this.x0 = b.min.x - CELL; this.z0 = b.min.z - CELL; this.w = Math.ceil((b.max.x - this.x0) / CELL) + 2; this.h = Math.ceil((b.max.z - this.z0) / CELL) + 2; this.top = b.max.y; this.reach = Math.hypot(Math.max(-b.min.x, b.max.x), Math.max(-b.min.z, b.max.z)) + 0.2; this.meta = meta;
    const lo = (this.lo = new Float32Array(this.w * this.h).fill(9)), hi = (this.hi = new Float32Array(this.w * this.h).fill(-9));
    for (let t = 0; t < id.length; t += 3) { // cover each triangle with points closer together than the grid
      const a = id[t] * 3, c = id[t + 1] * 3, d = id[t + 2] * 3, ux = p[c] - p[a], uy = p[c + 1] - p[a + 1], uz = p[c + 2] - p[a + 2], vx = p[d] - p[a], vy = p[d + 1] - p[a + 1], vz = p[d + 2] - p[a + 2], n = Math.ceil(Math.max(Math.hypot(ux, uz), Math.hypot(vx, vz), Math.hypot(ux - vx, uz - vz)) / (CELL * 0.5)) || 1;
      for (let i = 0; i <= n; i++) for (let j = 0; j <= n - i; j++) { const f = i / n, g = j / n, k = this.cell(p[a] + ux * f + vx * g, p[a + 2] + uz * f + vz * g), y = p[a + 1] + uy * f + vy * g; if (y < lo[k]) lo[k] = y; if (y > hi[k]) hi[k] = y; }
    }
  }
  cell(x, z) { return clamp(Math.floor((z - this.z0) / CELL), 0, this.h - 1) * this.w + clamp(Math.floor((x - this.x0) / CELL), 0, this.w - 1); }
  body(x, y, z, r) { const k = this.cell(x, z); return y > this.lo[k] - r && y < this.hi[k] + r; }
  wheel(x, y, z, r) { const M = this.meta; return Math.abs(Math.abs(x) - M.track) < M.tw / 2 + r && Math.min(Math.hypot(z - M.axF, y - M.R), Math.hypot(z - M.axR, y - M.R)) < M.R + r; }
  inside(x, y, z, r, wheels) { return y < this.top + r && (this.body(x, y, z, r) || (wheels && this.wheel(x, y, z, r))); }
  /** Which way the surface under or beside a point faces, from the slope of the roof line. */
  slope(x, z, out) { const s = 2 * CELL, h = (X, Z) => Math.max(this.hi[this.cell(X, Z)], 0), g = (a, b) => clamp((a - b) / (2 * s), -2.5, 2.5); out.set(g(h(x - s, z), h(x + s, z)), 1, g(h(x, z - s), h(x, z + s))).normalize(); }
}

const _q = new THREE.Quaternion(), _a = new THREE.Vector3(), _b = new THREE.Vector3(), _d = new THREE.Vector3(), _n = new THREE.Vector3(), _v = new THREE.Vector3(), _w = new THREE.Vector3(), _s = new THREE.Vector3(), UP = new THREE.Vector3(0, 1, 0);

/** One car that things can bounce off, with its pose in this frame and the one before. */
export class SolidCar {
  constructor() { this.shape = null; this.owner = null; this.pos = new THREE.Vector3(); this.rot = new THREE.Quaternion(); this.pos0 = new THREE.Vector3(); this.rot0 = new THREE.Quaternion(); this.fresh = true; }
  place(shape, owner, x, y, z, rotation, yaw) {
    const same = this.owner === owner && this.shape === shape; if (same) { this.pos0.copy(this.pos); this.rot0.copy(this.rot); } this.shape = shape; this.owner = owner; this.pos.set(x, y, z); if (rotation) this.rot.copy(rotation); else this.rot.setFromAxisAngle(UP, yaw);
    if (!same || this.pos0.distanceToSquared(this.pos) > 25) { this.pos0.copy(this.pos); this.rot0.copy(this.rot); }
  }
  local(out, x, y, z, before) { return out.set(x, y, z).sub(before ? this.pos0 : this.pos).applyQuaternion(_q.copy(before ? this.rot0 : this.rot).invert()); }
  near(x, z) { const r = this.shape.reach + 0.6, dx = x - this.pos.x, dz = z - this.pos.z; return dx * dx + dz * dz < r * r; }
  /**
   * Follow a lump from where it was to where it wants to be, as seen from the car. If the bodywork is
   * in the way it stops there and rebounds. P and V are flat arrays; returns true on contact.
   */
  bounce(P, o, V, v, x0, y0, z0, r, dt, wheels, spring) {
    const S = this.shape; this.local(_a, x0, y0, z0, true); this.local(_b, P[o], P[o + 1], P[o + 2], false); if (Math.min(_a.y, _b.y) > S.top + r) return false; let hit = false;
    if (S.inside(_a.x, _a.y, _a.z, r, wheels)) { this.free(_a, r, wheels, _n); hit = true; } else {
      _d.subVectors(_b, _a); const n = Math.ceil(_d.length() / STEP) || 1; _d.divideScalar(n);
      for (let i = 0; i < n; i++) {
        const x = _a.x + _d.x, y = _a.y + _d.y, z = _a.z + _d.z; if (!S.inside(x, y, z, r, wheels)) { _a.set(x, y, z); continue; }
        hit = true; const k = S.cell(x, z), over = S.hi[k] + r - _a.y; if (S.body(x, y, z, r) && (over <= 0 || (over < 0.16 && _a.y > S.lo[k] + 0.1))) S.slope(x, z, _n); // onto the bonnet, glass or roof
        else if (S.inside(_a.x, y, _a.z, r, wheels) && _d.y > 0) _n.set(0, -1, 0); // up into an arch or the floor
        else { const sx = S.inside(x, _a.y, _a.z, r, wheels), sz = S.inside(_a.x, _a.y, z, r, wheels); _n.set(sx || !sz ? -Math.sign(_d.x) : 0, 0, sz || !sx ? -Math.sign(_d.z) : 0); if (_n.lengthSq() < 0.5) _n.set(0, -Math.sign(_d.y) || 1, 0); _n.normalize(); }
        break;
      }
    }
    if (!hit) return false;
    // Speed against the panel it met, which is moving too.
    _w.copy(_a).applyQuaternion(this.rot).add(this.pos); _s.copy(_a).applyQuaternion(this.rot0).add(this.pos0).sub(_w).multiplyScalar(-1 / Math.max(dt, 1e-3)); _n.applyQuaternion(this.rot);
    _v.set(V[v], V[v + 1], V[v + 2]).sub(_s); const into = _v.dot(_n); _v.addScaledVector(_n, -into).multiplyScalar(0.80); _v.addScaledVector(_n, into < 0 ? -into * spring + 0.15 : Math.max(into, 0.3)); _v.add(_s);
    P[o] = _w.x; P[o + 1] = _w.y; P[o + 2] = _w.z; V[v] = _v.x; V[v + 1] = _v.y; V[v + 2] = _v.z; return true;
  }
  /** Is this point inside the bodywork right now? */
  holds(x, y, z) { this.local(_a, x, y, z, false); return this.shape.body(_a.x, _a.y, _a.z, 0); }
  /** Shortest way out for a point that is already inside: up, down, or to a side. */
  free(p, r, wheels, n) {
    const S = this.shape; let best = 9, bx = 0, by = 0, bz = 0; for (const [x, y, z] of WAYS) for (let d = STEP; d < Math.min(best, 3.2); d += STEP) if (!S.inside(p.x + x * d, p.y + y * d, p.z + z * d, r, wheels)) { best = d; bx = x; by = y; bz = z; break; }
    if (best < 9) { p.x += bx * best; p.y += by * best; p.z += bz * best; } n.set(bx, by, bz);
  }
  /** Keep soft things such as dust outside: moves a point out of the body and gives it the car's way round. */
  push(d, o) {
    if (!this.near(d[o], d[o + 2])) return; this.local(_a, d[o], d[o + 1], d[o + 2], false); const r = 0.05; if (!this.shape.inside(_a.x, _a.y, _a.z, r, false)) return; this.free(_a, r, false, _n); _w.copy(_a).applyQuaternion(this.rot).add(this.pos); _n.applyQuaternion(this.rot); d[o] = _w.x; d[o + 1] = _w.y; d[o + 2] = _w.z; const k = d[o + 3] * _n.x + d[o + 4] * _n.y + d[o + 5] * _n.z; if (k < 0) { d[o + 3] -= _n.x * k; d[o + 4] -= _n.y * k; d[o + 5] -= _n.z * k; }
  }
}
const WAYS = [[0, 1, 0], [0, -1, 0], [1, 0, 0], [-1, 0, 0], [0, 0, -1], [0, 0, 1]];

/** The player's car and the few others close enough to be hit by its mud. */
export class SolidCars {
  constructor(library, models) { this.lib = library; this.models = models; this.shapes = new Map(); this.pool = Array.from({ length: 5 }, () => new SolidCar()); this.list = []; this.found = []; }
  shape(model) { let s = this.shapes.get(model); if (!s) this.shapes.set(model, (s = new CarShape(this.lib.geometry(`${model}.lod1`), this.lib.meta[model]))); return s; }
  update(root, model, traffic) {
    this.list.length = this.found.length = 0; this.pool[0].place(this.shape(model), root, root.position.x, root.position.y, root.position.z, root.quaternion); this.list.push(this.pool[0]);
    for (const set of [traffic.cars, traffic.loose, traffic.parked, traffic.guests]) for (const c of set) { if (c.gone || c.on === false) continue; const dx = c.x - root.position.x, dz = c.z - root.position.z; if (dx * dx + dz * dz < 400 && this.found.length < 12) this.found.push(c); }
    // A car keeps its slot from frame to frame, so its movement is known.
    const free = []; for (let i = 1; i < this.pool.length; i++) if (!this.found.includes(this.pool[i].owner)) free.push(this.pool[i]);
    for (const c of this.found) { const s = this.pool.find((q) => q.owner === c) || free.pop(); if (!s) break; s.place(this.shape(this.models[c.model]), c, c.x, c.y, c.z, null, c.yaw); this.list.push(s); } return this.list;
  }
}
