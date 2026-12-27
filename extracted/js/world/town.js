// Harrow: kerbs and pavements, what stands on each block, street furniture, parked cars.

import { LAYER as L, SIGN, WINDOW } from './static.js';
import { SIGN as R } from '../render/atlas.js';
import { TOWN, BLOCKS, APRONS } from './network.js';
import { shop, house, market, townHall, gasStation } from './architecture.js';
import { makeRng, lerp, sdRoundRect } from '../util.js';

const T = TOWN, Y = T.y + T.kerb;
const S = Math.PI, E = Math.PI / 2, W = -Math.PI / 2; // facing: 0 = south (+z), S = north, E = east, W = west

export class Town {
  constructor(roads, chunks, colliders, side) {
    Object.assign(this, { roads, chunks, colliders, side }); this.rng = makeRng(1851); this.parked = []; this.trees = []; this.bushes = []; this.hedges = []; this.lawns = []; this.paved = [];
    this.fronts = []; this.places = []; /* buildings to walk into, for interiors.js */ this.lights = []; // signal heads: {x,y,z,yaw,group}
  }
  b(x, z, yaw = 0) { return this.chunks.base(x, z).at(x, Y, z, yaw); }
  d(x, z, yaw = 0) { return this.chunks.detail(x, z).at(x, Y, z, yaw); }
  /** Building origin so that its front runs from (x, z) towards local +x. */
  place(fn, x, z, yaw, ...args) { const b = this.b(x, z, yaw), d = this.d(x, z, yaw); return fn(b, d, ...args); }
  solid(x, z, yaw, x0, x1, z0, z1, h) { const cx = (x0 + x1) / 2, cz = (z0 + z1) / 2, c = Math.cos(yaw), s = Math.sin(yaw); this.colliders.addBox(x + cx * c + cz * s, z - cx * s + cz * c, (x1 - x0) / 2, (z1 - z0) / 2, yaw, Y - 1, Y + h, { walkIn: true }); this.side.block(x + cx * c + cz * s, z - cx * s + cz * c, Math.max(x1 - x0, z1 - z0) / 2 + 2); }

  /** Kerb and pavement along a path of corners; `inside` is a point on the block. */
  pavement(pts, width, closed, inside) {
    const path = [], n = pts.length; // expand rounded corners
    for (let i = 0; i < n; i++) {
      const [x, z, r] = pts[i]; if (!r || (!closed && (i === 0 || i === n - 1))) { path.push([x, z, 0, 0]); continue; }
      const a = pts[(i + n - 1) % n], c = pts[(i + 1) % n], ux = Math.sign(a[0] - x), uz = Math.sign(a[1] - z), vx = Math.sign(c[0] - x), vz = Math.sign(c[1] - z), cx = x + (ux + vx) * r, cz = z + (uz + vz) * r;
      const a0 = Math.atan2(-vz, -vx), da0 = Math.atan2(-uz, -ux) - a0; const da = Math.atan2(Math.sin(da0), Math.cos(da0)); for (let k = 0; k <= 7; k++) { const q = a0 + da * (k / 7); path.push([cx + Math.cos(q) * r, cz + Math.sin(q) * r, Math.cos(q), Math.sin(q)]); }
    }
    const m = path.length, cnt = closed ? m : m - 1, dir = (i) => { const p = path[i % m], q = path[(i + 1) % m], l = Math.hypot(q[0] - p[0], q[1] - p[1]) || 1; return [(q[0] - p[0]) / l, (q[1] - p[1]) / l, l]; };
    const nrm = path.map((p, i) => { if (p[2] || p[3]) return [-p[2], -p[3]]; const d = dir(Math.min(i, cnt - 1)); let nx = -d[1], nz = d[0]; if ((inside[0] - p[0]) * nx + (inside[1] - p[1]) * nz < 0) { nx = -nx; nz = -nz; } if (closed || (i > 0 && i < m - 1)) { const e = dir((i + m - 1) % m); let ex = -e[1], ez = e[0]; if ((inside[0] - p[0]) * ex + (inside[1] - p[1]) * ez < 0) { ex = -ex; ez = -ez; } if (Math.abs(nx - ex) + Math.abs(nz - ez) > 0.01) { nx += ex; nz += ez; } } return [nx, nz]; });
    for (let i = 0; i < cnt; i++) {
      const p = path[i], q = path[(i + 1) % m], a = nrm[i], c = nrm[(i + 1) % m], len = Math.hypot(q[0] - p[0], q[1] - p[1]), parts = Math.max(1, Math.ceil(len / 60));
      for (let k = 0; k < parts; k++) {
        const t0 = k / parts, t1 = (k + 1) / parts, P = (t, w, y) => [lerp(p[0], q[0], t) + lerp(a[0], c[0], t) * w, y, lerp(p[1], q[1], t) + lerp(a[1], c[1], t) * w], mid = P((t0 + t1) / 2, 0, 0), b = this.chunks.base(mid[0], mid[2]).at(0, 0, 0);
        const cross = (q[0] - p[0]) * a[1] - (q[1] - p[1]) * a[0], up = (A, B, C, D, lay, uv) => (cross < 0 ? b.quad(A, B, C, D, lay, uv) : b.quad(D, C, B, A, lay, uv && [uv[6], uv[7], uv[4], uv[5], uv[2], uv[3], uv[0], uv[1]])), w2 = (V) => [V[0], V[2]];
        const flatq = (w0, w1, y0, y1, lay) => { const A = P(t0, w1, y1), B = P(t1, w1, y1), C = P(t1, w0, y0), D = P(t0, w0, y0); up(D, C, B, A, lay, [...w2(D), ...w2(C), ...w2(B), ...w2(A)]); };
        b.paint([1.08, 1.06, 1.03]); flatq(0.02, 0.17, Y, Y, L.cement); { const A = P(t0, 0, T.y - 0.05), B = P(t1, 0, T.y - 0.05), C = P(t1, 0.02, Y), D = P(t0, 0.02, Y), L0 = len * t0, L1 = len * t1; if (cross < 0) b.quad(A, B, C, D, L.cement, [L0, 0, L1, 0, L1, 0.2, L0, 0.2]); else b.quad(B, A, D, C, L.cement, [L1, 0, L0, 0, L0, 0.2, L1, 0.2]); }
        b.paint([1, 1, 1]); flatq(0.17, width, Y, Y, L.concrete);
        b.paint([0.8, 0.78, 0.74]); flatq(-0.42, 0, T.y + 0.006, T.y + 0.006, L.cement); // gutter
      }
    }
  }
  /** Surface patches drawn with the road material: grass or asphalt. */
  lawn(x0, x1, z0, z1) { this.lawns.push([x0, x1, z0, z1]); const nx = Math.max(1, Math.round((x1 - x0) / 60)), nz = Math.max(1, Math.round((z1 - z0) / 60)); for (let i = 0; i < nx; i++) for (let j = 0; j < nz; j++) this.patch(lerp(x0, x1, i / nx), lerp(x0, x1, (i + 1) / nx), lerp(z0, z1, j / nz), lerp(z0, z1, (j + 1) / nz), Y - 0.03, [-50, -50, 0, 0]); }
  asphalt(x0, x1, z0, z1, y = Y + 0.004) { this.paved.push([x0, x1, z0, z1]); this.patch(x0, x1, z0, z1, y, [50, 50, 1, 1]); }
  patch(x0, x1, z0, z1, y, e) { const b = this.roads.s((x0 + x1) / 2, (z0 + z1) / 2), v = (x, z) => b.vert(x, y, z, 0, 1, 0, [0, z, 0, 0], e), a = v(x0, z0), c = v(x1, z0), d = v(x0, z1), f = v(x1, z1); b.tri(a, d, c); b.tri(c, d, f); }
  slab(x0, x1, z0, z1, layer = L.concrete, tint = [1, 1, 1], y = Y + 0.006) { this.paved.push([x0, x1, z0, z1]); const b = this.chunks.base((x0 + x1) / 2, (z0 + z1) / 2).at(0, 0, 0).paint(tint); b.quad([x0, y, z1], [x1, y, z1], [x1, y, z0], [x0, y, z0], layer, [x0, z1, x1, z1, x1, z0, x0, z0]); }

  /** Row of joined shops. (x, z) = left end seen from the street; yaw = direction they face. */
  shops(x, z, yaw, length, seed) {
    const r = this.rng, c = Math.cos(yaw), s = Math.sin(yaw); let u = 0, k = seed; while (u < length - 6) { let w = r.range(7.5, 13); if (length - u - w < 6.5) w = length - u; const floors = r.pick([1, 2, 2, 3, 2]), dep = r.range(15, 19), X = x + u * c, Z = z - u * s, o = this.place(shop, X, Z, yaw, w, dep, floors, k, r, (u === 0 ? 1 : 0) | (u + w > length - 6 ? 2 : 0)), h = o.h; this.open('shop', X, Z, yaw, { ...o, w, dep }); this.solid(X, Z, yaw, 0, w, -dep, 0, h); this.fronts.push({ x: X, z: Z, yaw, w, dep, floors, h, k }); u += w; k += r.pick([1, 5, 7]); }
  }
  open(kind, x, z, yaw, shell) { this.places.push({ kind, x, z, y: Y, yaw, shell }); }
  /** House facing the street with its garden. (x, z) = middle of the plot at the pavement edge. */
  home(x, z, yaw, k, setback = 7) {
    const r = this.rng, c = Math.cos(yaw), s = Math.sin(yaw), at = (u, v) => [x + u * c + v * s, z - u * s + v * c], [hx, hz] = at(0, -setback), o = this.place(house, hx, hz, yaw, k, r); this.solid(hx, hz, yaw, o.x0, o.x1, -o.dep, 0, 8); this.open('house', hx, hz, yaw, o);
    const strip = (u0, u1, v0, v1, lay, t) => { const a = at(u0, v0), b = at(u1, v1); this.slab(Math.min(a[0], b[0]), Math.max(a[0], b[0]), Math.min(a[1], b[1]), Math.max(a[1], b[1]), lay, t); };
    const door = 0; strip(-0.6, 0.6, -setback + 2.4, 0, L.pavers, [1, 1, 1]); if (o.gx !== null) { strip(o.gx - 1.7, o.gx + 1.7, -setback + o.gz, 0, L.concrete, [0.95, 0.94, 0.92]); if (r.chance(0.62)) { const p = at(o.gx, -setback + 2.6); this.parked.push({ x: p[0], z: p[1], y: Y, yaw: yaw + (r.chance(0.5) ? S : 0) }); } }
    for (const sd of [1, -1]) { const u = sd * 9.2, a = at(u, -1), b = at(u, -setback - 8); if (r.chance(0.55)) this.hedge(a[0], a[1], b[0], b[1]); } if (r.chance(0.5)) { const u = r.range(-6.5, -2.5), p = at(u, -3); this.trees.push([p[0], Y, p[1], r.pick(['maple', 'birch', 'oak']), r.range(0.55, 0.85)]); }
    const back = at(r.range(-5, 5), -setback - 15); this.trees.push([back[0], Y, back[1], r.pick(['oak', 'maple', 'spruce', 'birch']), r.range(0.8, 1.15)]); for (let i = 0; i < 5; i++) { const u = lerp(o.x0 + 0.8, o.x1 - 0.8, r()); if (Math.abs(u) < 1.4 || (o.gx !== null && Math.abs(u - o.gx) < 2.6)) continue; const p = at(u, -setback + r.range(0.9, 1.5)); this.bushes.push([p[0], Y, p[1], r.range(0.55, 0.95)]); }
    const mb = at(1.5, -0.5), B = this.d(mb[0], mb[1], yaw).paint('#3a3a3c'); B.box(-0.045, 0, -0.045, 0.045, 1.05, 0.045, L.plain, 'yY'); B.box(-0.11, 1.05, -0.24, 0.11, 1.3, 0.24, L.metal);
  }
  hedge(x0, z0, x1, z1, h = 1.15) { const l = Math.hypot(x1 - x0, z1 - z0), yaw = Math.atan2(x1 - x0, z1 - z0), cx = (x0 + x1) / 2, cz = (z0 + z1) / 2, b = this.b(cx, cz, yaw).paint([1, 1, 1]); b.box(-0.42, 0, -l / 2, 0.42, h, l / 2, L.hedge, 'y'); this.colliders.addBox(cx, cz, 0.35, l / 2, yaw, Y - 1, Y + h, { bounce: 0.02, rub: 0.5 }); }
  carPark(x0, x1, z0, z1, rowsZ, y = Y + 0.004) { // bays along x, one row per entry of rowsZ: [z, facing]
    const r = this.rng, w = [0.93, 0.93, 0.91, 0.78]; this.asphalt(x0, x1, z0, z1, y); for (const [z, f] of rowsZ) { const n = Math.floor((x1 - x0 - 4) / 2.7), a = (x0 + x1 - n * 2.7) / 2; for (let i = 0; i <= n; i++) this.roads.flat(a + i * 2.7, z, 0.1, 5, 'line', w, 0, y + 0.008); for (let i = 0; i < n; i++) if (r.chance(0.52)) this.parked.push({ x: a + (i + 0.5) * 2.7, z: z + r.range(-0.2, 0.2), y, yaw: f + (r.chance(0.8) ? 0 : S) + r.range(-0.03, 0.03) }); else if (r.chance(0.3)) this.roads.flat(a + (i + 0.5) * 2.7, z, 1.1, 1.3, 'oil', [1, 1, 1, 0.1], r() * 6, y + 0.006); }
  }

  furniture() {
    const r = this.rng, mh = T.mainHalf, X = T.crossX, near = (x, m) => X.some((c) => Math.abs(x - c) < m), door = (x, z) => APRONS.some((a) => x > a.x0 - 1.5 && x < a.x1 + 1.5 && z > a.z0 - 4 && z < a.z1 + 4);
    // Main Street: lanterns, trees in grates, benches, bins, meters.
    for (const sd of [-1, 1]) {
      const z = T.mainZ + sd * (mh + 0.75), yaw = sd < 0 ? 0 : S; let k = sd < 0 ? 0 : 1;
      for (let x = T.x0 + 14; x < T.x1 - 8; x += 11.5, k++) {
        if (near(x, 11) || door(x, z)) continue; if (k % 2 === 0) this.side.lamp(x, Y, z, yaw, { h: 4.9, color: [1, 0.72, 0.42], power: 0.62, style: 1 }); else { this.trees.push([x, Y, z + sd * 0.35, r.chance(0.7) ? 'maple' : 'birch', r.range(0.52, 0.68)]); this.d(x, z + sd * 0.35).paint([0.22, 0.2, 0.19]).box(-0.7, 0, -0.7, 0.7, 0.012, 0.7, L.metal, 'y'); this.colliders.addPole(x, z + sd * 0.35, 0.16, Y - 1, Y + 4, {}); }
        if (x > X[0] && x < X[2] && r.chance(0.55)) { const bx = x + 3.6, d = this.d(bx, z + sd * 0.5, yaw); d.paint([0.75, 0.55, 0.36]); for (let i = 0; i < 3; i++) d.box(-0.85, 0.42, -0.02 + i * 0.14, 0.85, 0.46, 0.1 + i * 0.14, L.planks); for (let i = 0; i < 2; i++) d.box(-0.85, 0.58 + i * 0.17, 0.4, 0.85, 0.7 + i * 0.17, 0.44, L.planks); d.paint('#1d2321'); for (const q of [-0.7, 0.7]) { d.box(q - 0.03, 0, 0, q + 0.03, 0.42, 0.4, L.metal, 'y'); d.box(q - 0.03, 0.42, 0.38, q + 0.03, 0.9, 0.42, L.metal, 'y'); } }
        if (r.chance(0.4)) { const bx = x + 6.2, d = this.d(bx, z, yaw).paint('#26352f'); d.post(0, 0, 0, 0.95, 0.24, 0.27, L.metal, 10); d.post(0, 0, 0.95, 1.08, 0.29, 0.1, L.metal, 10, true); this.colliders.addPole(bx, z, 0.27, Y - 1, Y + 1, { bounce: 0.1 }); }
        if (!near(x, 16)) { const d = this.d(x - 3.2, T.mainZ + sd * (mh + 0.4), yaw).paint([0.35, 0.37, 0.38]); d.post(0, 0, 0, 1.05, 0.035, 0.035, L.metal, 6); d.box(-0.09, 1.05, -0.06, 0.09, 1.38, 0.06, L.metal); d.post(0, 0, 1.38, 1.44, 0.09, 0.05, L.metal, 8, true); }
      }
      for (const x of [-742, -664, -536, -452]) { const d = this.d(x, z, yaw).paint('#b8321f'); d.post(0, 0, 0, 0.62, 0.11, 0.1, L.plain, 10); d.post(0, 0, 0.62, 0.78, 0.13, 0.04, L.plain, 10, true); d.paint('#d8d4c8'); d.box(-0.2, 0.42, -0.05, 0.2, 0.52, 0.05, L.plain); this.colliders.addPole(x, z, 0.12, Y - 1, Y + 0.8, {}); }
      for (const x of [-720, -500]) this.side.sign(x, Y, z, sd < 0 ? E : W, 'noPark', 0.36, 0.24, 2.0, {});
    }
    // Side and back streets: plain lamps, trees on the verge.
    for (const x of X) for (const [z0, z1] of [[T.backN + 14, T.mainZ - 24], [T.mainZ + 24, T.backS - 14]]) for (let z = z0, k = 0; z <= z1; z += 23, k++) { const sd = k % 2 ? 1 : -1; if (!door(x + sd * 5.6, z)) this.side.lamp(x + sd * (T.crossHalf + 0.6), Y, z, sd > 0 ? W : E, { h: 6.6, arm: 1.4, power: 0.75 }); if (!door(x - sd * 6, z + 4)) this.trees.push([x - sd * (T.crossHalf + 0.9), Y, z + 4, 'maple', r.range(0.6, 0.8)]); }
    for (const [zc, far] of [[T.backN, -1], [T.backS, 1]]) for (let x = X[0] + 18, k = 0; x < X[2] - 8; x += 27, k++) { if (near(x, 10)) continue; const sd = far; this.side.lamp(x, Y, zc + sd * (T.backHalf + 0.6), sd > 0 ? S : 0, { h: 6.6, arm: 1.4, power: 0.75 }); if (!door(x + 12, zc - sd * 6) && !near(x + 12, 9)) this.trees.push([x + 12, Y, zc - sd * (T.backHalf + 0.95), r.pick(['maple', 'oak']), r.range(0.65, 0.9)]); }
    // Parked along the kerbs.
    for (const sd of [-1, 1]) for (let x = T.x0 + 22; x < T.x1 - 14; x += 6.4) { if (near(x, 21) || door(x, T.mainZ + sd * mh) || !r.chance(0.56)) continue; this.parked.push({ x: x + 0.4 + r.range(-0.3, 0.3), z: T.mainZ + sd * (mh - 1.18 + r.range(-0.08, 0.08)), y: T.y, yaw: sd < 0 ? W : E }); }
    for (const x of X) for (const sd of [-1, 1]) for (const [z0, z1] of [[T.backN + 20, T.mainZ - 26], [T.mainZ + 26, T.backS - 20]]) for (let z = z0; z < z1; z += 7.5) if (!door(x + sd * 5, z) && r.chance(sd > 0 ? 0.0 : 0.34)) this.parked.push({ x: x + sd * (T.crossHalf - 1.05), z, y: T.y, yaw: sd < 0 ? 0 : S });
    // Signals: mast arm on the far right corner for each approach, with a head per lane and a kerb head.
    for (const x of X) for (const [dx, dz, yaw, grp, arm] of [[-(T.crossHalf + 1.3), -(mh + 1.0), E, 0, 4.6], [T.crossHalf + 1.3, mh + 1.0, W, 0, 4.6], [-(T.crossHalf + 1.0), mh + 1.3, S, 1, 4.2], [T.crossHalf + 1.0, -(mh + 1.3), 0, 1, 4.2]]) this.signal(x + dx, T.mainZ + dz, yaw, grp, arm, x);
  }
  /** yaw = direction the lamps face (towards oncoming traffic). */
  signal(x, z, yaw, group, arm, id) {
    const b = this.b(x, z, yaw), blk = '#1a1c1c'; b.paint([0.4, 0.42, 0.42]); b.post(0, 0, 0, 0.5, 0.16, 0.13, L.metal, 8); b.post(0, 0, 0.5, 6.1, 0.11, 0.09, L.metal, 8); b.tube([[0, 5.7, 0], [-arm * 0.5, 5.95, 0], [-arm - 0.5, 6.0, 0]], 0.065, L.metal, 6); this.colliders.addPole(x, z, 0.16, Y - 1, Y + 6, {});
    // Facing the driver, the road is to the pole's right, which is local -x.
    for (const [hx, hy] of [[-arm, 5.15], [0.32, 2.6]]) { b.paint(blk); b.box(hx - 0.17, hy, -0.13, hx + 0.17, hy + 1.02, 0.1, L.plain); b.box(hx - 0.27, hy - 0.1, -0.01, hx + 0.27, hy + 1.12, 0.01, L.plain); for (let i = 0; i < 3; i++) { const y = hy + 0.85 - i * 0.34; const d = this.d(x, z, yaw).paint(blk); d.quad([hx - 0.13, y + 0.06, 0.32], [hx + 0.13, y + 0.06, 0.32], [hx + 0.13, y + 0.14, 0.1], [hx - 0.13, y + 0.14, 0.1], L.plain); d.quad([hx - 0.13, y + 0.135, 0.1], [hx + 0.13, y + 0.135, 0.1], [hx + 0.13, y + 0.055, 0.32], [hx - 0.13, y + 0.055, 0.32], L.plain); const c = Math.cos(yaw), s = Math.sin(yaw), lz = 0.112; this.lights.push({ x: x + hx * c + lz * s, y: Y + y, z: z - hx * s + lz * c, yaw, group, lamp: i, id }); } }
    b.paint([1, 1, 1]); const n = group === 0 ? `street${id === -800 ? 1 : id === -600 ? 2 : 3}` : 'street0'; b.picture([-1.9, 6.12, 0.08], [-0.5, 6.12, 0.08], [-0.5, 6.47, 0.08], [-1.9, 6.47, 0.08], R[n], SIGN);
  }

  build() {
    const r = this.rng, [cW, cM, cE] = T.crossX, zN = T.backN - T.backHalf, zS = T.backS + T.backHalf, mN = T.mainZ - T.mainHalf, mS = T.mainZ + T.mainHalf, ch = T.crossHalf, xW = cW - ch, xE = cE + ch;
    const P = (pts, w, inside) => this.pavement(pts, w, false, inside);
    P([[xW, zN], [xW, mN, 5], [T.x0, mN]], 3.0, [-870, 500]); P([[xW, zN], [cM - ch, zN, 5], [cM - ch, T.z0]], 2.4, [-700, 440]); P([[cM + ch, T.z0], [cM + ch, zN, 5], [xE, zN]], 2.4, [-500, 440]); P([[xE, zN], [xE, mN, 5], [T.x1, mN]], 3.0, [-330, 500]);
    P([[T.x0, mS], [xW, mS, 5], [xW, zS]], 3.0, [-870, 700]); P([[xW, zS], [xE, zS]], 2.4, [-600, 760]); P([[xE, zS], [xE, mS, 5], [T.x1, mS]], 3.0, [-330, 700]);
    for (const b of BLOCKS.slice(4, 8)) this.pavement([[b.x0, b.z0, 5], [b.x1, b.z0, 5], [b.x1, b.z1, 5], [b.x0, b.z1, 5]], 3.6, true, [(b.x0 + b.x1) / 2, (b.z0 + b.z1) / 2]);
    for (const a of APRONS) { const y0 = T.y + 0.012, y1 = Y + 0.012, b = this.chunks.base(a.x0, a.z0).at(0, 0, 0).paint([0.93, 0.92, 0.9]); if (a.dir === '+z') b.quad([a.x0, y1, a.z1], [a.x1, y1, a.z1], [a.x1, y0, a.z0], [a.x0, y0, a.z0], L.concrete, [a.x0, a.z1, a.x1, a.z1, a.x1, a.z0, a.x0, a.z0]); else b.quad([a.x0, y0, a.z1], [a.x1, y1, a.z1], [a.x1, y1, a.z0], [a.x0, y0, a.z0], L.concrete, [a.x0, a.z1, a.x1, a.z1, a.x1, a.z0, a.x0, a.z0]); }
    // Grass under the outer blocks and behind the inner ones.
    const g = 1.5; this.lawn(T.x0 - 1, xW - g, T.z0 - 1, mN - g); this.lawn(xW - g, cM - ch - g, T.z0 - 1, zN - g); this.lawn(cM + ch + g, xE + g, T.z0 - 1, zN - g); this.lawn(xE + g, T.x1 + 1, T.z0 - 1, mN - g); this.lawn(T.x0 - 1, xW - g, mS + g, T.z1 + 1); this.lawn(xW - g, xE + g, zS + g, T.z1 + 1); this.lawn(xE + g, T.x1 + 1, mS + g, T.z1 + 1);
    for (const b of BLOCKS.slice(4, 8)) this.lawn(b.x0 + g, b.x1 - g, b.z0 + g, b.z1 - g);

    // Block A: shops on Main, the market and its car park behind.
    const f = 3.6, A = { x0: cW + ch, x1: cM - ch }, B = { x0: cM + ch, x1: cE - ch };
    this.shops(A.x0 + f, mN - f, 0, A.x1 - A.x0 - 2 * f, 0); this.asphalt(A.x0 + f, A.x1 - f, mN - f - 26, mN - f - 14); this.open('market', -735, 564, E, this.place(market, -735, 564, E, r)); this.solid(-735, 564, E, 0, 60, -44, 0, 7); this.slab(-735, -727, 504, 564, L.pavers); this.carPark(-727, -612, 499.5, 565.5, [[505, 0], [522.5, S], [528, 0], [545.5, S], [551, 0]]);
    for (const z of [513.5, 536.5]) for (const x of [-705, -660, -625]) this.side.lamp(x, Y, z + 1.6, x > -640 ? W : E, { h: 8, arm: 1.6, twin: x !== -625, power: 0.8 }); for (const x of [-718, -690, -650, -622]) this.trees.push([x, Y, 525.2, 'maple', 0.62]);
    // Block B: shops, the town hall on its square, houses to the north.
    this.shops(B.x0 + f, mN - f, 0, 66, 3); this.shops(-478, mN - f, 0, B.x1 - f + 478, 8); this.open('hall', -515.5, mN - 15, 0, this.place(townHall, -515.5, mN - 15, 0, r)); this.solid(-515.5, mN - 15, 0, 0, 26, -17, 0, 14); this.slab(-525, -479, mN - 17, mN - 3.4, L.pavers); for (const x of [-521, -483]) { this.trees.push([x, Y, mN - 8, 'oak', 0.72]); this.hedge(x, mN - 13, x, mN - 5, 0.7); } for (const x of [-516, -488]) this.side.lamp(x, Y, mN - 5.6, 0, { h: 4.2, style: 1, power: 0.55, color: [1, 0.72, 0.42] });
    for (let i = 0; i < 7; i++) this.home(B.x0 + 17 + i * 26, zN + 2 * T.backHalf + f, S, i + 3);
    // Block C: shops, houses to the south.
    this.shops(A.x1 - f, mS + f, S, A.x1 - A.x0 - 2 * f, 12); for (let i = 0; i < 7; i++) this.home(A.x0 + 17 + i * 26, zS - 2 * T.backHalf - f, 0, i * 3 + 1);
    // Block D: gas station on the corner, shops, houses.
    this.asphalt(B.x0 + 1.2, -546, mS + 0.6, mS + 40, Y + 0.008); this.open('gas', -547.5, mS + 3.6, S, this.place(gasStation, -547.5, mS + 3.6, S, r)); this.solid(-547.5, mS + 3.6, S, 6, 30, -37, -26, 5); for (const x of [13.5, 26.5]) this.colliders.addBox(-547.5 - x, mS + 3.6 + 8, 0.6, 3, 0, Y - 1, Y + 5, {}); this.colliders.addBox(-548.9, mS + 4.8, 1, 0.3, 0, Y - 1, Y + 5, {});
    for (const x of [11, 16, 24, 29]) for (const z of [5.5, 10.5]) this.side.lamps.push({ x: -547.5 - x, y: Y + 5, z: mS + 3.6 + z, color: [1, 0.95, 0.88], power: 0.55 });
    this.shops(B.x1 - f, mS + f, S, B.x1 - f + 543, 5); for (let i = 0; i < 7; i++) this.home(B.x0 + 17 + i * 26, zS - 2 * T.backHalf - f, 0, i * 7 + 2);
    // Outer blocks: houses in gardens, a green in the south-east.
    for (let i = 0; i < 7; i++) { this.home(xW + 16 + i * 26, zN - 2.4, 0, i * 3 + 4, 8); if (i < 3) this.home(cM + ch + 18 + i * 26, zN - 2.4, 0, i * 7 + 5, 8); } for (let i = 0; i < 14; i++) this.home(xW + 18 + i * 28, zS + 2.4, S, i * 3 + 7, 8);
    for (let i = 0; i < 4; i++) { this.home(T.x0 + 22 + i * 28, mN - 3, 0, i * 3 + 2, 9); this.home(T.x0 + 22 + i * 28, mS + 3, S, i * 7 + 6, 9); this.home(xE + 22 + i * 28, mN - 3, 0, i * 7 + 1, 9); }
    this.slab(xE + 14, xE + 16.4, mS + 3, 740, L.pavers); this.slab(xE + 16.4, T.x1 - 20, 668, 670.4, L.pavers); for (let i = 0; i < 26; i++) { const x = r.range(xE + 20, T.x1 - 8), z = r.range(mS + 8, 772); if (Math.abs(z - 669) < 3) continue; this.trees.push([x, Y, z, r.pick(['oak', 'maple', 'birch', 'spruce']), r.range(0.8, 1.25)]); this.colliders.addPole(x, z, 0.3, Y - 1, Y + 5, {}); } for (const x of [xE + 30, xE + 70, xE + 105]) this.side.lamp(x, Y, 667.2, 0, { h: 4.2, style: 1, power: 0.5, color: [1, 0.72, 0.42] });
    this.furniture(); return this;
  }
  /** True where a wheel is on grass inside the town. */
  isLawn(x, z) { for (const p of this.paved) if (x > p[0] && x < p[1] && z > p[2] && z < p[3]) return false; for (const p of this.lawns) if (x > p[0] + 2 && x < p[1] - 2 && z > p[2] + 2 && z < p[3] - 2) return true; return false; }
}
