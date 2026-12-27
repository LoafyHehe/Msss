// Every sound in the game, computed once while loading and kept as short loops.
// Loops are rendered twice round with their filters running, so the join is silent.

import { clamp, lerp, makeRng } from '../util.js';

export const RATE = 44100;
const TAU = Math.PI * 2;

/** Second-order filter, run over an array that wraps round. */
function biquad(x, type, f, q, gain = 1) {
  const w = (TAU * Math.min(f, RATE * 0.45)) / RATE, a = Math.sin(w) / (2 * q), c = Math.cos(w), n = x.length, y = new Float32Array(n);
  let b0, b1, b2;
  if (type === 'low') { b1 = 1 - c; b0 = b2 = b1 / 2; } else if (type === 'high') { b1 = -(1 + c); b0 = b2 = -b1 / 2; } else { b0 = a; b1 = 0; b2 = -a; }
  const a0 = 1 + a, a1 = -2 * c, a2 = 1 - a; b0 *= gain / a0; b1 *= gain / a0; b2 *= gain / a0; const A1 = a1 / a0, A2 = a2 / a0;
  let x1 = 0, x2 = 0, y1 = 0, y2 = 0;
  for (let pass = 0; pass < 2; pass++) for (let i = 0; i < n; i++) { const v = x[i], o = b0 * v + b1 * x1 + b2 * x2 - A1 * y1 - A2 * y2; x2 = x1; x1 = v; y2 = y1; y1 = o; y[i] = o; }
  return y;
}
const mix = (n, ...parts) => { const o = new Float32Array(n); for (const [x, g] of parts) for (let i = 0; i < n; i++) o[i] += x[i] * g; return o; };
function level(x, rms) { let s = 0; for (const v of x) s += v * v; const k = rms / Math.sqrt(s / x.length || 1); for (let i = 0; i < x.length; i++) x[i] = clamp(x[i] * k, -1, 1); return x; }
function white(n, seed) { const r = makeRng(seed), o = new Float32Array(n); for (let i = 0; i < n; i++) o[i] = r() * 2 - 1; return o; }
export function toBuffer(x) { const b = new AudioBuffer({ length: x.length, sampleRate: RATE, numberOfChannels: 1 }); b.copyToChannel(x, 0); return b; }

/** What makes one engine sound unlike another. */
const VOICES = {
  sedan: { cyl: 4, pipe: 2.9, second: 3.1, body: [92, 185, 410], uneven: 0.10, bark: 0.55, bright: 0.75, intake: 0.42, whine: 0.10 },
  sports: { cyl: 6, pipe: 1.75, second: 1.83, body: [118, 265, 620], uneven: 0.17, bark: 1.0, bright: 1.35, intake: 0.62, whine: 0.16 },
  suv: { cyl: 6, pipe: 3.4, second: 3.55, body: [74, 150, 330], uneven: 0.13, bark: 0.62, bright: 0.60, intake: 0.30, whine: 0.07 },
};

/** One steady engine note: exhaust pulses through a pipe, with intake and valve noise. */
function engineNote(v, rpm, load, seed) {
  const cycle = 120 / rpm, cycles = Math.max(6, Math.round(1.25 / cycle)), n = Math.round(cycles * cycle * RATE), r = makeRng(seed), x = new Float32Array(n), air = new Float32Array(n), hiss = white(n, seed + 5);
  const gain = Array.from({ length: v.cyl }, () => 1 + (r() - 0.5) * 2 * v.uneven), lag = Array.from({ length: v.cyl }, () => (r() - 0.5) * 0.018), fires = cycles * v.cyl, per = n / fires;
  const rise = Math.max(5, per * 0.07), fall = per * lerp(0.20, 0.32, load) + RATE * 0.0006, len = Math.min(n, Math.round(per * 2.4));
  for (let k = 0; k < fires; k++) {
    const c = k % v.cyl, at = (k + lag[c]) * per + (r() - 0.5) * per * 0.012, a = gain[c] * (1 + (r() - 0.5) * lerp(0.34, 0.10, load)); const i0 = Math.floor(at), miss = load < 0.2 && r() < 0.05 ? 0.35 : 1;
    for (let i = 0; i < len; i++) {
      const t = i - (at - i0), j = (((i0 + i) % n) + n) % n; if (t < 0) continue; const e = t < rise ? t / rise : Math.exp(-(t - rise) / fall);
      x[j] += a * miss * e * (1 + hiss[(j * 3 + k * 17) % n] * 0.55 * load); air[j] += e * 0.6;
    }
  }
  let dc = 0; for (const s of x) dc += s; dc /= n; for (let i = 0; i < n; i++) x[i] -= dc;
  // The pipe: a delay whose echo comes back inverted and duller.
  const run = (len) => { const D = Math.max(2, Math.round((len / 480) * RATE)), y = new Float32Array(n); let lp = 0; for (let pass = 0; pass < 3; pass++) for (let i = 0; i < n; i++) { const back = y[(i - D + n) % n]; lp += (back - lp) * 0.42; y[i] = x[i] - lp * 0.58; } return y; };
  const p1 = run(v.pipe), p2 = run(v.second), pipe = mix(n, [p1, 0.6], [p2, 0.5]);
  const b = v.body, out = mix(n, [pipe, 0.32], [biquad(pipe, 'band', b[0], 0.9), 1.5], [biquad(pipe, 'band', b[1], 1.3), 1.1], [biquad(pipe, 'band', b[2], 1.6), 0.9 * v.bark * lerp(0.35, 1, load)]);
  const cut = lerp(620, 2500, load) * v.bright * lerp(0.8, 1.5, rpm / 8000), shaped = biquad(biquad(out, 'low', cut, 0.75), 'high', 32, 0.7); level(shaped, 0.22);
  const drive = 1 + 2.2 * load * v.bark; for (let i = 0; i < n; i++) shaped[i] = Math.tanh(shaped[i] * drive) / Math.sqrt(drive);
  // Intake breath and valve gear.
  for (let i = 0; i < n; i++) air[i] *= hiss[(i * 7 + 3) % n]; const breath = biquad(air, 'band', 260 + rpm * 0.07, 1.1), tick = biquad(air, 'high', 3000, 0.7), sing = new Float32Array(n), turns = Math.round((n / RATE) * (rpm / 60) * 11); for (let i = 0; i < n; i++) sing[i] = Math.sin((TAU * turns * i) / n) * 0.5;
  return level(mix(n, [shaped, 1], [breath, v.intake * lerp(0.35, 1.3, load)], [tick, 0.10], [sing, v.whine * 0.05]), 0.20);
}
export const LAYERS = 7;
export function engineSet(id, idle, redline) {
  const v = VOICES[id], out = [];
  for (let k = 0; k < LAYERS; k++) { const rpm = idle * Math.pow(redline / idle, k / (LAYERS - 1)); out.push({ rpm, off: toBuffer(engineNote(v, rpm, 0.05, 11 + k)), on: toBuffer(engineNote(v, rpm, 1, 31 + k)) }); }
  return out;
}

// ---------------------------------------------------------------- everything else
export const SOUNDS = {
  /** Rubber sliding on asphalt. */
  squeal() {
    const n = Math.round(RATE * 1.7), w = white(n, 3), r = makeRng(8), am = biquad(white(n, 9), 'low', 9, 0.7, 14), parts = [[660, 1], [905, 0.8], [1180, 0.45], [1790, 0.22], [2460, 0.12]].map(([f, g]) => [biquad(biquad(w, 'band', f * (0.98 + 0.04 * r()), 26), 'band', f, 13), g * 9]); const x = mix(n, ...parts, [biquad(w, 'band', 1500, 0.8), 0.10]); for (let i = 0; i < n; i++) x[i] *= 1 + clamp(am[i], -0.7, 0.7); return level(x, 0.16);
  },
  /** Tires rolling: a dull roar with some grain. */
  roll() { const n = RATE * 2, w = white(n, 21); return level(mix(n, [biquad(w, 'band', 130, 0.6), 1.6], [biquad(w, 'band', 420, 0.5), 0.8], [biquad(w, 'band', 1150, 0.7), 0.26]), 0.18); },
  /** Loose ground under the wheels: thousands of small knocks. */
  loose() {
    const n = RATE * 2, r = makeRng(14), x = new Float32Array(n); for (let k = 0; k < 5200; k++) { const at = Math.floor(r() * n), a = r() ** 3, len = 20 + Math.floor(r() * 160), f = 900 + r() * 3600; for (let i = 0; i < len; i++) x[(at + i) % n] += a * Math.exp(-i / (len * 0.25)) * Math.sin((TAU * f * i) / RATE); } return level(mix(n, [x, 1], [biquad(white(n, 15), 'band', 240, 0.6), 0.8]), 0.17);
  },
  hiss() { const n = RATE * 2, w = white(n, 31); return level(mix(n, [biquad(w, 'high', 2600, 0.6), 0.5], [biquad(w, 'band', 1300, 0.6), 0.6]), 0.15); },
  wind() { const n = RATE * 4, w = white(n, 41), slow = biquad(white(n, 42), 'low', 1.2, 0.7, 60), a = biquad(w, 'band', 320, 0.8), b = biquad(w, 'band', 760, 0.9), x = new Float32Array(n); for (let i = 0; i < n; i++) { const s = clamp(0.5 + slow[i], 0.15, 1); x[i] = a[i] * (1.2 - s * 0.4) + b[i] * s * 0.7; } return level(x, 0.17); },
  rain() { const n = RATE * 3, w = white(n, 51), r = makeRng(52), x = new Float32Array(n); for (let k = 0; k < 2600; k++) { const at = Math.floor(r() * n), a = r() ** 4 * 1.4, f = 1500 + r() * 5200; for (let i = 0; i < 260; i++) x[(at + i) % n] += a * Math.exp(-i / 42) * Math.sin((TAU * f * i) / RATE); } return level(mix(n, [x, 0.7], [biquad(w, 'high', 1800, 0.5), 0.22], [biquad(w, 'band', 700, 0.4), 0.18]), 0.14); },
  /** The same rain drumming on the roof, heard from inside. */
  roof() { const n = RATE * 3, r = makeRng(61), x = new Float32Array(n); for (let k = 0; k < 1500; k++) { const at = Math.floor(r() * n), a = r() ** 3, f = 190 + r() * 420; for (let i = 0; i < 900; i++) x[(at + i) % n] += a * Math.exp(-i / 130) * Math.sin((TAU * f * i) / RATE); } return level(mix(n, [x, 1], [biquad(white(n, 62), 'band', 900, 0.5), 0.3]), 0.15); },
  /** Small birds, each phrase different, with long gaps. */
  birds() {
    const n = RATE * 14, r = makeRng(71), x = new Float32Array(n); const chirp = (at, f0, f1, len, a, trill) => { let ph = 0; const N = Math.floor(len * RATE); for (let i = 0; i < N; i++) { const t = i / N, f = lerp(f0, f1, t) + (trill ? Math.sin(t * TAU * trill) * 320 : 0); ph += (TAU * f) / RATE; x[(at + i) % n] += a * Math.sin(ph) * Math.sin(Math.PI * t) ** 1.4; } };
    for (let k = 0; k < 17; k++) { let at = Math.floor(r() * n); const f = 2500 + r() * 2600, a = 0.12 + r() * 0.5, m = 2 + Math.floor(r() * 6), kind = r(); for (let j = 0; j < m; j++) { const len = 0.05 + r() * 0.12; chirp(at, f * (1 + (r() - 0.5) * 0.3), f * (1 + (r() - 0.5) * 0.45), len, a, kind > 0.6 ? 3 + r() * 5 : 0); at += Math.floor((len + 0.03 + r() * 0.09) * RATE); } }
    return level(mix(n, [x, 1], [biquad(white(n, 72), 'band', 480, 0.5), 0.035]), 0.045);
  },
  crickets() { const n = RATE * 6, r = makeRng(81), x = new Float32Array(n); for (let c = 0; c < 7; c++) { const f = 3900 + r() * 1100, per = 0.42 + r() * 0.5, a = 0.15 + r() * 0.5, off = r() * per, pulses = 3 + Math.floor(r() * 3), loops = Math.round(6 / per), p2 = 6 / loops; for (let k = 0; k < loops; k++) for (let q = 0; q < pulses; q++) { const at = Math.floor((off + k * p2 + q * 0.034) * RATE); for (let i = 0; i < 0.022 * RATE; i++) x[(at + i) % n] += a * Math.sin((TAU * f * i) / RATE) * Math.sin((Math.PI * i) / (0.022 * RATE)); } } return level(x, 0.05); },
  water() { const n = RATE * 5, r = makeRng(91), w = white(n, 92), slow = biquad(white(n, 93), 'low', 0.7, 0.7, 60), a = biquad(w, 'band', 420, 0.7), x = new Float32Array(n); for (let i = 0; i < n; i++) x[i] = a[i] * clamp(0.4 + slow[i], 0.05, 1.2); for (let k = 0; k < 60; k++) { const at = Math.floor(r() * n), f = 380 + r() * 700, a2 = r() * 0.05; for (let i = 0; i < 1800; i++) x[(at + i) % n] += a2 * Math.exp(-i / 420) * Math.sin((TAU * (f + i * 0.14) * i) / RATE); } return level(x, 0.08); },
  /** Another car going by, before distance and pitch are applied. */
  passing() { const n = RATE * 2, w = white(n, 101), x = new Float32Array(n), base = 44; for (let i = 0; i < n; i++) { const p = (i / RATE) * base; let s = 0; for (let h = 1; h < 9; h++) s += Math.sin(TAU * p * h + h * h) / h; x[i] = s; } return level(mix(n, [biquad(x, 'low', 420, 0.8), 0.14], [biquad(w, 'band', 380, 0.5), 0.9], [biquad(w, 'band', 1250, 0.6), 0.6]), 0.2); },
  scrape() { const n = Math.round(RATE * 1.4), w = white(n, 111), a = biquad(white(n, 112), 'low', 34, 0.7, 9), x = mix(n, [biquad(w, 'band', 1900, 3), 1], [biquad(w, 'band', 3300, 5), 0.8], [biquad(w, 'band', 720, 2), 0.9]); for (let i = 0; i < n; i++) x[i] *= clamp(0.55 + a[i], 0.05, 1.4); return level(x, 0.18); },
  // One-shots.
  /** A sharp crack on top of a short low push. */
  gun() { const n = Math.round(RATE * 0.38), w = white(n, 161), mid = biquad2(w.slice(), 2300), x = new Float32Array(n); let ph = 0; for (let i = 0; i < n; i++) { const t = i / RATE; ph += (TAU * (70 + 210 * Math.exp(-t * 55))) / RATE; x[i] = Math.tanh(w[i] * Math.exp(-t * 95) * 2.2 + mid[i] * Math.exp(-t * 26) * 3.4 + Math.sin(ph) * Math.exp(-t * 24) * 1.1 + mid[i] * Math.exp(-t * 9) * 0.35); } return once(x, 0.9); },
  /** The same for the big ones, with a longer tail. */
  gunBig() { const n = Math.round(RATE * 0.95), w = white(n, 163), mid = biquad2(w.slice(), 1500), low = biquad2(w.slice(), 380), x = new Float32Array(n); let ph = 0; for (let i = 0; i < n; i++) { const t = i / RATE; ph += (TAU * (44 + 150 * Math.exp(-t * 34))) / RATE; x[i] = Math.tanh(w[i] * Math.exp(-t * 70) * 2.4 + mid[i] * Math.exp(-t * 13) * 3.6 + low[i] * Math.exp(-t * 5) * 4 + Math.sin(ph) * Math.exp(-t * 11) * 1.5); } return once(x, 0.95); },
  rocket() { const n = Math.round(RATE * 1.1), w = white(n, 165), a = biquad2(w.slice(), 900), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; x[i] = Math.tanh(a[i] * Math.min(1, t * 60) * Math.exp(-t * 3.4) * 4 + w[i] * Math.exp(-t * 9) * 0.35 + Math.sin(TAU * 62 * t) * Math.exp(-t * 12)); } return once(x, 0.85); },
  click() { const n = Math.round(RATE * 0.09), w = white(n, 167), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE, u = t - 0.035; x[i] = (w[i] * 0.6 + Math.sin(TAU * 2300 * t)) * Math.exp(-t * 260) + (u > 0 ? (w[i] * 0.5 + Math.sin(TAU * 1500 * u)) * Math.exp(-u * 210) * 0.8 : 0); } return once(x, 0.5); },
  ricochet() { const n = Math.round(RATE * 0.42), w = white(n, 169), x = new Float32Array(n); let ph = 0; for (let i = 0; i < n; i++) { const t = i / RATE; ph += (TAU * (1500 + 1900 * Math.exp(-t * 6))) / RATE; x[i] = Math.sin(ph + Math.sin(ph * 0.31) * 0.8) * Math.min(1, t * 160) * Math.exp(-t * 11) * 0.6 + w[i] * Math.exp(-t * 130); } return once(x, 0.5); },
  thump() { const n = Math.round(RATE * 0.45), w = white(n, 121), x = new Float32Array(n); let ph = 0; for (let i = 0; i < n; i++) { const t = i / RATE; ph += (TAU * (46 + 95 * Math.exp(-t * 26))) / RATE; x[i] = Math.sin(ph) * Math.exp(-t * 13) + w[i] * Math.exp(-t * 60) * 0.5; } return once(biquad2(x, 1400), 0.85); },
  boom() { const n = Math.round(RATE * 2.4), w = white(n, 125), low = biquad2(w.slice(), 240), mid = biquad2(w.slice(), 1500), x = new Float32Array(n); let ph = 0; for (let i = 0; i < n; i++) { const t = i / RATE; ph += (TAU * (30 + 70 * Math.exp(-t * 9))) / RATE; x[i] = Math.tanh(Math.sin(ph) * Math.exp(-t * 3.2) * 1.6 + low[i] * Math.exp(-t * 1.9) * 5 + mid[i] * Math.exp(-t * 7) * 1.8 + w[i] * Math.exp(-t * 45)); } return once(x, 0.95); },
  crunch() { const n = Math.round(RATE * 0.8), r = makeRng(131), x = new Float32Array(n), w = white(n, 132); for (let k = 0; k < 90; k++) { const at = Math.floor(r() ** 2.4 * n * 0.7), f = 300 + r() ** 2 * 5200, a = r() * Math.exp((-at / n) * 4), d = 60 + r() * 700; for (let i = 0; at + i < n && i < d * 6; i++) x[at + i] += a * Math.exp(-i / d) * Math.sin((TAU * f * i) / RATE + r() * 0.02); } for (let i = 0; i < n; i++) x[i] += w[i] * Math.exp((-i / RATE) * 24) * 1.1; return once(x, 0.8); },
  splash() { const n = Math.round(RATE * 0.7), w = white(n, 141), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; x[i] = w[i] * Math.min(1, t * 40) * Math.exp(-t * 7); } return once(biquad(x, 'band', 1500, 0.5), 0.6); },
  shift() { const n = Math.round(RATE * 0.12), w = white(n, 151), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; x[i] = Math.sin(TAU * 150 * t) * Math.exp(-t * 60) + w[i] * Math.exp(-t * 180) * 0.45; } return once(biquad2(x, 2600), 0.5); },
  horn() { const n = RATE, x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; let s = 0; for (const f of [408, 512]) for (let h = 1; h < 10; h++) s += Math.sin(TAU * f * h * t + h) * Math.exp(-h * 0.26) * (h === 3 || h === 4 ? 1.7 : 1); x[i] = Math.tanh(s * 0.5); } return level(x, 0.22); },
  beep() { const n = Math.round(RATE * 0.16), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; x[i] = Math.sin(TAU * 880 * t) * Math.min(1, t * 200) * Math.exp(-t * 14); } return once(x, 0.5); },
  chime() { const n = Math.round(RATE * 0.7), x = new Float32Array(n); for (let i = 0; i < n; i++) { const t = i / RATE; x[i] = (Math.sin(TAU * 1174.7 * t) + 0.7 * Math.sin(TAU * 1760 * Math.max(0, t - 0.07)) * (t > 0.07)) * Math.min(1, t * 300) * Math.exp(-t * 7); } return once(x, 0.4); },
};
function biquad2(x, f) { const y = new Float32Array(x.length); let a = 0, b = 0; const k = 1 - Math.exp((-TAU * f) / RATE); for (let i = 0; i < x.length; i++) { a += (x[i] - a) * k; b += (a - b) * k; y[i] = b; } return y; }
function once(x, peak) { let m = 1e-6; for (const v of x) m = Math.max(m, Math.abs(v)); const n = x.length, f = Math.min(400, n >> 3); for (let i = 0; i < n; i++) x[i] *= (peak / m) * Math.min(1, (n - 1 - i) / f); return x; }
