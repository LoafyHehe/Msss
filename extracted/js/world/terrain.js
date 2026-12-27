// Terrain height field, plus the maps that say what grows where.
// Pure data: shared by physics, scattering and the renderer.

import { clamp, lerp, smoothstep, fbm2, noise2, ridged2, hash2 } from '../util.js';
import { WORLD, TOWN, LAKE_LEVEL, vergeDrop, SURF, blockAt, apronHeight } from './network.js';

export const CELL = 2.5;
const LAKES = [
  { x: 1335, z: 142, rx: 440, rz: 222 },
  { x: 985, z: 200, rx: 270, rz: 150 },
  { x: 1610, z: 80, rx: 210, rz: 265 },
];
/** Rough signed distance to the lake shore: negative in the water. */
export function lakeDistance(x, z) {
  const w = fbm2(x * 0.006 + 3.1, z * 0.006 - 8.2, 3) * 34;
  let d = 1e9;
  for (const e of LAKES) {
    const q = Math.hypot((x - e.x) / e.rx, (z - e.z) / e.rz);
    d = Math.min(d, (q - 1) * Math.min(e.rx, e.rz));
  }
  return d + w;
}
/** Mountains around the map, 0 inside the driving area. */
export function mountainHeight(x, z) {
  const q = Math.hypot((x - 60) / 1700, z / 1270);
  const a = smoothstep(1.02, 3.6, q);
  if (a <= 0) return 0;
  const dir = Math.atan2(z, x - 60);
  const north = 0.62 + 0.38 * Math.cos(dir + 1.1); // tallest to the north-east
  const r = ridged2(x * 0.00036 + 5.3, z * 0.00036 + 1.7, 6);
  const foot = fbm2(x * 0.0016, z * 0.0016, 4) * 0.5 + 0.5;
  return a * (foot * 60 + r * 760 * north * smoothstep(1.1, 3.0, q));
}

export class Terrain {
  constructor(net) {
    this.net = net;
    this.view = net.ridge.at(net.ridge.length - 40, -16, {});
    this.w = Math.round((WORLD.x1 - WORLD.x0) / CELL) + 1;
    this.h = Math.round((WORLD.z1 - WORLD.z0) / CELL) + 1;
    this.height = new Float32Array(this.w * this.h);
    this.edge = new Float32Array(this.w * this.h).fill(1e4); // metres from the nearest paved edge
  }

  /** Coarse map of "how high should the land be here", spread out from the roads. */
  buildGuide() {
    const step = 50;
    const gw = (this.gw = Math.round((WORLD.x1 - WORLD.x0) / step) + 1);
    const gh = (this.gh = Math.round((WORLD.z1 - WORLD.z0) / step) + 1);
    const g = (this.guide = new Float32Array(gw * gh));
    const far = (this.guideDist = new Float32Array(gw * gh));
    for (let j = 0; j < gh; j++) for (let i = 0; i < gw; i++) {
      const x = WORLD.x0 + i * step, z = WORLD.z0 + j * step;
      let sw = 0, s = 0, dm = 1e9;
      for (const r of this.net.roads) for (let k = 0; k < r.n; k += 9) {
        if (r.span[k]) continue;
        const d2 = (r.x[k] - x) ** 2 + (r.z[k] - z) ** 2;
        const w = 1 / (d2 * d2 + 4e6);
        s += w * (r === this.net.main || r.id > 3 || k < r.n * 0.55 ? r.y[k] : Math.min(r.y[k], 20));
        sw += w;
        if (d2 < dm) dm = d2;
      }
      g[j * gw + i] = s / sw;
      far[j * gw + i] = Math.sqrt(dm);
    }
    this.gstep = step;
  }
  guideAt(arr, x, z) {
    const u = clamp((x - WORLD.x0) / this.gstep, 0, this.gw - 1.001), v = clamp((z - WORLD.z0) / this.gstep, 0, this.gh - 1.001);
    const i = Math.floor(u), j = Math.floor(v), f = u - i, t = v - j, W = this._w ||= new Float64Array(8);
    // Cubic B-spline weights: no terraces on long slopes.
    for (let k = 0; k < 2; k++) { const q = k ? t : f, r = 1 - q, o = k * 4; W[o] = (r * r * r) / 6; W[o + 1] = (3 * q * q * q - 6 * q * q + 4) / 6; W[o + 2] = (3 * r * r * r - 6 * r * r + 4) / 6; W[o + 3] = (q * q * q) / 6; }
    let sum = 0;
    for (let n = 0; n < 4; n++) { const row = clamp(j + n - 1, 0, this.gh - 1) * this.gw; for (let m = 0; m < 4; m++) sum += arr[row + clamp(i + m - 1, 0, this.gw - 1)] * W[m] * W[4 + n]; }
    return sum;
  }
  /** The land as it would be without any roads. Defined everywhere, also off the map. */
  natural(x, z) {
    const g = this.guideAt(this.guide, x, z), far = this.guideAt(this.guideDist, x, z);
    const q = Math.hypot((x - 60) / 1500, z / 900);
    const hill = z < -850 ? smoothstep(70, 420, far) : 1; // beside Ridge Road the land follows the road
    const rough = 3 + 9 * smoothstep(40, 260, far) + 26 * smoothstep(0.95, 1.7, q) * (0.25 + 0.75 * hill);
    const country = smoothstep(150, 900, x) * smoothstep(250, 650, z); // hillier in the south-east
    let h = g + fbm2(x * 0.0042 + 1.3, z * 0.0042 + 7.7, 4) * rough * (1 + country * 1.1);
    h += noise2(x * 0.035, z * 0.035) * 0.35 + noise2(x * 0.011 + 9, z * 0.011) * 1.4 * smoothstep(20, 90, far);
    h += smoothstep(1.02, 1.8, q) * 26 * hill + mountainHeight(x, z);
    { // the slope below the lookout stays open, all the way down to the highway
      const v = this.view, dz = z - v.z, dx = Math.abs(x - v.x) - 48 - dz * 0.62;
      if (dz > 0 && dx < 70) { const top = v.y - 5 - dz * 0.30 + (dz * dz) * 0.00012 + noise2(x * 0.02, z * 0.02) * 2; if (h > top) h = lerp(Math.max(top, 22), h, smoothstep(-20, 70, dx) * 1); }
    }
    const ld = lakeDistance(x, z);
    if (ld < 130) {
      const bed = ld < 0 ? Math.max(-9, ld * 0.16) : 0.35 + ld * 0.05 + smoothstep(0, 14, ld) * 0.6;
      const t = smoothstep(4, 112, ld);
      h = lerp(LAKE_LEVEL + bed, Math.max(h, LAKE_LEVEL + 2.2), t);
    } else h = Math.max(h, LAKE_LEVEL + 2.2);
    return h;
  }

  /** Build everything in slices so the loading bar can move. */
  async generate(tick) {
    this.buildGuide();
    const { w, h, height, edge } = this;
    // 1. Which road is closest to each cell, and how high is its edge.
    const sumW = new Float32Array(w * h), sumH = new Float32Array(w * h);
    const core = new Float32Array(w * h).fill(1e9);
    const bestD = new Float32Array(w * h), bestI = new Int32Array(w * h);
    const R = 78, rc = Math.ceil(R / CELL);
    for (const road of this.net.roads) {
      bestD.fill(1e9);
      const touched = [];
      for (let i = 0; i < road.n; i++) {
        if (road.span[i]) continue;
        const ci = Math.round((road.x[i] - WORLD.x0) / CELL), cj = Math.round((road.z[i] - WORLD.z0) / CELL);
        for (let j = Math.max(0, cj - rc); j <= Math.min(h - 1, cj + rc); j++) {
          const dz = WORLD.z0 + j * CELL - road.z[i];
          for (let k = Math.max(0, ci - rc); k <= Math.min(w - 1, ci + rc); k++) {
            const dx = WORLD.x0 + k * CELL - road.x[i], d2 = dx * dx + dz * dz, c = j * w + k;
            if (d2 < bestD[c]) {
              if (bestD[c] === 1e9) touched.push(c);
              bestD[c] = d2; bestI[c] = i;
            }
          }
        }
      }
      for (const c of touched) {
        const x = WORLD.x0 + (c % w) * CELL, z = WORLD.z0 + Math.floor(c / w) * CELL;
        const i = bestI[c];
        const dx = x - road.x[i], dz = z - road.z[i];
        const along = dx * road.tx[i] + dz * road.tz[i], d = -dx * road.tz[i] + dz * road.tx[i];
        const eg = d > 0 ? road.edgeR[i] : road.edgeL[i];
        const over = Math.max(0, Math.abs(along) - road.ds); // past the end of an open road
        const out = Math.hypot(Math.max(0, Math.abs(d) - eg), over);
        const hRoad = road.heightOff(i, clamp(d, -eg, eg)) + road.grade[i] * clamp(along, -road.ds, road.ds) - (road.dirt ? 0.03 : 0.36);
        edge[c] = Math.min(edge[c], Math.abs(d) < eg && over === 0 ? Math.abs(d) - eg : out);
        if (out < 2.6) core[c] = Math.min(core[c], hRoad);
        const ww = 1 / (0.3 + out * out);
        sumW[c] += ww; sumH[c] += ww * hRoad;
      }
      await tick(0.1);
    }
    // 2. Natural land, blended to the roads and to the town plateau.
    for (let j = 0; j < h; j++) {
      const z = WORLD.z0 + j * CELL;
      for (let i = 0; i < w; i++) {
        const c = j * w + i, x = WORLD.x0 + i * CELL;
        let y;
        if (core[c] < 1e8) y = core[c];
        else {
          y = this.natural(x, z);
          if (sumW[c] > 0) {
            const hr = sumH[c] / sumW[c];
            const W = clamp(16 + Math.abs(y - hr) * 3.2, 18, 74);
            y = lerp(hr, y, smoothstep(1.5, W, edge[c]));
          }
        }
        const ox = Math.max(TOWN.x0 - x, x - TOWN.x1), oz = Math.max(TOWN.z0 - z, z - TOWN.z1);
        const o = Math.max(ox, oz) <= 0 ? Math.max(ox, oz) : Math.hypot(Math.max(ox, 0), Math.max(oz, 0));
        if (o < 70) {
          edge[c] = Math.min(edge[c], o + 6);
          if (o <= -2) y = TOWN.y - 0.6;
          else if (core[c] > 1e8) y = lerp(TOWN.y + 0.05, y, smoothstep(0, 60, o));
        }
        height[c] = y;
      }
      if (j % 40 === 39) await tick(0.1 + (0.7 * j) / h);
    }
    this.buildControl();
    await tick(1);
  }

  /** Control map: R bare ground, G field type, B woodland, A grass density. */
  buildControl() {
    const { w, h, height, edge } = this;
    const ctl = (this.control = new Uint8Array(w * h * 4));
    for (let j = 0; j < h; j++) for (let i = 0; i < w; i++) {
      const c = j * w + i, x = WORLD.x0 + i * CELL, z = WORLD.z0 + j * CELL, y = height[c];
      const hx = height[j * w + Math.min(i + 1, w - 1)] - height[j * w + Math.max(i - 1, 0)];
      const hz = height[Math.min(j + 1, h - 1) * w + i] - height[Math.max(j - 1, 0) * w + i];
      const slope = Math.hypot(hx, hz) / (2 * CELL);
      const e = edge[c];
      const f = this.fieldAt(x, z, e, slope), track = this.trackAt(x, z);
      const town = x > TOWN.x0 - 30 && x < TOWN.x1 + 30 && z > TOWN.z0 - 30 && z < TOWN.z1 + 30;
      const shore = 1 - smoothstep(0.5, 2.4, y - LAKE_LEVEL);
      const wood = f.type || town || y < 1.6 ? 0 : this.woodAt(x, z, e);
      const bare = Math.max(shore, smoothstep(0.62, 0.95, slope), f.type === 0 ? smoothstep(0.42, 0.7, noise2(x * 0.02, z * 0.02 + 40)) * 0.35 : 0);
      ctl[c * 4] = Math.max(bare, track) * 255;
      ctl[c * 4 + 1] = f.type * 40;
      ctl[c * 4 + 2] = wood * 255;
      ctl[c * 4 + 3] = clamp((1 - shore) * smoothstep(0.3, 1.9, e) * (1 - smoothstep(0.55, 0.85, slope)), 0, 1) * 255;
    }
  }
  /** 1 on the logging track, fading out over its shoulders. */
  trackAt(x, z) {
    const N = this.net; let v = 0;
    for (let k = N.project(x, z) - 1; k >= 0; k--) { const h = N.hits[k]; if (h.road.dirt) v = Math.max(v, 1 - smoothstep(-0.6, 1.9, Math.abs(h.d) - h.road.edgeR[h.i])); }
    return v;
  }
  /** Farm fields: 0 none, 1 wheat, 2 ploughed, 3 mown hay, 4 young crop. */
  fieldAt(x, z, edge, slope) {
    const f = (this._field ||= { type: 0, u: 0, v: 0, border: 0 });
    f.type = 0;
    if (edge < 13 || slope > 0.3) return f;
    const west = x < -1290 && x > -1560 && z > -420 && z < 420;
    const inner = x > -1165 && x < 560 && z > -575 && z < 330;
    const south = x > -900 && x < -60 && z > 850 && z < 1130;
    if (!west && !inner && !south) return f;
    if (lakeDistance(x, z) < 70) return f;
    // Plots on a slightly turned grid with uneven spacing.
    const a = 0.13, u = x * Math.cos(a) + z * Math.sin(a), v = -x * Math.sin(a) + z * Math.cos(a);
    const cu = Math.floor(u / 190 + 0.18 * Math.sin(v * 0.004)), cv = Math.floor(v / 132);
    const lu = u / 190 + 0.18 * Math.sin(v * 0.004) - cu, lv = v / 132 - cv;
    const border = Math.min(lu * 190, (1 - lu) * 190, lv * 132, (1 - lv) * 132);
    f.u = u; f.v = v; f.border = border;
    if (border < 5.5) return f;
    const r = hash2(cu * 7 + 3, cv * 13 + 5);
    f.type = r < 0.3 ? 1 : r < 0.47 ? 2 : r < 0.72 ? 3 : r < 0.86 ? 4 : 0;
    return f;
  }
  woodAt(x, z, edge) {
    if (edge < 7) return 0;
    const n = fbm2(x * 0.0045 + 21, z * 0.0045 - 4, 3);
    const q = Math.hypot((x - 60) / 1320, (z - 20) / 800);
    const outer = smoothstep(0.9, 1.15, q) * 0.45;
    const east = smoothstep(150, 700, x) * 0.12;
    return smoothstep(0.02, 0.3, n + outer + east - 0.16) * smoothstep(7, 20, edge);
  }

  heightAt(x, z) {
    const { w, h, height } = this;
    const u = clamp((x - WORLD.x0) / CELL, 0, w - 1.0001), v = clamp((z - WORLD.z0) / CELL, 0, h - 1.0001);
    const i = Math.floor(u), j = Math.floor(v), f = u - i, t = v - j, a = j * w + i;
    // Same diagonal as the rendered triangles.
    const h00 = height[a], h10 = height[a + 1], h01 = height[a + w], h11 = height[a + w + 1];
    return f + t < 1 ? h00 + (h10 - h00) * f + (h01 - h00) * t : h11 + (h01 - h11) * (1 - f) + (h10 - h11) * (1 - t);
  }
  edgeAt(x, z) {
    const i = Math.round((x - WORLD.x0) / CELL), j = Math.round((z - WORLD.z0) / CELL);
    return i < 0 || j < 0 || i >= this.w || j >= this.h ? 1e4 : this.edge[j * this.w + i];
  }
  controlAt(x, z, ch) {
    const i = Math.round((x - WORLD.x0) / CELL), j = Math.round((z - WORLD.z0) / CELL);
    return i < 0 || j < 0 || i >= this.w || j >= this.h ? 0 : this.control[(j * this.w + i) * 4 + ch] / 255;
  }
}

/**
 * What a wheel stands on. Everything is a height function, so there is always
 * ground below the car, whatever its speed.
 */
export class Ground {
  constructor(net, terrain) {
    this.net = net; this.terrain = terrain;
  }
  /** Highest surface not more than a step above yRef. Fills out {y, surf, road, d, s}. */
  sample(x, z, yRef, out) {
    const T = TOWN;
    out.road = null; out.d = 0; out.s = 0;
    if (x > T.x0 && x < T.x1 && z > T.z0 && z < T.z1) {
      const ap = apronHeight(x, z);
      const b = blockAt(x, z);
      out.y = T.y + (ap >= 0 ? ap : b ? T.kerb : 0);
      out.surf = b || ap >= 0 ? SURF.PAVING : SURF.ASPHALT;
      if (b && this.lawn && this.lawn(x, z)) out.surf = SURF.GRASS;
      return out;
    }
    let best = -1e9, surf = SURF.GRASS;
    const n = this.net.project(x, z);
    for (let k = 0; k < n; k++) {
      const h = this.net.hits[k], r = h.road;
      if (r.dirt) continue; // plain ground, see the terrain below
      const eg = h.d > 0 ? lerp(r.edgeR[h.i], r.edgeR[h.j], h.f) : lerp(r.edgeL[h.i], r.edgeL[h.j], h.f);
      const o = Math.abs(h.d) - eg;
      const span = r.span[h.i];
      if (o > (span ? 0.6 : 5)) continue;
      const dc = clamp(h.d, -eg, eg);
      const y = lerp(r.heightOff(h.i, dc), r.heightOff(h.j, dc), h.f) + (o > 0 && !span ? vergeDrop(o) : 0);
      if (y > yRef + 1.1 || y <= best) continue;
      best = y;
      const med = lerp(r.med[h.i], r.med[h.j], h.f);
      surf = Math.abs(h.d) < med ? SURF.GRASS : o <= 0 ? SURF.ASPHALT : o < 0.75 ? SURF.GRAVEL : SURF.GRASS;
      out.road = r; out.d = h.d; out.s = h.s;
    }
    const t = this.terrain.heightAt(x, z);
    if (t > best) {
      best = t;
      surf = SURF.GRASS;
      if (this.terrain.control) {
        if (this.terrain.controlAt(x, z, 1) > 0.25 && this.terrain.controlAt(x, z, 1) < 0.4) surf = SURF.DIRT;
        else if (this.terrain.controlAt(x, z, 0) > 0.55) surf = SURF.DIRT;
      }
      if (t < LAKE_LEVEL - 0.25) surf = SURF.WATER;
      if (out.road && best > yRef + 1.1) out.road = null;
    }
    out.y = best; out.surf = surf;
    if (this.ramps) this.ramps.raise(x, z, yRef, out);
    return out;
  }
}
