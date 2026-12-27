// Parametric buildings: walls with real window openings, shopfronts, houses with pitched
// roofs, and the one-off buildings of Harrow.

import { LAYER, SIGN, WINDOW, SHOPWINDOW, LAMP, GLOWSIGN, FAR } from './static.js';
import { SIGN as R } from '../render/atlas.js';

const L = LAYER;

/**
 * Wall in the local x-y plane at depth z, facing +z, with window openings.
 * rows: [{y0, y1, w: [[x0, x1], ...]}] bottom to top. Each opening gets reveals, a frame,
 * a sill and glass. o: {layer, depth, frame, sill, lintel, glass, hole: [x0, x1, y0, y1] left open for a door}
 */
export function wall(b, d, x0, x1, y0, y1, z, rows, o) {
  const t = b.tint, H = o.hole, q = (a, c, e, f) => {
    if (c <= a + 0.005 || f <= e + 0.005) return; if (H && a < H[1] - 0.001 && c > H[0] + 0.001 && e < H[3] - 0.001 && f > H[2] + 0.001) { const l = Math.max(a, H[0]), g = Math.min(c, H[1]); q(a, H[0], e, f); q(H[1], c, e, f); q(l, g, e, H[2]); q(l, g, H[3], f); return; }
    b.quad([a, e, z], [c, e, z], [c, f, z], [a, f, z], o.layer, [a, e, c, e, c, f, a, f]);
  };
  let y = y0; const dp = o.depth ?? 0.13;
  for (const r of rows) {
    q(x0, x1, y, r.y0); let x = x0;
    for (const [a, c] of r.w) { q(x, a, r.y0, r.y1); x = c; } q(x, x1, r.y0, r.y1); y = r.y1;
    for (const [a, c] of r.w) {
      const zi = z - dp, e = r.y0, f = r.y1;
      b.quad([a, e, z], [a, e, zi], [a, f, zi], [a, f, z], o.layer, [0, e, dp, e, dp, f, 0, f], 1, [0.9, 0.5, 0.4, 0.8]); b.quad([c, e, zi], [c, e, z], [c, f, z], [c, f, zi], o.layer, [0, e, dp, e, dp, f, 0, f], 1, [0.5, 0.9, 0.8, 0.4]);
      b.quad([a, f, zi], [c, f, zi], [c, f, z], [a, f, z], o.layer, null, 1, [0.35, 0.35, 0.7, 0.7]); b.quad([a, e, z], [c, e, z], [c, e, zi], [a, e, zi], o.layer);
      const g = (r.glass ?? WINDOW) + b.rand() * 0.98; b.paint([1, 1, 1]); b.quad([a, e, zi], [c, e, zi], [c, f, zi], [a, f, zi], g, [a, e, c, e, c, f, a, f]);
      // Frame and glazing bars.
      b.paint(o.frame || [0.8, 0.8, 0.78]); const w = 0.055, zz = zi + 0.035; const bar = (p0, q0, p1, q1) => d.quad([p0, q0, zz], [p1, q0, zz], [p1, q1, zz], [p0, q1, zz], L.plain);
      d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; d.paint(o.frame || [0.8, 0.8, 0.78]);
      bar(a, e, a + w, f); bar(c - w, e, c, f); bar(a + w, e, c - w, e + w); bar(a + w, f - w, c - w, f);
      if (r.bars !== 0) { const m = (e + f) / 2; bar(a + w, m - 0.022, c - w, m + 0.022); if (r.bars === 2 || c - a > 1.5) { const h = (a + c) / 2; bar(h - 0.02, e + w, h + 0.02, f - w); } }
      if (o.sill) { d.paint(o.sill); d.box(a - 0.09, e - 0.09, z - 0.02, c + 0.09, e, z + 0.09, L.plain, 'z'); }
      if (o.lintel) { d.paint(o.lintel); d.box(a - 0.12, f, z - 0.02, c + 0.12, f + 0.2, z + 0.045, L.stone, 'z'); }
      b.paint(t);
    }
  }
  q(x0, x1, y, y1);
}
const spread = (x0, x1, n, w) => { const s = (x1 - x0) / n; return Array.from({ length: n }, (_, i) => [x0 + s * (i + 0.5) - w / 2, x0 + s * (i + 0.5) + w / 2]); };

const SHOP_STYLES = [
  { layer: L.brick, tint: [1, 1, 1], trim: '#d9d2c2', frame: '#2b2f2c' }, { layer: L.brick_buff, tint: [1, 1, 1], trim: '#8a8174', frame: '#3b2a20' },
  { layer: L.stucco, tint: '#c9bda0', trim: '#efe9da', frame: '#40372c' }, { layer: L.brick, tint: '#d8c4b6', trim: '#e8e4da', frame: '#e8e4da' },
  { layer: L.stone, tint: [1, 1, 1], trim: '#cfc8b8', frame: '#262a2e' }, { layer: L.stucco, tint: '#8fa3a0', trim: '#e6e4dc', frame: '#e9e7e0' },
  { layer: L.siding, tint: '#b8a78c', trim: '#f0ece2', frame: '#f0ece2' }, { layer: L.brick, tint: '#b7aba6', trim: '#ded8cb', frame: '#1f3a34' }, { layer: L.stucco, tint: '#b26a4e', trim: '#eadfcb', frame: '#f0e8d8' },
];
const AWNING = ['#7c2a26', '#24473c', '#28405f', '#b98a35', '#514c46', '#8d4a2c'];

/** A main-street shop, front along local x from 0 to w, door on the pavement at z = 0. */
export function shop(b, d, w, depth, floors, k, rnd, ends = 0) {
  const s = SHOP_STYLES[k % SHOP_STYLES.length], gf = 3.95, fh = 3.35, h = gf + fh * (floors - 1) + 0.55, tint = s.tint; b.rand = rnd;
  const D = () => { d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; return d; }; D();
  // Shopfront: stall riser, big panes, recessed door.
  const doorX = rnd.pick([0.25, 0.5, 0.72]) * w, dw = 0.62, pil = 0.38, zf = -0.18, y1 = 2.95; b.paint(tint);
  for (const [a, c] of [[0, pil], [w - pil, w]]) b.box(a, 0, zf, c, gf - 0.15, 0.03, s.layer, 'zyY');
  const fr = s.frame; const panes = []; if (doorX - dw > pil + 0.4) panes.push([pil, doorX - dw - 0.12]); if (doorX + dw < w - pil - 0.4) panes.push([doorX + dw + 0.12, w - pil]);
  for (const [a, c] of panes) {
    b.paint(fr); b.box(a, 0, zf - 0.05, c, 0.52, -0.06, L.plain, 'zy'); b.paint([1, 1, 1]); b.quad([a, 0.52, zf + 0.04], [c, 0.52, zf + 0.04], [c, y1, zf + 0.04], [a, y1, zf + 0.04], FAR + SHOPWINDOW + rnd() * 0.98, [a, 0.52, c, 0.52, c, y1, a, y1]);
    d.paint(fr); const n = Math.max(1, Math.round((c - a) / 1.9)); for (let i = 0; i <= n; i++) { const x = a + ((c - a) * i) / n; d.box(x - 0.035, 0.52, zf + 0.02, x + 0.035, y1, zf + 0.11, L.plain, 'zyY'); } d.box(a, 2.35, zf + 0.02, c, 2.41, zf + 0.09, L.plain, 'z'); d.box(a, y1 - 0.06, zf, c, y1 + 0.02, zf + 0.12, L.plain, 'z');
  }
  const zd = zf - 1.0; b.paint([0.55, 0.52, 0.48]); b.quad([doorX - dw - 0.12, 0.02, zf], [doorX + dw + 0.12, 0.02, zf], [doorX + dw, 0.02, zd], [doorX - dw, 0.02, zd], L.concrete); b.paint(fr, 0.6); b.quad([doorX - dw - 0.12, y1, zd], [doorX + dw + 0.12, y1, zd], [doorX + dw + 0.12, y1, zf], [doorX - dw - 0.12, y1, zf], L.plain);
  b.quad([doorX - dw - 0.12, 0, zf + 0.04], [doorX - dw, 0, zd], [doorX - dw, y1, zd], [doorX - dw - 0.12, y1, zf + 0.04], L.plain); b.quad([doorX + dw, 0, zd], [doorX + dw + 0.12, 0, zf + 0.04], [doorX + dw + 0.12, y1, zf + 0.04], [doorX + dw, y1, zd], L.plain);
  b.paint(fr, 0.75); b.quad([doorX - dw, 2.18, zd], [doorX + dw, 2.18, zd], [doorX + dw, y1, zd], [doorX - dw, y1, zd], L.plain); b.quad([doorX - dw, 0, zd], [doorX + dw, 0, zd], [doorX + dw, 2.18, zd], [doorX - dw, 2.18, zd], FAR + L.plain); b.paint([1, 1, 1]); b.quad([doorX - dw + 0.14, 0.35, zd + 0.02], [doorX + dw - 0.14, 0.35, zd + 0.02], [doorX + dw - 0.14, 2.1, zd + 0.02], [doorX - dw + 0.14, 2.1, zd + 0.02], FAR + SHOPWINDOW + rnd() * 0.98, [0.4, 0.4, 1.4, 0.4, 1.4, 2.2, 0.4, 2.2]);
  // Fascia with the name, lit from above at night.
  b.paint(fr); b.box(pil * 0.4, y1, zf, w - pil * 0.4, gf - 0.1, 0.05, L.plain, 'zy'); const sw = Math.min(w - 1.0, 5.6), sh = sw * 0.1875 > 0.8 ? 0.8 : sw * 0.1875; b.paint([1, 1, 1]); b.picture([w / 2 - sh * 2.667, 3.0, 0.062], [w / 2 + sh * 2.667, 3.0, 0.062], [w / 2 + sh * 2.667, 3.0 + sh, 0.062], [w / 2 - sh * 2.667, 3.0 + sh, 0.062], R[`shop${k % 18}`], GLOWSIGN);
  if (rnd.chance(0.62)) {
    const c = rnd.pick(AWNING), striped = rnd.chance(0.4), a = pil, e = w - pil, zo = 1.25, yt = y1 + 0.05, yl = 2.45; b.paint(c); const A = [a, yl, zo], B = [e, yl, zo], C = [e, yt, 0.05], E = [a, yt, 0.05];
    if (striped) { const n = Math.max(1, Math.round((e - a) / 2)); for (let i = 0; i < n; i++) { const p = a + ((e - a) * i) / n, q = a + ((e - a) * (i + 1)) / n; b.picture([p, yl, zo], [q, yl, zo], [q, yt, 0.05], [p, yt, 0.05], R.awning); } } else b.quad(A, B, C, E, L.plain);
    b.paint(c, 0.45); b.quad(E, C, B, A, L.plain); b.paint(c); b.box(a, yl - 0.22, zo - 0.015, e, yl, zo + 0.015, L.plain); b.quad([a, yl, zo], [a, yt, 0.05], [a, yl - 0.02, 0.05], [a, yl - 0.2, zo], L.plain); b.quad([e, yl - 0.2, zo], [e, yl - 0.02, 0.05], [e, yt, 0.05], [e, yl, zo], L.plain);
  } else for (const x of [0.25, 0.75]) { d.paint('#2a2a2a'); d.tube([[w * x, gf - 0.02, 0.05], [w * x, gf + 0.10, 0.35], [w * x, gf - 0.08, 0.55]], 0.018, L.metal, 5); d.post(w * x, 0.55, gf - 0.2, gf - 0.06, 0.13, 0.03, L.metal, 8); }
  // Upper floors.
  const n = Math.max(2, Math.round(w / 2.7)), ww = Math.min(1.25, (w / n) * 0.52), rows = []; for (let f = 1; f < floors; f++) rows.push({ y0: gf + (f - 1) * fh + 0.75, y1: gf + (f - 1) * fh + 2.65, w: spread(0.25, w - 0.25, n, ww), bars: k % 3 });
  b.paint(tint); wall(b, d, 0, w, gf - 0.1, h, 0, rows, { layer: s.layer, frame: fr, sill: s.trim, lintel: s.layer === L.stucco || s.layer === L.siding ? null : s.trim });
  // Cornice, parapet, roof and the plain sides and back.
  b.paint(s.trim); b.box(-0.05, h - 0.42, -0.05, w + 0.05, h - 0.24, 0.16, L.plain, 'z'); b.box(-0.1, h - 0.24, -0.05, w + 0.1, h - 0.02, 0.28, L.plain, 'z'); b.box(-0.08, h, -0.32, w + 0.08, h + 0.09, 0.12, L.cement); if (s.layer !== L.siding) { const m = Math.round(w / 0.55); for (let i = 0; i < m; i++) { const x = ((i + 0.5) * w) / m; d.paint(s.trim, 0.85); d.box(x - 0.08, h - 0.6, 0, x + 0.08, h - 0.42, 0.13, L.plain, 'zY'); } } else b.box(0, gf - 0.1, 0, w, gf + 0.02, 0.1, L.plain, 'z');
  const side = s.layer === L.stucco ? L.stucco : s.layer === L.siding ? L.siding : L.brick; b.paint(s.layer === L.stone ? [0.9, 0.85, 0.8] : tint, 0.95); b.box(0, 0, -depth, w, h, 0, side, 'ZyY'); b.box(0, h, -depth, 0.25, h + 0.02, 0, L.cement, 'y');
  b.paint([0.62, 0.6, 0.58]); b.quad([0.25, h - 0.45, -0.3], [w - 0.25, h - 0.45, -0.3], [w - 0.25, h - 0.45, -depth + 0.25], [0.25, h - 0.45, -depth + 0.25], L.gravel); b.paint(tint, 0.7); b.quad([w - 0.25, h - 0.45, -0.32], [0.25, h - 0.45, -0.32], [0.25, h, -0.32], [w - 0.25, h, -0.32], side);
  for (let i = 0; i < 2; i++) { const x = rnd.range(1.2, w - 2.6), z = -rnd.range(4, depth - 3); d.paint([0.75, 0.76, 0.76]); d.box(x, h - 0.45, z - 1, x + 1.5, h + 0.55, z, L.metal, 'y'); }
  for (let f = 0; f < floors; f++) for (const x of [0.3, 0.7]) { const y = f * fh + 1.2; d.paint([1, 1, 1]); d.quad([w * x + 0.5, y, -depth - 0.012], [w * x - 0.5, y, -depth - 0.012], [w * x - 0.5, y + 1.4, -depth - 0.012], [w * x + 0.5, y + 1.4, -depth - 0.012], WINDOW + rnd() * 0.98, [0, 0.8, 1, 0.8, 1, 2.2, 0, 2.2]); }
  // Walls that stand free at the end of a row: windows, a painted advertisement, a side door, pipes.
  for (const e of [1, 2]) if (ends & e) {
    const p = (u, y, o) => (e === 1 ? [-o, y, -depth + u] : [w + o, y, -u]), front = e === 1 ? depth : 0, dir = e === 1 ? -1 : 1, at = (q) => front + dir * q, pane = (q, y, pw, ph) => {
      const a = at(q) - pw / 2, c = at(q) + pw / 2; b.paint([1, 1, 1]); b.quad(p(a, y, 0.012), p(c, y, 0.012), p(c, y + ph, 0.012), p(a, y + ph, 0.012), WINDOW + rnd() * 0.98, [a, 0.6, c, 0.6, c, 0.6 + ph, a, 0.6 + ph]);
      const bar = (u0, u1, y0, y1, out, col) => { d.paint(col); const A = p(u0, 0, 0), B = p(u1, 0, out); d.box(Math.min(A[0], B[0]), y0, Math.min(A[2], B[2]), Math.max(A[0], B[0]), y1, Math.max(A[2], B[2]), L.plain); }; bar(a - 0.08, c + 0.08, y - 0.12, y, 0.10, s.trim); bar(a - 0.06, c + 0.06, y + ph, y + ph + 0.16, 0.05, s.trim); bar(a - 0.05, a + 0.02, y, y + ph, 0.045, fr); bar(c - 0.02, c + 0.05, y, y + ph, 0.045, fr); bar(a, c, y + ph / 2 - 0.03, y + ph / 2 + 0.03, 0.04, fr);
    };
    for (let f = 1; f < floors; f++) for (const q of floors > 1 && f === 1 ? [depth - 5.2, depth - 2.4] : [2.6, 6.2, depth - 5.2, depth - 2.4]) pane(q, gf + (f - 1) * fh + 0.8, 1.05, 1.75); pane(depth - 3.4, 1.3, 1.3, 1.3);
    const m = floors > 1 ? 5.4 : 3.6, y0 = floors > 1 ? 3.3 : 1.25, c = at(1.2 + m / 2), H = m * 0.5; b.paint([0.80, 0.78, 0.74]); b.picture(p(c - m / 2, y0, 0.015), p(c + m / 2, y0, 0.015), p(c + m / 2, y0 + H, 0.015), p(c - m / 2, y0 + H, 0.015), R[`bill${k % 3}`], SIGN);
    { const u = at(depth - 6.4); b.paint(fr, 0.8); b.quad(p(u - 0.48, 0.05, 0.02), p(u + 0.48, 0.05, 0.02), p(u + 0.48, 2.12, 0.02), p(u - 0.48, 2.12, 0.02), L.plain); const l = p(u, 0, 0.16); d.paint('#2a2a2a'); d.box(l[0] - 0.09, 2.32, l[2] - 0.12, l[0] + 0.09, 2.44, l[2] + 0.12, L.metal); } const g = p(at(depth - 0.5), 0, 0.07); d.paint([0.6, 0.6, 0.58]); d.post(g[0], 0, g[2], h - 0.5, 0.05, 0.05, L.metal, 7); const j = p(at(depth - 8.2), 0, 0.10); d.paint([0.5, 0.52, 0.52]); d.box(j[0] - 0.1, 0.9, j[2] - 0.32, j[0] + 0.1, 1.75, j[2] + 0.32, L.metal);
  }
  return { h, doorX, dw, zd, panes, y1, k, frame: fr };
}

const HOUSE = [
  { layer: L.siding, tint: '#e9e5da' }, { layer: L.siding, tint: '#9fb0b5' }, { layer: L.siding, tint: '#d9c596' }, { layer: L.brick, tint: [1, 1, 1] }, { layer: L.siding, tint: '#8f9a83' },
  { layer: L.stucco, tint: '#cdbb9a' }, { layer: L.brick_buff, tint: [1, 1, 1] }, { layer: L.siding, tint: '#a4574a' }, { layer: L.siding, tint: '#5f7384' }, { layer: L.stone, tint: '#e6ddcf' },
];
const ROOFS = ['#6e6a66', '#5a4a40', '#4b5258', '#77665a', '#3f3d3c'];
/** Gable roof over x0..x1 (ridge along x), z0 back .. z1 front. */
export function gable(b, x0, x1, z0, z1, y, rise, over, roof, tint, wallLayer, wallTint) {
  const zm = (z0 + z1) / 2, half = (z1 - z0) / 2, k = rise / half, e = over, yr = y + rise, ye = y - e * k, t = 0.12;
  b.paint(tint); const sl = Math.hypot(half + e, rise + e * k), wd = x1 - x0 + 2 * e;
  b.quad([x0 - e, ye + t, z1 + e], [x1 + e, ye + t, z1 + e], [x1 + e, yr + t, zm], [x0 - e, yr + t, zm], roof, [0, 0, wd, 0, wd, sl, 0, sl]); b.quad([x1 + e, ye + t, z0 - e], [x0 - e, ye + t, z0 - e], [x0 - e, yr + t, zm], [x1 + e, yr + t, zm], roof, [0, 0, wd, 0, wd, sl, 0, sl]);
  b.paint([0.85, 0.84, 0.8]); for (const [z, s] of [[z1 + e, 1], [z0 - e, -1]]) { const a = [x0 - e, ye - 0.06, z], c = [x1 + e, ye - 0.06, z], c2 = [x1 + e, ye + t, z], a2 = [x0 - e, ye + t, z]; if (s > 0) b.quad(a, c, c2, a2, L.plain); else b.quad(c, a, a2, c2, L.plain); }
  b.paint([0.85, 0.84, 0.8], 0.55); b.quad([x0 - e, ye - 0.06, z1 + e], [x0 - e, yr - 0.06, zm], [x1 + e, yr - 0.06, zm], [x1 + e, ye - 0.06, z1 + e], L.plain); b.quad([x1 + e, ye - 0.06, z0 - e], [x1 + e, yr - 0.06, zm], [x0 - e, yr - 0.06, zm], [x0 - e, ye - 0.06, z0 - e], L.plain);
  b.paint([0.85, 0.84, 0.8]); for (const [x, s] of [[x1 + e, 1], [x0 - e, -1]]) for (const [za, zb] of [[z1 + e, zm], [zm, z0 - e]]) { const ya = za === zm ? yr : ye, yb = zb === zm ? yr : ye, A = [x, ya - 0.14, za], B = [x, yb - 0.14, zb], C = [x, yb + t, zb], D = [x, ya + t, za]; if (s > 0) b.quad(A, B, C, D, L.plain); else b.quad(B, A, D, C, L.plain); }
  b.paint(wallTint); for (const [x, s] of [[x1, 1], [x0, -1]]) { const a = b.vert(x, y, z1, s, 0, 0, 0, y, wallLayer), c = b.vert(x, y, z0, s, 0, 0, z1 - z0, y, wallLayer), q = b.vert(x, yr, zm, s, 0, 0, half, yr, wallLayer); if (s > 0) b.tri(a, c, q); else b.tri(a, q, c); }
}
/** Detached house, front door facing +z, centred on local x = 0, front wall at z = 0. */
export function house(b, d, k, rnd) {
  const s = HOUSE[k % HOUSE.length], w = rnd.range(8.6, 11.5), dep = rnd.range(7.6, 9.2), two = rnd.chance(0.66), h = two ? 5.7 : 3.05, x0 = -w / 2, x1 = w / 2, base = 0.42, roof = rnd.pick(ROOFS), fr = '#efece4'; b.rand = rnd;
  const D = () => { d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; }; D();
  b.paint([0.8, 0.78, 0.74]); b.box(x0 - 0.05, -0.4, -dep - 0.05, x1 + 0.05, base, 0.05, L.cement, 'y');
  const side = rnd.chance(0.5) ? 1 : -1, door = side * w * 0.22, rows = [], win = (y0, y1, xs, ww) => ({ y0: base + y0, y1: base + y1, w: xs.map((x) => [x - ww / 2, x + ww / 2]).sort((p, q) => p[0] - q[0]), bars: k % 2 ? 2 : 1 });
  rows.push({ ...win(0.75, 2.25, [-side * w * 0.27], 1.9), glass: FAR + WINDOW }); if (two) rows.push(win(3.45, 4.95, [-w * 0.3, 0, w * 0.3], 1.05));
  const o = { layer: s.layer, frame: fr, sill: fr, depth: 0.1 }; b.paint(s.tint); wall(b, d, x0, x1, base, base + h, 0, rows, { ...o, hole: [door - 0.5, door + 0.5, base, base + 2.08] });
  const put = (x, z, yaw) => { const [ox, oy, oz, c, q] = [b.ox, b.oy, b.oz, b.cs, b.sn], X = ox + x * c + z * q, Z = oz - x * q + z * c, a = Math.atan2(q, c) + yaw; return [() => { b.ox = X; b.oz = Z; b.cs = Math.cos(a); b.sn = Math.sin(a); }, () => { b.ox = ox; b.oy = oy; b.oz = oz; b.cs = c; b.sn = q; }]; };
  for (const [x, z, yaw, len, cols] of [[x1, -dep / 2, Math.PI / 2, dep, [-dep * 0.22, dep * 0.24]], [x0, -dep / 2, -Math.PI / 2, dep, [dep * 0.18]], [0, -dep, Math.PI, w, [-w * 0.3, w * 0.05, w * 0.32]]]) { const [go, back] = put(x, z, yaw); go(); b.paint(s.tint); const rr = [{ ...win(0.95, 2.2, cols, 1.0), glass: FAR + WINDOW }]; if (two) rr.push(win(3.55, 4.85, cols, 1.0)); wall(b, d, -len / 2, len / 2, base, base + h, 0, rr, o); back(); }
  gable(b, x0, x1, -dep, 0, base + h, rnd.range(2.3, 3.1), 0.45, L.shingle, roof, s.layer, s.tint); D();
  b.paint(fr); for (const x of [x0, x1]) for (const z of [0, -dep]) { const a = x < 0 ? x - 0.03 : x - 0.1, e = z === 0 ? z - 0.1 : z - 0.03; b.box(a, base, e, a + 0.13, base + h, e + 0.13, L.plain, 'yY'); }
  // Door, steps, porch.
  const dc = rnd.pick(['#7a2323', '#23405a', '#2f4a36', '#3a3026', '#c7a13c']); b.paint(dc); b.picture([door - 0.5, base, 0.03], [door + 0.5, base, 0.03], [door + 0.5, base + 2.08, 0.03], [door - 0.5, base + 2.08, 0.03], R.door, FAR + SIGN); d.paint(fr); d.box(door - 0.62, base, 0, door - 0.5, base + 2.2, 0.07, L.plain, 'z'); d.box(door + 0.5, base, 0, door + 0.62, base + 2.2, 0.07, L.plain, 'z'); d.box(door - 0.62, base + 2.08, 0, door + 0.62, base + 2.24, 0.08, L.plain, 'z');
  const pw = rnd.chance(0.5) ? w : 3.4, pd = 1.9, pc = pw === w ? 0 : door; b.paint([0.75, 0.73, 0.69]); b.box(pc - pw / 2, -0.4, 0, pc + pw / 2, base - 0.03, pd, L.cement, 'yz'); b.box(door - 0.8, -0.4, pd, door + 0.8, base - 0.2, pd + 0.35, L.cement, 'yz'); b.box(door - 0.8, -0.4, pd + 0.35, door + 0.8, 0.02, pd + 0.7, L.cement, 'yz');
  const ph = base + 2.55; b.paint(fr); const np = Math.max(2, Math.round(pw / 2.6) + 1); for (let i = 0; i < np; i++) { const x = pc - pw / 2 + 0.12 + ((pw - 0.24) * i) / (np - 1); if (Math.abs(x - door) < 0.8) continue; b.box(x - 0.065, base - 0.03, pd - 0.2, x + 0.065, ph, pd - 0.07, L.plain, 'yY'); } b.box(pc - pw / 2, ph, pd - 0.25, pc + pw / 2, ph + 0.2, pd - 0.02, L.plain);
  b.paint(roof); b.quad([pc - pw / 2 - 0.25, ph + 0.18, pd + 0.2], [pc + pw / 2 + 0.25, ph + 0.18, pd + 0.2], [pc + pw / 2 + 0.25, ph + 0.75, 0], [pc - pw / 2 - 0.25, ph + 0.75, 0], L.shingle); b.paint(fr, 0.6); b.quad([pc - pw / 2 - 0.25, ph + 0.7, 0], [pc + pw / 2 + 0.25, ph + 0.7, 0], [pc + pw / 2 + 0.25, ph + 0.13, pd + 0.2], [pc - pw / 2 - 0.25, ph + 0.13, pd + 0.2], L.plain); b.paint(fr); b.box(pc - pw / 2 - 0.25, ph + 0.06, pd + 0.17, pc + pw / 2 + 0.25, ph + 0.2, pd + 0.21, L.plain);
  b.paint([1, 0.8, 0.5]); d.paint([1, 0.8, 0.5]); d.box(door + 0.78, base + 1.75, 0.02, door + 0.9, base + 1.98, 0.14, LAMP, 'z');
  // Chimney.
  b.paint([0.95, 0.9, 0.88]); const cx = -side * w * 0.32; b.box(cx - 0.35, base + h - 0.3, -dep * 0.55 - 0.3, cx + 0.35, base + h + 3.4, -dep * 0.55 + 0.3, L.brick, 'y'); b.paint([0.6, 0.6, 0.6]); b.box(cx - 0.42, base + h + 3.4, -dep * 0.55 - 0.37, cx + 0.42, base + h + 3.52, -dep * 0.55 + 0.37, L.cement);
  // Garage wing.
  const plan = { w, side, door, base, two, k, dc, pw, pd, pc, np, layer: s.layer };
  if (rnd.chance(0.75)) {
    const gw = 4.2, gx = side > 0 ? x0 - gw : x1, gd = 6.2, gz = -1.2, gh = 2.75; b.paint(s.tint); b.box(gx, -0.3, gz - gd, gx + gw, gh, gz, s.layer, 'yY'); gable(b, side > 0 ? gx : gx + 0.3, side > 0 ? gx + gw - 0.3 : gx + gw, gz - gd, gz, gh, 1.5, 0.3, L.shingle, roof, s.layer, s.tint);
    b.paint(fr); for (let i = 0; i < 4; i++) b.box(gx + 0.55, 0.05 + i * 0.55, gz, gx + gw - 0.55, 0.05 + i * 0.55 + 0.52, gz + 0.045, L.plain, 'z'); return { x0: Math.min(x0, gx), x1: Math.max(x1, gx + gw), dep, gx: gx + gw / 2, gz, garage: [gx, gx + gw, gz - gd, gz], ...plan };
  }
  return { x0, x1, dep, gx: null, ...plan };
}

export function market(b, d, rnd) { // wide store, front along x 0..60
  b.rand = rnd; const w = 60, dep = 44, h = 6.6; d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn;
  b.paint([1, 1, 1]); wall(b, d, 0, 18, 0, h, 0, [], { layer: L.brick_buff }); wall(b, d, 42, w, 0, h, 0, [], { layer: L.brick_buff }); b.box(0, 0, -dep, w, h, 0, L.brick_buff, 'ZyY');
  const win = spread(18.4, 41.6, 8, 2.6), [dx0, dx1] = win.splice(3, 1)[0]; wall(b, d, 18, 42, 0, h, 0, [{ y0: 0.25, y1: 3.4, w: win, glass: FAR + SHOPWINDOW, bars: 0 }], { layer: L.stucco, frame: '#2c4a38', depth: 0.2, hole: [dx0, dx1, 0, 2.6] }); b.paint([1, 1, 1]); b.quad([dx0, 0, -0.2], [dx1, 0, -0.2], [dx1, 2.6, -0.2], [dx0, 2.6, -0.2], FAR + SHOPWINDOW + rnd() * 0.98, [dx0, 0, dx1, 0, dx1, 2.6, dx0, 2.6]);
  b.paint('#2c5a40'); b.box(17, 4.0, 0, 43, 4.35, 3.4, L.seam); b.box(20, h - 0.5, -0.3, 40, h + 1.6, 0.3, L.stucco, 'y'); for (const x of [17.5, 26, 34, 42.5]) { b.paint([0.85, 0.85, 0.82]); b.post(x, 3.1, 0, 4.0, 0.16, 0.16, L.plain, 10); }
  b.paint([1, 1, 1]); b.picture([22.7, h - 0.42, 0.32], [37.3, h - 0.42, 0.32], [37.3, h + 1.5, 0.32], [22.7, h + 1.5, 0.32], R.market, GLOWSIGN); b.paint([0.8, 0.79, 0.76]); b.box(-0.1, h, -dep - 0.1, w + 0.1, h + 0.3, 0.1, L.cement, 'y'); for (let i = 0; i < 7; i++) { d.paint([0.8, 0.8, 0.8]); const x = 6 + i * 7.6, z = -8 - (i % 3) * 9; d.box(x, h, z, x + 2.6, h + 1.5, z + 2, L.metal, 'y'); }
  return { w, dep, door: [dx0, dx1], panes: win, y0: 0.25, y1: 3.4, zp: -0.2, frame: '#2c4a38' };
}

export function townHall(b, d, rnd) { // front along x 0..26 with clock tower
  b.rand = rnd; const w = 26, dep = 17, h = 9.6; d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; const trim = '#e4ddcb', o = { layer: L.brick, frame: '#f0ece2', sill: trim, lintel: trim, depth: 0.2 };
  b.paint([0.9, 0.88, 0.84]); b.box(-0.2, -0.2, -dep - 0.2, w + 0.2, 0.9, 0.2, L.stone, 'y'); b.paint([1, 1, 1]); const cols = [2.2, 5.6, 9, 17, 20.4, 23.8], rr = [{ y0: 1.9, y1: 4.3, w: cols.map((x) => [x - 0.65, x + 0.65]), bars: 2 }, { y0: 6.0, y1: 8.4, w: cols.map((x) => [x - 0.65, x + 0.65]), bars: 2 }];
  rr[0].glass = FAR + WINDOW; wall(b, d, 0, w, 0.9, h, 0, rr, { ...o, hole: [12.1, 13.9, 0.9, 3.6] }); b.box(0, 0.9, -dep, w, h, 0, L.brick, 'ZyY'); b.paint(trim); b.box(-0.25, h, -dep - 0.25, w + 0.25, h + 0.5, 0.35, L.plain, 'y'); b.box(-0.1, 5.0, -0.05, w + 0.1, 5.25, 0.12, L.stone, 'z');
  // Portico.
  for (let i = 0; i < 4; i++) b.box(8.6 - i * 0.35, -0.2, 0.2, 17.4 + i * 0.35, 0.9 - i * 0.22, 3.4 + i * 0.35, L.cement, 'yz'); for (const x of [9.4, 11.8, 14.2, 16.6]) { b.paint(trim); b.post(x, 3.0, 0.9, 5.6, 0.26, 0.21, L.plain, 14); b.box(x - 0.34, 5.6, 2.66, x + 0.34, 5.8, 3.34, L.plain); b.box(x - 0.34, 0.9, 2.66, x + 0.34, 1.05, 3.34, L.plain, 'y'); }
  b.paint(trim); b.box(8.9, 5.8, 0, 17.1, 6.5, 3.5, L.plain, 'z'); { const a = b.vert(8.7, 6.5, 3.55, 0, 0, 1, 0, 0, L.plain), c = b.vert(17.3, 6.5, 3.55, 0, 0, 1, 8, 0, L.plain), e = b.vert(13, 8.2, 3.55, 0, 0, 1, 4, 2, L.plain); b.tri(a, c, e); } b.paint('#59636a'); b.quad([17.5, 6.45, 3.7], [17.5, 6.45, 0], [13, 8.3, 0], [13, 8.3, 3.7], L.seam); b.quad([8.5, 6.45, 0], [8.5, 6.45, 3.7], [13, 8.3, 3.7], [13, 8.3, 0], L.seam);
  b.paint([1, 1, 1]); b.picture([10.3, 5.86, 3.52], [15.7, 5.86, 3.52], [15.7, 6.45, 3.52], [10.3, 6.45, 3.52], R.school); b.paint('#5b3a26'); b.picture([12.1, 0.9, 0.03], [13.0, 0.9, 0.03], [13.0, 3.6, 0.03], [12.1, 3.6, 0.03], R.door, FAR + SIGN); b.picture([13.0, 0.9, 0.03], [13.9, 0.9, 0.03], [13.9, 3.6, 0.03], [13.0, 3.6, 0.03], R.door, FAR + SIGN);
  // Tower with four clock faces and a copper roof.
  const tx0 = 10.6, tx1 = 15.4, tz0 = -6.4, tz1 = -1.6, th = 17.5; b.paint([1, 1, 1]); b.box(tx0, h, tz0, tx1, th, tz1, L.brick, 'yY'); b.paint(trim); b.box(tx0 - 0.2, th, tz0 - 0.2, tx1 + 0.2, th + 0.4, tz1 + 0.2, L.plain); b.box(tx0 - 0.1, 13.0, tz0 - 0.1, tx1 + 0.1, 13.25, tz1 + 0.1, L.plain);
  const cx = 13, cz = -4, y0 = 13.7, y1 = 17.0, r = 1.65; b.paint([1, 1, 1]); b.picture([cx - r, y0, tz1 + 0.03], [cx + r, y0, tz1 + 0.03], [cx + r, y1, tz1 + 0.03], [cx - r, y1, tz1 + 0.03], R.clock, GLOWSIGN); b.picture([cx + r, y0, tz0 - 0.03], [cx - r, y0, tz0 - 0.03], [cx - r, y1, tz0 - 0.03], [cx + r, y1, tz0 - 0.03], R.clock, GLOWSIGN); b.picture([tx1 + 0.03, y0, cz + r], [tx1 + 0.03, y0, cz - r], [tx1 + 0.03, y1, cz - r], [tx1 + 0.03, y1, cz + r], R.clock, GLOWSIGN); b.picture([tx0 - 0.03, y0, cz - r], [tx0 - 0.03, y0, cz + r], [tx0 - 0.03, y1, cz + r], [tx0 - 0.03, y1, cz - r], R.clock, GLOWSIGN);
  b.paint('#7fa896'); const P = [[tx0 - 0.3, tz1 + 0.3], [tx1 + 0.3, tz1 + 0.3], [tx1 + 0.3, tz0 - 0.3], [tx0 - 0.3, tz0 - 0.3]]; for (let i = 0; i < 4; i++) { const a = P[i], c = P[(i + 1) % 4]; b.quad([a[0], th + 0.4, a[1]], [c[0], th + 0.4, c[1]], [cx, th + 5.2, cz], [cx, th + 5.2, cz], L.seam, [0, 0, 5, 0, 2.5, 5, 2.5, 5]); } b.paint('#c9a24a'); b.post(cx, cz, th + 5.1, th + 7.0, 0.05, 0.03, L.metal, 6);
  return { w, dep, base: 0.9, door: [12.1, 13.9], panes: rr[0].w, y0: 1.9, y1: 4.3, zp: -0.2 };
}

export function gasStation(b, d, rnd) { // canopy over pumps along x 0..40, shop at the back (z = -26)
  b.rand = rnd; d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; const cy = 5.0;
  b.paint('#eceae4'); b.box(8, cy, -13, 32, cy + 0.95, -3, L.plain); b.paint([1, 1, 1]); for (let i = 0; i < 4; i++) b.picture([8.05 + i * 6, cy + 0.03, -2.98], [14 + i * 6, cy + 0.03, -2.98], [14 + i * 6, cy + 0.92, -2.98], [8.05 + i * 6, cy + 0.92, -2.98], R.fuelBand, GLOWSIGN); for (const [x, s] of [[32.02, 1], [7.98, -1]]) for (let i = 0; i < 2; i++) { const z0 = -3 - i * 5, z1 = z0 - 5; b.picture(s > 0 ? [x, cy + 0.03, z0] : [x, cy + 0.03, z1], s > 0 ? [x, cy + 0.03, z1] : [x, cy + 0.03, z0], s > 0 ? [x, cy + 0.92, z1] : [x, cy + 0.92, z0], s > 0 ? [x, cy + 0.92, z0] : [x, cy + 0.92, z1], R.fuelBand, GLOWSIGN); }
  for (const x of [11, 16, 24, 29]) for (const z of [-5.5, -10.5]) { b.paint([1, 0.96, 0.9]); b.quad([x - 0.6, cy - 0.01, z - 0.6], [x + 0.6, cy - 0.01, z - 0.6], [x + 0.6, cy - 0.01, z + 0.6], [x - 0.6, cy - 0.01, z + 0.6], LAMP); }
  for (const x of [13.5, 26.5]) { b.paint([0.8, 0.8, 0.78]); b.box(x - 0.6, 0, -11, x + 0.6, 0.16, -5, L.cement, 'y'); b.paint('#eceae4'); b.box(x - 0.22, 0.16, -8.25, x + 0.22, cy, -7.75, L.plain, 'yY'); for (const z of [-10, -6]) { b.paint('#eceae4'); b.box(x - 0.3, 0.16, z - 0.45, x + 0.3, 1.75, z + 0.45, L.plain, 'y'); b.paint('#e0480f'); b.box(x - 0.31, 1.75, z - 0.46, x + 0.31, 2.1, z + 0.46, L.plain, 'y'); b.paint('#15181a'); b.box(x - 0.315, 1.15, z - 0.3, x + 0.315, 1.6, z + 0.3, L.plain, 'yY'); d.paint('#111'); for (const s of [1, -1]) d.tube([[x + s * 0.32, 1.45, z + 0.32], [x + s * 0.55, 0.7, z + 0.42], [x + s * 0.42, 0.5, z + 0.1], [x + s * 0.33, 1.1, z - 0.2]], 0.018, L.plain, 5); } }
  b.paint('#dedbd2'); const win = spread(7, 29, 7, 2.7), [gx0, gx1] = win.splice(3, 1)[0]; wall(b, d, 6, 30, 0, 4.3, -26, [{ y0: 0.3, y1: 3.0, w: win, glass: FAR + SHOPWINDOW, bars: 0 }], { layer: L.stucco, frame: '#33373a', depth: 0.15, hole: [gx0, gx1, 0, 2.5] }); b.paint([1, 1, 1]); b.quad([gx0, 0, -26.15], [gx1, 0, -26.15], [gx1, 2.5, -26.15], [gx0, 2.5, -26.15], FAR + SHOPWINDOW + rnd() * 0.98, [gx0, 0, gx1, 0, gx1, 2.5, gx0, 2.5]); b.paint('#dedbd2'); b.box(6, 0, -37, 30, 4.3, -26, L.stucco, 'ZyY'); b.paint('#e0480f'); b.box(5.8, 3.4, -26.1, 30.2, 4.35, -25.6, L.plain, 'z'); b.paint([0.7, 0.7, 0.68]); b.quad([6, 4.31, -26], [30, 4.31, -26], [30, 4.31, -37], [6, 4.31, -37], L.gravel);
  b.paint([1, 1, 1]); for (const s of [1, -1]) { const x = 1.4, z = -1.2, a = [x - 0.9 * s, 1.6, z + 0.12 * s], c = [x + 0.9 * s, 1.6, z + 0.12 * s], e = [x + 0.9 * s, 5.2, z + 0.12 * s], f = [x - 0.9 * s, 5.2, z + 0.12 * s]; b.picture(a, c, e, f, R.fuelPrice, GLOWSIGN); } b.paint('#8a8d8e'); b.box(0.5, 0, -1.3, 0.72, 5.2, -1.1, L.metal, 'y'); b.box(2.08, 0, -1.3, 2.3, 5.2, -1.1, L.metal, 'y');
  return { x0: 6, w: 24, dep: 11, zf: -26, door: [gx0, gx1], panes: win, y0: 0.3, y1: 3.0, zp: -0.15, frame: '#33373a' };
}

export function waterTower(b, d) {
  d.at(b.ox, b.oy, b.oz, 0); const h = 27, r = 5.6; b.paint([0.80, 0.83, 0.83]);
  for (let i = 0; i < 6; i++) { const a = (i / 6) * Math.PI * 2, c = Math.cos(a), s = Math.sin(a); b.tube([[c * 7.4, 0, s * 7.4], [c * 5.3, h, s * 5.3]], 0.28, L.plain, 8); const a2 = ((i + 1) / 6) * Math.PI * 2; for (const [y0, y1] of [[1, 13], [13, 25]]) { const k0 = 7.4 - 2.1 * (y0 / h), k1 = 7.4 - 2.1 * (y1 / h); d.paint([0.75, 0.78, 0.78]); d.tube([[c * k0, y0, s * k0], [Math.cos(a2) * k1, y1, Math.sin(a2) * k1]], 0.045, L.metal, 4); d.tube([[Math.cos(a2) * k0, y0, Math.sin(a2) * k0], [c * k1, y1, s * k1]], 0.045, L.metal, 4); } b.tube([[c * 6.36, 13, s * 6.36], [Math.cos(a2) * 6.36, 13, Math.sin(a2) * 6.36]], 0.11, L.plain, 6); }
  b.post(0, 0, 0, h, 0.75, 0.75, L.plain, 14); const seg = 28, prof = [[0.8, h - 1.5], [2.6, h - 0.8], [4.6, h + 0.6], [r, h + 2.6], [r, h + 7.2], [r - 0.5, h + 8.2], [3.4, h + 9.8], [0.1, h + 10.6]];
  for (let k = 0; k < prof.length - 1; k++) b.post(0, 0, prof[k][1], prof[k + 1][1], prof[k][0], prof[k + 1][0], L.plain, seg);
  b.paint([1, 1, 1]); for (const base of [0.6, 0.6 + Math.PI]) for (let i = 0; i < 12; i++) { const u0 = i / 12, u1 = (i + 1) / 12, a0 = base - u0 * 2.4, a1 = base - u1 * 2.4, q = r + 0.03, P = R.tower, f = (u) => P[0] + (P[2] - P[0]) * u; b.quad([Math.cos(a0) * q, h + 3.2, Math.sin(a0) * q], [Math.cos(a1) * q, h + 3.2, Math.sin(a1) * q], [Math.cos(a1) * q, h + 6.6, Math.sin(a1) * q], [Math.cos(a0) * q, h + 6.6, Math.sin(a0) * q], SIGN, [f(u0), P[3], f(u1), P[3], f(u1), P[1], f(u0), P[1]]); }
  for (let i = 0; i < 24; i++) { const a = (i / 24) * 6.283, c = Math.cos(a), s = Math.sin(a), a2 = ((i + 1) / 24) * 6.283; d.paint([0.7, 0.72, 0.72]); d.tube([[c * (r + 0.7), h + 2.6, s * (r + 0.7)], [c * (r + 0.7), h + 3.7, s * (r + 0.7)]], 0.03, L.metal, 4); d.tube([[c * (r + 0.7), h + 3.7, s * (r + 0.7)], [Math.cos(a2) * (r + 0.7), h + 3.7, Math.sin(a2) * (r + 0.7)]], 0.03, L.metal, 4); }
}
export function barn(b, d, rnd) {
  b.rand = rnd; d.at(b.ox, b.oy, b.oz, 0); d.cs = b.cs; d.sn = b.sn; const w = 20, dep = 12, h = 4.6, red = '#7d2a20'; b.paint(red); b.box(-w / 2, -0.8, -dep / 2, w / 2, h, dep / 2, L.siding, 'yY'); gable(b, -w / 2, w / 2, -dep / 2, dep / 2, h, 5.0, 0.5, L.seam, '#8b9296', L.siding, red);
  b.paint('#e8e2d6'); for (const [x0, x1] of [[-2.2, 0], [0, 2.2]]) { b.box(x0 + 0.03, 0, dep / 2, x1 - 0.03, 3.6, dep / 2 + 0.07, L.planks, 'z'); d.paint('#efe9dd'); d.tube([[x0 + 0.1, 0.1, dep / 2 + 0.1], [x1 - 0.1, 3.5, dep / 2 + 0.1]], 0.06, L.plain, 4); } for (const x of [-7, 7]) { b.paint([1, 1, 1]); b.quad([x - 0.6, 1.4, dep / 2 + 0.02], [x + 0.6, 1.4, dep / 2 + 0.02], [x + 0.6, 2.6, dep / 2 + 0.02], [x - 0.6, 2.6, dep / 2 + 0.02], WINDOW + 0.3); }
  b.paint([0.85, 0.86, 0.86]); const sx = w / 2 + 4; b.post(sx, -1, -0.8, 13, 2.3, 2.3, L.seam, 20); b.post(sx, -1, 13, 14.6, 2.3, 0.2, L.seam, 20, true);
}
