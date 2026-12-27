// Getting out of a car, as one movement: open the door, swing round, duck, stand up, step clear and push the
// door shut. Getting in is the same movement backwards. Everything here is where things should be at a moment;
// the body follows in crowd.js. Written for the left door; the right one is its mirror image.

import { clamp, lerp, smoothstep } from '../util.js';
import { DOORS, WIDE } from '../vehicle/door.js';

export const LAST = 2.2, SLIDE = 0.55; // seconds for the whole of it; to move over to the other seat first
/** A smooth line through [time, value...] that never overshoots. */
export function along(keys, t, out) {
  const n = keys.length; if (t <= keys[0][0]) { for (let j = 1; j < keys[0].length; j++) out[j - 1] = keys[0][j]; return out; } if (t >= keys[n - 1][0]) { for (let j = 1; j < keys[0].length; j++) out[j - 1] = keys[n - 1][j]; return out; } let i = 0; while (t > keys[i + 1][0]) i++;
  const a = keys[i], b = keys[i + 1], h = b[0] - a[0], u = (t - a[0]) / h, u2 = u * u, u3 = u2 * u; for (let j = 1; j < a.length; j++) { const d = (b[j] - a[j]) / h, p = i > 0 ? (a[j] - keys[i - 1][j]) / (a[0] - keys[i - 1][0]) : 0, q = i + 2 < n ? (keys[i + 2][j] - b[j]) / (keys[i + 2][0] - b[0]) : 0, m0 = p * d > 0 ? (2 * p * d) / (p + d) : 0, m1 = d * q > 0 ? (2 * d * q) / (d + q) : 0; out[j - 1] = (2 * u3 - 3 * u2 + 1) * a[j] + (u3 - 2 * u2 + u) * h * m0 + (3 * u2 - 2 * u3) * b[j] + (u3 - u2) * h * m1; } return out;
}
const one = [0], at = (keys, t) => along(keys, t, one)[0];
/** How far the door stands open, radians. `most`: as far as there is room. */
export function doorAt(t, most = WIDE) { return most * smoothstep(0.10, 0.60, t) * (1 - smoothstep(0, 1, clamp((t - 1.53) / 0.57, 0, 1) ** 1.4)); }
/** Where a point of the door is while it stands open that far. */
export function onDoor(D, x, y, z, a, o) { const h = D.hinge, c = Math.cos(a), s = Math.sin(a), px = x - h[0], pz = z - h[1]; o[0] = px * c - pz * s + h[0]; o[1] = y; o[2] = pz * c + px * s + h[1]; return o; }
/** Where to stand beside the car when it is done, metres left of the middle and ahead of it. */
export const standAt = (model, half) => ({ x: half + 0.50, z: DOORS[model].rear - 0.42, yaw: 0.45 });

const yaws = [[0, 0], [0.28, 0.10], [0.62, 0.78], [0.95, 1.42], [1.28, 1.36], [1.65, 0.80], [2.10, 0.45]];
/** Everything about the body at time `t`, in the car's own space except where it says ground. `hips`: in the seat. */
export function pose(o, t, model, half, hips, eye, end) {
  const D = DOORS[model], W = half, slide = t < 0 ? smoothstep(0, 1, -t / SLIDE) : 0, T = Math.max(0, t), k = o; k.t = T; k.yaw = at(yaws, T);
  const head = D.top - 0.23 - (hips[1] + 0.05), duck = Math.acos(clamp(head / 0.64, 0.45, 1)) + 0.16; k.lean = at([[0, 0], [0.30, 0.06], [0.66, duck * 0.85], [0.92, duck], [1.18, duck * 0.72], [1.50, 0.14], [1.85, 0]], T);
  k.sit = 1 - smoothstep(0.55, 1.5, T); k.level = smoothstep(0.65, 1.3, T); // as in the seat; upright in the world rather than in the car
  k.hips = [[0, ...hips], [0.30, hips[0] + 0.01, hips[1], hips[2]], [0.62, hips[0] + 0.13, hips[1] + 0.02, hips[2] + 0.03], [0.92, lerp(hips[0], W, 0.62), hips[1] + 0.05, hips[2] + 0.07]]; k.up = [[1.17, W + 0.04, 0.10, hips[2] + 0.07], [1.44, W + 0.29, 0.80, lerp(hips[2], end.z, 0.22)], [1.75, lerp(W + 0.29, end.x, 0.7), 1, lerp(hips[2], end.z, 0.68)]]; // x, how far up from the seat to standing, z
  if (slide) for (const h of k.hips) { h[1] -= 2 * hips[0] * slide; h[2] += Math.sin(slide * Math.PI) * 0.05; }
  const fy = model === 'suv' ? 0.42 : 0.20, sill = D.foot, fz = eye[2] + 0.78; k.near = { seat: [hips[0] + 0.14 - 2 * hips[0] * slide, fy + 0.10, fz], over: [W - 0.10, Math.max(sill, fy) + 0.24, lerp(fz, hips[2] + 0.42, 0.55)], down: [W + 0.25, hips[2] + 0.42], t: [0.40, 0.63, 0.88, 1.42, 1.67] }; k.far = { seat: [hips[0] - 0.13 - 2 * hips[0] * slide, fy + 0.10, fz + 0.02], over: [W - 0.12, Math.max(sill, fy) + 0.26, hips[2] + 0.36], down: [W + 0.31, hips[2] + 0.12], t: [0.84, 1.10, 1.36, 1.70, 1.96] };
  const a = (k.door = t < 0 ? 0 : doorAt(T, end.open ?? WIDE)); k.pull = smoothstep(0.02, 0.14, T) * (1 - smoothstep(0.55, 0.74, T)); k.push = smoothstep(1.38, 1.54, T) * (1 - smoothstep(1.74, 1.90, T)); k.knob = smoothstep(1.76, 1.92, T) * (1 - smoothstep(2.05, 2.17, T)); k.wheel = t < 0 ? 0 : 1 - smoothstep(0.42, 0.66, T); k.wheelNear = t < 0 ? 0 : 1 - smoothstep(0, 0.10, T);
  k.card = onDoor(D, W - 0.20, D.belt - 0.09, D.hinge[1] - 0.66, a, k.card || [0, 0, 0]); k.edge = onDoor(D, W - 0.05, D.belt + 0.01, D.rear + 0.02, a, k.edge || [0, 0, 0]); k.grab = onDoor(D, W + 0.015, D.belt - 0.135, D.rear + 0.15, a, k.grab || [0, 0, 0]); return k;
}
