// Everything beside the roads: guardrails, lamps, signs, the overpass, the lake bridge,
// fences, power lines, farm buildings.

import { LAYER as L, SIGN, SIGNBACK, LAMP, GLOWSIGN } from './static.js';
import { SIGN as R } from '../render/atlas.js';
import { KIND, WORLD, LAKE_LEVEL, vergeDrop, TOWN } from './network.js';
import { barn, house, waterTower } from './architecture.js';
import { clamp, lerp, makeRng, smoothstep } from '../util.js';

const WARM = [1, 0.70, 0.40], COOL = [1, 0.87, 0.70];

export class Roadside {
  constructor(net, terrain, chunks, colliders) {
    Object.assign(this, { net, terrain, chunks, colliders }); this.lamps = []; this.blocked = []; this.rng = makeRng(4242); this.p = {};
  }
  block(x, z, r) { this.blocked.push([x, z, r]); }
  pose(r, s, d) { const p = r.at(s, d, {}); p.yaw = Math.atan2(p.tx, p.tz); return p; }
  frame(kind, x, y, z, yaw) { return this.chunks[kind](x, z).at(x, y, z, yaw); }
  groundY(x, z) { return this.terrain.heightAt(x, z); }
  edgeY(r, s, d) { // surface height a little beyond the pavement
    const p = r.at(s, d, this.p), i = p.i, e = d > 0 ? r.edgeR[i] : r.edgeL[i], o = Math.abs(d) - e;
    if (o <= 0) return p.y; const q = r.at(s, Math.sign(d) * e, this.p).y + vergeDrop(o); return r.span[i] ? q : Math.max(q, this.groundY(p.x, p.z) - 0.05);
  }
  /** Extrude a profile [[d, y], ...] along a road. d is measured from offset base(s). */
  sweep(r, s0, s1, step, base, prof, layer, tint, { kind = 'base', closed = false, y = null, scale = 1 } = {}) {
    const n = Math.max(1, Math.round((s1 - s0) / step)); let prev = null; const A = {};
    for (let k = 0; k <= n; k++) {
      const s = lerp(s0, s1, k / n), D = typeof base === 'function' ? base(s) : base, yy = y === null ? r.at(s, D, A).y : y(s);
      const row = prof.map(([d, h]) => { const q = r.at(s, D + d, A); return [q.x, yy + h, q.z]; });
      if (prev) {
        const b = this.chunks[kind]((prev[0][0] + row[0][0]) / 2, (prev[0][2] + row[0][2]) / 2).at(0, 0, 0).paint(tint); let v = 0;
        for (let i = 0; i < prof.length - (closed ? 0 : 1); i++) { const j = (i + 1) % prof.length, h = Math.hypot(prof[j][0] - prof[i][0], prof[j][1] - prof[i][1]); b.quad(prev[i], row[i], row[j], prev[j], layer, [(s - step) * scale, v, s * scale, v, s * scale, v + h, (s - step) * scale, v + h].map((q) => q)); v += h; }
      }
      prev = row;
    }
  }
  /** W-beam guardrail with posts. side = which way the beam faces (+1 = towards larger d). */
  guardrail(r, s0, s1, off, face, { double = false } = {}) {
    const f = typeof off === 'function' ? off : () => off, prof = [[0, 0.52], [0.075, 0.565], [0.075, 0.62], [0.01, 0.675], [0.075, 0.73], [0.075, 0.785], [0, 0.83]], tint = [0.62, 0.64, 0.65];
    const P = face > 0 ? prof.map(([d, y]) => [d + 0.09, y]) : prof.map(([d, y]) => [-d - 0.09, y]).reverse();
    const y = (s) => this.edgeY(r, s, f(s)); this.sweep(r, s0, s1, 4, f, P, L.metal, tint, { y }); this.sweep(r, s0, s1, 4, f, P.map(([d, h]) => [d - Math.sign(face) * 0.012, h]).reverse(), L.metal, [0.45, 0.46, 0.47], { y, kind: 'detail' });
    if (double) this.sweep(r, s0, s1, 4, f, (face > 0 ? prof.map(([d, h]) => [-d - 0.09, h]).reverse() : prof.map(([d, h]) => [d + 0.09, h])), L.metal, tint, { y });
    for (let s = s0 + 1; s < s1; s += 4) { const p = this.pose(r, s, f(s)); this.frame('detail', p.x, this.edgeY(r, s, f(s)), p.z, p.yaw).paint([0.5, 0.51, 0.52]).box(-0.075, -0.5, -0.06, 0.075, 0.76, 0.06, L.metal, 'y'); if (Math.round((s - s0) / 4) % 6 === 0) for (const q of [1, -1]) { const b = this.chunks.detail(p.x, p.z).paint([1, 0.62, 0.1]); b.picture([-0.04, 0.70, q * 0.066 * 1], [0.04, 0.70, q * 0.066], [0.04, 0.80, q * 0.066], [-0.04, 0.80, q * 0.066], R.white, SIGN); } }
    for (const [s, dir] of [[s0, -1], [s1, 1]]) { const p = this.pose(r, s, f(s)), g = this.edgeY(r, s, f(s)); const b = this.frame('base', p.x, g, p.z, p.yaw).paint(tint); b.box(-0.20, 0.45, dir > 0 ? 0 : -0.35, 0.20, 0.86, dir > 0 ? 0.35 : 0, L.metal); b.paint([1, 0.75, 0.05]); const z = dir > 0 ? 0.355 : -0.355; if (dir > 0) b.picture([-0.18, 0.47, z], [0.18, 0.47, z], [0.18, 0.84, z], [-0.18, 0.84, z], R.chevron, SIGN); else b.picture([0.18, 0.47, z], [-0.18, 0.47, z], [-0.18, 0.84, z], [0.18, 0.84, z], R.chevron, SIGN); }
    for (let s = s0; s < s1; s += 6) { const e = Math.min(s + 6, s1), m = (s + e) / 2, p = this.pose(r, m, f(m)), y0 = this.edgeY(r, m, f(m)); this.colliders.addBox(p.x - Math.sign(face) * -p.tz * (double ? 0 : 0.28), p.z - Math.sign(face) * p.tx * (double ? 0 : 0.28), double ? 0.25 : 0.42, (e - s) / 2 + 0.15, p.yaw, y0 - 1, y0 + 0.9, { bounce: 0.18, rub: 0.24, metal: 1 }); }
  }
  lamp(x, y, z, yaw, { h = 9, arm = 2.2, twin = false, color = COOL, power = 1, solid = true, style = 0 } = {}) {
    const b = this.frame('base', x, y, z, yaw).paint(style ? '#26302c' : [0.52, 0.54, 0.55]);
    if (style) { // town lantern on a fluted post
      b.post(0, 0, 0, 0.7, 0.16, 0.11, L.metal, 8); b.post(0, 0, 0.7, h - 0.5, 0.065, 0.05, L.metal, 8); b.tube([[-0.0, h - 0.55, 0], [0, h - 0.2, 0.3], [0, h - 0.18, 0.7]], 0.03, L.metal, 6); b.post(0, 0.72, h - 0.42, h - 0.18, 0.24, 0.08, L.metal, 10); b.paint([1, 0.86, 0.62]); b.post(0, 0.72, h - 0.62, h - 0.42, 0.13, 0.2, LAMP, 10);
    } else {
      b.post(0, 0, 0, 0.4, 0.17, 0.15, L.metal, 8); b.post(0, 0, 0.4, h, 0.10, 0.06, L.metal, 8);
      for (const q of twin ? [1, -1] : [1]) { b.paint([0.52, 0.54, 0.55]); b.tube([[0, h - 0.15, 0], [0, h + 0.28, q * arm * 0.55], [0, h + 0.34, q * arm]], 0.042, L.metal, 6); b.box(-0.15, h + 0.27, q > 0 ? arm - 0.1 : -arm - 0.6, 0.15, h + 0.41, q > 0 ? arm + 0.6 : -arm + 0.1, L.metal); b.paint([1, 0.93, 0.82]); const a = q > 0 ? arm : -arm - 0.55, e = q > 0 ? arm + 0.55 : -arm; b.quad([-0.12, h + 0.265, a], [0.12, h + 0.265, a], [0.12, h + 0.265, e], [-0.12, h + 0.265, e], LAMP); }
    }
    for (const q of twin ? [1, -1] : [1]) { const o = style ? 0.72 : q * (arm + 0.25); this.lamps.push({ x: x + Math.sin(yaw) * o, y: y + h, z: z + Math.cos(yaw) * o, color, power, h }); }
    if (solid) this.colliders.addPole(x, z, 0.16, y - 1, y + h, {});
  }
  /** A sign on one or two posts, facing direction yaw. */
  sign(x, y, z, yaw, pic, w, h, bottom = 1.9, { posts = 1, back = true, solid = true, color = [0.6, 0.62, 0.62] } = {}) {
    const b = this.frame('base', x, y, z, yaw).paint([1, 1, 1]), t = bottom + h; b.picture([-w / 2, bottom, 0.035], [w / 2, bottom, 0.035], [w / 2, t, 0.035], [-w / 2, t, 0.035], R[pic], SIGN);
    if (back) { b.paint([0.42, 0.43, 0.44]); b.picture([w / 2, bottom, 0.02], [-w / 2, bottom, 0.02], [-w / 2, t, 0.02], [w / 2, t, 0.02], R[pic], SIGNBACK); }
    b.paint(color); for (const q of posts === 1 ? [0] : [-w * 0.32, w * 0.32]) { b.box(q - 0.035, -0.6, -0.03, q + 0.035, posts === 1 ? t - 0.05 : t - 0.1, 0.012, L.metal, 'y'); if (solid) this.colliders.addPole(x + Math.cos(yaw) * q, z - Math.sin(yaw) * q, 0.06, y - 1, y + t, {}); }
  }
  roadSign(r, s, dir, pic, w, h, { off = 2.6, bottom = 1.9, posts = 1 } = {}) {
    const i = Math.round((((s % r.length) + r.length) % r.length) / r.ds) % r.n, d = dir > 0 ? r.edgeR[i] + off : -(r.oneWay ? r.edgeL[i] : r.edgeL[i]) - off, p = this.pose(r, s, d), y = this.edgeY(r, s, d); this.sign(p.x, y, p.z, Math.atan2(-dir * p.tx, -dir * p.tz) + dir * -0.06, pic, w, h, bottom, { posts });
  }
  gantry(r, s, dir, panels) {
    const i = Math.round(s / r.ds) % r.n, m = r.med[i], e = (dir > 0 ? r.edgeR[i] : r.edgeL[i]) + 1.9, d0 = 0.0, p = this.pose(r, s, dir * ((d0 + e) / 2)), a = this.pose(r, s, dir * d0), c = this.pose(r, s, dir * e), yaw = Math.atan2(-dir * p.tx, -dir * p.tz), base = Math.max(this.edgeY(r, s, dir * 5), 0), span = e - d0, H = 6.4, b = this.frame('base', p.x, base, p.z, yaw).paint([0.55, 0.57, 0.58]);
    for (const q of [-1, 1]) { const x = (q * span) / 2; b.post(x, 0, -1, H + 1.9, 0.19, 0.15, L.metal, 10); this.colliders.addPole(p.x + Math.cos(yaw) * x, p.z - Math.sin(yaw) * x, 0.3, base - 1, base + H, {}); }
    for (const y of [H, H + 1.5]) for (const z of [-0.35, 0.35]) b.tube([[-span / 2, y, z], [span / 2, y, z]], 0.055, L.metal, 5);
    const n = Math.round(span / 1.5); const D = this.frame('detail', p.x, base, p.z, yaw).paint([0.5, 0.52, 0.53]); for (let k = 0; k < n; k++) { const x0 = -span / 2 + (span * k) / n, x1 = -span / 2 + (span * (k + 1)) / n; for (const z of [-0.35, 0.35]) D.tube([[x0, k % 2 ? H : H + 1.5, z], [x1, k % 2 ? H + 1.5 : H, z]], 0.03, L.metal, 4); D.tube([[x0, H, -0.35], [x0, H, 0.35]], 0.025, L.metal, 4); D.tube([[x0, H + 1.5, -0.35], [x0, H + 1.5, 0.35]], 0.025, L.metal, 4); }
    for (const [lane, pic, w, h] of panels) { const x = (lane - (d0 + e) / 2); b.paint([1, 1, 1]); b.picture([x - w / 2, H - 0.5, 0.48], [x + w / 2, H - 0.5, 0.48], [x + w / 2, H - 0.5 + h, 0.48], [x - w / 2, H - 0.5 + h, 0.48], R[pic], SIGN); b.paint([0.4, 0.41, 0.42]); b.picture([x + w / 2, H - 0.5, 0.44], [x - w / 2, H - 0.5, 0.44], [x - w / 2, H - 0.5 + h, 0.44], [x + w / 2, H - 0.5 + h, 0.44], R[pic], SIGN); }
  }

  highway() {
    const r = this.net.main, z = r.zones, rnd = this.rng, L_ = r.length;
    // Median barrier, broken nowhere; outer barriers above steep banks and at the ramps.
    this.guardrail(r, z.hwFull - 20, z.hwOutFull + 20, 0, 1, { double: true });
    const need = (s, sd) => { const i = Math.round(s / r.ds) % r.n, e = sd > 0 ? r.edgeR[i] : r.edgeL[i], p = r.at(s, sd * (e + 11), this.p); return r.at(s, 0, {}).y - this.groundY(p.x, p.z) > 1.7; };
    const noRail = (s, sd) => { const a = sd > 0 ? [z.offS - 230, z.offS + 330] : [z.offS - 230, z.offS + 330], c = [z.onS - 330, z.onS + 230]; return (s > a[0] && s < a[1]) || (s > c[0] && s < c[1]) || (s > 1500 && s < 1560); };
    for (const sd of [1, -1]) for (const [a, b] of [[z.hwIn + 40, z.hwOut - 30]]) { let from = null; for (let s = a; s <= b; s += 8) { const on = !noRail(s, sd) && (need(s, sd) || need(s + 24, sd) || need(s - 24, sd) || (s > 2280 && s < 2460)); if (on && from === null) from = s; if ((!on || s + 8 > b) && from !== null) { if (s - from > 30) this.guardrail(r, from, s, (q) => sd * (r.lerpAt(sd > 0 ? r.edgeR : r.edgeL, q) + 0.75), -sd); from = null; } } }
    // Lighting through the interchange, in the median.
    for (let s = z.offS - 160; s < z.onS + 170; s += 48) { const p = this.pose(r, s, 0.0); if (Math.abs(p.x) < 14) continue; this.lamp(p.x + p.tx * 1.2, this.edgeY(r, s, 0), p.z + p.tz * 1.2, p.yaw + Math.PI / 2, { h: 11, arm: 2.6, twin: true, power: 1.25, solid: false }); }
    // Overhead signs, both directions.
    const mid = (z.offS + z.onS) / 2, W = 5.0, H = 2.5, inner = 7.0, outer = 11.6;
    this.gantry(r, z.offS - 640, 1, [[inner, 'gThru', W * 0.86, H * 0.86], [outer, 'gAhead', W * 0.86, H * 0.86]]); this.gantry(r, z.offS - 120, 1, [[inner, 'gThru', W * 0.86, H * 0.86], [outer + 1.6, 'gExit', W * 0.86, H * 0.86]]);
    this.gantry(r, z.onS + 640, -1, [[inner, 'gBack', W * 0.9, H * 0.7], [outer, 'gAhead', W * 0.86, H * 0.86]]); this.gantry(r, z.onS + 120, -1, [[inner, 'gBack', W * 0.9, H * 0.7], [outer + 1.6, 'gExit', W * 0.86, H * 0.86]]); this.gantry(r, z.hwOutFull - 330, 1, [[9.2, 'gLake', W, H]]);
    const gore = (S, dir) => { const p = this.pose(r, S, dir * 20.2); this.sign(p.x, this.edgeY(r, S, dir * 20.2), p.z, Math.atan2(-dir * p.tx, -dir * p.tz), 'exitGore', 1.7, 1.7, 1.5, { posts: 2 }); }; gore(z.offS + 176, 1); gore(z.onS - 176, -1);
    for (const [s, d, pic] of [[z.hwFull + 60, 1, 'lim65'], [z.onS + 330, 1, 'lim65'], [z.hwOutFull - 60, -1, 'lim65'], [z.offS - 330, -1, 'lim65'], [z.hwOutFull - 10, 1, 'lim55'], [z.hwFull + 10, -1, 'lim55']]) this.roadSign(r, s, d, pic, 0.95, 1.14, { off: 1.9 });
    this.roadSign(r, z.onS - 60, 1, 'wMerge', 1.15, 1.15, { off: 2 }); this.roadSign(r, z.offS + 60, -1, 'wMerge', 1.15, 1.15, { off: 2 }); for (const [s, d] of [[z.hwFull + 160, 1], [z.onS + 420, 1], [z.offS - 420, -1], [z.hwOutFull - 200, -1]]) this.roadSign(r, s, d, 'route7', 0.9, 0.9, { off: 2 });
    for (let s = z.hwIn + 200; s < z.hwOut; s += 402) for (const d of [1, -1]) if (!noRail(s, d)) this.roadSign(r, s, d, 'marker', 0.3, 0.72, { off: 1.3, bottom: 1.1 });
    // Raised lane reflectors and roadside delineators.
    for (let s = z.hwIn + 90; s < z.hwOut - 90; s += 12) for (const sd of [1, -1]) { const i = Math.round(s / r.ds), d = sd * (r.med[i] + r.shIn[i] + r.laneW[i]), p = this.pose(r, s + 6, d); const b = this.frame('detail', p.x, p.y, p.z, p.yaw).paint([0.75, 0.75, 0.72]); b.box(-0.05, 0, -0.05, 0.05, 0.018, 0.05, L.plain, 'y'); b.paint([1, 1, 1]); const q = sd > 0 ? -1 : 1; if (q < 0) b.picture([0.045, 0.003, -0.052], [-0.045, 0.003, -0.052], [-0.045, 0.017, -0.05], [0.045, 0.017, -0.05], R.white, SIGN); else b.picture([-0.045, 0.003, 0.052], [0.045, 0.003, 0.052], [0.045, 0.017, 0.05], [-0.045, 0.017, 0.05], R.white, SIGN); }
    for (const [s, sd, pic] of [[z.hwFull + 260, 1, 'bill0'], [z.onS + 540, -1, 'bill1'], [z.onS + 760, 1, 'bill2'], [z.offS - 480, -1, 'bill0']]) { const p = this.pose(r, s, sd * 34), y = this.groundY(p.x, p.z), yaw = Math.atan2(-p.tx, -p.tz) + sd * -0.25 * (sd > 0 ? 1 : 1), b = this.frame('base', p.x, y, p.z, sd > 0 ? yaw : yaw + Math.PI * 0 + 0); b.paint([0.45, 0.46, 0.47]); b.post(0, 0, -1, 6, 0.42, 0.38, L.metal, 12); b.box(-6.2, 6, -0.35, 6.2, 6.3, 0.3, L.metal); b.box(-6.1, 6.3, -0.1, 6.1, 11.2, 0.1, L.plain, 'Z'); b.paint([1, 1, 1]); b.picture([-6.1, 6.3, 0.12], [6.1, 6.3, 0.12], [6.1, 11.2, 0.12], [-6.1, 11.2, 0.12], R[pic], GLOWSIGN); b.picture([6.1, 6.3, -0.12], [-6.1, 6.3, -0.12], [-6.1, 11.2, -0.12], [6.1, 11.2, -0.12], R[pic === 'bill1' ? 'bill2' : 'bill1'], GLOWSIGN); this.colliders.addPole(p.x, p.z, 0.5, y - 1, y + 8, {}); this.block(p.x, p.z, 16); }
  }
  overpass() {
    const c = this.net.connector, o = c.overS, a = o - 29, e = o + 29, W = (s) => c.lerpAt(c.edgeR, s) + 0.05, conc = [0.95, 0.94, 0.92];
    const deck = (sd) => [[0, 0.0], [0.0, 0.86], [0.10, 0.90], [0.30, 0.90], [0.40, 0.0], [0.45, -0.55], [0.1, -0.62], [-0.5, -0.62]].map(([d, y]) => [sd * d, y]);
    for (const sd of [1, -1]) { const P = deck(sd); this.sweep(c, a - 5, e + 5, 3, (s) => sd * W(s), sd > 0 ? P : P.slice().reverse(), L.cement, conc); this.guard(c, a - 5, e + 5, (s) => sd * (W(s) + 0.2)); this.sweep(c, a - 5, e + 5, 6, (s) => sd * (W(s) + 0.2), sd > 0 ? [[-0.03, 1.2], [-0.03, 1.27], [0.03, 1.27], [0.03, 1.2]] : [[0.03, 1.2], [0.03, 1.27], [-0.03, 1.27], [-0.03, 1.2]].reverse().reverse(), L.metal, [0.6, 0.62, 0.62], { closed: true, kind: 'detail' }); for (let s = a - 5; s <= e + 5; s += 2.5) { const p = this.pose(c, s, sd * (W(s) + 0.2)); this.frame('detail', p.x, p.y, p.z, p.yaw).paint([0.6, 0.62, 0.62]).box(-0.03, 0.9, -0.03, 0.03, 1.2, 0.03, L.metal, 'yY'); } }
    this.sweep(c, a, e, 4, 0, [[5.2, -0.60], [-5.2, -0.60]], L.cement, conc); for (const d of [-3.9, -1.3, 1.3, 3.9]) this.sweep(c, a, e, 4, d, [[0.28, -0.6], [0.28, -0.78], [0.10, -0.85], [0.10, -1.45], [0.30, -1.52], [0.30, -1.66], [-0.30, -1.66], [-0.30, -1.52], [-0.10, -1.45], [-0.10, -0.85], [-0.28, -0.78], [-0.28, -0.6]], L.cement, conc);
    // Piers in the median and at the shoulders, abutment walls at the ends.
    for (const off of [0, -16.8, 16.8]) { const s = o + off, p = this.pose(c, s, 0), top = p.y - 1.66, g = Math.min(this.groundY(p.x, p.z), top - 4.5); const b = this.frame('base', p.x, 0, p.z, p.yaw).paint(conc); b.box(-5.0, top - 0.95, -0.5, 5.0, top, 0.5, L.cement); for (const x of [-3.3, 0, 3.3]) { b.post(x, 0, g - 1, top - 0.95, 0.42, 0.42, L.cement, 16); this.colliders.addPole(p.x + Math.cos(p.yaw) * x, p.z - Math.sin(p.yaw) * x, 0.45, g - 1, top, {}); } if (off) for (const x of [-4.3, 4.3]) this.block(p.x, p.z, 8); }
    for (const [s, q] of [[a, 1], [e, -1]]) { const p = this.pose(c, s, 0), b = this.frame('base', p.x, p.y, p.z, p.yaw).paint(conc); if (q > 0) b.box(-5.8, -5.2, -0.9, 5.8, -0.55, 0.15, L.cement, 'y'); else b.box(-5.8, -5.2, -0.15, 5.8, -0.55, 0.9, L.cement, 'y'); }
    for (const sd of [1, -1]) for (const [s0, s1] of [[a - 62, a - 5], [e + 5, e + 46]]) this.guardrail(c, s0, s1, (s) => sd * (c.lerpAt(c.edgeR, s) + 0.6), -sd);
  }
  /** Colliders for a parapet or railing. */
  guard(r, s0, s1, off, h = 1.2) { for (let s = s0; s < s1; s += 6) { const e = Math.min(s + 6, s1), m = (s + e) / 2, d = off(m), p = this.pose(r, m, d + Math.sign(d) * 0.22); this.colliders.addBox(p.x, p.z, 0.4, (e - s) / 2 + 0.15, p.yaw, p.y - 1, p.y + h, { bounce: 0.1, rub: 0.38 }); } }

  bridge() {
    const r = this.net.main, z = r.zones, a = z.brIn, e = z.brOut, w = (s) => r.lerpAt(r.edgeR, s), white = [0.93, 0.93, 0.91], conc = [0.95, 0.94, 0.91], steel = '#c9cfd2';
    for (const sd of [1, -1]) {
      const P = [[0, 0], [0.0, 0.42], [0.06, 0.46], [0.34, 0.46], [0.40, 0.16], [1.9, 0.16], [2.15, 0.0], [2.3, -0.7], [1.3, -1.75], [0.2, -1.95]].map(([d, y]) => [sd * d, y]); this.sweep(r, a - 8, e + 8, 4, (s) => sd * w(s), sd > 0 ? P : P.slice().reverse(), L.cement, conc);
      this.guard(r, a - 8, e + 8, (s) => sd * w(s));
      const rail = (y, t, kind) => this.sweep(r, a - 8, e + 8, 8, (s) => sd * (w(s) + 1.95), sd > 0 ? [[-t, y], [-t, y + 2 * t], [t, y + 2 * t], [t, y]] : [[-t, y], [t, y], [t, y + 2 * t], [-t, y + 2 * t]].reverse(), L.metal, steel, { closed: true, kind }); rail(1.12, 0.035, 'base'); rail(0.75, 0.018, 'detail'); rail(0.45, 0.018, 'detail'); this.sweep(r, a - 8, e + 8, 8, (s) => sd * (w(s) + 0.2), sd > 0 ? [[-0.04, 0.78], [-0.04, 0.88], [0.04, 0.88], [0.04, 0.78]] : [[-0.04, 0.78], [0.04, 0.78], [0.04, 0.88], [-0.04, 0.88]].reverse(), L.metal, steel, { closed: true });
      for (let s = a - 8; s <= e + 8; s += 2) { const p = this.pose(r, s, sd * (w(s) + 1.95)); this.frame('detail', p.x, p.y, p.z, p.yaw).paint(steel).box(-0.025, 0.16, -0.025, 0.025, 1.12, 0.025, L.metal, 'yY'); if (Math.round(s) % 4 === 0) { const q = this.pose(r, s, sd * (w(s) + 0.2)); this.frame('detail', q.x, q.y, q.z, q.yaw).paint(steel).box(-0.04, 0.46, -0.04, 0.04, 0.8, 0.04, L.metal, 'yY'); } }
      for (let s = a + 12; s < e; s += 44) { const p = this.pose(r, s, sd * (w(s) + 1.1)); this.lamp(p.x, p.y + 0.16, p.z, p.yaw + (sd > 0 ? -Math.PI / 2 : Math.PI / 2), { h: 8, arm: 1.7, power: 0.9, color: COOL, solid: false }); }
    }
    this.sweep(r, a - 8, e + 8, 8, 0, [[7.2, -1.95], [-7.2, -1.95]], L.cement, conc); this.sweep(r, a, e, 8, 0, [[3.2, -1.95], [2.2, -2.7], [-2.2, -2.7], [-3.2, -1.95]], L.cement, conc);
    for (let s = a - 14; s < e + 14; s += 8) { const p = this.pose(r, s, 0); this.block(p.x, p.z, 15); }
    // Two pylons and their cable fans.
    const len = e - a, s1 = a + len * 0.27, s2 = e - len * 0.27, H = 52;
    for (const s of [s1, s2]) {
      const p = this.pose(r, s, 0), W = w(s) + 3.5, y0 = p.y, b = this.frame('base', p.x, 0, p.z, p.yaw).paint(white), foot = LAKE_LEVEL - 9;
      for (const sd of [1, -1]) { const X = (y) => sd * lerp(W + 1.6, W * 0.30, smoothstep(y0 + 4, y0 + H, y) * 0.92 + 0.08 * clamp((y - foot) / (y0 - foot), 0, 1)); const ys = [foot, LAKE_LEVEL + 1, y0 - 4, y0 + 4, y0 + 12, y0 + 20, y0 + 28, y0 + 36, y0 + 44, y0 + H]; for (let k = 0; k < ys.length - 1; k++) { const ya = ys[k], yb = ys[k + 1], q0 = lerp(1.55, 0.95, k / 9), q1 = lerp(1.55, 0.95, (k + 1) / 9), t0 = lerp(2.3, 1.5, k / 9), t1 = lerp(2.3, 1.5, (k + 1) / 9), xa = X(ya), xb = X(yb); const A = [[xa - q0, ya, t0], [xa + q0, ya, t0], [xa + q0, ya, -t0], [xa - q0, ya, -t0]], B = [[xb - q1, yb, t1], [xb + q1, yb, t1], [xb + q1, yb, -t1], [xb - q1, yb, -t1]]; for (let i = 0; i < 4; i++) { const j = (i + 1) % 4; b.quad(A[i], A[j], B[j], B[i], L.cement); } } this.colliders.addBox(p.x + Math.cos(p.yaw) * sd * (W + 1), p.z - Math.sin(p.yaw) * sd * (W + 1), 1.7, 2.4, p.yaw, y0 - 5, y0 + 20, {}); b.box(X(LAKE_LEVEL) - 4, foot, -5, X(LAKE_LEVEL) + 4, LAKE_LEVEL + 1.6, 5, L.cement, 'y'); }
      b.box(-W - 0.4, y0 - 5.2, -1.6, W + 0.4, y0 - 2.8, 1.6, L.cement); b.box(-W * 0.62, y0 + 25, -1.0, W * 0.62, y0 + 27.4, 1.0, L.cement); b.box(-W * 0.42, y0 + H - 3.4, -1.3, W * 0.42, y0 + H - 0.4, 1.3, L.cement); b.paint([1, 0.05, 0.03]); b.box(-0.22, y0 + H - 0.4, -0.22, 0.22, y0 + H + 0.15, 0.22, LAMP, 'y');
      for (const sd of [1, -1]) for (const dir of [1, -1]) for (let k = 0; k < 10; k++) { const ds = 13 + k * 12.6, S = s + dir * ds; if (S < a - 4 || S > e + 4) continue; const q = this.pose(r, S, sd * (w(S) + 2.05)), top = y0 + H - 5 - (9 - k) * 2.05, xT = sd * lerp(W + 1.6, W * 0.30, smoothstep(y0 + 4, y0 + H, top) * 0.92 + 0.08), T = [p.x + Math.cos(p.yaw) * xT, top, p.z - Math.sin(p.yaw) * xT]; const c = this.chunks.base((q.x + p.x) / 2, (q.z + p.z) / 2).at(0, 0, 0).paint([0.86, 0.87, 0.87]); c.tube([[q.x, q.y + 0.1, q.z], T], 0.075, L.plain, 6); this.frame('detail', q.x, q.y, q.z, q.yaw).paint(steel).box(-0.2, 0, -0.3, 0.2, 0.35, 0.3, L.metal, 'y'); }
    }
    for (const [s, q] of [[a - 6, 1], [e + 6, -1]]) { const p = this.pose(r, s, 0), b = this.frame('base', p.x, p.y, p.z, p.yaw).paint(conc); b.box(-8.2, -9, q > 0 ? -5 : -0.6, 8.2, -0.12, q > 0 ? 0.6 : 5, L.cement, 'yY'); this.block(p.x, p.z, 14); }
    for (const sd of [1, -1]) for (const [s0, s1b] of [[a - 90, a - 8], [e + 8, e + 90]]) this.guardrail(r, s0, s1b, (s) => sd * (r.lerpAt(r.edgeR, s) + 0.65), -sd);
  }

  country() {
    const r = this.net.main, c = this.net.connector, z = r.zones, rnd = this.rng, len = r.length;
    const kindAt = (road, s) => road.kind[Math.round((((s % road.length) + road.length) % road.length) / road.ds) % road.n];
    // Warning signs and chevrons for real bends, by curvature.
    for (const r of [this.net.main, this.net.ridge]) {
    for (const dir of [1, -1]) {
      let last = -1e9; for (let k = 0; k < r.n; k++) { const i = dir > 0 ? k : r.n - 1 - k, s = i * r.ds; if (r.kind[i] !== KIND.COUNTRY) continue; const kap = r.kappa[i] * dir, trav = k * r.ds; if (Math.abs(kap) > 0.0062 && trav - last > 150 && Math.abs(r.kappa[r.idx(i - dir * 6)]) <= Math.abs(kap)) { this.roadSign(r, s - dir * 75, dir, kap > 0 ? 'wRight' : 'wLeft', 1.05, 1.05); last = trav; } }
    }
    let lastC = -1e9; for (let i = 0; i < r.n; i += 1) { const s = i * r.ds; if (r.kind[i] !== KIND.COUNTRY || Math.abs(r.kappa[i]) < 0.0098 || s - lastC < 13) continue; lastC = s; const sd = r.kappa[i] > 0 ? -1 : 1, d = sd * ((sd > 0 ? r.edgeR[i] : r.edgeL[i]) + 2.1), p = this.pose(r, s, d), y = this.edgeY(r, s, d); for (const q of [1, -1]) { const yaw = Math.atan2(-q * p.tx, -q * p.tz) + (r.kappa[i] > 0 ? 1 : -1) * -0.35 * q, flip = (r.kappa[i] > 0) === (q > 0); const b = this.frame('base', p.x, y, p.z, yaw).paint([1, 1, 1]), u = R.chevron, U = flip ? u : [u[2], u[1], u[0], u[3]]; b.picture([-0.33, 1.1, 0.03], [0.33, 1.1, 0.03], [0.33, 1.98, 0.03], [-0.33, 1.98, 0.03], U, SIGN); if (q > 0) { b.paint([0.55, 0.56, 0.57]); b.box(-0.035, -0.5, -0.03, 0.035, 1.9, 0.02, L.metal, 'y'); } } this.colliders.addPole(p.x, p.z, 0.05, y - 1, y + 2, {}); }
    }
    for (const [s, d, pic] of [[z.townOut + 60, 1, 'lim45'], [z.brOut + 60, 1, 'lim45'], [z.townIn - 70, 1, 'lim25'], [z.townOut + 70, -1, 'lim25'], [z.townIn - 60, -1, 'lim45'], [z.hwIn - 40, 1, 'lim55'], [z.brIn - 60, -1, 'lim55']]) this.roadSign(r, s, d, pic, 0.72, 0.86);
    this.roadSign(r, z.brOut + 700, 1, 'wHill', 1.05, 1.05); this.roadSign(r, z.townIn - 420, -1, 'wHill', 1.05, 1.05); this.roadSign(r, z.brOut + 220, 1, 'gTown', 3.0, 1.12, { posts: 2, bottom: 1.6, off: 3.4 }); this.roadSign(r, z.hwIn - 260, -1, 'gTown', 3.0, 1.12, { posts: 2, bottom: 1.6, off: 3.4 }); this.roadSign(r, z.townOut + 260, 1, 'route7', 0.8, 0.8); this.roadSign(c, 120, 1, 'lim45', 0.72, 0.86); this.roadSign(c, 320, -1, 'lim25', 0.72, 0.86); this.roadSign(c, c.sNear(0, -622) - 28, 1, 'stopSign', 0.85, 0.85, { off: 2.2 }); this.roadSign(c, c.length - 16, 1, 'stopSign', 0.85, 0.85, { off: 2.2 }); for (const q of [this.net.rampS, this.net.rampN]) this.roadSign(q, q.crossS - 13, 1, 'stopSign', 0.85, 0.85, { off: 2.4 });
    for (const [s, dir] of [[z.townIn - 24, 1], [z.townOut + 26, -1]]) { const i = Math.round((s % len) / r.ds) % r.n, d = dir * (r.edgeR[i] + 5.5), p = this.pose(r, s, d), y = this.edgeY(r, s, d), yaw = Math.atan2(-dir * p.tx, -dir * p.tz); this.sign(p.x, y, p.z, yaw + dir * -0.15, 'welcome', 4.2, 2.1, 0.75, { posts: 2, color: '#5d4a36' }); const b = this.frame('base', p.x, y, p.z, yaw).paint([1, 1, 1]); b.box(-2.6, -0.6, -0.4, 2.6, 0.55, 0.35, L.stone, 'y'); this.colliders.addBox(p.x, p.z, 2.6, 0.45, yaw, y - 1, y + 2, {}); this.block(p.x, p.z, 7); }
    // Delineators with reflectors along the two-lane roads.
    for (const road of [r, c, this.net.ridge]) for (let s = 30; s < road.length - (road.id === 4 ? 70 : 20); s += 32) { if (kindAt(road, s) !== KIND.COUNTRY) continue; const i = Math.round(s / road.ds) % road.n; for (const sd of [1, -1]) { const d = sd * ((sd > 0 ? road.edgeR[i] : road.edgeL[i]) + 0.95), p = this.pose(road, s, d), y = this.edgeY(road, s, d), b = this.frame('detail', p.x, y, p.z, p.yaw).paint([0.86, 0.86, 0.84]); if (this.net.project(p.x, p.z) > 1) continue; b.box(-0.05, -0.3, -0.02, 0.05, 0.95, 0.02, L.plain, 'y'); b.paint(sd > 0 ? [1, 1, 1] : [1, 0.62, 0.08]); b.picture([0.035, 0.74, -0.024], [-0.035, 0.74, -0.024], [-0.035, 0.90, -0.024], [0.035, 0.90, -0.024], R.white, SIGN); b.paint(sd > 0 ? [1, 0.62, 0.08] : [1, 1, 1]); b.picture([-0.035, 0.74, 0.024], [0.035, 0.74, 0.024], [0.035, 0.90, 0.024], [-0.035, 0.90, 0.024], R.white, SIGN); } }
    // Guardrail on the outside of high bends.
    for (const sd of [1, -1]) { let from = null; for (let s = z.brOut + 120; s < z.townIn - 60; s += 8) { const i = Math.round(s / r.ds) % r.n, e = sd > 0 ? r.edgeR[i] : r.edgeL[i], p = r.at(s, sd * (e + 9), this.p), on = r.at(s, 0, {}).y - this.groundY(p.x, p.z) > 2.0 && r.kappa[i] * sd < 0.004; if (on && from === null) from = s; if (!on && from !== null) { if (s - from > 24) this.guardrail(r, from - 6, s + 6, (q) => sd * (r.lerpAt(sd > 0 ? r.edgeR : r.edgeL, q) + 1.45), -sd); from = null; } } }
    // Post-and-rail fences where fields and meadows meet the road.
    for (const [road, s0, s1] of [[r, z.townOut + 80, z.hwIn - 30], [c, 90, c.sNear(0, -622) - 70], [r, z.brOut + 330, z.townIn - 110]]) for (const sd of [1, -1]) {
      let run = 0, prev = null; const old = rnd.chance(0.5); for (let s = s0; s < s1; s += 2.7) {
        if (run <= 0) run = rnd.range(60, 260) * (rnd.chance(0.3) ? -1 : 1) || 1; if (run < 0) { run += 2.7; if (run >= 0) run = 0; prev = null; continue; } run -= 2.7;
        const i = Math.round(s / road.ds) % road.n, d = sd * ((sd > 0 ? road.edgeR[i] : road.edgeL[i]) + 9.2), p = this.pose(road, s, d), y = this.groundY(p.x, p.z); if (this.terrain.edgeAt(p.x, p.z) < 7.5 || this.terrain.controlAt(p.x, p.z, 2) > 0.5 || y < LAKE_LEVEL + 2) { prev = null; continue; }
        const b = this.frame('detail', p.x, y, p.z, p.yaw).paint(old ? [0.78, 0.76, 0.73] : [1.15, 1.12, 1.08]); b.box(-0.06, -0.3, -0.06, 0.06, 1.25, 0.06, L.planks, 'y'); const q = [p.x, y, p.z]; if (prev) { const k = this.chunks.detail(p.x, p.z).at(0, 0, 0); for (const h of [0.42, 0.78, 1.12]) k.tube([[prev[0], prev[1] + h, prev[2]], [q[0], q[1] + h + 0.01, q[2]]], 0.045, L.planks, 4); if (Math.round(s / 2.7) % 2 === 0) this.colliders.addBox((prev[0] + q[0]) / 2, (prev[2] + q[2]) / 2, 0.08, 2.7, p.yaw, y - 1, y + 1.3, { wood: 1, bounce: 0.05 }); } prev = q;
      }
    }
    // Power line: along the west road and Mill Road.
    for (const [road, s0, s1, sd] of [[r, z.townOut + 40, z.hwIn - 10, 1], [c, 60, c.sNear(0, -622) - 120, -1], [r, z.townIn - 880, z.townIn - 60, 1]]) {
      let prev = null; for (let s = s0; s < s1; s += 46) {
        const i = Math.round(s / road.ds) % road.n, d = sd * (road.edgeR[i] + 6.4), p = this.pose(road, s, d), y = this.groundY(p.x, p.z), H = 9.6, b = this.frame('base', p.x, y, p.z, p.yaw).paint([0.62, 0.55, 0.47]); b.post(0, 0, -1, H, 0.15, 0.10, L.planks, 8); b.box(-1.25, H - 0.75, -0.06, 1.25, H - 0.6, 0.06, L.planks); const tips = [-1.1, 0.35, 1.1].map((x) => { this.chunks.detail(p.x, p.z).at(p.x, y, p.z, p.yaw).paint([0.5, 0.35, 0.28]).post(x, 0, H - 0.6, H - 0.42, 0.05, 0.03, L.plain, 6); return [p.x + Math.cos(p.yaw) * x, y + H - 0.42, p.z - Math.sin(p.yaw) * x]; }); if (Math.round((s - s0) / 46) % 5 === 2) { b.paint([0.55, 0.57, 0.57]); b.post(0.42, 0, H - 2.5, H - 1.4, 0.24, 0.24, L.metal, 10, true); }
        this.colliders.addPole(p.x, p.z, 0.17, y - 1, y + H, {}); this.block(p.x, p.z, 3.5); if (prev) for (let k = 0; k < 3; k++) { const A = prev[k], B = tips[k], pts = []; for (let q = 0; q <= 8; q++) { const t = q / 8; pts.push([lerp(A[0], B[0], t), lerp(A[1], B[1], t) - 4 * 0.75 * t * (1 - t), lerp(A[2], B[2], t)]); } this.chunks.base((A[0] + B[0]) / 2, (A[2] + B[2]) / 2).at(0, 0, 0).paint([0.05, 0.05, 0.05]).tube(pts, 0.016, L.plain, 3); } prev = tips;
      }
    }
    // Farmsteads.
    const farm = (road, s, side, k) => {
      const i = Math.round(s / road.ds) % road.n, p = this.pose(road, s, side * (road.edgeR[i] + 46)), yaw = Math.atan2(-side * -p.tz, -side * p.tx), y = this.flat(p.x, p.z, 16); let b = this.frame('base', p.x, y, p.z, yaw), d = this.chunks.detail(p.x, p.z); barn(b, d, rnd); this.colliders.addBox(p.x, p.z, 10.2, 6.2, yaw, y - 2, y + 9, {}); this.colliders.addPole(p.x + Math.cos(yaw) * 14 - Math.sin(yaw), p.z - Math.sin(yaw) * 14 - Math.cos(yaw), 2.4, y - 2, y + 13, {}); this.block(p.x, p.z, 24);
      const q = this.pose(road, s - 46, side * (road.edgeR[i] + 30)), hy = this.flat(q.x, q.z, 8); b = this.frame('base', q.x, hy, q.z, yaw); d = this.chunks.detail(q.x, q.z); house(b, d, k, rnd); const cx = q.x - Math.sin(yaw) * 4.4, cz = q.z - Math.cos(yaw) * 4.4; this.colliders.addBox(cx, cz, 6, 4.8, yaw, hy - 2, hy + 8, {}); this.block(q.x, q.z, 16);
    }; farm(r, 380, 1, 0); farm(c, 720, 1, 5); farm(r, z.brOut + 980, -1, 9); farm(r, z.townIn - 560, -1, 2);
    // Round bales on the mown fields.
    let bales = 0; for (let k = 0; k < 5000 && bales < 150; k++) { const x = rnd.range(-1500, 560), zz = rnd.range(-560, 1120); if (Math.round(this.terrain.controlAt(x, zz, 1) * 255 / 40) !== 3 || this.terrain.edgeAt(x, zz) > 130) continue; const y = this.groundY(x, zz), a = rnd() * 6.28, b = this.frame('base', x, y, zz, a).paint([1, 0.96, 0.85]); const seg = 14, rad = 0.78; for (let i = 0; i < seg; i++) { const p = (i / seg) * 6.2832, q = ((i + 1) / seg) * 6.2832, A = [-0.65, rad + Math.sin(p) * rad, Math.cos(p) * rad], B = [0.65, A[1], A[2]], C = [0.65, rad + Math.sin(q) * rad, Math.cos(q) * rad], D = [-0.65, C[1], C[2]]; b.quad(B, A, D, C, L.wheat); b.quad([0.65, rad, 0], B, C, C, L.wheat, [1, 1, 1.5, 1, 1.5, 1.5, 1.5, 1.5]); b.quad([-0.65, rad, 0], D, A, A, L.wheat, [1, 1, 1.5, 1, 1.5, 1.5, 1.5, 1.5]); } this.colliders.addBox(x, zz, 0.66, 0.8, a, y - 1, y + 1.5, { bounce: 0.05 }); bales++; }
  }
  /** Ridge Road, the lookout at its end and the logging track. */
  ridge() {
    const r = this.net.ridge, t = this.net.track, c = this.net.connector, len = r.length, rnd = this.rng, wood = [0.70, 0.58, 0.45], stone = [0.95, 0.93, 0.88];
    // Guardrail wherever the ground falls away.
    for (const sd of [1, -1]) { let from = null; for (let s = 112; s < len - 66; s += 8) { const i = Math.round(s / r.ds), p = r.at(s, sd * (r.edgeR[i] + 9), this.p), on = r.at(s, 0, {}).y - this.groundY(p.x, p.z) > 1.5; if (on && from === null) from = s; if ((!on || s + 8 >= len - 66) && from !== null) { if (s - from > 20) this.guardrail(r, from - 5, s + 5, sd * (r.edgeR[i] + 1.35), -sd); from = null; } } }
    this.roadSign(c, c.sNear(0, -560), 1, 'gRidge', 3.0, 1.08, { posts: 2, bottom: 1.6, off: 3.2 }); this.roadSign(r, 15, -1, 'stopSign', 0.85, 0.85, { off: 2.2 }); this.roadSign(r, 92, 1, 'lim25', 0.72, 0.86); this.roadSign(r, len - 170, 1, 'point', 2.4, 0.86, { posts: 2, bottom: 1.2 }); this.roadSign(r, len - 120, -1, 'wHill', 1.05, 1.05);
    // Track signs where the bare earth starts, at both ends.
    for (const [s, dir] of [[26, 1], [t.length - 40, -1]]) { const p = this.pose(t, s, dir * 5.4), y = this.groundY(p.x, p.z); this.sign(p.x, y, p.z, Math.atan2(-dir * p.tx, -dir * p.tz), 'track', 1.9, 0.78, 1.0, { posts: 2, color: '#5d4a36' }); this.block(p.x, p.z, 5); }

    // The lookout: a low stone wall round the car park, with a gap for the track.
    const W = (s) => -(r.lerpAt(r.edgeL, s) + 0.1), cap = [[0, -0.9], [0, 0.62], [0.06, 0.70], [-0.42, 0.70], [-0.36, 0.62], [-0.36, -0.9]]; this.sweep(r, len - 60, len - 23, 3, W, cap.slice().reverse(), L.stone, stone); this.guard(r, len - 60, len - 23, W, 0.8);
    const e = this.pose(r, len, 0), b = this.frame('base', e.x, e.y, e.z, e.yaw).paint(stone); b.box(-15.6, -0.9, 0, 1.5, 0.66, 0.42, L.stone, 'y'); b.box(-15.65, 0.62, -0.05, 1.55, 0.72, 0.47, L.stone, 'y'); { const m = this.pose(r, len, 7); this.colliders.addBox(m.x + m.tx * 0.2, m.z + m.tz * 0.2, 8.6, 0.25, e.yaw, e.y - 1, e.y + 0.8, { bounce: 0.1, rub: 0.38 }); }
    for (const s of [len - 54, len - 46, len - 38]) { // benches and coin telescopes facing the lake
      const p = this.pose(r, s, W(s) + 1.5), k = this.frame('base', p.x, p.y, p.z, p.yaw + Math.PI / 2).paint([0.16, 0.17, 0.17]); for (const x of [-0.7, 0.7]) { k.box(x - 0.04, 0, -0.22, x + 0.04, 0.42, 0.22, L.metal, 'y'); k.tube([[x, 0.4, -0.2], [x, 0.9, -0.32]], 0.025, L.metal, 5); } k.paint(wood); for (const z of [-0.16, 0, 0.16]) k.box(-0.95, 0.42, z - 0.065, 0.95, 0.46, z + 0.065, L.planks); for (const y of [0.58, 0.76]) k.box(-0.95, y, -0.30, 0.95, y + 0.12, -0.26, L.planks); this.colliders.addBox(p.x, p.z, 0.95, 0.25, p.yaw + Math.PI / 2, p.y - 1, p.y + 0.9, { wood: 1 });
      const q = this.pose(r, s + 4, W(s + 4) + 0.8), g = this.frame('base', q.x, q.y, q.z, q.yaw + Math.PI / 2).paint([0.16, 0.30, 0.34]); g.post(0, 0, 0, 0.06, 0.2, 0.18, L.metal, 12, true); g.post(0, 0, 0.06, 1.25, 0.05, 0.045, L.metal, 10); g.tube([[0, 1.38, -0.26], [0, 1.38, 0.10], [0, 1.38, 0.34]], [0.10, 0.13, 0.15], L.metal, 12); g.paint([0.02, 0.02, 0.02]); g.tube([[0, 1.38, 0.335], [0, 1.38, 0.345]], 0.12, L.plain, 12); this.colliders.addPole(q.x, q.z, 0.12, q.y - 1, q.y + 1.5, {});
    }
    for (const s of [len - 50, len - 8]) { const p = this.pose(r, s, r.lerpAt(r.edgeR, s) + 1.0); this.lamp(p.x, this.edgeY(r, s, r.lerpAt(r.edgeR, s) + 1.0), p.z, p.yaw + Math.PI / 2, { h: 7.5, arm: 1.8, power: 0.9, color: WARM }); }
    for (let k = 0; k < 7; k++) for (let j = -2; j <= 2; j++) { const p = this.pose(r, len - 40 + j * (9 + k * 5), -(24 + k * 17)); this.block(p.x, p.z, 11 + k * 1.6); } // keep the view open

    // Fire watch tower beside the car park.
    { const p = this.pose(r, len - 28, 30), y = this.flat(p.x, p.z, 7), h = 15, k = this.frame('base', p.x, y, p.z, p.yaw), d = this.frame('detail', p.x, y, p.z, p.yaw); this.block(p.x, p.z, 11); this.colliders.addBox(p.x, p.z, 2.9, 2.9, p.yaw, y - 2, y + h, {});
      const q = (v) => lerp(2.8, 1.7, v / h); k.paint(wood); for (const [a, b2] of [[1, 1], [1, -1], [-1, 1], [-1, -1]]) k.tube([[a * 2.8, -0.6, b2 * 2.8], [a * 1.7, h, b2 * 1.7]], 0.15, L.planks, 8);
      for (let v = 0; v < h - 1; v += 3.6) { const u = Math.min(h - 0.2, v + 3.6), a = q(v), n = q(u); for (const f of [(x, w) => [x, w], (x, w) => [-x, -w], (x, w) => [w, -x], (x, w) => [-w, x]]) { const A = f(-a, a), B = f(a, a), C = f(n, n), D = f(-n, n); d.paint(wood, 0.85); d.tube([[A[0], v, A[1]], [C[0], u, C[1]]], 0.06, L.planks, 5); d.tube([[B[0], v, B[1]], [D[0], u, D[1]]], 0.06, L.planks, 5); k.paint(wood); k.tube([[D[0], u, D[1]], [C[0], u, C[1]]], 0.08, L.planks, 5); } }
      k.paint(wood); k.box(-3.1, h, -3.1, 3.1, h + 0.16, 3.1, L.planks); k.paint([0.50, 0.38, 0.30]); k.box(-2.1, h + 0.16, -2.1, 2.1, h + 1.2, 2.1, L.planks, 'y'); k.paint([0.10, 0.13, 0.15]); k.box(-2.04, h + 1.2, -2.04, 2.04, h + 2.4, 2.04, L.plain, 'yY'); k.paint(wood); for (const [a, b2] of [[1, 1], [1, -1], [-1, 1], [-1, -1], [0, 1], [0, -1], [1, 0], [-1, 0]]) k.box(a * 2.05 - 0.07, h + 1.2, b2 * 2.05 - 0.07, a * 2.05 + 0.07, h + 2.4, b2 * 2.05 + 0.07, L.planks, 'yY'); k.paint([0.36, 0.20, 0.15]); const R2 = 2.9, y0 = h + 2.36; for (const [a, b2] of [[[-R2, R2], [R2, R2]], [[R2, R2], [R2, -R2]], [[R2, -R2], [-R2, -R2]], [[-R2, -R2], [-R2, R2]]]) { k.quad([a[0], y0, a[1]], [b2[0], y0, b2[1]], [0, y0 + 1.5, 0], [0, y0 + 1.5, 0], L.seam); k.quad([b2[0], y0, b2[1]], [a[0], y0, a[1]], [0, y0 + 0.05, 0], [0, y0 + 0.05, 0], L.planks); }
      d.paint(wood); for (const s of [1, -1]) for (const [x0, z0, x1, z1] of [[-3, s * 3, 3, s * 3], [s * 3, -3, s * 3, 3]]) { for (const v of [0.65, 1.1]) d.tube([[x0, h + v, z0], [x1, h + v, z1]], 0.04, L.planks, 5); for (let n = 0; n <= 4; n++) d.box(lerp(x0, x1, n / 4) - 0.04, h, lerp(z0, z1, n / 4) - 0.04, lerp(x0, x1, n / 4) + 0.04, h + 1.1, lerp(z0, z1, n / 4) + 0.04, L.planks, 'y'); }
      for (const x of [-0.28, 0.28]) k.tube([[x, 0, 3.35], [x, h, 2.6]], 0.045, L.planks, 5); for (let v = 0.35; v < h; v += 0.35) d.tube([[-0.28, v, 3.35 - 0.05 * v], [0.28, v, 3.35 - 0.05 * v]], 0.025, L.planks, 4); }
    // Radio mast on the hill behind, with red lights that show from the highway at night.
    { const p = this.pose(r, len - 60, 74), y = this.flat(p.x, p.z, 5), h = 46, k = this.frame('base', p.x, y, p.z, 0.4), d = this.frame('detail', p.x, y, p.z, 0.4), P = [0, 1, 2].map((i) => [Math.cos(i * 2.094), Math.sin(i * 2.094)]), q = (v) => lerp(1.5, 0.35, v / h); this.block(p.x, p.z, 9); this.colliders.addPole(p.x, p.z, 1.6, y - 1, y + h, {});
      for (let v = 0, n = 0; v < h; v += 2.875, n++) { const u = v + 2.875, a = q(v), g = q(u), col = Math.floor(n / 2) % 2 ? [0.86, 0.85, 0.82] : [0.62, 0.09, 0.05]; k.paint(col); P.forEach(([cx, cz], i) => { const [ex, ez] = P[(i + 1) % 3]; k.paint(col); k.tube([[cx * a, v, cz * a], [cx * g, u, cz * g]], 0.07, L.metal, 5); k.tube([[cx * a, v, cz * a], [ex * g, u, ez * g]], 0.035, L.metal, 4); d.paint(col); d.tube([[cx * g, u, cz * g], [ex * g, u, ez * g]], 0.03, L.metal, 4); }); }
      k.paint([0.86, 0.85, 0.82]); k.post(0, 0, h, h + 5, 0.05, 0.03, L.metal, 6); for (const [v, x] of [[33, 0.9], [36, -0.8]]) k.tube([[x, v, 0.5], [x, v, 0.75]], [0.7, 0.62], L.plain, 16); for (const v of [h + 0.1, h * 0.5]) { k.paint([1, 0.05, 0.03]); for (const [cx, cz] of v > h ? [[0.3, 0]] : P) k.post(cx * q(Math.min(v, h)) * 1.1, cz * q(Math.min(v, h)) * 1.1, v, v + 1.0, 0.5, 0.42, LAMP, 10, true); }
      k.paint([0.8, 0.8, 0.77]); k.box(3, -0.3, -1.4, 6.2, 2.5, 1.4, L.cement, 'y'); }

    // Down the track: a cabin and stacked timber.
    { const s = t.length * 0.60, sd = 1, p = this.pose(t, s, sd * 20), y = this.flat(p.x, p.z, 8), yaw = Math.atan2(sd * p.tz, -sd * p.tx), k = this.frame('base', p.x, y, p.z, yaw); house(k, this.chunks.detail(p.x, p.z), 5, rnd); this.colliders.addBox(p.x - Math.sin(yaw) * 4.4, p.z - Math.cos(yaw) * 4.4, 6, 4.8, yaw, y - 2, y + 8, {}); this.block(p.x, p.z, 17); }
    for (const [f, sd] of [[0.22, -1], [0.24, -1], [0.47, 1], [0.78, -1], [0.80, -1]]) { const p = this.pose(t, t.length * f, sd * 8), y = this.flat(p.x, p.z, 1), k = this.frame('base', p.x, y - 0.05, p.z, p.yaw), R2 = 0.27; this.block(p.x, p.z, 7); this.colliders.addBox(p.x, p.z, 1.6, 3, p.yaw, y - 1, y + 1.9, { bounce: 0.05 });
      for (let row = 0; row < 4; row++) for (let i = 0; i < 6 - row; i++) { const x = (i - (5 - row) / 2) * R2 * 2.02, h = R2 + row * R2 * 1.75, a = rnd.range(2.7, 3.1), g = rnd.range(0.86, 1.04) * R2; k.paint([0.85, 0.80, 0.74], rnd.range(0.8, 1)); k.tube([[x, h, -a], [x, h, a]], g, L.bark, 10); k.paint([0.80, 0.62, 0.40], rnd.range(0.8, 1)); for (const z of [-a - 0.005, a + 0.005]) k.tube(z > 0 ? [[x, h, z - 0.01], [x, h, z]] : [[x, h, z + 0.01], [x, h, z]], [g * 0.97, 0.01], L.planks, 10); } }
  }
  /** Level the ground under a building a little and return its height. */
  flat(x, z, r) { const y = this.groundY(x, z), t = this.terrain, c = 2.5; for (let j = -Math.ceil((r + 12) / c); j <= Math.ceil((r + 12) / c); j++) for (let i = -Math.ceil((r + 12) / c); i <= Math.ceil((r + 12) / c); i++) { const u = Math.round((x - WORLD.x0) / c) + i, v = Math.round((z - WORLD.z0) / c) + j; if (u < 0 || v < 0 || u >= t.w || v >= t.h) continue; const k = v * t.w + u, d = Math.hypot(i * c, j * c), w = (1 - smoothstep(r, r + 11, d)) * smoothstep(6, 14, t.edge[k]); t.height[k] = lerp(t.height[k], y, w); } return y - 0.02; }
  build() { this.country(); this.highway(); this.overpass(); this.bridge(); this.ridge(); const x = -455, z = 446, b = this.frame('base', x, TOWN.y + 0.1, z, 0); waterTower(b, this.chunks.detail(x, z)); this.colliders.addPole(x, z, 1, TOWN.y - 1, TOWN.y + 30, {}); this.block(x, z, 13); return this; }
}
