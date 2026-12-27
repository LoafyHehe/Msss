// Crumples the player's car. Each hit pushes nearby vertices inwards, bends their normals to match
// and marks them, so the shaders can show bare metal, scratches and cracked glass.

import * as THREE from 'three';
import { clamp } from '../util.js';

const LIMIT = 0.40; // how far any point can move, metres

export class Damage {
  constructor() { this.parts = []; this.total = 0; this.front = 0; this.lamps = [1, 1, 1, 1]; this.queue = []; this.scuffT = 0; }
  /** Take over the meshes of a car, giving each its own copy of the vertices. */
  attach(meshes) {
    this.detach(); this.parts = meshes.map((group) => {
      const src = group[0].geometry, g = new THREE.BufferGeometry(); for (const n in src.attributes) { const a = src.attributes[n], own = n === 'position' || n === 'normal' || n === 'aM'; g.setAttribute(n, own ? new THREE.BufferAttribute(a.array.slice(), a.itemSize, a.normalized).setUsage(THREE.DynamicDrawUsage) : a); }
      g.setIndex(src.index); g.boundingSphere = src.boundingSphere; if (g.attributes.aM) { const m = g.attributes.aM.array; for (let i = 3; i < m.length; i += 4) m[i] = 0; } for (const m of group) m.geometry = g; return { g, src, group };
    }); this.reset(false);
  }
  detach() { for (const p of this.parts) p.g.dispose(); this.parts = []; }
  reset(copy = true) {
    this.total = this.front = 0; this.lamps.fill(1); this.queue.length = 0; if (!copy) return;
    for (const p of this.parts) for (const n of ['position', 'normal', 'aM']) { const a = p.g.attributes[n]; if (!a) continue; a.array.set(p.src.attributes[n].array); if (n === 'aM') for (let i = 3; i < a.array.length; i += 4) a.array[i] = 0; a.needsUpdate = true; }
  }
  /** Remember a hit in car space: where, which way it pushes, how hard (change of speed, m/s), how wide. */
  add(x, y, z, nx, nz, hard, size) { if (this.queue.length < 6) this.queue.push([x, y, z, nx, nz, hard, size]); }
  /** Apply at most one hit per frame. Returns true if the shape changed. */
  flush() {
    const q = this.queue.shift(); if (!q || !this.parts.length) return false; const [x, y, z, nx, nz, hard, size] = q, scuff = hard < 0.8, deep = scuff ? 0 : clamp(0.03 + (hard - 0.8) * 0.034, 0.03, 0.34), R = scuff ? 0.34 : size * (0.75 + Math.min(1, hard / 14) * 0.75), R2 = R * R, mark = scuff ? 60 : 100 + hard * 18;
    this.total += scuff ? 0.02 : hard; if (z > 1.2 && !scuff) this.front += hard; const seed = (x * 7.3 + z * 3.1 + this.total) % 6.28;
    // Depth of the dent at a point: a smooth bowl, broken up into folds.
    const depth = (px, py, pz) => { const dx = px - x, dy = (py - y) * 0.72, dz = pz - z, k = 1 - (dx * dx + dy * dy + dz * dz) / R2; if (k <= 0) return 0; const f = Math.sin(px * 15 + py * 9 + seed) * Math.sin(pz * 13 - py * 17 + seed * 2) + 0.5 * Math.sin(px * 31 - pz * 27 + py * 23); return deep * k * k * (0.86 + 0.42 * f); };
    for (const { g, src } of this.parts) {
      const P = g.attributes.position, N = g.attributes.normal, M = g.attributes.aM, p = P.array, o = src.attributes.position.array, n = N.array, ns = N.itemSize, unit = N.normalized ? 127 : 1; let touched = false;
      for (let i = 0, a = 0, b = 0, m = 3; a < p.length; i++, a += 3, b += ns, m += 4) {
        const dx = p[a] - x, dz = p[a + 2] - z; if (dx > R || dx < -R || dz > R || dz < -R) continue; const dy = (p[a + 1] - y) * 0.72, k = 1 - (dx * dx + dy * dy + dz * dz) / R2; if (k <= 0) continue; touched = true;
        if (M) M.array[m] = Math.min(255, M.array[m] + mark * k * (0.5 + 0.5 * k)); if (scuff) continue;
        const px = p[a], py = p[a + 1], pz = p[a + 2], h = depth(px, py, pz), e = 0.012, gx = (depth(px + e, py, pz) - h) / e, gy = (depth(px, py + e, pz) - h) / e, gz = (depth(px, py, pz + e) - h) / e;
        let qx = px + nx * h, qz = pz + nz * h; const mx = qx - o[a], mz = qz - o[a + 2], len = Math.hypot(mx, mz); if (len > LIMIT) { qx = o[a] + (mx / len) * LIMIT; qz = o[a + 2] + (mz / len) * LIMIT; } p[a] = qx; p[a + 1] = py - h * 0.12; p[a + 2] = qz;
        let vx = n[b] / unit, vy = n[b + 1] / unit, vz = n[b + 2] / unit; const dot = (vx * nx + vz * nz) / Math.max(0.35, 1 + gx * nx + gz * nz); vx -= gx * dot; vy -= gy * dot; vz -= gz * dot; const l = Math.hypot(vx, vy, vz) || 1; n[b] = (vx / l) * unit; n[b + 1] = (vy / l) * unit; n[b + 2] = (vz / l) * unit;
      }
      if (touched) { if (M) M.needsUpdate = true; if (!scuff) { P.needsUpdate = true; N.needsUpdate = true; } }
    }
    if (hard > 4 && Math.abs(z) > 1.4) { const side = z > 0 ? 0 : 2; if (x > -0.25) this.lamps[side] = 0; if (x < 0.25) this.lamps[side + 1] = 0; } return true;
  }
}
