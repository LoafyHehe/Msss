// Turns the road network into geometry: paved surface with gravel and grass verges,
// lane markings, cracks and patches, all cut into chunks.

import * as THREE from 'three';
import { Grow } from './builder.js';
import { KIND, TOWN, BLOCKS, VERGE, vergeDrop } from './network.js';
import { makeMaterial, G } from '../render/shaders.js';
import { GROUND } from '../render/ground.glsl.js';
import { DECAL } from '../render/atlas.js';
import { LAYER } from '../render/textures.js';
import { clamp, lerp, makeRng, smoothstep } from '../util.js';

const ROAD_SURFACE = /* glsl */ `
  vec2 p = vWP.xz; float ad = abs(vR.x), od = vR.x > 0.0 ? vR.x - vE.y : -vR.x - vE.x; od = mix(od, -1.6, vE.z);
  float n1 = texture2D(uNoise, p * 0.021).r, n2 = texture2D(uNoise, p * 0.17).g, big = texture2D(uNoise, p * 0.0029).r, dist = length(vWP - cameraPosition);
  vec3 fN = normalize(vWN); float edge = od + (n2 - 0.5) * 0.34 + (n1 - 0.5) * 0.30 * (1.0 - vE.z);
  KT k; float track = 0.0, isPaved = 0.0; float porous = 0.8;
  bool median = ad < vR.z - 1.0 && vR.z > 1.9;
#if K_DETAIL > 1
  { bool hard = edge < 0.02 && !median; float age = smoothstep(0.40, 0.60, big * 0.72 + n1 * 0.28 + vE.w * 0.12 - 0.02), soft = median ? 1.0 : smoothstep(0.35, 0.95, od); vec3 V = normalize(cameraPosition - vWP);
    if (hard) p = kDig(uRoadC, p, 0.47, age > 0.5 ? 1.0 : 0.0, V, uSunDir, 0.012, dist, kSun); else if (soft < 0.5) p = kDig(uRoadC, p, 0.55, 2.0, V, uSunDir, 0.045, dist, kSun); else p = kDig(uTexC, p, 0.42, ${LAYER.grass}.0, V, uSunDir, 0.040, dist, kSun); }
#endif
  if (edge < 0.10 && !median) {
    float age = smoothstep(0.40, 0.60, big * 0.72 + n1 * 0.28 + vE.w * 0.12 - 0.02);
    k = kTile(uRoadC, uRoadN, p * 0.47, age > 0.5 ? 1.0 : 0.0);
    // Meet in the middle where old and new surfacing change over.
    k.c = mix(k.c, vec3(0.071, 0.068, 0.064) * (0.55 + 0.9 * k.h), 1.0 - abs(age * 2.0 - 1.0));
    k.c *= (0.86 + 0.28 * n1) * vec3(0.95, 0.99, 1.04);
#if K_DETAIL > 1
    kGrit(k, uRoadC, uRoadN, p * 0.47, age > 0.5 ? 1.0 : 0.0, dist);
#endif
    float lane = (ad - vR.z) / max(vR.w, 0.5);
    if (vR.w > 0.5 && lane > 0.0) {
      float f = fract(lane), bay = floor(vR.y / 41.0 + floor(lane) * 0.37); float inLane = smoothstep(0.0, 0.05, 2.02 - lane + step(vR.z, 0.5) * -1.0);
      track = (exp(-pow((f - 0.27) / 0.095, 2.0)) + exp(-pow((f - 0.73) / 0.095, 2.0))) * inLane * (0.65 + 0.5 * n1);
      float oil = exp(-pow((f - 0.5) / 0.11, 2.0)) * inLane;
      k.c *= 1.0 - 0.16 * track - 0.13 * oil * smoothstep(0.35, 0.7, n1); k.c *= 0.93 + 0.14 * kHash(vec2(bay, floor(lane) * sign(vR.x) + 3.0));
      k.r -= 0.13 * track + 0.05 * oil; k.n *= 1.0 - 0.35 * track;
      float seam = smoothstep(0.030, 0.0, abs(f - 0.5 - 0.5 * sign(f - 0.5)) * vR.w - 0.006 * n2) * smoothstep(0.4, 0.55, n1); k.c *= 1.0 - 0.45 * seam;
    }
    if (vE.z > 0.5 && vR.w < 0.5 && dist < 160.0) { // car parks and yards: repairs, sealed cracks and what cars leave behind
      float seen = 1.0 - smoothstep(90.0, 160.0, dist); vec2 cell = floor(p / vec2(11.0, 8.0)), q = p - (cell + 0.5) * vec2(11.0, 8.0); float h = kHash(cell + 7.3), h2 = kHash(cell + 41.9); vec2 sz = vec2(1.0 + 3.2 * h2, 0.7 + 2.2 * kHash(cell + 3.1)), e2 = abs(q - (vec2(h2, h) - 0.5) * 3.0) - sz; float in2 = max(e2.x, e2.y) + (n2 - 0.5) * 0.05;
      if (h < 0.30) { float m2 = smoothstep(0.02, -0.02, in2) * seen; k.c *= 1.0 - (0.10 + 0.24 * h2) * m2; k.n *= 1.0 - 0.3 * m2; float rim = smoothstep(0.055, 0.025, abs(in2)) * seen; k.c *= 1.0 - 0.45 * rim; k.r -= 0.18 * rim; }
      float a1 = texture2D(uNoise, p * 0.0125 + 0.41).r + (n2 - 0.5) * 0.018, a2 = texture2D(uNoise, p.yx * 0.0171 + 0.77).g + (n2 - 0.5) * 0.018, some = smoothstep(0.42, 0.56, n1); float w1 = max(fwidth(a1) * 0.8, 0.0022), tar = max(smoothstep(w1 * 1.8, w1 * 0.7, abs(a1 - 0.5)), smoothstep(w1 * 1.8, w1 * 0.7, abs(a2 - 0.5)) * some) * seen * (1.0 - smoothstep(35.0, 90.0, dist)); k.c = mix(k.c, vec3(0.017, 0.017, 0.018), tar * 0.72); k.r = mix(k.r, 0.50, tar * 0.7); k.n *= 1.0 - 0.6 * tar;
      vec2 oc = floor(p / 2.7), oq = p - (oc + 0.5 + (vec2(kHash(oc + 1.7), kHash(oc + 9.2)) - 0.5) * 0.6) * 2.7; float oh = kHash(oc + 23.0), spot = smoothstep(0.62, 0.12, length(oq) + (n2 - 0.5) * 0.5) * step(0.72, oh) * seen; k.c *= 1.0 - 0.52 * spot; k.r -= 0.20 * spot;
    }
    float dust = smoothstep(-1.5, 0.0, od + (n1 - 0.5) * 1.2) * (1.0 - vE.z); k.c = mix(k.c, vec3(0.155, 0.135, 0.108) * (0.6 + 0.8 * k.h), dust * 0.42); isPaved = 1.0;
  }
  if (edge > -0.12 || median) {
    float o2 = median ? min(0.8 + (vR.z - 1.0 - ad), 3.0) : od; o2 += (n1 - 0.5) * 0.9 + (n2 - 0.5) * 0.4;
    KT g; if (o2 < 0.95) { g = kTile(uRoadC, uRoadN, p * 0.55, 2.0); g.c *= vec3(0.80, 0.74, 0.66); if (o2 > 0.35) { KT q = kGrass(p, 0.10); g = kMix(g, q, kOver(smoothstep(0.35, 0.95, o2), g.h, q.h)); } } else { g = kGrass(p, vE.z < 0.5 && vE.x < -40.0 ? -0.10 : 0.06); if (vE.x < -40.0) { float st = smoothstep(-0.2, 0.2, sin(p.x * 2.6 + (n1 - 0.5) * 1.5)); g.c *= mix(0.88, 1.10, st * (1.0 - smoothstep(60.0, 140.0, dist)) + 0.5 * smoothstep(60.0, 140.0, dist)); float worn = smoothstep(0.64, 0.74, texture2D(uNoise, p * 0.047 + 0.2).r); g.c = mix(g.c, vec3(0.135, 0.112, 0.066) * (0.6 + 0.8 * g.h), worn * 0.45); } }
    if (isPaved > 0.5) k = kMix(k, g, smoothstep(-0.12, 0.10, edge)); else k = g;
    isPaved = 1.0 - smoothstep(-0.12, 0.10, edge); if (median) isPaved = 0.0; k.n *= 0.8;
  }
  float pud = isPaved * kPuddle(p, track * 0.030 + smoothstep(-1.2, -0.2, od) * 0.03 - 0.015); if (fN.y < 0.985) pud *= smoothstep(0.95, 0.985, fN.y);
  vec2 tilt = k.n * mix(0.55, 0.9, isPaved); kSoak(k.c, k.r, tilt, p, porous, pud, smoothstep(0.7, 0.95, fN.y));
  diffuseColor.rgb = k.c; roughnessFactor = clamp(k.r, 0.03, 1.0); metalnessFactor = 0.0; kAO = k.ao;
  normal = normalize((viewMatrix * vec4(normalize(fN + vec3(tilt.x, 0.0, tilt.y)), 0.0)).xyz);
`;
export function roadMaterial() {
  return makeMaterial({
    name: 'road', ssr: true, vertexPars: 'attribute vec4 aR, aE; varying vec4 vR, vE;', vertex: 'vR = aR; vE = aE;',
    fragmentPars: `varying vec4 vR, vE;\n${GROUND}`, surface: ROAD_SURFACE,
  });
}
/** Paint, cracks, patches and tire marks, laid just above the road. */
export function decalMaterial() {
  return makeMaterial({
    name: 'decal', ssr: true, fade: { value: new THREE.Vector2(300, 420) }, transparent: true, depthWrite: false, polygonOffset: true, polygonOffsetFactor: -2, polygonOffsetUnits: -6,
    vertexPars: 'attribute vec2 aUv; attribute vec4 aTint; varying vec2 vDUv; varying vec4 vTint;', vertex: 'vDUv = aUv; vTint = aTint;',
    fragmentPars: `varying vec2 vDUv; varying vec4 vTint; uniform sampler2D uDecals;\n${GROUND}`,
    surface: /* glsl */ `
      vec4 t = texture2D(uDecals, vDUv); vec2 p = vWP.xz; vec3 fN = normalize(vWN);
      vec4 a = texture(uRoadC, vec3(p * 0.47, 1.0)), m = texture(uRoadN, vec3(p * 0.47, 1.0)); vec2 tilt = (m.xy * 2.0 - 1.0) * 0.45;
      float n1 = texture2D(uNoise, p * 0.021).r, n2 = texture2D(uNoise, p * 0.35).g, alpha = t.a, rough = 0.86;
      vec3 col = t.rgb * vTint.rgb * vTint.rgb;
      if (vTint.a > 0.5) { // paint: thins on the high stones, chips away in patches
        float wear = (vTint.a - 0.5) * 2.0; alpha *= 1.0 - smoothstep(0.80 - wear * 0.30, 1.02 - wear * 0.24, a.a * 0.45 + n2 * 0.55 + (n1 - 0.45) * 0.55 * wear);
        col *= 0.80 + 0.22 * n1; rough = 0.62; float b = 0.0, f; if (uHeadCol.x > 0.001) { vec3 L = vWP - uHeadPos[0]; float d2 = dot(L, L); b = kBeam(L / sqrt(d2), f) / d2; } totalEmissiveRadiance += col * alpha * uHeadCol * b * 0.20;
      } else { rough = mix(0.45, 0.95, vTint.a * 2.0); alpha *= 1.0 - 0.85 * uWet; }
      float pud = kPuddle(p, -0.015); kSoak(col, rough, tilt, p, 0.35, pud, 1.0);
      diffuseColor = vec4(col, alpha * (1.0 - pud * 0.55)); roughnessFactor = clamp(rough, 0.03, 1.0); metalnessFactor = 0.0;
      normal = normalize((viewMatrix * vec4(normalize(fN + vec3(tilt.x, 0.0, tilt.y)), 0.0)).xyz); if (diffuseColor.a < 0.01) discard;`,
  });
}

class RoadBuf {
  constructor() { this.p = new Grow(3); this.n = new Grow(3); this.r = new Grow(4); this.e = new Grow(4); this.i = new Grow(1, Uint32Array); }
  vert(x, y, z, nx, ny, nz, r, e) { for (const g of [this.p, this.n, this.r, this.e]) g.need(1); const k = this.p.n; this.p.a.set([x, y, z], k * 3); this.n.a.set([nx, ny, nz], k * 3); this.r.a.set(r, k * 4); this.e.a.set(e, k * 4); this.p.n = this.n.n = this.r.n = this.e.n = k + 1; return k; }
  tri(a, b, c) { this.i.need(3); this.i.a.set([a, b, c], this.i.n); this.i.n += 3; }
  geometry() {
    const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.BufferAttribute(this.p.done(), 3)); g.setAttribute('normal', new THREE.BufferAttribute(this.n.done(), 3));
    g.setAttribute('aR', new THREE.BufferAttribute(this.r.done(), 4)); g.setAttribute('aE', new THREE.BufferAttribute(this.e.done(), 4));
    g.setIndex(new THREE.BufferAttribute(this.i.done(), 1)); g.computeBoundingSphere(); return g;
  }
}
class DecalBuf {
  constructor() { this.p = new Grow(3); this.n = new Grow(3); this.u = new Grow(2); this.c = new Grow(4); this.i = new Grow(1, Uint32Array); this.under = new Grow(1, Uint32Array); }
  vert(x, y, z, n, u, v, c) { for (const g of [this.p, this.n, this.u, this.c]) g.need(1); const k = this.p.n; this.p.a.set([x, y, z], k * 3); this.n.a.set(n, k * 3); this.u.a.set([u, v], k * 2); this.c.a.set(c, k * 4); this.p.n = this.n.n = this.u.n = this.c.n = k + 1; return k; }
  /** Patches of new asphalt go into their own mesh, drawn first, so paint and marks lie on top of them. */
  quad(a, b, c, d) { const k = this.c.a[a * 4 + 3], l = k > 0.4 && k < 0.5 ? this.under : this.i; l.need(6); l.a.set([a, b, c, a, c, d], l.n); l.n += 6; }
  /** The patches on their own, sharing this chunk's vertices. */
  lower(g) { if (!this.under.n) return null; const u = new THREE.BufferGeometry(); for (const n in g.attributes) u.setAttribute(n, g.attributes[n]); u.setIndex(new THREE.BufferAttribute(this.under.done(), 1)); u.boundingSphere = g.boundingSphere; return u; }
  geometry() {
    const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.BufferAttribute(this.p.done(), 3)); g.setAttribute('normal', new THREE.BufferAttribute(this.n.done(), 3));
    g.setAttribute('aUv', new THREE.BufferAttribute(this.u.done(), 2)); g.setAttribute('aTint', new THREE.BufferAttribute(this.c.done(), 4)); g.setIndex(new THREE.BufferAttribute(this.i.done(), 1)); g.computeBoundingSphere(); return g;
  }
}

const WHITE = [0.90, 0.90, 0.88], YELLOW = [0.90, 0.66, 0.20], SOLID = [(DECAL.solid[0] + DECAL.solid[2]) / 2, (DECAL.solid[1] + DECAL.solid[3]) / 2];
const CH = 170; // chunk size for road pieces, metres

export class RoadSet {
  constructor(net) {
    this.net = net; this.surf = new Map(); this.dec = new Map(); this.rng = makeRng(77);
    this.q = {}; this.q2 = {};
  }
  key(x, z) { return `${Math.floor(x / CH)},${Math.floor(z / CH)}`; }
  s(x, z) { const k = this.key(x, z); let b = this.surf.get(k); if (!b) this.surf.set(k, (b = new RoadBuf())); return b; }
  d(x, z) { const k = this.key(x, z); let b = this.dec.get(k); if (!b) this.dec.set(k, (b = new DecalBuf())); return b; }

  /** Lateral stations at sample i: [offset, height drop, distance beyond the pavement]. */
  stations(r, i) {
    const eL = r.edgeL[i], eR = r.edgeR[i], m = r.med[i], sp = r.span[i], out = [];
    for (let k = 3; k >= 0; k--) out.push([-eL - (sp ? k * 0.12 : VERGE[k][0]), sp ? 0 : VERGE[k][1]]);
    out.push([-(eL + m) / 2, 0], [-m, 0], [-m / 2, 0], [0, 0], [m / 2, 0], [m, 0], [(eR + m) / 2, 0]);
    for (let k = 0; k < 4; k++) out.push([eR + (sp ? k * 0.12 : VERGE[k][0]), sp ? 0 : VERGE[k][1]]);
    return out;
  }
  ribbon(r) {
    const step = 2, last = r.closed ? r.n : r.n - 1, rows = [];
    for (let i = 0; i <= last; i += step) rows.push(r.idx(Math.min(i, last)));
    if (!r.closed && (last % step)) rows.push(last);
    const lift = r.id === 0 ? 0 : -0.012; // side roads sit a hair lower where they run into the main one
    const pos = rows.map((i) => this.stations(r, i).map(([d, drop]) => { const dc = clamp(d, -r.edgeL[i], r.edgeR[i]); return [r.x[i] - r.tz[i] * d, r.heightOff(i, dc) + drop + lift, r.z[i] + r.tx[i] * d, d]; }));
    const nrm = rows.map((_, a) => pos[a].map((_, k) => {
      const p0 = pos[a > 0 ? a - 1 : r.closed ? rows.length - 2 : 0][k], p1 = pos[a < rows.length - 1 ? a + 1 : r.closed ? 1 : a][k], l = pos[a][Math.max(0, k - 1)], q = pos[a][Math.min(14, k + 1)];
      const ax = p1[0] - p0[0], ay = p1[1] - p0[1], az = p1[2] - p0[2], bx = q[0] - l[0], by = q[1] - l[1], bz = q[2] - l[2];
      let nx = by * az - bz * ay, ny = bz * ax - bx * az, nz = bx * ay - by * ax; const L = Math.hypot(nx, ny, nz) || 1; if (ny < 0) { nx = -nx; ny = -ny; nz = -nz; } return [nx / L, ny / L, nz / L];
    }));
    let prevBuf = null, prevIdx = null;
    for (let a = 0; a < rows.length; a++) {
      const i = rows[a];
      if (a === rows.length - 1) break;
      const hidden = r.hide[i] && r.hide[rows[a + 1]];
      if (hidden) { prevBuf = null; continue; }
      const buf = this.s(r.x[i], r.z[i]);
      const put = (b) => { const j = rows[b], s = (r.closed && b === rows.length - 1 ? r.n : j) * r.ds, m0 = r.med[j] + r.shIn[j], sp = r.span[j]; return pos[b].map((P, k) => buf.vert(P[0], P[1], P[2], ...nrm[b][k], [P[3], s, m0, r.laneW[j]], [r.edgeL[j], r.edgeR[j], sp, r.kind[j] === KIND.HIGHWAY ? 0.0 : r.kind[j] === KIND.COUNTRY ? 0.8 : 0.4])); };
      const A = prevBuf === buf ? prevIdx : put(a), B = put(a + 1);
      for (let k = 0; k < 14; k++) { if (Math.abs(pos[a][k][3] - pos[a][k + 1][3]) + Math.abs(pos[a + 1][k][3] - pos[a + 1][k + 1][3]) < 0.02) continue; buf.tri(A[k], A[k + 1], B[k + 1]); buf.tri(A[k], B[k + 1], B[k]); }
      prevBuf = buf; prevIdx = B;
    }
  }
  /** Flat rectangle of town street. dir: 'x' or 'z' = the way traffic runs; lane 0 = none. */
  slab(x0, x1, z0, z1, dir, laneW, half) {
    const b = this.s((x0 + x1) / 2, (z0 + z1) / 2), y = TOWN.y, cx = (x0 + x1) / 2, cz = (z0 + z1) / 2, E = half || 50;
    const v = (x, z) => b.vert(x, y, z, 0, 1, 0, [dir === 'x' ? cz - z : x - cx, dir === 'x' ? x : z, 0, laneW], [E, E, 1, 0.5]);
    if (dir === 'x') { const a = v(x0, z0), c = v(x1, z0), m0 = v(x0, cz), m1 = v(x1, cz), d = v(x0, z1), e = v(x1, z1); b.tri(a, m0, c); b.tri(c, m0, m1); b.tri(m0, d, m1); b.tri(m1, d, e); } else { const a = v(x0, z0), c = v(cx, z0), e = v(x1, z0), d = v(x0, z1), f = v(cx, z1), g = v(x1, z1); b.tri(a, d, c); b.tri(c, d, f); b.tri(c, f, e); b.tri(e, f, g); }
  }

  // ---------------------------------------------------------------- decals
  /** Painted line following a road. dash = [on, off] metres; d may be a function of s. */
  line(r, s0, s1, d, w, color, { dash = null, wear = 0.5, lift = 0.012 } = {}) {
    const L = r.length; if (r.closed && s1 < s0) s1 += L;
    const f = typeof d === 'function' ? d : () => d, tint = [...color, 0.5 + wear * 0.5];
    const run = (a, b) => {
      const n = Math.max(1, Math.ceil((b - a) / 4)); let prev = null, pb = null;
      for (let k = 0; k <= n; k++) {
        const s = lerp(a, b, k / n), dd = f(s), P = r.at(s, dd - w / 2, this.q), Q = r.at(s, dd + w / 2, this.q2), buf = this.d(P.x, P.z), nn = this.normalAt(r, s, dd);
        const put = (bf) => [bf.vert(P.x, P.y + lift, P.z, nn, SOLID[0], SOLID[1], tint), bf.vert(Q.x, Q.y + lift, Q.z, nn, SOLID[0], SOLID[1], tint)];
        if (prev && pb !== buf) { const c = put(pb); pb.quad(prev[0], prev[1], c[1], c[0]); prev = put(buf); } else { const c = put(buf); if (prev) buf.quad(prev[0], prev[1], c[1], c[0]); prev = c; }
        pb = buf;
      }
    };
    if (!dash) { if (s1 - s0 > 0.5) run(s0, s1); return; }
    for (let s = Math.ceil(s0 / (dash[0] + dash[1])) * (dash[0] + dash[1]); s + dash[0] < s1; s += dash[0] + dash[1]) run(s, s + dash[0]);
  }
  normalAt(r, s, d) { const g = r.lerpAt(r.grade, s), b = r.lerpAt(r.bank, s), i = Math.floor(((s % r.length) + r.length) % r.length / r.ds) % r.n, tx = r.tx[i], tz = r.tz[i]; const nx = -tx * g - tz * b * 1, nz = -tz * g + tx * b, l = Math.hypot(nx, 1, nz); return [nx / l, 1 / l, nz / l]; }
  /** Picture from the decal sheet, centred at (s, d), turned by `turn`, size w (across) x h (along). */
  stamp(r, s, d, w, h, name, tint = [1, 1, 1, 0.2], turn = 0, lift = 0.009) {
    const u = DECAL[name], n = this.normalAt(r, s, d), c = Math.cos(turn), q = Math.sin(turn), P = r.at(s, d, this.q), b = this.d(P.x, P.z), seg = Math.max(1, Math.ceil(h / 4)); let prev = null;
    for (let k = 0; k <= seg; k++) {
      const v = k / seg, row = [-0.5, 0.5].map((a) => { const x = a * w, y = (0.5 - v) * h, dd = d + x * c + y * q, ss = s - x * q + y * c, Q = r.at(ss, dd, this.q); return b.vert(Q.x, Q.y + lift, Q.z, n, a < 0 ? u[0] : u[2], lerp(u[1], u[3], v), tint); });
      if (prev) b.quad(prev[0], row[0], row[1], prev[1]); prev = row;
    }
  }
  /** Same, on the flat town streets. `yaw` = the direction the picture's top points to. */
  flat(x, z, w, h, name, tint = [1, 1, 1, 0.2], yaw = 0, y = TOWN.y + 0.008) {
    const u = name === 'line' ? [...SOLID, ...SOLID] : DECAL[name], c = Math.cos(yaw), s = Math.sin(yaw), b = this.d(x, z), n = [0, 1, 0];
    const v = (a, e) => { const lx = a * w, lz = e * h; return b.vert(x + lx * c + lz * s, y, z - lx * s + lz * c, n, a < 0 ? u[0] : u[2], e < 0 ? u[1] : u[3], tint); }; // top = -z
    b.quad(v(-0.5, 0.5), v(0.5, 0.5), v(0.5, -0.5), v(-0.5, -0.5));
  }

  markings() {
    const m = this.net.main, z = m.zones, L = m.length, rnd = this.rng, w = 0.13;
    const edgeIn = (s) => m.lerpAt(m.med, s) + m.lerpAt(m.shIn, s), lanes = (s) => m.lerpAt(m.lanes, s) * m.lerpAt(m.laneW, s), rightEdge = (s) => edgeIn(s) + lanes(s);
    const gap = (s0, s1, f) => f(s0, s1);
    // Edge lines, both sides, all the way round except in town.
    const start = z.townOut + 10, end = z.townIn + L - 10;
    const auxAt = (s) => m.lerpAt(m.aux, s);
    for (const sd of [1, -1]) {
      let a = start; const cut = (s) => auxAt(s) > 0.12 && !(s % L > z.offS + 20 && s % L < z.onS - 20 && auxAt(s) < 1);
      for (let s = start; s < end; s += 4) { if (cut(s) !== cut(s + 4) || s + 4 >= end) { if (!cut(s)) this.line(m, a, s + 2, (q) => sd * (rightEdge(q) + 0.08), w, WHITE, { wear: 0.35 }); a = s + 2; } }
      // Beside the ramps: wide dots between through lane and ramp lane, solid outer edge.
      for (const [a0, a1] of [[z.offS - 200, z.offS + 118], [z.onS - 118, z.onS + 200]]) {
        this.line(m, a0, a1, (q) => sd * rightEdge(q), 0.2, WHITE, { dash: [1.2, 3.6], wear: 0.4 });
        this.line(m, a0, a1, (q) => sd * (rightEdge(q) + auxAt(q) + 0.05), w, WHITE, { wear: 0.35 });
      }
      // Highway: yellow by the median, dashes between lanes.
      this.line(m, z.hwIn + 60, z.hwOut - 60, (q) => sd * (edgeIn(q) - 0.08), w, YELLOW, { wear: 0.35 });
      this.line(m, z.hwIn + 90, z.hwOut - 90, (q) => sd * (edgeIn(q) + m.lerpAt(m.laneW, q)), 0.13, WHITE, { dash: [3, 9], wear: 0.45 });
    }
    // Two-way stretches: double yellow in bends and over crests, dashes where one may pass.
    let mode = null, from = start; const pass = (s) => { const i = Math.floor((s % L) / m.ds) % m.n; let k = 0; for (let j = -30; j <= 40; j += 5) k = Math.max(k, Math.abs(m.kappa[m.idx(i + j)]), Math.abs(m.grade[m.idx(i + j + 5)] - m.grade[m.idx(i + j)]) * 0.03); return m.kind[i] === KIND.HIGHWAY || (s % L > z.hwIn - 20 && s % L < z.hwOut + 20) ? 2 : m.kind[i] === KIND.BRIDGE || k > 0.0028 ? 0 : 1; };
    for (let s = start; s <= end; s += 4) { const k = s >= end - 4 ? -1 : pass(s); if (k !== mode) { if (mode === 0) for (const o of [-0.11, 0.11]) this.line(m, from, s, o, 0.11, YELLOW, { wear: 0.45 }); if (mode === 1) this.line(m, from, s, 0, 0.12, YELLOW, { dash: [3, 9], wear: 0.45 }); mode = k; from = s; } }
    this.line(m, z.hwIn - 20, z.hwIn + 62, (q) => -0.11 - edgeIn(q), 0.11, YELLOW, { wear: 0.4 }); this.line(m, z.hwIn - 20, z.hwIn + 62, (q) => 0.11 + edgeIn(q), 0.11, YELLOW, { wear: 0.4 });
    this.line(m, z.hwOut - 62, z.hwOut + 20, (q) => -0.11 - edgeIn(q), 0.11, YELLOW, { wear: 0.4 }); this.line(m, z.hwOut - 62, z.hwOut + 20, (q) => 0.11 + edgeIn(q), 0.11, YELLOW, { wear: 0.4 });
    // Mill Road and the ramps.
    const c = this.net.connector, re = (s) => c.lerpAt(c.laneW, s) + 0.06;
    for (const sd of [1, -1]) { this.line(c, 60, c.sNear(0, -622) - 16, (s) => sd * re(s), w, WHITE, { wear: 0.5 }); this.line(c, c.sNear(0, -622) + 16, c.length - 14, (s) => sd * re(s), w, WHITE, { wear: 0.4 }); }
    this.line(c, 40, 300, 0, 0.12, YELLOW, { dash: [3, 9], wear: 0.6 }); for (const o of [-0.11, 0.11]) { this.line(c, 300, c.sNear(0, -622) - 12, o, 0.11, YELLOW, { wear: 0.55 }); this.line(c, c.sNear(0, -622) + 12, c.length - 12, o, 0.11, YELLOW, { wear: 0.45 }); }
    for (const r of [this.net.rampS, this.net.rampN]) {
      const j = r.crossS, open = r === this.net.rampN ? [j - 9, j + 9] : [j - 9, j + 9];
      for (const [a, b] of [[128, open[0]], [open[1], r.length - 128]]) { this.line(r, a, b, -1.95, w, YELLOW, { wear: 0.4 }); this.line(r, a, b, 2.05, w, WHITE, { wear: 0.4 }); }
      this.stamp(r, j - 11, 0, 4, 0.5, 'solid', [...WHITE, 0.7], 0, 0.012); this.stamp(r, j - 22, 0, 2.6, 5.2, 'arrowR', [1, 1, 1, 0.68], 0, 0.012); this.stamp(r, j - 60, 0, 2.6, 5.2, 'arrowL', [1, 1, 1, 0.68], 0, 0.012);
    }
    this.line(c, c.length - 14.2, c.length - 13.8, (s) => 1.75, 3.2, WHITE, { wear: 0.4 }); this.line(c, c.sNear(0, -622) - 12.4, c.sNear(0, -622) - 12, (s) => 1.75, 3.2, WHITE, { wear: 0.4 }); this.line(c, c.sNear(0, -622) + 12, c.sNear(0, -622) + 12.4, (s) => -1.75, 3.2, WHITE, { wear: 0.4 });
    for (const sd of [1, -1]) for (const s of [z.offS - 60, z.offS + 20]) { const S = sd > 0 ? s : z.offS + z.onS - s; this.stamp(m, S, sd * (edgeIn(S) + lanes(S) + 1.8), 2.6, 5.2, sd > 0 ? 'arrowSR' : 'arrowSR', [1, 1, 1, 0.68], sd > 0 ? 0 : Math.PI, 0.012); }

    // Ridge Road: double yellow all the way up, then bays along the wall at the lookout.
    const g = this.net.ridge, gl = g.length - 64; for (const sd of [1, -1]) this.line(g, 14, gl, sd * 3.36, w, WHITE, { wear: 0.55 }); for (const o of [-0.11, 0.11]) this.line(g, 13, gl, o, 0.11, YELLOW, { wear: 0.5 });
    this.line(g, 12, 12.4, -1.75, 3.2, WHITE, { wear: 0.4 }); for (let s = g.length - 28; s < g.length - 1; s += 3) this.line(g, s, s + 0.12, 12.2, 4.8, WHITE, { wear: 0.5 });

    // Age: cracks, sealed cracks, patches, skid marks. Denser on the old country road.
    for (const r of this.net.roads) {
      if (r.dirt) continue;
      for (let s = 10; s < r.length - 10; s += rnd.range(7, 24)) {
        const i = Math.floor(s / r.ds) % r.n; if (r.kind[i] === KIND.TOWN || r.span[i]) continue;
        const hw = r.kind[i] === KIND.HIGHWAY, lo = hw ? r.med[i] + 0.6 : 0, hi = r.edgeR[i] - 0.4; if (hw && rnd.chance(0.35)) continue;
        const sd = r.oneWay ? 1 : rnd.chance(0.5) ? 1 : -1, d = r.oneWay ? rnd.range(-1.5, 2) : sd * rnd.range(lo + 0.6, hi - 0.6), k = rnd();
        if (k < 0.34) this.stamp(r, s, d, rnd.range(2.4, 4.2), rnd.range(0.34, 0.5), `crack${rnd.int(0, 2)}`, [1, 1, 1, 0.45], rnd.range(-0.22, 0.22));
        else if (k < 0.66) this.stamp(r, s, d, rnd.range(3, 5.2), rnd.range(0.4, 0.62), `tar${rnd.int(0, 2)}`, [1, 1, 1, 0.05], rnd.chance(0.35) ? 1.57 + rnd.range(-0.08, 0.08) : rnd.range(-0.25, 0.25));
        else if (k < 0.76) this.stamp(r, s, sd * (lo + rnd.pick([0.95, 2.6])), 1.2, rnd.range(1.6, 3), 'alligator', [1, 1, 1, 0.45], rnd.range(-0.2, 0.2));
        else if (k < 0.87) { const g = rnd.range(1.12, 1.42); this.stamp(r, s, d * 0.8, rnd.range(1.2, 2.6), rnd.range(1.5, 6), 'patch', [g, g, g * 0.98, 0.49], 0); } else if (k < 0.94) this.stamp(r, s, sd * (lo + 1.75), rnd.range(1.6, 1.8), rnd.range(7, 24), 'skid', [1, 1, 1, 0.3], rnd.range(-0.035, 0.035)); else this.stamp(r, s, sd * (lo + 1.75), 1.1, 1.3, 'oil', [1, 1, 1, 0.1], rnd() * 6);
      }
      // Leaves and grit collect along country edges.
      if (r.id < 2 || r.id === 4) for (let s = 20; s < r.length; s += rnd.range(14, 60)) { const i = Math.floor(s / r.ds) % r.n; if (r.kind[i] !== KIND.COUNTRY) continue; const sd = rnd.chance(0.5) ? 1 : -1; this.stamp(r, s, sd * (r.edgeR[i] - 0.5), 1.8, 1.8, 'leaves', [0.85, 0.85, 0.85, 0.44], rnd() * 6, 0.014); }
    }
  }
  town() {
    const T = TOWN, m = this.net.main, X = T.crossX, rnd = this.rng, w = (a) => [...WHITE, a], y = (a) => [...YELLOW, a];
    const ch = T.crossHalf, mh = T.mainHalf, bh = T.backHalf, xs = [T.x0 - 2, X[0] - ch, X[0] + ch, X[1] - ch, X[1] + ch, X[2] - ch, X[2] + ch, T.x1 + 2];
    for (let k = 0; k < 7; k++) this.slab(xs[k], xs[k + 1], T.mainZ - mh, T.mainZ + mh, 'x', k % 2 ? 0 : 3.4, mh);
    for (const x of X) { this.slab(x - ch, x + ch, T.backN + bh, T.mainZ - mh, 'z', 3.1, ch); this.slab(x - ch, x + ch, T.mainZ + mh, T.backS - bh, 'z', 3.1, ch); for (const z of [T.backN, T.backS]) this.slab(x - ch, x + ch, z - bh, z + bh, 'x', 0, bh); }
    for (const z of [T.backN, T.backS]) for (const [a, b] of [[X[0] + ch, X[1] - ch], [X[1] + ch, X[2] - ch]]) this.slab(a, b, z - bh, z + bh, 'x', 3.0, bh);
    this.slab(X[1] - ch, X[1] + ch, T.z0 - 8, T.backN - bh, 'z', 3.4, ch); // Mill Road leaves town
    const line = (x, z, len, th, along, tint) => this.flat(x, z, along === 'x' ? len : th, along === 'x' ? th : len, 'line', tint);
    for (const [a, b] of [[T.x0, X[0] - ch], [X[0] + ch, X[1] - ch], [X[1] + ch, X[2] - ch], [X[2] + ch, T.x1]]) {
      const a1 = a === T.x0 ? a : a + 9, b1 = b === T.x1 ? b : b - 9, mid = (a1 + b1) / 2;
      for (const o of [-0.11, 0.11]) line(mid, T.mainZ + o, b1 - a1, 0.1, 'x', y(0.72));
      for (const sd of [-1, 1]) for (let x = a + 16; x < b - 13; x += 6.4) { line(x, T.mainZ + sd * (mh - 1.15), 0.1, 2.3, 'x', w(0.76)); line(x, T.mainZ + sd * (mh - 2.3), 1.0, 0.1, 'x', w(0.76)); }
      for (let k = 0; k < 9; k++) { const x = rnd.range(a, b), q = rnd(); if (q < 0.3) this.flat(x, T.mainZ + rnd.range(-3, 3), 1.8, rnd.range(2, 6), 'patch', [1.3, 1.3, 1.28, 0.45], 1.57); else if (q < 0.6) this.flat(x, T.mainZ + rnd.range(-3, 3), 4, 0.5, `tar${rnd.int(0, 2)}`, [1, 1, 1, 0.05], rnd.range(-0.4, 0.4)); else if (q < 0.8) this.flat(x, T.mainZ + rnd.pick([-1.7, 1.7]), 0.75, 0.75, 'manhole', [1.4, 1.4, 1.4, 0.2], 0); else this.flat(x, T.mainZ + rnd.pick([-4.6, 4.6]), 1.1, 1.2, 'oil', [1, 1, 1, 0.1], rnd() * 6); }
      for (const sd of [-1, 1]) for (let x = a + 24; x < b - 10; x += 48) this.flat(x, T.mainZ + sd * (mh - 0.30), 0.95, 0.75, 'drain', [1.2, 1.2, 1.2, 0.3], 0);
    }
    for (const x of X) {
      const zebra = (cx, cz, len, along) => { for (let k = -len / 2 + 0.45; k < len / 2; k += 0.95) line(along === 'z' ? cx : cx + k, along === 'z' ? cz + k : cz, along === 'z' ? 2.6 : 0.46, along === 'z' ? 0.46 : 2.6, 'x', w(0.74)); };
      for (const sd of [-1, 1]) {
        zebra(x + sd * (ch + 2.1), T.mainZ, mh * 2, 'z'); zebra(x, T.mainZ + sd * (mh + 2.1), ch * 2, 'x');
        line(x + sd * (ch + 4.6), T.mainZ - sd * 1.75, 0.4, 3.2, 'x', w(0.72)); line(x + sd * 1.6, T.mainZ + sd * (mh + 4.6), 3.0, 0.4, 'x', w(0.72));
        this.flat(x + sd * (ch + 13), T.mainZ - sd * 1.7, 1.9, 4.2, 'arrowS', [1, 1, 1, 0.70], sd > 0 ? 1.571 : -1.571);
      }
      for (const [z0, z1] of [[T.backN + bh + 3, T.mainZ - mh - 9], [T.mainZ + mh + 9, T.backS - bh - 3]]) for (const o of [-0.1, 0.1]) line(x + o, (z0 + z1) / 2, z1 - z0, 0.1, 'z', y(0.78));
      for (const [z, s] of [[T.backN + bh, 1], [T.backS - bh, -1]]) line(x + s * 2.4, z + s * 1.2, 4.2, 0.4, 'x', w(0.75));
    }
    this.flat(X[1] - 2.4, T.backN - bh - 1.2, 4.2, 0.4, 'line', w(0.75));
  }
  build() {
    for (const r of this.net.roads) if (!r.dirt) this.ribbon(r);
    this.markings(); this.town();
    return this;
  }
}
