// The road network: where every road runs, how wide it is, how high, how banked.
// Nothing here touches WebGL, so the physics can be tested outside a browser.
//
// Map convention: metres, +x east, +z south, +y up. Traffic drives on the right.
// The main loop runs clockwise seen from above. A lateral offset `d` is positive
// to the right of a road's direction of travel.

import { clamp, lerp, smoothstep } from '../util.js';

export const DS = 2; // spacing of road samples, metres
export const LAKE_LEVEL = 0;
export const WORLD = { x0: -1625, x1: 1875, z0: -2050, z1: 1250 };

export const KIND = { TOWN: 0, COUNTRY: 1, HIGHWAY: 2, BRIDGE: 3, RAMP: 4 };
export const SURF = { ASPHALT: 0, GRAVEL: 1, GRASS: 2, DIRT: 3, PAVING: 4, WATER: 5 };

// ---------------------------------------------------------------- the town
export const TOWN = {
  y: 12,
  kerb: 0.15,
  x0: -940, x1: -260, z0: 420, z1: 780,
  mainZ: 600, backN: 490, backS: 710,
  crossX: [-800, -600, -400],
  mainHalf: 5.8, crossHalf: 5, backHalf: 4.6,
};
const T = TOWN;
const zN = T.backN - T.backHalf, zn = T.backN + T.backHalf;
const zS = T.backS + T.backHalf, zs = T.backS - T.backHalf;
const mN = T.mainZ - T.mainHalf, mS = T.mainZ + T.mainHalf;
const [cW, cM, cE] = T.crossX, ch = T.crossHalf;
/** Raised city blocks. r = corner radii [x0z0, x1z0, x1z1, x0z1]. */
export const BLOCKS = [
  { id: 'NW', x0: T.x0, x1: cW - ch, z0: T.z0, z1: mN, r: [0, 0, 5, 0] },
  { id: 'N1', x0: cW - ch, x1: cM - ch, z0: T.z0, z1: zN, r: [0, 0, 5, 0] },
  { id: 'N2', x0: cM + ch, x1: cE + ch, z0: T.z0, z1: zN, r: [0, 0, 0, 5] },
  { id: 'NE', x0: cE + ch, x1: T.x1, z0: T.z0, z1: mN, r: [0, 0, 0, 5] },
  { id: 'A', x0: cW + ch, x1: cM - ch, z0: zn, z1: mN, r: [5, 5, 5, 5] },
  { id: 'B', x0: cM + ch, x1: cE - ch, z0: zn, z1: mN, r: [5, 5, 5, 5] },
  { id: 'C', x0: cW + ch, x1: cM - ch, z0: mS, z1: zs, r: [5, 5, 5, 5] },
  { id: 'D', x0: cM + ch, x1: cE - ch, z0: mS, z1: zs, r: [5, 5, 5, 5] },
  { id: 'SW', x0: T.x0, x1: cW - ch, z0: mS, z1: T.z1, r: [0, 5, 0, 0] },
  { id: 'S', x0: cW - ch, x1: cE + ch, z0: zS, z1: T.z1, r: [0, 0, 0, 0] },
  { id: 'SE', x0: cE + ch, x1: T.x1, z0: mS, z1: T.z1, r: [5, 0, 0, 0] },
];
/** Sloped driveway entrances cut through the kerb. `dir` is the uphill direction. */
export const APRONS = [];
export function addApron(x0, x1, z0, z1, dir) {
  APRONS.push({ x0, x1, z0, z1, dir });
}
// Gas station (block D, corner of Main and the middle street) and the market car park (block A).
addApron(-582, -573, mS - 0.7, mS + 1.4, '+z');
addApron(-556, -547, mS - 0.7, mS + 1.4, '+z');
addApron(-594.3 - 1.4, -595 + 1.4, 624, 632, '+x');
addApron(-700, -692, zn - 0.7, zn + 1.4, '+z');
addApron(-640, -632, zn - 0.7, zn + 1.4, '+z');

export function blockAt(x, z) {
  for (const b of BLOCKS) {
    if (x < b.x0 || x > b.x1 || z < b.z0 || z > b.z1) continue;
    const west = x - b.x0, east = b.x1 - x, north = z - b.z0, south = b.z1 - z;
    const r = west < east ? (north < south ? b.r[0] : b.r[3]) : north < south ? b.r[1] : b.r[2];
    if (r > 0) {
      const dx = r - Math.min(west, east), dz = r - Math.min(north, south);
      if (dx > 0 && dz > 0 && dx * dx + dz * dz > r * r) continue;
    }
    return b;
  }
  return null;
}
export function apronHeight(x, z) {
  for (const a of APRONS) {
    if (x < a.x0 || x > a.x1 || z < a.z0 || z > a.z1) continue;
    let t;
    if (a.dir === '+z') t = (z - a.z0) / (a.z1 - a.z0);
    else if (a.dir === '-z') t = (a.z1 - z) / (a.z1 - a.z0);
    else if (a.dir === '+x') t = (x - a.x0) / (a.x1 - a.x0);
    else t = (a.x1 - x) / (a.x1 - a.x0);
    return T.kerb * smoothstep(0, 1, t);
  }
  return -1;
}

// ---------------------------------------------------------------- path building
/** Polyline with rounded corners, sampled about every metre. */
function filletPath(verts, closed) {
  const out = [];
  const n = verts.length;
  const seg = (ax, az, bx, bz) => {
    const L = Math.hypot(bx - ax, bz - az), k = Math.max(1, Math.round(L));
    for (let i = 0; i < k; i++) out.push([lerp(ax, bx, i / k), lerp(az, bz, i / k)]);
  };
  let px, pz;
  const corner = (i) => {
    const a = verts[(i - 1 + n) % n], b = verts[i], c = verts[(i + 1) % n];
    let ux = b.x - a.x, uz = b.z - a.z, vx = c.x - b.x, vz = c.z - b.z;
    const lu = Math.hypot(ux, uz), lv = Math.hypot(vx, vz);
    ux /= lu; uz /= lu; vx /= lv; vz /= lv;
    const cross = ux * vz - uz * vx, dot = clamp(ux * vx + uz * vz, -1, 1);
    const ang = Math.acos(dot);
    const t = Math.min((b.r || 0) * Math.tan(ang / 2), lu * 0.49, lv * 0.49);
    const r = ang > 1e-4 ? t / Math.tan(ang / 2) : 0;
    return { b, ux, uz, vx, vz, t, r, ang, sgn: Math.sign(cross) };
  };
  const doCorner = (k) => {
    const ax = k.b.x - k.ux * k.t, az = k.b.z - k.uz * k.t;
    if (px !== undefined) seg(px, pz, ax, az);
    if (k.r > 1) {
      const nx = -k.uz * k.sgn, nz = k.ux * k.sgn;
      const cx = ax + nx * k.r, cz = az + nz * k.r;
      const steps = Math.max(2, Math.round(k.r * k.ang));
      for (let i = 0; i < steps; i++) {
        const a = (i / steps) * k.ang * k.sgn;
        const ox = ax - cx, oz = az - cz;
        out.push([cx + ox * Math.cos(a) - oz * Math.sin(a), cz + ox * Math.sin(a) + oz * Math.cos(a)]);
      }
    }
    px = k.b.x + k.vx * k.t; pz = k.b.z + k.vz * k.t;
  };
  if (closed) {
    const first = corner(0);
    for (let i = 0; i < n; i++) doCorner(corner(i));
    seg(px, pz, first.b.x - first.ux * first.t, first.b.z - first.uz * first.t);
  } else {
    px = verts[0].x; pz = verts[0].z;
    for (let i = 1; i < n - 1; i++) doCorner(corner(i));
    seg(px, pz, verts[n - 1].x, verts[n - 1].z);
    out.push([verts[n - 1].x, verts[n - 1].z]);
  }
  return out;
}
/** Gaussian smoothing turns circular corners into easy, clothoid-like curves. */
function gaussian(arr, sigma, closed) {
  const n = arr.length, r = Math.ceil(sigma * 3), w = [];
  for (let i = -r; i <= r; i++) w.push(Math.exp((-i * i) / (2 * sigma * sigma)));
  const out = new Float64Array(n);
  for (let i = 0; i < n; i++) {
    let s = 0, sw = 0;
    const m = closed ? r : Math.min(r, i, n - 1 - i);
    for (let k = -m; k <= m; k++) {
      const j = closed ? (i + k + n) % n : i + k;
      s += arr[j] * w[k + r];
      sw += w[k + r];
    }
    out[i] = s / sw;
  }
  return out;
}
function resample(xs, zs, closed) {
  const n = xs.length, cum = new Float64Array(n + 1);
  for (let i = 0; i < n; i++) {
    const j = closed ? (i + 1) % n : Math.min(i + 1, n - 1);
    cum[i + 1] = cum[i] + Math.hypot(xs[j] - xs[i], zs[j] - zs[i]);
  }
  const L = closed ? cum[n] : cum[n - 1];
  const m = Math.max(2, Math.round(L / DS));
  const count = closed ? m : m + 1;
  const x = new Float64Array(count), z = new Float64Array(count);
  let k = 0;
  for (let i = 0; i < count; i++) {
    const s = (i / m) * L;
    while (k < n - 1 && cum[k + 1] < s) k++;
    const j = closed ? (k + 1) % n : Math.min(k + 1, n - 1);
    const span = cum[k + 1] - cum[k];
    const t = span > 1e-9 ? (s - cum[k]) / span : 0;
    x[i] = lerp(xs[k], xs[j], t);
    z[i] = lerp(zs[k], zs[j], t);
  }
  return { x, z, L, ds: L / m, count };
}

export class Road {
  constructor(id, name, verts, { closed = false, sigma = 14, kind = KIND.COUNTRY, oneWay = false } = {}) {
    const raw = filletPath(verts, closed);
    const xs = gaussian(raw.map((p) => p[0]), sigma, closed);
    const zs = gaussian(raw.map((p) => p[1]), sigma, closed);
    const r = resample(xs, zs, closed);
    this.id = id; this.name = name; this.closed = closed; this.oneWay = oneWay;
    this.n = r.count; this.ds = r.ds; this.length = r.L;
    this.x = r.x; this.z = r.z;
    const n = this.n;
    this.y = new Float64Array(n);
    this.tx = new Float64Array(n); this.tz = new Float64Array(n);
    this.kappa = new Float64Array(n); // curvature, + = right turn
    this.bank = new Float64Array(n); // tan of the banking, + = right side lower
    this.grade = new Float64Array(n);
    for (const k of ['med', 'shIn', 'lanes', 'laneW', 'aux', 'auxL', 'shOut', 'edgeL', 'edgeR']) this[k] = new Float64Array(n);
    this.kind = new Uint8Array(n).fill(kind);
    this.span = new Uint8Array(n); // 1 = carried by a structure, terrain stays below
    this.hide = new Uint8Array(n); // 1 = another mesh draws this stretch
    for (let i = 0; i < n; i++) {
      const a = this.idx(i - 1), b = this.idx(i + 1);
      const dx = this.x[b] - this.x[a], dz = this.z[b] - this.z[a], l = Math.hypot(dx, dz) || 1;
      this.tx[i] = dx / l; this.tz[i] = dz / l;
    }
    const k = new Float64Array(n);
    for (let i = 0; i < n; i++) {
      const a = this.idx(i - 1), b = this.idx(i + 1);
      const c = this.tx[a] * this.tz[b] - this.tz[a] * this.tx[b];
      k[i] = c / (this.ds * (a === b ? 1 : 2));
    }
    this.kappa.set(gaussian(k, 3, closed));
  }
  idx(i) {
    return this.closed ? ((i % this.n) + this.n) % this.n : i < 0 ? 0 : i >= this.n ? this.n - 1 : i;
  }
  /** Distance along the road closest to a map position. */
  sNear(x, z) {
    let best = 1e18, bi = 0;
    for (let i = 0; i < this.n; i++) {
      const d = (this.x[i] - x) ** 2 + (this.z[i] - z) ** 2;
      if (d < best) { best = d; bi = i; }
    }
    return bi * this.ds;
  }
  setHeights(knots, sigma = 14) {
    const pts = knots.map(([x, z, y]) => [this.sNear(x, z), y]).sort((a, b) => a[0] - b[0]);
    this.setHeightsS(pts, sigma);
  }
  setHeightsS(pts, sigma) {
    const n = this.n, L = this.length, m = pts.length;
    const get = (i) => {
      if (this.closed) {
        const w = Math.floor(i / m), p = pts[((i % m) + m) % m];
        return [p[0] + w * L, p[1]];
      }
      return pts[clamp(i, 0, m - 1)];
    };
    const slope = (i) => { // monotone cubic tangents: no overshoot between knots
      const a = get(i - 1), b = get(i), c = get(i + 1);
      const d0 = (b[1] - a[1]) / (b[0] - a[0] || 1), d1 = (c[1] - b[1]) / (c[0] - b[0] || 1);
      return d0 * d1 <= 0 ? 0 : (2 * d0 * d1) / (d0 + d1);
    };
    const y = new Float64Array(n);
    for (let i = 0; i < n; i++) {
      const s = i * this.ds;
      let k = -1;
      while (k < m && get(k + 1)[0] <= s && !(k >= m - 1 && !this.closed)) k++;
      const a = get(k), b = get(k + 1), h = b[0] - a[0];
      if (h <= 0) { y[i] = a[1]; continue; }
      const t = clamp((s - a[0]) / h, 0, 1), t2 = t * t, t3 = t2 * t;
      y[i] = (2 * t3 - 3 * t2 + 1) * a[1] + (t3 - 2 * t2 + t) * h * slope(k) +
        (-2 * t3 + 3 * t2) * b[1] + (t3 - t2) * h * slope(k + 1);
    }
    this.y.set(gaussian(y, sigma, this.closed));
    this.updateGrade();
  }
  updateGrade() {
    for (let i = 0; i < this.n; i++) {
      const a = this.idx(i - 1), b = this.idx(i + 1);
      const run = this.closed ? 2 * this.ds : Math.max(1, b - a) * this.ds;
      this.grade[i] = (this.y[b] - this.y[a]) / run;
    }
  }
  setBank(maxBank, gain) {
    const b = new Float64Array(this.n);
    for (let i = 0; i < this.n; i++) {
      const flat = this.kind[i] === KIND.TOWN || this.kind[i] === KIND.BRIDGE;
      b[i] = flat ? 0 : clamp(this.kappa[i] * gain, -maxBank, maxBank);
    }
    this.bank.set(gaussian(b, 12, this.closed));
  }
  computeEdges() {
    for (let i = 0; i < this.n; i++) {
      if (this.oneWay) continue;
      const base = this.med[i] + this.shIn[i] + this.lanes[i] * this.laneW[i] + this.shOut[i];
      this.edgeR[i] = base + this.aux[i];
      this.edgeL[i] = base + this.auxL[i];
    }
  }
  /** Height of the paved surface at sample i and offset d (drainage crown + banking). */
  heightOff(i, d) {
    const b = this.bank[i];
    let crown = this.oneWay || this.kind[i] === KIND.TOWN ? 0 : 0.016 * (1 - Math.min(1, Math.abs(b) / 0.03));
    const m = this.med[i];
    let c = Math.max(0, Math.abs(d) - m) * crown;
    if (m > 1.2 && Math.abs(d) < m) c += 0.22 * (1 - (d / m) * (d / m)); // grass median dips
    return this.y[i] - d * b - c;
  }
  /** Pose at distance s, offset d. Writes x,y,z,tx,tz,i,f into out. */
  at(s, d, out) {
    const L = this.length;
    if (this.closed) s = ((s % L) + L) % L;
    else s = clamp(s, 0, L);
    const u = s / this.ds, i = Math.min(Math.floor(u), this.closed ? this.n - 1 : this.n - 2), f = u - i;
    const j = this.idx(i + 1);
    let tx = lerp(this.tx[i], this.tx[j], f), tz = lerp(this.tz[i], this.tz[j], f);
    const l = Math.hypot(tx, tz) || 1;
    tx /= l; tz /= l;
    out.x = lerp(this.x[i], this.x[j], f) - tz * d;
    out.z = lerp(this.z[i], this.z[j], f) + tx * d;
    out.y = lerp(this.heightOff(i, d), this.heightOff(j, d), f);
    out.tx = tx; out.tz = tz; out.i = i; out.j = j; out.f = f;
    out.bank = lerp(this.bank[i], this.bank[j], f);
    out.grade = lerp(this.grade[i], this.grade[j], f);
    return out;
  }
  lerpAt(arr, s) {
    const L = this.length;
    s = this.closed ? ((s % L) + L) % L : clamp(s, 0, L);
    const u = s / this.ds, i = Math.min(Math.floor(u), this.n - 1);
    return lerp(arr[i], arr[this.idx(i + 1)], u - i);
  }
}

// ---------------------------------------------------------------- the roads themselves
function buildMain() {
  const road = new Road(0, 'Loop', [
    { x: -1180, z: 600, r: 175 },
    { x: -1245, z: -120, r: 620 },
    { x: -1010, z: -640, r: 420 },
    { x: -350, z: -765, r: 900 },
    { x: 350, z: -705, r: 900 },
    { x: 1010, z: -790, r: 620 },
    { x: 1345, z: -570, r: 330 },
    { x: 1372, z: -140, r: 700 },
    { x: 1300, z: 500, r: 260 },
    { x: 1085, z: 835, r: 120 },
    { x: 835, z: 640, r: 100 },
    { x: 705, z: 925, r: 84 },
    { x: 480, z: 800, r: 130 },
    { x: 395, z: 630, r: 82 },
    { x: 225, z: 690, r: 92 },
    { x: 130, z: 915, r: 84 },
    { x: -40, z: 700, r: 120 },
    { x: -165, z: 600, r: 140 },
  ], { closed: true, sigma: 15 });
  road.setHeights([
    [-250, 600, 12], [-600, 600, 12], [-985, 600, 12], [-1190, 380, 13.5], [-1240, 100, 18], [-1238, -250, 23.5],
    [-1100, -560, 25], [-600, -725, 22.5], [0, -735, 18], [600, -740, 21], [1130, -735, 25], [1345, -470, 21.5],
    [1368, -150, 17], [1335, 170, 20.5], [1300, 440, 17], [1215, 640, 13], [1080, 795, 17], [960, 735, 25],
    [835, 680, 34], [765, 790, 27.5], [705, 865, 22], [590, 860, 28], [470, 780, 36], [400, 680, 38.5], [310, 662, 34],
    [225, 712, 29], [175, 800, 22.5], [130, 860, 19], [50, 800, 15.5], [-40, 695, 12.8], [-140, 612, 12],
  ], 13);

  const S = (x, z) => road.sNear(x, z);
  const z = (road.zones = {
    townIn: S(-262, 600), townOut: S(-938, 600),
    hwIn: S(-1222, -330), hwFull: S(-1130, -520),
    hwOutFull: S(1325, -600), hwOut: S(1366, -330),
    brIn: S(1371, -122), brOut: S(1311, 402),
    offS: S(-430, -750), onS: S(430, -715), // south side (eastbound) ramps
    offN: S(430, -715), onN: S(-430, -750), // north side (westbound) ramps
  });
  const L = road.length;
  const rel = (s) => ((s % L) + L) % L;
  for (let i = 0; i < road.n; i++) {
    const s = i * road.ds;
    const ramp = (a, b) => (b > a ? smoothstep(a, b, s) : s >= a || s < b ? smoothstep(0, rel(b - a), rel(s - a)) : s >= b ? 1 : 0);
    const hw = s > z.hwIn && s < z.hwOut ? Math.min(ramp(z.hwIn, z.hwFull), 1 - ramp(z.hwOutFull, z.hwOut)) : 0;
    const inTown = s >= z.townIn && s <= z.townOut;
    const near = Math.max(smoothstep(z.townIn - 70, z.townIn - 8, s) * (s <= z.townIn ? 1 : 0),
      (1 - smoothstep(z.townOut + 8, z.townOut + 70, s)) * (s >= z.townOut ? 1 : 0), inTown ? 1 : 0);
    const br = s > z.brIn - 60 && s < z.brOut + 60
      ? Math.min(smoothstep(z.brIn - 60, z.brIn - 6, s), 1 - smoothstep(z.brOut + 6, z.brOut + 60, s)) : 0;
    road.kind[i] = inTown ? KIND.TOWN : s >= z.brIn && s <= z.brOut ? KIND.BRIDGE : hw > 0.02 ? KIND.HIGHWAY : KIND.COUNTRY;
    road.span[i] = s >= z.brIn && s <= z.brOut ? 1 : 0;
    road.hide[i] = inTown ? 1 : 0;
    road.med[i] = 4 * smoothstep(0.35, 1, hw);
    road.shIn[i] = 1.2 * smoothstep(0.3, 0.9, hw);
    road.lanes[i] = 1 + smoothstep(0.05, 0.6, hw);
    road.laneW[i] = lerp(lerp(3.5, 3.6, hw), 3.4, near);
    road.shOut[i] = lerp(lerp(lerp(0.7, 2.6, hw), 2.4, near), 1.9, br);
    // Extra lane beside the ramps: grows, runs, then becomes the ramp (or the reverse).
    const lane = (from, full, hold, end) =>
      Math.min(smoothstep(from, full, s), 1 - smoothstep(hold, end, s));
    const aR = Math.max(lane(z.offS - 210, z.offS - 130, z.offS + 95, z.offS + 150), lane(z.onS - 150, z.onS - 95, z.onS + 130, z.onS + 210));
    road.aux[i] = 3.6 * aR;
    road.auxL[i] = 3.6 * aR; // the interchange is symmetrical
    road.shOut[i] -= 1.3 * aR;
  }
  road.computeEdges();
  road.setBank(0.075, 9.5);
  return road;
}

function buildConnector() {
  const road = new Road(1, 'Mill Road', [
    { x: -600, z: 484 }, { x: -600, z: 250, r: 230 }, { x: -330, z: -120, r: 350 }, { x: 0, z: -430, r: 300 }, { x: 0, z: -852 },
  ], { sigma: 14 });
  road.setHeights([
    [-600, 484, 12], [-600, 430, 12], [-590, 260, 14.5], [-440, 30, 17.5], [-280, -170, 24], [-90, -350, 21],
    [0, -520, 21.5], [0, -622, 24.4], [0, -690, 25.4], [0, -735, 25.7], [0, -780, 25.4], [0, -852, 24.4],
  ], 11);
  const over = road.sNear(0, -735);
  for (let i = 0; i < road.n; i++) {
    const s = i * road.ds, t = 1 - smoothstep(20, 80, s);
    road.lanes[i] = 1; road.laneW[i] = lerp(3.5, 3.4, t); road.shOut[i] = lerp(0.8, 1.6, t);
    road.span[i] = Math.abs(s - over) < 29 ? 1 : 0;
    road.kind[i] = road.span[i] ? KIND.BRIDGE : KIND.COUNTRY;
  }
  road.overS = over;
  road.computeEdges();
  road.setBank(0.05, 7);
  return road;
}

/** Ridge Road: Mill Road carries on north, up the hairpins to a lookout above the lake. */
function buildRidge() {
  const road = new Road(4, 'Ridge Road', [
    { x: 0, z: -852 }, { x: 0, z: -1010, r: 115 }, { x: 395, z: -1062, r: 38 }, { x: 412, z: -1152, r: 38 }, { x: 62, z: -1178, r: 38 },
    { x: 44, z: -1272, r: 38 }, { x: 460, z: -1304, r: 80 }, { x: 560, z: -1470, r: 105 }, { x: 330, z: -1620, r: 110 }, { x: 60, z: -1570, r: 130 }, { x: -150, z: -1640 },
  ], { sigma: 9 });
  const L = road.length, foot = 24.36, top = foot + (L - 130) * 0.063;
  road.setHeightsS([[0, foot], [34, foot], [130, foot + 4], [L * 0.5, foot + (L * 0.5 - 80) * 0.063], [L - 90, top], [L, top]], 14);
  for (let i = 0; i < road.n; i++) {
    const pad = smoothstep(L - 62, L - 30, i * road.ds); // the car park at the top
    road.lanes[i] = 1; road.laneW[i] = 3.3; road.shOut[i] = 0.7 + 11.5 * pad;
  }
  road.computeEdges();
  road.setBank(0.055, 3.2);
  for (let i = 0; i < road.n; i++) road.bank[i] *= smoothstep(20, 70, i * road.ds) * (1 - smoothstep(L - 110, L - 70, i * road.ds));
  return road;
}
/** The logging track: bare earth from the lookout back down to the foot of Ridge Road. */
function buildTrack(ridge) {
  const e = ridge.at(ridge.length - 20, -9, {}), f = ridge.at(62, -2, {});
  const road = new Road(5, 'Logging track', [
    { x: e.x, z: e.z }, { x: -260, z: -1575, r: 60 }, { x: -470, z: -1615, r: 70 }, { x: -610, z: -1440, r: 90 }, { x: -430, z: -1290, r: 60 },
    { x: -560, z: -1130, r: 60 }, { x: -330, z: -1010, r: 80 }, { x: -120, z: -1030, r: 80 }, { x: f.x, z: f.z },
  ], { sigma: 8 });
  const L = road.length;
  road.setHeightsS([[0, e.y - 0.12], [18, e.y - 0.12], [L * 0.33, lerp(e.y, f.y, 0.34)], [L * 0.68, lerp(e.y, f.y, 0.72)], [L - 60, f.y + 1.2], [L - 12, f.y - 0.12], [L, f.y - 0.12]], 12);
  for (let i = 0; i < road.n; i++) { road.lanes[i] = 1; road.laneW[i] = 3.1; road.shOut[i] = 0; }
  road.dirt = true; // drawn and driven as ground, not as pavement
  road.computeEdges();
  road.setBank(0.05, 3);
  return road;
}

function buildRamp(id, name, main, side) {
  // side +1: south ramps, driven eastbound. -1: north ramps, driven westbound.
  const o = 14.2, p = {};
  const z = main.zones;
  const zc = side > 0 ? -622 : -852;
  const pt = (s, r) => { main.at(s, side * o, p); return { x: p.x, z: p.z, r }; };
  const west = [pt(z.offS - 60, 0), pt(z.offS + 80, 260)], east = [pt(z.onS - 80, 260), pt(z.onS + 60, 0)];
  let v = [...west, { x: -120, z: zc, r: 190 }, { x: 120, z: zc, r: 190 }, ...east];
  if (side < 0) v = v.reverse();
  const road = new Road(id, name, v, { kind: KIND.RAMP, oneWay: true, sigma: 12 });
  const hw = (s) => main.at(s, side * o, p).y - 0.03;
  const yc = 24.36;
  const sW = (d) => road.sNear(main.at(z.offS + d, side * o, p).x, p.z);
  const sE = (d) => road.sNear(main.at(z.onS + d, side * o, p).x, p.z);
  const sc = road.sNear(0, zc);
  const pts = [];
  for (let d = -60; d <= 150; d += 30) { pts.push([sW(d), hw(z.offS + d)]); pts.push([sE(-d), hw(z.onS - d)]); }
  pts.push([sc, yc], [sc - 25, yc], [sc + 25, yc]);
  pts.sort((a, b) => a[0] - b[0]);
  const uniq = pts.filter((q, i) => i === 0 || q[0] - pts[i - 1][0] > 6);
  road.setHeightsS(uniq, 9);
  for (let i = 0; i < road.n; i++) {
    road.lanes[i] = 1; road.laneW[i] = 4; road.edgeL[i] = 3; road.edgeR[i] = 3.8;
  }
  road.crossS = sc;
  // Banking follows the highway where the two run together.
  const bank = new Float64Array(road.n);
  for (let i = 0; i < road.n; i++) {
    const s = i * road.ds;
    const near = Math.max(1 - smoothstep(100, 190, s), smoothstep(road.length - 190, road.length - 100, s));
    const sm = main.sNear(road.x[i], road.z[i]);
    const hwCross = side * lerp(main.bank[Math.round(sm / main.ds) % main.n], 0, 0) + 0.016;
    const own = clamp(road.kappa[i] * 8, -0.06, 0.06) * smoothstep(60, 110, Math.abs(s - sc));
    bank[i] = lerp(own, hwCross, near);
  }
  road.bank.set(gaussian(bank, 6, false));
  return road;
}

export class Network {
  constructor() {
    this.main = buildMain();
    this.connector = buildConnector();
    this.rampS = buildRamp(2, 'Exit 4 east', this.main, 1);
    this.rampN = buildRamp(3, 'Exit 4 west', this.main, -1);
    this.ridge = buildRidge();
    this.track = buildTrack(this.ridge);
    this.roads = [this.main, this.connector, this.rampS, this.rampN, this.ridge, this.track];
    this.buildHash();
  }
  buildHash() {
    const cell = (this.cell = 16);
    this.hw = Math.ceil((WORLD.x1 - WORLD.x0) / cell);
    this.hh = Math.ceil((WORLD.z1 - WORLD.z0) / cell);
    const lists = new Array(this.hw * this.hh);
    for (const r of this.roads) {
      for (let i = 0; i < r.n; i++) {
        const R = Math.max(r.edgeL[i], r.edgeR[i]) + 9;
        const x0 = Math.floor((r.x[i] - R - WORLD.x0) / cell), x1 = Math.floor((r.x[i] + R - WORLD.x0) / cell);
        const z0 = Math.floor((r.z[i] - R - WORLD.z0) / cell), z1 = Math.floor((r.z[i] + R - WORLD.z0) / cell);
        for (let cz = z0; cz <= z1; cz++) for (let cx = x0; cx <= x1; cx++) {
          if (cx < 0 || cz < 0 || cx >= this.hw || cz >= this.hh) continue;
          (lists[cz * this.hw + cx] ||= []).push(r.id * 65536 + i);
        }
      }
    }
    // Flatten: per cell a start and end into one typed array.
    this.start = new Int32Array(this.hw * this.hh + 1);
    let total = 0;
    lists.forEach((l) => (total += l.length));
    this.items = new Int32Array(total);
    let k = 0;
    for (let c = 0; c < this.hw * this.hh; c++) {
      this.start[c] = k;
      if (lists[c]) for (const v of lists[c]) this.items[k++] = v;
    }
    this.start[this.hw * this.hh] = k;
    this._best = this.roads.map(() => ({ i: -1, d2: 0 }));
  }
  /**
   * Project a point onto each nearby road. Calls nothing, allocates nothing:
   * fills this.hits[0..count) with {road, i, f, s, d} and returns count.
   */
  project(x, z) {
    this.hits ||= this.roads.map(() => ({ road: null, i: 0, j: 0, f: 0, s: 0, d: 0 }));
    const cx = Math.floor((x - WORLD.x0) / this.cell), cz = Math.floor((z - WORLD.z0) / this.cell);
    if (cx < 0 || cz < 0 || cx >= this.hw || cz >= this.hh) return 0;
    const c = cz * this.hw + cx, a = this.start[c], b = this.start[c + 1];
    if (a === b) return 0;
    for (const q of this._best) q.i = -1;
    for (let k = a; k < b; k++) {
      const v = this.items[k], rid = v >> 16, i = v & 65535, r = this.roads[rid], q = this._best[rid];
      const dx = r.x[i] - x, dz = r.z[i] - z, d2 = dx * dx + dz * dz;
      if (q.i < 0 || d2 < q.d2) { q.i = i; q.d2 = d2; }
    }
    let count = 0;
    for (let rid = 0; rid < this.roads.length; rid++) {
      const q = this._best[rid];
      if (q.i < 0) continue;
      const r = this.roads[rid];
      let i = q.i;
      let along = (x - r.x[i]) * r.tx[i] + (z - r.z[i]) * r.tz[i];
      if (!r.closed && ((i === 0 && along < -0.01) || (i === r.n - 1 && along > 0.01))) continue;
      if (along < 0) i = r.idx(i - 1);
      const j = r.idx(i + 1);
      const ex = r.x[j] - r.x[i], ez = r.z[j] - r.z[i], l2 = ex * ex + ez * ez;
      const f = l2 > 0 ? clamp(((x - r.x[i]) * ex + (z - r.z[i]) * ez) / l2, 0, 1) : 0;
      let tx = lerp(r.tx[i], r.tx[j], f), tz = lerp(r.tz[i], r.tz[j], f);
      const l = Math.hypot(tx, tz) || 1;
      const px = lerp(r.x[i], r.x[j], f), pz = lerp(r.z[i], r.z[j], f);
      const h = this.hits[count++];
      h.road = r; h.i = i; h.j = j; h.f = f; h.s = (i + f) * r.ds;
      h.d = ((x - px) * -tz + (z - pz) * tx) / l;
    }
    return count;
  }
}

/** Offset from the paved edge outwards: gravel strip, grass verge, then under the terrain. */
export const VERGE = [
  [0, 0], [0.7, -0.05], [2.1, -0.34], [5.2, -1.35],
];
export function vergeDrop(out) {
  for (let k = 1; k < VERGE.length; k++) {
    if (out <= VERGE[k][0]) {
      const t = (out - VERGE[k - 1][0]) / (VERGE[k][0] - VERGE[k - 1][0]);
      return lerp(VERGE[k - 1][1], VERGE[k][1], t);
    }
  }
  return VERGE[VERGE.length - 1][1];
}
