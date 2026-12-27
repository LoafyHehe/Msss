// A body that has been thrown: fifteen points held together by the bones between them. They fall, slide, hit
// cars, walls and the ground; the pose in crowd.js follows them. When it lies still, it gets up again.

import { clamp, lerp, smoothstep } from '../util.js';

export const JOINTS = [1, 13, 33, 15, 16, 17, 35, 36, 37, 7, 8, 9, 3, 4, 5]; // bones: hips, neck, head, left arm, right arm, left leg, right leg
const SIZE = [0.12, 0.09, 0.11, 0.09, 0.05, 0.045, 0.09, 0.05, 0.045, 0.10, 0.065, 0.06, 0.10, 0.065, 0.06];
const RIGID = [[0, 9], [0, 12], [9, 12], [3, 6], [1, 3], [1, 6], [0, 1], [3, 9], [6, 12], [3, 12], [6, 9], [1, 9], [1, 12], [1, 2], [3, 4], [4, 5], [6, 7], [7, 8], [9, 10], [10, 11], [12, 13], [13, 14]];
const APART = [[3, 5, 0.22], [6, 8, 0.22], [9, 11, 0.38], [12, 14, 0.38], [2, 3, 0.17], [2, 6, 0.17], [2, 0, 0.55], [10, 13, 0.13], [11, 14, 0.12], [4, 0, 0.17], [7, 0, 0.17], [5, 0, 0.16], [8, 0, 0.16], [10, 1, 0.36], [13, 1, 0.36], [5, 1, 0.16], [8, 1, 0.16]];
const N = 15, H = 1 / 120, UP = 1.6; // points; seconds a step; seconds to get up

export class Tumble {
  /** `at`: the joints now, x y z each. `v`: how it is thrown. `env`: { floor(x, z, y), colliders, interiors }. */
  constructor(at, v, env) {
    this.x = Float64Array.from(at); this.o = new Float64Array(N * 3); this.first = this.x.slice(); this.env = env; this.v = v; this.t = 0; this.left = 0; this.still = 0; this.up = -1; this.done = false; this.bang = 0; this.floor = new Float64Array(N); this.aim = null; this.stay = this.rest = false; /* stay: do not get up. rest: lying still, nothing to work out */ const X = this.x;
    this.len = RIGID.map(([a, b]) => Math.hypot(X[a * 3] - X[b * 3], X[a * 3 + 1] - X[b * 3 + 1], X[a * 3 + 2] - X[b * 3 + 2])); let foot = 1e9; for (let i = 0; i < N; i++) foot = Math.min(foot, X[i * 3 + 1]);
    for (let i = 0; i < N; i++) { const h = X[i * 3 + 1] - foot, k = h < 1 ? lerp(1.0, 1.08, h) : lerp(1.05, 0.42, clamp((h - 0.95) / 0.65, 0, 1)), r = 0.35 * Math.sin(i * 7.3 + v.x * 3.1), w = [v.x * k + r, v.y * (h > 0.7 ? 1 : 0.75), v.z * k - r]; for (let j = 0; j < 3; j++) this.o[i * 3 + j] = X[i * 3 + j] - w[j] * H; } this.place();
  }
  place() { this.px = this.x[0]; this.py = this.x[1]; this.pz = this.x[2]; }
  step(dt) {
    if (this.done || dt <= 0) return; if (this.stay) { if (this.up >= 0) { this.up -= dt * 2; if (this.up < 0) { this.up = -1; this.still = 0; } return; } if (this.rest) { this.bang = 0; const a = this.aim; if (!a || Math.hypot(a.x - this.px, a.z - this.pz) < 0.8) return; this.rest = false; this.still = 0; } } else this.rest = false;
    this.t += dt; if (this.up >= 0) { this.up += dt; if (this.up >= UP) this.done = true; return; } const X = this.x, E = this.env, near = []; this.bang = 0;
    for (const b of E.colliders.about(X[0], X[2], 1.7)) { if (b.type === 1 && b.r < 0.05) continue; near.push(b); } for (let i = 0; i < N; i++) this.floor[i] = E.floor(X[i * 3], X[i * 3 + 2], Math.max(X[i * 3 + 1], X[1] - 0.4));
    if (E.interiors) { const q = { x: X[0], y: X[1] - 0.2, z: X[2] }; if (E.interiors.push(q, 0.2)) this.shift(q.x - X[0], q.z - X[2], true); } if (this.aim) { const dx = this.aim.x - X[0], dz = this.aim.z - X[2], d = Math.hypot(dx, dz), k = d > 6 ? 1 : Math.min(1, dt * 3); if (d > 0.05) this.shift(dx * k, dz * k); }
    this.left = Math.min(this.left + dt, 0.07); while (this.left >= H) { this.left -= H; this.tick(near); } if (!Number.isFinite(X[0] + X[1] + X[2])) { this.done = true; return; } const v = Math.max(this.speed(0), this.speed(1), this.speed(9)); this.still = v < 0.35 ? this.still + dt : 0; if (this.stay) { if (this.still > 1.5 || (this.t > 12 && this.still > 0)) { this.rest = true; this.bang = 0; } } else if ((this.still > 0.65 && this.t > 0.9) || this.t > 7) this.rise(); this.place();
  }
  speed(i) { const a = i * 3; return Math.hypot(this.x[a] - this.o[a], this.x[a + 1] - this.o[a + 1], this.x[a + 2] - this.o[a + 2]) / H; }
  shift(dx, dz, stop) { for (let i = 0; i < N * 3; i += 3) { this.x[i] += dx; this.x[i + 2] += dz; this.o[i] += dx; this.o[i + 2] += dz; if (stop) { this.o[i] = lerp(this.o[i], this.x[i], 0.4); this.o[i + 2] = lerp(this.o[i + 2], this.x[i + 2], 0.4); } } }
  tick(near) {
    const X = this.x, O = this.o; for (let i = 0; i < N * 3; i++) { let d = (X[i] - O[i]) * 0.9985; d = clamp(d, -0.24, 0.24); O[i] = X[i]; X[i] += d - (i % 3 === 1 ? 9.81 * H * H : 0); }
    for (let n = 0; n < 7; n++) {
      for (let k = 0; k < RIGID.length; k++) this.pull(RIGID[k][0], RIGID[k][1], this.len[k], k > 6 && k < 13 ? 0.6 : 1); for (const [a, b, d] of APART) this.pull(a, b, d, 0.7, true); this.hinges();
    }
    for (let i = 0; i < N; i++) this.touch(i, near);
  }
  pull(a, b, d, s, least) { const X = this.x; a *= 3; b *= 3; const x = X[b] - X[a], y = X[b + 1] - X[a + 1], z = X[b + 2] - X[a + 2], l = Math.hypot(x, y, z) || 1e-6; if (least && l >= d) return; const k = ((l - d) / l) * 0.5 * s; X[a] += x * k; X[a + 1] += y * k; X[a + 2] += z * k; X[b] -= x * k; X[b + 1] -= y * k; X[b + 2] -= z * k; }
  /** Which way the chest faces. */
  front(o = [0, 0, 0]) { const X = this.x, lx = X[27] - X[36] + X[9] - X[18], ly = X[28] - X[37] + X[10] - X[19], lz = X[29] - X[38] + X[11] - X[20], ux = X[3] - X[0], uy = X[4] - X[1], uz = X[5] - X[2]; o[0] = ly * uz - lz * uy; o[1] = lz * ux - lx * uz; o[2] = lx * uy - ly * ux; const l = Math.hypot(...o) || 1; o[0] /= l; o[1] /= l; o[2] /= l; return o; }
  /** Knees bend forwards and elbows back, never the other way. */
  hinges() { const X = this.x, f = this.front((this._f ||= [0, 0, 0])); for (const [a, b, c, s] of [[9, 10, 11, 1], [12, 13, 14, 1], [3, 4, 5, -1], [6, 7, 8, -1]]) { const A = a * 3, B = b * 3, C = c * 3; let d = 0; for (let j = 0; j < 3; j++) d += (X[B + j] - (X[A + j] + X[C + j]) / 2) * f[j] * s; if (d < 0.012) { const k = (0.012 - d) * 0.35 * s; for (let j = 0; j < 3; j++) { X[B + j] += f[j] * k; X[A + j] -= f[j] * k * 0.5; X[C + j] -= f[j] * k * 0.5; } } } }
  /** Out of the ground and whatever else is there, taking on some of its speed. */
  touch(i, near) {
    const X = this.x, O = this.o, a = i * 3, r = SIZE[i], g = this.floor[i] + r; if (X[a + 1] < g) { const vx = X[a] - O[a], vy = X[a + 1] - O[a + 1], vz = X[a + 2] - O[a + 2]; this.bang = Math.max(this.bang, -vy / H); X[a + 1] = g; const k = 1 - 7 * H; O[a] = X[a] - vx * k; O[a + 2] = X[a + 2] - vz * k; O[a + 1] = g - Math.max(0, -vy * 0.16 - 0.001); }
    for (const b of near) {
      const dx = X[a] - b.x, dz = X[a + 2] - b.z; let nx = 0, ny = 0, nz = 0, out = 0; if (X[a + 1] > b.y1 + r) continue;
      if (b.type === 1) { const d = Math.hypot(dx, dz); if (d >= b.r + r || X[a + 1] < b.y0 - r) continue; nx = dx / (d || 1); nz = dz / (d || 1); out = b.r + r - d; } else {
        const lx = dx * b.c - dz * b.s, lz = dx * b.s + dz * b.c, car = b.mass > 300 && b.hz > 1.4, ex = b.hx + r - Math.abs(lx), ez = b.hz + r - Math.abs(lz); if (ex <= 0 || ez <= 0 || X[a + 1] < b.y0 + (car ? 0.12 : 0) - r) continue; let top = b.y1, slope = 0; if (car && b.shape !== undefined && this.env.colliders.shapes) { const C = this.env.colliders; top = C.top(b, lx, lz); slope = clamp((C.top(b, lx, lz - 0.12) - C.top(b, lx, lz + 0.12)) / 0.24, -1.2, 1.2); if (Math.abs(slope) < 0.1) slope = 0; } else if (car) { const u = lz / b.hz, all = b.y1 - b.y0 + 0.1; if (u > 0.42) top = b.y0 + all * lerp(0.62, 0.50, (u - 0.42) / 0.58); else if (u > 0.08) { top = b.y0 + all * lerp(0.93, 0.62, (u - 0.08) / 0.34); slope = 0.75; } else if (u < -0.72) top = b.y0 + all * 0.72; }
        const ey = top + r - X[a + 1]; if (ey <= 0) continue; if (ey < ex && ey < ez) { out = ey; ny = 1; if (slope) { const l = Math.hypot(1, slope); ny = 1 / l; nx = (b.s * slope) / l; nz = (b.c * slope) / l; out = ey / l; } } else if (ex < ez) { const s = Math.sign(lx) || 1; out = ex; nx = b.c * s; nz = -b.s * s; } else { const s = Math.sign(lz) || 1; out = ez; nx = b.s * s; nz = b.c * s; }
      }
      const bx = (b.vx || 0) * H, bz = (b.vz || 0) * H; let vx = X[a] - O[a] - bx, vy = X[a + 1] - O[a + 1], vz = X[a + 2] - O[a + 2] - bz; const vn = vx * nx + vy * ny + vz * nz; if (vn < 0) { this.bang = Math.max(this.bang, -vn / H); vx -= vn * nx * 1.15; vy -= vn * ny * 1.15; vz -= vn * nz * 1.15; vx *= 0.975; vy *= 0.975; vz *= 0.975; } X[a] += nx * out; X[a + 1] += ny * out; X[a + 2] += nz * out; O[a] = X[a] - vx - bx; O[a + 1] = X[a + 1] - vy; O[a + 2] = X[a + 2] - vz - bz;
    }
  }
  /** Time to get up: towards the head when lying on the front, towards the feet when on the back. */
  rise() { const X = this.x, f = this.front(), s = f[1] < 0 ? 1 : -1, dx = (X[3] - X[0]) * s, dz = (X[5] - X[2]) * s; this.yaw = Math.hypot(dx, dz) > 0.08 ? Math.atan2(dx, dz) : Math.atan2(f[0], f[2]); this.ground = this.env.floor(X[0], X[2], X[1]); this.up = 0; this.place(); }
  /** While getting up: how far out of the lying pose, and how far from crouching to standing. */
  get w() { return this.up < 0 ? 0 : smoothstep(0, 0.85, this.up); }
  get k() { return smoothstep(0.6, UP - 0.05, this.up); }
}
