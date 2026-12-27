// Small shared maths helpers: easing, seeded random numbers, tileable noise.

export const clamp = (v, a, b) => (v < a ? a : v > b ? b : v);
export const lerp = (a, b, t) => a + (b - a) * t;
export const saturate = (v) => (v < 0 ? 0 : v > 1 ? 1 : v);
export const invLerp = (a, b, v) => saturate((v - a) / (b - a));
export const smoothstep = (a, b, v) => {
  const t = saturate((v - a) / (b - a));
  return t * t * (3 - 2 * t);
};
/** Move towards a target by at most `step`. */
export const approach = (v, target, step) =>
  v < target ? Math.min(v + step, target) : Math.max(v - step, target);
/** Frame-rate independent exponential smoothing. */
export const damp = (v, target, rate, dt) => target + (v - target) * Math.exp(-rate * dt);
export const wrapAngle = (a) => {
  a = (a + Math.PI) % (Math.PI * 2);
  return a < 0 ? a + Math.PI : a - Math.PI;
};

/** Seeded random generator (mulberry32), so the world is the same on every visit. */
export function makeRng(seed) {
  let a = seed >>> 0;
  const next = () => {
    a = (a + 0x6d2b79f5) | 0;
    let t = Math.imul(a ^ (a >>> 15), 1 | a);
    t = (t + Math.imul(t ^ (t >>> 7), 61 | t)) ^ t;
    return ((t ^ (t >>> 14)) >>> 0) / 4294967296;
  };
  next.range = (lo, hi) => lo + (hi - lo) * next();
  next.int = (lo, hi) => Math.floor(lo + (hi - lo + 1) * next());
  next.pick = (list) => list[Math.floor(next() * list.length)];
  next.chance = (p) => next() < p;
  return next;
}

export function hash2(x, y) {
  let h = Math.imul(x | 0, 374761393) + Math.imul(y | 0, 668265263);
  h = Math.imul(h ^ (h >>> 13), 1274126177);
  return ((h ^ (h >>> 16)) >>> 0) / 4294967296;
}

/** Gradient noise in 2D, output roughly -1..1. */
const GRAD = new Float32Array(512);
const PERM = new Uint16Array(1024);
{
  const r = makeRng(90210);
  const p = Array.from({ length: 512 }, (_, i) => i);
  for (let i = 511; i > 0; i--) {
    const j = Math.floor(r() * (i + 1));
    [p[i], p[j]] = [p[j], p[i]];
  }
  for (let i = 0; i < 1024; i++) PERM[i] = p[i & 511];
  for (let i = 0; i < 256; i++) {
    const a = (i / 256) * Math.PI * 2;
    GRAD[i * 2] = Math.cos(a);
    GRAD[i * 2 + 1] = Math.sin(a);
  }
}
export function noise2(x, y) {
  const xi = Math.floor(x), yi = Math.floor(y);
  const xf = x - xi, yf = y - yi;
  const X = xi & 511, Y = yi & 511;
  const u = xf * xf * xf * (xf * (xf * 6 - 15) + 10);
  const v = yf * yf * yf * (yf * (yf * 6 - 15) + 10);
  const a = PERM[X] + Y, b = PERM[(X + 1) & 511] + Y;
  const g00 = (PERM[a & 1023] & 255) * 2, g01 = (PERM[(a + 1) & 1023] & 255) * 2;
  const g10 = (PERM[b & 1023] & 255) * 2, g11 = (PERM[(b + 1) & 1023] & 255) * 2;
  const n00 = GRAD[g00] * xf + GRAD[g00 + 1] * yf;
  const n10 = GRAD[g10] * (xf - 1) + GRAD[g10 + 1] * yf;
  const n01 = GRAD[g01] * xf + GRAD[g01 + 1] * (yf - 1);
  const n11 = GRAD[g11] * (xf - 1) + GRAD[g11 + 1] * (yf - 1);
  const nx0 = n00 + (n10 - n00) * u, nx1 = n01 + (n11 - n01) * u;
  return (nx0 + (nx1 - nx0) * v) * 1.5;
}
export function fbm2(x, y, octaves, gain = 0.5) {
  let sum = 0, amp = 1, norm = 0;
  for (let i = 0; i < octaves; i++) {
    sum += noise2(x, y) * amp;
    norm += amp;
    amp *= gain;
    const nx = x * 1.62 - y * 1.18 + 17.3;
    y = x * 1.18 + y * 1.62 - 9.1;
    x = nx;
  }
  return sum / norm;
}
/** Ridged noise for mountains, 0..1. */
export function ridged2(x, y, octaves) {
  let sum = 0, amp = 0.55, prev = 1;
  for (let i = 0; i < octaves; i++) {
    let n = 1 - Math.abs(noise2(x, y));
    n *= n;
    sum += n * amp * prev;
    prev = n;
    amp *= 0.5;
    const nx = x * 1.62 - y * 1.18 + 31.7;
    y = x * 1.18 + y * 1.62 + 11.9;
    x = nx;
  }
  return sum;
}

/** Signed distance to a rounded rectangle centred on the origin. */
export function sdRoundRect(x, z, hx, hz, r) {
  const qx = Math.abs(x) - hx + r, qz = Math.abs(z) - hz + r;
  const ox = Math.max(qx, 0), oz = Math.max(qz, 0);
  return Math.sqrt(ox * ox + oz * oz) + Math.min(Math.max(qx, qz), 0) - r;
}
