// A few stunt ramps, far apart, in open ground beside the roads. Everyone has the same ones.
// The deck is one more height in Ground.sample; the back and the sides are solid.

import * as THREE from 'three';
import { Builder } from './builder.js';
import { WORLD } from './network.js';
import { CELL } from './terrain.js';
import { LAYER as L } from '../render/textures.js';
import { castShadow } from '../render/shadows.js';
import { G } from '../render/shaders.js';
import { clamp } from '../util.js';

/** x, z: middle of the foot; yaw: the way you drive up. Each has 45 m of clear, level run-up and 70 m to land on. */
export const RAMPS = [
  { x: 158.9, z: -608.6, yaw: 5.007, len: 14, wide: 5.6, high: 2.5 },
  { x: -408.4, z: -700.3, yaw: 4.803, len: 11, wide: 5.0, high: 1.8 },
  { x: -1177.6, z: 115.5, yaw: 2.942, len: 13, wide: 5.2, high: 2.2 },
  { x: 766.5, z: -787.8, yaw: 4.66, len: 14, wide: 5.6, high: 2.4 },
  { x: -617.3, z: 337.9, yaw: 3.136, len: 10, wide: 4.8, high: 1.5 },
  { x: -131.9, z: 603, yaw: 0.973, len: 9.5, wide: 4.8, high: 1.4 },
  { x: -1102.8, z: -510.9, yaw: 2.579, len: 12, wide: 5.0, high: 2.0 },
];
const FOOT = 0.45, REACH = 0.35; // share of the length that is curved; how far above a wheel's hub the deck still counts
const YELLOW = [0.86, 0.52, 0.03], BLACK = [0.03, 0.03, 0.032], STEEL = [0.20, 0.23, 0.25], WHITE = [0.86, 0.86, 0.82];

class Ramp {
  constructor(o, terrain) {
    Object.assign(this, o); this.s = Math.sin(o.yaw); this.c = Math.cos(o.yaw); this.half = o.wide / 2; this.r2 = o.len ** 2 + this.half ** 2 + 0.1; this.terrain = terrain;
    this.y = terrain.heightAt(o.x, o.z) + 0.015; this.lean = clamp((this.land(o.len, 0) - this.y) / o.len, -0.05, 0.05); this.b = o.len * FOOT; this.k = o.high / (o.len - this.b / 2); // slope of the straight part
  }
  at(u, v) { return [this.x + this.s * u + this.c * v, this.z + this.c * u - this.s * v]; }
  land(u, v) { const p = this.at(u, v); return this.terrain.heightAt(p[0], p[1]); }
  /** Height of the deck `u` metres from its foot. */
  top(u) { return this.y + this.lean * u + this.k * (u < this.b ? (u * u) / (2 * this.b) : u - this.b / 2); }
  /** Height at a place, or null when it is not on the ramp. */
  over(x, z) { const dx = x - this.x, dz = z - this.z; if (dx * dx + dz * dz > this.r2) return null; const u = dx * this.s + dz * this.c; return u < 0 || u > this.len || Math.abs(dx * this.c - dz * this.s) > this.half ? null : this.top(u); }
  /** Is this car driving over it, rather than into it? */
  carries(car) {
    const h = car.spec.wheelbase / 2, low = car.y - car.spec.com[0] * car.uy; for (const k of [0, h, -h]) { const y = this.over(car.x + car.fx * k, car.z + car.fz_ * k); if (y !== null && low + car.fy * k > y - 0.5) return true; }
    const dx = car.x - this.x, dz = car.z - this.z, u = dx * this.s + dz * this.c; return low > this.top(clamp(u, 0, this.len)) - 0.35;
  }
}

export class Ramps {
  constructor(W) {
    this.list = RAMPS.map((o) => new Ramp(o, W.terrain)); W.ground.ramps = this; const S = W.static, depth = S.items[0].shadow.material;
    for (const r of this.list) {
      this.solid(r, W.colliders); this.clearing(r, W.terrain); const b = new Builder(); b.at(r.x, 0, r.z, r.yaw); build(b, r); const g = b.geometry(), m = new THREE.Mesh(g, S.mats.base); m.matrixAutoUpdate = false; m.updateMatrixWorld(); S.group.add(m); S.items.push({ mesh: m, shadow: castShadow(m, depth), kind: 'base', c: g.boundingSphere.center, r: g.boundingSphere.radius });
    }
    if (G.uControl.value) G.uControl.value.needsUpdate = true;
  }
  /** Called by Ground.sample with the height found so far. */
  raise(x, z, yRef, out) { for (let i = 0; i < this.list.length; i++) { const r = this.list[i], dx = x - r.x, dz = z - r.z; if (dx * dx + dz * dz > r.r2) continue; const y = r.over(x, z); if (y === null || y <= out.y || y > yRef + REACH) return; out.y = y; out.surf = 0; out.road = null; return; } }
  solid(r, C) {
    let u = 0; while (r.top(u) - r.land(u, 0) < 0.35) u += 0.1; const box = (a, b, y1, opt) => { const p = r.at((a + b) / 2, 0); C.addBox(p[0], p[1], r.half, (b - a) / 2, r.yaw, r.y - 1.5, y1, opt); };
    // Cars: one block, let go by whoever is on the deck. A deep overlap is eased out, not jumped.
    box(u, r.len, r.top(r.len), { bounce: 0.1, rub: 0.3, walkIn: true, onHit: (car) => { if (r.carries(car)) return true; if (C.out.pen > 0.3) C.out.pen = 0.05; return false; } });
    // People and the camera: steps that stay just under the deck, so one can walk up it.
    for (let a = u; a < r.len - 0.05; a += 1) box(a, Math.min(a + 1, r.len), r.top(a) - 0.03, { onHit: () => true });
    const s = r.at(-16, -(r.half + 2.4)); C.addPole(s[0], s[1], 0.05, r.land(-16, -(r.half + 2.4)) - 1, r.land(-16, -(r.half + 2.4)) + 2.2, {});
  }
  /** Worn ground at the foot and under the deck; no cows on the run-up. */
  clearing(r, T) {
    const A = T.control; if (!A) return; const seen = new Set(); for (let u = -48; u < 88; u += 1.2) for (let v = -7; v <= 7; v += 1.2) {
      const p = r.at(u, v), i = Math.round((p[0] - WORLD.x0) / CELL), j = Math.round((p[1] - WORLD.z0) / CELL), o = (j * T.w + i) * 4; if (i < 0 || j < 0 || i >= T.w || j >= T.h || seen.has(o)) continue; const q = r.at(0, 0), dx = WORLD.x0 + i * CELL - q[0], dz = WORLD.z0 + j * CELL - q[1], a = dx * r.s + dz * r.c, b = Math.abs(dx * r.c - dz * r.s); seen.add(o);
      if (A[o + 2] < 26) A[o + 2] = 26; if (b > r.half + 1.3) continue; const under = a > -2.5 && a < r.len + 1.5, k = under ? 1 : a <= -2.5 ? clamp(1 + (a + 2.5) / 24, 0, 1) : clamp(1 - (a - 20) / 40, 0, 1) * (a > 16 ? 0.7 : 0); if (k <= 0 || (!under && b > 2.6)) continue; A[o] = Math.max(A[o], Math.round(118 * k)); A[o + 3] = Math.round(A[o + 3] * (1 - (under ? 1 : 0.75 * k))); if (under) A[o + 1] = 0;
    }
  }
}

// ---------------------------------------------------------------- what it looks like
function build(b, r) {
  const H = r.half, N = r.len, T = 0.055, top = (u) => r.top(u);
  /** A flat face whose outside points towards (nx, ny, nz). */
  const face = (p, n, layer, uv) => { const [a, c, , d] = p, u = [c[0] - a[0], c[1] - a[1], c[2] - a[2]], v = [d[0] - a[0], d[1] - a[1], d[2] - a[2]], k = (u[1] * v[2] - u[2] * v[1]) * n[0] + (u[2] * v[0] - u[0] * v[2]) * n[1] + (u[0] * v[1] - u[1] * v[0]) * n[2]; if (k > 0) b.quad(...p, layer, uv); else b.quad(p[3], p[2], p[1], p[0], layer, uv && [uv[6], uv[7], uv[4], uv[5], uv[2], uv[3], uv[0], uv[1]]); };
  /** A bar along the ramp: x0..x1, from `lo` to `hi` relative to the deck, following its curve. */
  const along = (u0, u1, x0, x1, lo, hi, layer) => { const n = Math.max(1, Math.ceil((u1 - u0) / 0.9)); for (let i = 0; i < n; i++) { const a = u0 + ((u1 - u0) * i) / n, e = u0 + ((u1 - u0) * (i + 1)) / n, P = (x, u, h) => [x, top(u) + h, u]; face([P(x0, a, hi), P(x1, a, hi), P(x1, e, hi), P(x0, e, hi)], [0, 1, 0], layer); face([P(x0, a, lo), P(x1, a, lo), P(x1, e, lo), P(x0, e, lo)], [0, -1, 0], layer); for (const x of [x0, x1]) face([P(x, a, lo), P(x, e, lo), P(x, e, hi), P(x, a, hi)], [x === x1 ? 1 : -1, 0, 0], layer); if (i === n - 1) face([P(x0, e, lo), P(x1, e, lo), P(x1, e, hi), P(x0, e, hi)], [0, 0, 1], layer); if (i === 0) face([P(x0, a, lo), P(x1, a, lo), P(x1, a, hi), P(x0, a, hi)], [0, 0, -1], layer); } };
  // The deck: planks laid across, no two quite the same colour.
  const n = Math.round(N / 0.27), d = N / n; for (let i = 0; i < n; i++) {
    const a = i * d + 0.006, e = (i + 1) * d - 0.006, h = ((i * 7919) % 97) / 97, j = ((i * 104729) % 89) / 89, q = 0.95 + 0.42 * h, w = ((i * 31) % 7) * 0.013; b.paint([q * 1.02, q * 0.93, q * 0.80], 1); const y0 = top(a), y1 = top(e), v0 = (i % 5) * 0.18, x0 = -H + w * 0.5, x1 = H - w * 0.4;
    face([[x0, y0, a], [x1, y0, a], [x1, y1, e], [x0, y1, e]], [0, 1, 0], L.planks, [j * 3, v0, j * 3 + 2 * H, v0, j * 3 + 2 * H, v0 + 0.17, j * 3, v0 + 0.17]); b.shade = 0.55; face([[x0, y0 - T, a], [x1, y0 - T, a], [x1, y0, a], [x0, y0, a]], [0, 0, -1], L.planks); face([[x0, y1 - T, e], [x1, y1 - T, e], [x1, y1, e], [x0, y1, e]], [0, 0, 1], L.planks); b.shade = 0.4; face([[x0, y0 - T, a], [x1, y0 - T, a], [x1, y1 - T, e], [x0, y1 - T, e]], [0, -1, 0], L.planks);
  }
  // Chevrons on the deck and hazard stripes along both edges and the lip.
  const flat = (p, h = 0.014) => face(p.map(([x, u]) => [x, top(u) + h, u]), [0, 1, 0], L.plain); b.paint(WHITE, 1); for (let u = 1.6; u + 1.5 < N - 1; u += 2.6) for (const x of [-1, 1]) for (let k = 0; k < 2; k++) { const f = (t) => [x * 1.35 * (1 - t), u + 1.0 * t]; const [p, q] = [f(k / 2), f((k + 1) / 2)]; flat([p, q, [q[0], q[1] + 0.36], [p[0], p[1] + 0.36]]); }
  for (const sd of [-1, 1]) {
    const x = sd * H, o = x + sd * 0.05; b.paint(BLACK, 0.95); along(0.25, N, Math.min(x - sd * 0.02, o), Math.max(x - sd * 0.02, o), -0.2, 0.035, L.plain); b.paint(YELLOW, 1); const S = 0.27, e = o + sd * 0.004; for (let u = 0.35; u + S * 1.85 < N; u += S * 2) face([[e, top(u) - 0.195, u], [e, top(u + S) - 0.195, u + S], [e, top(u + S * 1.85) + 0.03, u + S * 1.85], [e, top(u + S * 0.85) + 0.03, u + S * 0.85]], [sd, 0, 0], L.plain);
  }
  { // lip: a painted strip on top and a striped board below
    b.paint(BLACK, 1); flat([[-H, N - 0.42], [H, N - 0.42], [H, N], [-H, N]], 0.010); b.paint(YELLOW, 1); const S = 0.42; for (let x = -H; x + S * 1.99 <= H + 0.01; x += S * 2) flat([[x, N - 0.42], [x + S, N - 0.42], [x + S * 1.95, N], [x + S * 0.95, N]], 0.018);
    const t = top(N) + 0.005, h = 0.36, z = N + 0.05; b.paint(BLACK, 1); b.box(-H - 0.05, t - h, N, H + 0.05, t, z, L.plain); b.paint(YELLOW, 1); for (let x = -H; x + S + h * 0.95 <= H + 0.05; x += S * 2) face([[x, t - h + 0.01, z + 0.006], [x + S, t - h + 0.01, z + 0.006], [x + S + h * 0.95, t - 0.01, z + 0.006], [x + h * 0.95, t - 0.01, z + 0.006]], [0, 0, 1], L.plain);
  }
  // Steel underneath: three beams, legs with feet, crosses between them.
  b.paint(STEEL, 0.6); const X = [-(H - 0.22), 0, H - 0.22]; for (const x of X) along(0.9, N - 0.02, x - 0.05, x + 0.05, -T - 0.17, -T, L.metal); b.paint([0.42, 0.44, 0.45], 0.9); b.box(-H, top(0) - 0.06, -0.42, H, top(0) + 0.022, 0.05, L.metal, 'y');
  const rows = []; let u1 = 1; while (u1 < N && top(u1) - r.land(u1, 0) < 0.42) u1 += 0.1; const m = Math.max(2, Math.round((N - 0.2 - u1) / 1.9)); for (let i = 0; i <= m; i++) rows.push(u1 + ((N - 0.2 - u1) * i) / m);
  const foot = (u, x) => r.land(u, x), under = (u) => top(u) - T - 0.17; rows.forEach((u, i) => {
    b.paint(STEEL, 0.85); for (const x of X) { const g = foot(u, x); b.box(x - 0.045, g - 0.3, u - 0.045, x + 0.045, under(u) + 0.01, u + 0.045, L.metal, 'yY'); b.box(x - 0.15, g - 0.05, u - 0.15, x + 0.15, g + 0.025, u + 0.15, L.metal, 'y'); }
    b.box(X[0], under(u) - 0.1, u - 0.04, X[2], under(u), u + 0.04, L.metal); const tall = under(u) - foot(u, 0); if (tall > 0.75) for (const [p, q] of [[0, 1], [1, 2]]) { b.tube([[X[p], foot(u, X[p]) + 0.12, u], [X[q], under(u) - 0.12, u]], 0.022, L.metal, 5); b.tube([[X[q], foot(u, X[q]) + 0.12, u], [X[p], under(u) - 0.12, u]], 0.022, L.metal, 5); }
    if (i) for (const x of [X[0], X[2]]) { const v = rows[i - 1]; b.tube([[x, foot(v, x) + 0.1, v], [x, under(u) - 0.1, u]], 0.024, L.metal, 5); if (under(v) - foot(v, x) > 0.7) b.tube([[x, under(v) - 0.08, v], [x, foot(u, x) + 0.1, u]], 0.024, L.metal, 5); }
  });
  { // the sign beside the run-up
    const x = -(H + 2.4), u = -16, y = foot(u, x); b.paint([0.55, 0.57, 0.58], 1); b.box(x - 0.035, y - 0.5, u, x + 0.035, y + 2.15, u + 0.05, L.metal, 'y'); b.paint(YELLOW, 1); const s = 0.62, c = y + 1.75; for (const [z, f] of [[u - 0.012, -1], [u - 0.004, 1]]) { b.paint(f < 0 ? YELLOW : [0.4, 0.41, 0.42], 1); face([[x, c - s, z], [x + s, c, z], [x, c + s, z], [x - s, c, z]], [0, 0, f], L.plain); }
    b.paint(BLACK, 1); const z = u - 0.02; face([[x + 0.34, c - 0.2, z], [x - 0.34, c - 0.2, z], [x - 0.34, c + 0.2, z], [x - 0.339, c + 0.2, z]], [0, 0, -1], L.plain); face([[x + 0.34, c - 0.2, z], [x - 0.34, c - 0.2, z], [x - 0.34, c - 0.26, z], [x + 0.34, c - 0.26, z]], [0, 0, -1], L.plain);
  }
}
