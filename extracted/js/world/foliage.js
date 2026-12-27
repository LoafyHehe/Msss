// Trees, bushes and grass. Trees are grown in code at two levels of detail and baked into
// billboards for the distance. Grass is a carpet of tufts that follows the camera on the GPU.

import * as THREE from 'three';
import { makeMaterial, depthMaterial, INSTANCE_PARS, G } from '../render/shaders.js';
import { shadowScene } from '../render/shadows.js';
import { LEAF } from '../render/atlas.js';
import { LAYER } from '../render/textures.js';
import { WORLD, TOWN } from './network.js';
import { CELL } from './terrain.js';
import { makeRng, lerp, clamp, noise2, fbm2, smoothstep } from '../util.js';

class Mesh3 {
  constructor() { this.p = []; this.n = []; this.u = []; this.f = []; this.i = []; }
  v(p, n, u, v, kind, sway) { this.p.push(p[0], p[1], p[2]); this.n.push(n[0], n[1], n[2]); this.u.push(u, v); this.f.push(kind, sway); return this.p.length / 3 - 1; }
  geometry() { const g = new THREE.InstancedBufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute(this.p, 3)); g.setAttribute('normal', new THREE.Float32BufferAttribute(this.n, 3)); g.setAttribute('uv', new THREE.Float32BufferAttribute(this.u, 2)); g.setAttribute('aF', new THREE.Float32BufferAttribute(this.f, 2)); g.setIndex(this.i); g.instanceCount = 0; return g; }
}
const add = (a, b, k = 1) => [a[0] + b[0] * k, a[1] + b[1] * k, a[2] + b[2] * k], len = (a) => Math.hypot(a[0], a[1], a[2]), nrm = (a) => { const l = len(a) || 1; return [a[0] / l, a[1] / l, a[2] / l]; }, crs = (a, b) => [a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]];

function limb(m, pts, r0, r1, seg, sway) {
  let prev = null, along = 0;
  pts.forEach((p, i) => {
    const d = nrm(add(pts[Math.min(i + 1, pts.length - 1)], pts[Math.max(i - 1, 0)], -1)), s = nrm(Math.abs(d[1]) > 0.95 ? crs(d, [1, 0, 0]) : crs(d, [0, 1, 0])), t = crs(s, d), r = lerp(r0, r1, i / (pts.length - 1)), ring = [];
    if (i) along += len(add(p, pts[i - 1], -1));
    for (let k = 0; k <= seg; k++) { const a = (k / seg) * Math.PI * 2, c = Math.cos(a), q = Math.sin(a), n = [s[0] * c + t[0] * q, s[1] * c + t[1] * q, s[2] * c + t[2] * q]; ring.push(m.v(add(p, n, r), n, (k / seg) * Math.max(1, Math.round(r0 * 5)), along * 0.7, 0, sway * (i / (pts.length - 1)))); }
    if (prev) for (let k = 0; k < seg; k++) m.i.push(prev[k], prev[k + 1], ring[k], ring[k], prev[k + 1], ring[k + 1]); prev = ring;
  });
}
/** Leaf cluster: a slightly cupped card. Its normals point away from the crown's middle. */
function card(m, c, size, dir, up, cell, crown, sway, bend = 0.18) {
  const s = nrm(crs(dir, up)), u = nrm(crs(s, dir)), R = LEAF[cell], h = size / 2, vs = [];
  for (const [a, b] of [[-1, -1], [1, -1], [1, 1], [-1, 1], [0, 0]]) { const p = add(add(add(c, s, a * h), u, b * h), dir, a === 0 ? h * bend : 0), n = nrm(add(nrm(add(p, crown, -1)), [0, 0.35, 0])); vs.push(m.v(p, n, lerp(R[0], R[2], (a + 1) / 2), lerp(R[3], R[1], (b + 1) / 2), 1, sway)); }
  for (let k = 0; k < 4; k++) m.i.push(vs[k], vs[(k + 1) % 4], vs[4]);
}
/** Branch spray for conifers: root at `a`, tip along `d`, drooping. */
function spray(m, a, d, L, w, cell, crown, sway, droop, roll = 0) {
  const s0 = nrm(crs(d, [0, 1, 0])), up0 = nrm(crs(s0, d)), s = nrm(add([s0[0] * Math.cos(roll), s0[1] * Math.cos(roll), s0[2] * Math.cos(roll)], up0, Math.sin(roll))), R = LEAF[cell], mid = add(add(a, d, L * 0.5), [0, -1, 0], L * droop * 0.25), tip = add(add(a, d, L), [0, -1, 0], L * droop), rows = [[a, 0], [mid, 0.5], [tip, 1]], id = [];
  for (const [c, t] of rows) for (const q of [-1, 1]) { const p = add(add(c, s, q * w * 0.5), [0, -1, 0], Math.abs(q) * w * 0.10), n = nrm(add(nrm(add(p, crown, -1)), [0, 0.5, 0])); id.push(m.v(p, n, lerp(R[0], R[2], t), q < 0 ? R[1] : R[3], 1, sway * t)); }
  m.i.push(id[0], id[1], id[2], id[2], id[1], id[3], id[2], id[3], id[4], id[4], id[3], id[5]);
}

const BROAD = {
  maple: { h: 9.5, crownY: 5.9, rx: 4.0, ry: 3.6, trunk: 0.24, fork: 2.1, cell: 'maple', card: 1.62, limbs: 6 },
  oak: { h: 10.5, crownY: 6.2, rx: 5.0, ry: 3.7, trunk: 0.36, fork: 2.2, cell: 'oak', card: 1.8, limbs: 7 },
  birch: { h: 11, crownY: 6.8, rx: 2.5, ry: 4.4, trunk: 0.15, fork: 3.0, cell: 'birch', card: 1.35, limbs: 6 },
};
function broad(kind, seed, lod) {
  const S = BROAD[kind], r = makeRng(seed), m = new Mesh3(), crown = [0, S.crownY - 0.8, 0], bend = r.range(-0.25, 0.25), top = [bend, S.fork, r.range(-0.2, 0.2)];
  if (lod < 0) for (let k = 0; k < 6; k++) { const a = k * 1.05 + r.range(-0.2, 0.2), L = S.trunk * r.range(3, 5); limb(m, [[Math.cos(a) * S.trunk * 0.7, 0.35, Math.sin(a) * S.trunk * 0.7], [Math.cos(a) * L * 0.6, 0.06, Math.sin(a) * L * 0.6], [Math.cos(a) * L, -0.12, Math.sin(a) * L]], S.trunk * 0.42, S.trunk * 0.10, 6, 0); } // roots
  limb(m, [[0, -0.4, 0], [bend * 0.15, S.fork * 0.4, 0], top, [bend * 1.4, S.fork + (S.h - S.fork) * 0.55, top[2] * 1.5]], S.trunk * 1.25, S.trunk * 0.35, lod < 0 ? 14 : lod ? 5 : 8, 0.15);
  const tips = [];
  for (let k = 0; k < S.limbs; k++) {
    const a = (k / S.limbs) * Math.PI * 2 + r.range(-0.35, 0.35), el = r.range(0.35, 1.1), L = S.rx * r.range(0.6, 0.95), y0 = S.fork + r() * (S.h - S.fork) * 0.35, b = [top[0] * (y0 / S.fork), y0, top[2]], d = [Math.cos(a) * Math.cos(el), Math.sin(el), Math.sin(a) * Math.cos(el)], e = add(add(b, d, L), [0, 1, 0], L * 0.18), mid = add(add(b, d, L * 0.5), [0, -1, 0], L * 0.03);
    limb(m, [b, mid, e], S.trunk * 0.42, S.trunk * 0.12, lod ? 3 : 5, 0.35); tips.push(e, mid);
    if (lod < 1) for (let q = 0; q < (lod < 0 ? 7 : 3); q++) { const f = add(lerp3(mid, e, r()), nrm([d[0] + r.range(-1, 1), r.range(-0.1, 0.9), d[2] + r.range(-1, 1)]), L * 0.42); limb(m, [lerp3(mid, e, lod < 0 ? 0.1 + 0.13 * q : 0.4 + 0.2 * q), f], S.trunk * 0.16, S.trunk * 0.05, 3, 0.5); tips.push(f); }
  }
  // Clusters on a lumpy shell: several overlapping lobes read as a real crown, not a ball.
  const lobes = []; for (let k = 0; k < 7; k++) { const a = r() * 6.283, e = r.range(-0.5, 1.2), q = r.range(0.25, 0.62); lobes.push([Math.cos(a) * Math.cos(e) * S.rx * q, S.crownY + Math.sin(e) * S.ry * q, Math.sin(a) * Math.cos(e) * S.rx * q, r.range(0.46, 0.64)]); } lobes.push([0, S.crownY, 0, 0.72]);
  const N = lod < 0 ? 760 : lod ? 62 : 250, sz = lod < 0 ? S.card * 0.66 : lod ? S.card * 1.85 : S.card;
  for (let k = 0; k < N; k++) { const l = lobes[k % lobes.length], u = r.range(-0.75, 1), a = r() * 6.283, q = Math.sqrt(1 - u * u), n = [Math.cos(a) * q, u, Math.sin(a) * q], R = l[3] * r.range(0.62, 1.0), p = [l[0] + n[0] * S.rx * R, l[1] + n[1] * S.ry * R, l[2] + n[2] * S.rx * R]; if (p[1] < S.fork * 0.95) p[1] = S.fork * 0.95 + r() * 0.8; const dir = nrm([n[0] + r.range(-0.7, 0.7), n[1] * 0.6 + r.range(-0.4, 0.8), n[2] + r.range(-0.7, 0.7)]); card(m, p, sz * r.range(0.75, 1.2), dir, nrm([r.range(-0.5, 0.5), 1, r.range(-0.5, 0.5)]), S.cell, crown, 0.6 + 0.4 * r()); }
  return m;
}
const lerp3 = (a, b, t) => [lerp(a[0], b[0], t), lerp(a[1], b[1], t), lerp(a[2], b[2], t)];
function spruce(seed, lod) {
  const r = makeRng(seed), m = new Mesh3(), H = 13.5; limb(m, [[0, -0.4, 0], [0, H * 0.5, 0], [0, H * 0.98, 0]], 0.22, 0.02, lod < 0 ? 10 : lod ? 4 : 6, 0.1);
  const rows = lod < 0 ? 40 : lod ? 14 : 23; for (let k = 0; k < rows; k++) { const t = k / (rows - 1), y = lerp(1.0, H * 0.97, Math.pow(t, 0.92)), R = lerp(2.9, 0.35, Math.pow(t, 0.85)) * r.range(0.88, 1.1), n = Math.max(3, Math.round(lerp(lod < 0 ? 12 : lod ? 6 : 8, lod < 0 ? 6 : 4, t))), a0 = r() * 6; for (let i = 0; i < n; i++) { const a = a0 + (i / n) * 6.283 + r.range(-0.2, 0.2), d = nrm([Math.cos(a), lerp(-0.12, 0.45, t), Math.sin(a)]); const yy = y + r.range(-0.5, 0.5) * (H / rows) * 0.9; for (const q of lod > 0 ? [0.75, -0.75] : lod < 0 ? [0.8, 0.05, -0.75] : [0.62, -0.62]) spray(m, [0, yy, 0], d, R * r.range(0.78, 1.14), Math.max(0.9, R * (lod > 0 ? 1.0 : lod < 0 ? 0.62 : 0.8) * lerp(1, 1.3, t)), 'spruce', [0, y * 0.72, 0], 0.7, 0.24, q + r.range(-0.2, 0.2)); } }
  return m;
}
function pine(seed, lod) {
  const r = makeRng(seed), m = new Mesh3(), H = 14, lean = r.range(-0.5, 0.5); limb(m, [[0, -0.4, 0], [lean * 0.3, H * 0.4, 0.1], [lean, H * 0.75, 0], [lean * 1.1, H * 0.95, 0.1]], 0.27, 0.05, lod < 0 ? 12 : lod ? 5 : 7, 0.1);
  const B = lod < 0 ? 84 : lod ? 16 : 36; for (let k = 0; k < B; k++) { const t = Math.sqrt(k / (B - 1)), y = lerp(H * 0.48, H * 0.97, t), a = k * 2.4 + r.range(-0.3, 0.3), L = lerp(3.0, 0.9, t) * r.range(0.75, 1.15), d = nrm([Math.cos(a), r.range(0.05, 0.4), Math.sin(a)]), o = [lean * (y / H) * 1.1, y, 0], e = add(o, d, L * 0.75); if (lod < 1) limb(m, [o, e], 0.05, 0.02, lod < 0 ? 5 : 3, 0.3); for (let q = 0; q < (lod > 0 ? 1 : 3); q++) { const d2 = nrm([d[0] + r.range(-0.5, 0.5), d[1] + r.range(-0.1, 0.4), d[2] + r.range(-0.5, 0.5)]); spray(m, add(o, d, L * (0.25 + 0.25 * q)), d2, L * (lod > 0 ? 1.0 : 0.62), L * (lod > 0 ? 0.9 : 0.55), 'pine', [lean, y - 1.0, 0], 0.7, 0.05, (q % 2 ? 1 : -1) * r.range(0.4, 1.1)); if (lod > 0) spray(m, add(o, d, L * 0.2), d, L * 1.0, L, 'pine', [lean, y - 1.0, 0], 0.7, 0.05, 0.9); } }
  return m;
}
function bush(seed, lod) { const r = makeRng(seed), m = new Mesh3(), N = lod < 0 ? 90 : lod ? 9 : 24; for (let k = 0; k < N; k++) { const a = r() * 6.283, u = r.range(0.0, 1), q = Math.sqrt(1 - u * u), R = r.range(0.45, 0.9), p = [Math.cos(a) * q * R, 0.25 + u * 0.75 * R, Math.sin(a) * q * R]; card(m, p, (lod < 0 ? 0.55 : lod ? 1.35 : 0.95) * r.range(0.8, 1.15), nrm([Math.cos(a) + r.range(-0.5, 0.5), 0.5, Math.sin(a) + r.range(-0.5, 0.5)]), [0, 1, 0], 'bush', [0, -0.2, 0], 0.4); } return m; }

export const KINDS = [
  { name: 'maple', make: (l) => broad('maple', 11, l) }, { name: 'maple2', make: (l) => broad('maple', 29, l) }, { name: 'oak', make: (l) => broad('oak', 5, l) }, { name: 'oak2', make: (l) => broad('oak', 47, l) },
  { name: 'birch', make: (l) => broad('birch', 7, l) }, { name: 'spruce', make: (l) => spruce(3, l) }, { name: 'spruce2', make: (l) => spruce(19, l) }, { name: 'pine', make: (l) => pine(8, l) }, { name: 'bush', make: (l) => bush(2, l) },
];
const EXTENT = [6.4, 6.4, 7.4, 7.4, 6.4, 7.4, 7.4, 7.8, 1.6], IDX = Object.fromEntries(KINDS.map((k, i) => [k.name, i]));

const THIN = [80, 145]; // with less vegetation, trees you can hit still show when close: metres where they are whole, and where they start
const SWAY = /* glsl */ `{ float ph = iB.w * 31.0 + uTime * 1.35, g = uWind.z * (0.55 + 0.45 * sin(uTime * 0.43 + iA.x * 0.021 + iA.z * 0.017));
  vec3 off = vec3(uWind.x, 0.0, uWind.y) * (sin(ph) * 0.5 + 0.9) * g * 0.035 * transformed.y * transformed.y * 0.10 + aF.y * g * 0.09 * vec3(sin(ph * 2.3 + transformed.x * 1.7), sin(ph * 2.9 + transformed.z * 1.9) * 0.6, cos(ph * 2.1 + transformed.y * 1.3)); transformed += off; }`;
// Each level of detail has a band where it comes in and one where it goes out. In a band both levels are
// drawn, and each takes the pixels the other leaves (vBand: this level keeps the grain between y and x).
const BAND = /* glsl */ `uniform vec3 uEye; uniform vec4 uBand; uniform vec2 uBush; uniform float uThin; varying vec2 vBand;
vec2 kBand(vec2 at, float seed, bool bush) { float d = distance(at, uEye.xz); vec2 b = clamp((d - uBand.xz) / (uBand.yw - uBand.xz), 0.0, 1.0); if (bush) b.y = max(b.y, clamp((d - uBush.x) / (uBush.y - uBush.x), 0.0, 1.0)); return seed > uThin ? b * (1.0 - clamp((d - ${THIN[0].toFixed(1)}) / ${(THIN[1] - THIN[0]).toFixed(1)}, 0.0, 1.0)) : b; }`;
const BAND_END = 'if (vBand.x <= vBand.y) gl_Position = vec4(2.0, 2.0, 2.0, 1.0);', BAND_CUT = '{ float g = kGrain(); if (g < vBand.y || g >= vBand.x) discard; }\n';
const TREE_VERT = `${INSTANCE_PARS} attribute vec2 aF; varying vec2 vFU; varying vec3 vFT;`;
const TREE_POS = `transformed = kTurn(position * vec3(iB.x, iB.y, iB.x), iA.w); objectNormal = kTurn(normal, iA.w); ${SWAY} transformed += iA.xyz; vFU = uv; vFT = vec3(aF.x, iB.z, iB.w);`;
const ALPHA = /* glsl */ `float kCut(float a, vec2 uv, float size) { vec2 dx = dFdx(uv * size), dy = dFdy(uv * size); float mip = max(0.0, 0.5 * log2(max(dot(dx, dx), dot(dy, dy)))); return a * (1.0 + mip * 0.22); }`;
// Coverage needs multisampling; without it, leaves get hard edges.
const CUTOUT = '\n#if K_MSAA\n a = clamp((a - 0.5) / max(fwidth(a), 1e-3) + 0.5, 0.0, 1.0); if (a < 0.02) discard;\n#else\n if (a < 0.5) discard; a = 1.0;\n#endif\n';

export class Foliage {
  constructor(renderer, terrain, world, opts) {
    this.r = renderer; this.t = terrain; this.group = new THREE.Group(); this.density = 1; this.far = 1; this.samples = opts.samples; this.grassOn = 1;
    this.scatter(world); this.buildTrees(); this.buildImpostors(); this.buildGrass();
    this.frustum = new THREE.Frustum(); this.m4 = new THREE.Matrix4(); this.s = new THREE.Sphere(); this.last = new THREE.Vector3(1e9, 0, 0); this.lastDir = new THREE.Vector3(); this.dir = new THREE.Vector3(); this.age = 0;
  }
  // ---------------------------------------------------------------- where things grow
  scatter({ blocked, town, colliders }) {
    let planted = false; const r = makeRng(606), t = this.t, lists = KINDS.map(() => []), put = (k, x, y, z, s, sy = s, tint = r()) => lists[k].push([x, y, z, r() * 6.283, s, sy, tint, r(), planted || t.edgeAt(x, z) < 61 ? 1 : 0]); // the last: may have a trunk to hit
    const grid = new Map(); for (const b of blocked) for (let i = Math.floor((b[0] - b[2]) / 40); i <= Math.floor((b[0] + b[2]) / 40); i++) for (let j = Math.floor((b[1] - b[2]) / 40); j <= Math.floor((b[1] + b[2]) / 40); j++) { const k = i * 4096 + j; if (!grid.has(k)) grid.set(k, []); grid.get(k).push(b); }
    const free = (x, z, m = 0) => { const l = grid.get(Math.floor(x / 40) * 4096 + Math.floor(z / 40)); if (l) for (const b of l) if ((x - b[0]) ** 2 + (z - b[1]) ** 2 < (b[2] + m) ** 2) return false; return true; };
    const pick = (x, z, y) => { const n = fbm2(x * 0.0035 + 60, z * 0.0035, 2) + (z < -500 ? 0.22 : 0) + (y > 45 ? 0.3 : 0) + r.range(-0.16, 0.16); return n > 0.24 ? r.pick([5, 6, 6, 7]) : n > 0.05 ? r.pick([5, 7, 4, 2]) : n > -0.12 ? r.pick([0, 1, 4, 2]) : r.pick([2, 3, 0, 1]); };
    const step = 6.6;
    for (let z = WORLD.z0 + 4; z < WORLD.z1 - 4; z += step) for (let x = WORLD.x0 + 4; x < WORLD.x1 - 4; x += step) {
      const px = x + r.range(-3, 3), pz = z + r.range(-3, 3), wood = t.controlAt(px, pz, 2), e = t.edgeAt(px, pz); let p = wood > 0.12 ? wood * 0.62 : 0; const far = smoothstep(120, 420, e); p *= 1 - 0.62 * far;
      if (p === 0 && e > 9.5) { // lone trees and hedgerows between the fields
        const f = t.fieldAt(px, pz, e, 0); if (f.type === 0) p = f.border !== undefined && f.border < 5.5 && px < 560 ? 0.10 : 0.012 * (e < 80 ? 1.6 : 1); }
      if (p === 0 || r() > p || e < 8.6) continue; const y = t.heightAt(px, pz); if (y < 1.7 || !free(px, pz, 2)) continue; if (px > TOWN.x0 - 3 && px < TOWN.x1 + 3 && pz > TOWN.z0 - 3 && pz < TOWN.z1 + 3) continue;
      const k = pick(px, pz, y), s = r.range(0.72, 1.28) * (1 + 0.12 * far); put(k, px, y - 0.05, pz, s, s * r.range(0.9, 1.15)); if (e < 60) colliders.addPole(px, pz, [0.26, 0.26, 0.4, 0.4, 0.17, 0.24, 0.24, 0.28][k] * s, y - 1, y + 6, { wood: 1, bounce: 0.08 });
      if (wood > 0.2 && r.chance(0.5)) put(8, px + r.range(-3, 3), t.heightAt(px, pz) - 0.05, pz + r.range(-3, 3), r.range(0.7, 1.7));
    }
    for (let k = 0; k < 2600; k++) { const x = r.range(WORLD.x0, WORLD.x1), z = r.range(WORLD.z0, WORLD.z1), e = t.edgeAt(x, z), y = t.heightAt(x, z); if (e < 6.5 || e > 70 || y < 1.4 || t.controlAt(x, z, 1) > 0.1 || !free(x, z, 1) || (x > TOWN.x0 && x < TOWN.x1 && z > TOWN.z0 && z < TOWN.z1)) continue; put(8, x, y - 0.05, z, r.range(0.6, 1.5)); }
    planted = true; for (const [x, y, z, kind, s] of town.trees) put(IDX[kind] + (kind !== 'birch' && r.chance(0.5) && KINDS[IDX[kind] + 1] ? (kind === 'spruce' || kind === 'maple' || kind === 'oak' ? 1 : 0) : 0), x, y, z, s, s * r.range(0.95, 1.1)); for (const [x, y, z, s] of town.bushes) put(8, x, y - 0.05, z, s);
    // Sort each kind into cells so whole cells can be copied or skipped.
    const C = (this.cell = 80), nx = (this.nx = Math.ceil((WORLD.x1 - WORLD.x0) / C)), nz = (this.nz = Math.ceil((WORLD.z1 - WORLD.z0) / C)); this.count = lists.reduce((a, l) => a + l.length, 0);
    this.data = lists.map((l) => { const id = (e) => clamp(Math.floor((e[2] - WORLD.z0) / C), 0, nz - 1) * nx + clamp(Math.floor((e[0] - WORLD.x0) / C), 0, nx - 1); l.sort((a, b) => id(a) - id(b)); const a = new Float32Array(l.length * 8), hard = new Uint8Array(l.length), start = new Int32Array(nx * nz + 1); l.forEach((e, i) => { hard[i] = e.pop(); a.set(e, i * 8); start[id(e) + 1]++; }); for (let i = 0; i < nx * nz; i++) start[i + 1] += start[i]; return { a, start, hard, n: l.length }; });
    this.cellY = new Float32Array(nx * nz); for (let j = 0; j < nz; j++) for (let i = 0; i < nx; i++) this.cellY[j * nx + i] = t.heightAt(WORLD.x0 + (i + 0.5) * C, WORLD.z0 + (j + 0.5) * C) + 6;
  }

  // ---------------------------------------------------------------- near trees
  buildTrees() {
    const u = { uFoliage: G.uFoliage, uTexC: G.uTexC, uTexN: G.uTexN }; this.eye = { value: new THREE.Vector3() }; this.thin = { value: 2 }; this.bush = { value: new THREE.Vector2(1e6, 1e6 + 1) }; this.bands = [0, 1, 2, 3, 4].map(() => ({ value: new THREE.Vector4(-2, -1, 1e6, 1e6 + 1) })); // up close, near, middle, pictures, pictures in reflections
    const tree = (k) => makeMaterial({
      name: 'tree', foliage: true, side: THREE.DoubleSide, alphaToCoverage: this.samples > 0, uniforms: { ...u, uEye: this.eye, uThin: this.thin, uBush: this.bush, uBand: this.bands[k] }, vertexPars: `${TREE_VERT}\n${BAND} flat varying float vCard;`, vertex: `${TREE_POS} vCard = fract(sin(float(gl_VertexID % 4096) * 12.9898 + fract(iA.x) * 6.0) * 43758.5453); vBand = kBand(iA.xz, iB.w, false);`, vertexEnd: BAND_END,
      fragmentPars: `precision highp sampler2DArray; uniform sampler2D uFoliage; uniform sampler2DArray uTexC, uTexN; varying vec2 vFU, vBand; varying vec3 vFT; flat varying float vCard;\n${ALPHA}`,
      surface: /* glsl */ `{ float g = vFT.x > 0.5 ? vCard : kGrain(); if (g < vBand.y || g >= vBand.x) discard; } // leaves come and go a cluster at a time
      vec3 fN = normalize(vWN); float a = 1.0; vec3 c;
      if (vFT.x > 0.5) { vec4 t = texture2D(uFoliage, vFU); a = kCut(t.a, vFU, 2048.0); ${CUTOUT} c = t.rgb * mix(vec3(0.62, 0.58, 0.62), vec3(1.0, 0.80, 0.74), vFT.y); c = mix(c, c.grg * vec3(1.5, 0.75, 0.4), step(0.94, vFT.z) * 0.45); kTrans = c * vec3(1.25, 1.35, 0.55); roughnessFactor = 0.62; kAO = 0.80; }
      else { vec4 t = texture(uTexC, vec3(vFU, ${LAYER.bark}.0)); c = t.rgb * (0.65 + 0.7 * t.a); kAO = 0.75; roughnessFactor = 0.95; }
      c *= 1.0 - 0.18 * uWet; diffuseColor = vec4(c, a); metalnessFactor = 0.0; kSpecOcc = 0.35; normal = normalize((viewMatrix * vec4(fN, 0.0)).xyz);`,
    });
    const depth = depthMaterial({ side: THREE.DoubleSide, uniforms: u, vertexPars: `${INSTANCE_PARS} attribute vec2 aF; varying vec2 vU; varying float vK;`, vertex: `transformed = kTurn(position * vec3(iB.x, iB.y, iB.x), iA.w); ${SWAY} transformed += iA.xyz; vU = uv; vK = aF.x;`, fragment: 'uniform sampler2D uFoliage; varying vec2 vU; varying float vK; void main() { if (vK > 0.5 && texture2D(uFoliage, vU).a < 0.42) discard; gl_FragColor = vec4(1.0); }' });
    this.mats = [0, 1, 2].map(tree); this.lod = [0, 1].map((l) => KINDS.map((k, i) => this.instanced(k.make(l).geometry(), this.mats[l + 1], l === 0 ? 400 : 2200))); this.heroR = 0; this.hero = this.heroShadow = null; this.heroGroup = new THREE.Group(); this.group.add(this.heroGroup);
    this.shadowLod = [7, 12].map((mask) => KINDS.map((k, i) => { const m = this.instanced(this.lod[1][i].geometry.clone(), depth, mask === 7 ? 80 : 340); m.layers.mask = mask; shadowScene.add(m); m.matrixWorldAutoUpdate = false; return m; })); // near ones in every cascade, the rest only in the far one
    for (const l of this.lod) for (const m of l) { m.renderOrder = 10; this.group.add(m); }
  }
  /** Trees with three times the leaves, for the ones right beside you. Built when first asked for. */
  setHero(radius) {
    this.heroR = radius; this.last.x = 1e9; if (!radius || this.hero) return; this.hero = KINDS.map((k) => { const m = this.instanced(k.make(-1).geometry(), this.mats[0], 90); m.renderOrder = 10; this.heroGroup.add(m); return m; });
    this.heroShadow = KINDS.map((k, i) => { const m = this.instanced(this.lod[0][i].geometry.clone(), this.shadowLod[0][i].material, 60); m.layers.mask = 7; m.matrixWorldAutoUpdate = false; shadowScene.add(m); return m; });
  }
  instanced(g, mat, max) {
    const ib = new THREE.InstancedInterleavedBuffer(new Float32Array(max * 8), 8).setUsage(THREE.DynamicDrawUsage); g.setAttribute('iA', new THREE.InterleavedBufferAttribute(ib, 4, 0)); g.setAttribute('iB', new THREE.InterleavedBufferAttribute(ib, 4, 4)); g.instanceCount = 0;
    const m = new THREE.Mesh(g, mat); m.frustumCulled = false; m.matrixAutoUpdate = false; m.userData = { ib, max, n: 0 }; return m;
  }

  // ---------------------------------------------------------------- distant billboards
  buildImpostors() {
    const V = 8, S = 128, rows = KINDS.length, w = V * S, h = 16 * S / 1, H = Math.pow(2, Math.ceil(Math.log2(rows * S))), mk = () => new THREE.WebGLRenderTarget(w, H, { type: THREE.UnsignedByteType, generateMipmaps: true, minFilter: THREE.LinearMipmapLinearFilter, magFilter: THREE.LinearFilter, depthBuffer: true });
    this.bakeC = mk(); this.bakeN = mk(); const r = this.r, cam = new THREE.OrthographicCamera(-1, 1, 1, -1, 0, 60), sc = new THREE.Scene();
    const mat = new THREE.ShaderMaterial({ side: THREE.DoubleSide, uniforms: { uFoliage: G.uFoliage, uTexC: G.uTexC, uMode: { value: 0 } }, vertexShader: 'attribute vec2 aF; varying vec2 vU; varying float vK; varying vec3 vN; void main() { vU = uv; vK = aF.x; vN = normal; gl_Position = projectionMatrix * viewMatrix * vec4(position, 1.0); }',
      fragmentShader: `precision highp sampler2DArray; uniform sampler2D uFoliage; uniform sampler2DArray uTexC; uniform float uMode; varying vec2 vU; varying float vK; varying vec3 vN; void main() { vec4 t = vK > 0.5 ? texture2D(uFoliage, vU) : vec4(texture(uTexC, vec3(vU, ${LAYER.bark}.0)).rgb, 1.0); if (t.a < 0.4) discard; vec3 n = normalize(vN); gl_FragColor = uMode > 0.5 ? vec4(n * 0.5 + 0.5, 1.0) : vec4(sqrt(t.rgb * (0.72 + 0.28 * smoothstep(-0.3, 0.8, n.y))), 1.0); }` });
    const old = new THREE.Color(); r.getClearColor(old); const oa = r.getClearAlpha();
    for (const [rt, mode] of [[this.bakeC, 0], [this.bakeN, 1]]) {
      mat.uniforms.uMode.value = mode; r.setRenderTarget(rt); r.setClearColor(mode ? 0x80ff80 : 0x3a4a22, 0); r.clear(); const ac = r.autoClear; r.autoClear = false; rt.scissorTest = true;
      KINDS.forEach((k, i) => { const g = this.lod[0][i].geometry, bg = new THREE.BufferGeometry(); for (const n of ['position', 'normal', 'uv', 'aF']) bg.setAttribute(n, g.getAttribute(n)); bg.setIndex(g.index); const mesh = new THREE.Mesh(bg, mat); mesh.frustumCulled = false; sc.add(mesh); const e = EXTENT[i]; cam.left = -e; cam.right = e; cam.top = e; cam.bottom = -e; cam.updateProjectionMatrix(); for (let v = 0; v < V; v++) { const a = (v / V) * Math.PI * 2; cam.position.set(Math.sin(a) * 30, e - 0.4 + 3.2, Math.cos(a) * 30); cam.lookAt(0, e - 0.4, 0); cam.updateMatrixWorld(); rt.viewport.set(v * S, i * S, S, S); rt.scissor.copy(rt.viewport); r.setRenderTarget(rt); r.render(sc, cam); } sc.remove(mesh); });
      rt.scissorTest = false; rt.viewport.set(0, 0, w, H); r.autoClear = ac; r.setRenderTarget(null);
    }
    r.setClearColor(old, oa); mat.dispose();
    const g = new THREE.InstancedBufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute([-1, 0, 0, 1, 0, 0, 1, 1, 0, -1, 1, 0], 3)); g.setAttribute('normal', new THREE.Float32BufferAttribute([0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 0, 1], 3)); g.setAttribute('uv', new THREE.Float32BufferAttribute([0, 0, 1, 0, 1, 1, 0, 1], 2)); g.setIndex([0, 1, 2, 0, 2, 3]);
    const picture = (k) => makeMaterial({
      name: 'impostor', foliage: true, alphaToCoverage: this.samples > 0, side: THREE.DoubleSide, uniforms: { uBakeC: { value: this.bakeC.texture }, uBakeN: { value: this.bakeN.texture }, uEye: this.eye, uThin: this.thin, uBush: this.bush, uBand: this.bands[k] }, vertexEnd: BAND_END, vertexPars: `${INSTANCE_PARS}\n${BAND}\nvarying vec4 vIU; varying float vTurn; const float kExt[${rows}] = float[${rows}](${EXTENT.map((e) => e.toFixed(2)).join(', ')});`,
      vertex: `float kind = floor(iB.w), e = kExt[int(kind)]; vec2 to = cameraPosition.xz - iA.xz; float d = max(length(to), 1e-3); to /= d; vec3 right = vec3(to.y, 0.0, -to.x); transformed = iA.xyz + right * position.x * e * iB.x + vec3(0.0, position.y * 2.0 * e * iB.y - 0.4 * iB.y, 0.0); objectNormal = vec3(to.x, 0.0, to.y);
        float az = atan(to.x, to.y) - iA.w, view = mod(floor(az / 6.2831853 * ${V}.0 + 0.5), ${V}.0); vIU = vec4((view + uv.x) / ${V}.0, (kind + uv.y) * ${(S / H).toFixed(6)}, iB.z, fract(iB.w)); vTurn = iA.w; vBand = kBand(iA.xz, fract(iB.w) / 0.98, kind > 7.5);`,
      fragmentPars: `uniform sampler2D uBakeC, uBakeN; varying vec4 vIU; varying vec2 vBand; varying float vTurn;\n${ALPHA}`,
      surface: `${BAND_CUT}vec4 t = texture2D(uBakeC, vIU.xy); float a = kCut(t.a, vIU.xy, 1024.0); ${CUTOUT} vec3 n = texture2D(uBakeN, vIU.xy).xyz * 2.0 - 1.0; float cs = cos(vTurn), sn = sin(vTurn); n = normalize(vec3(n.x * cs + n.z * sn, n.y, n.z * cs - n.x * sn));
        vec3 c = t.rgb * t.rgb * mix(vec3(0.62, 0.58, 0.62), vec3(1.0, 0.80, 0.74), vIU.z) * 0.96; c = mix(c, c.grg * vec3(1.5, 0.75, 0.4), step(0.94, vIU.w) * 0.45); kTrans = c * vec3(0.9, 1.0, 0.45); diffuseColor = vec4(c * (1.0 - 0.18 * uWet), a); roughnessFactor = 0.8; metalnessFactor = 0.0; kAO = 0.78; kSpecOcc = 0.2; normal = normalize((viewMatrix * vec4(n, 0.0)).xyz);`,
    });
    this.mats.push(picture(3), picture(4)); this.imp = this.instanced(g, this.mats[3], 20000); this.imp.renderOrder = 25; this.group.add(this.imp);
    this.impNear = this.instanced(g.clone(), this.mats[4], 1500); this.impNear.layers.set(3); this.group.add(this.impNear); // reflections only
  }

  // ---------------------------------------------------------------- grass carpet
  buildGrass() {
    const N = 300, tuft = (cards) => { // small cards leaning outwards, so a tuft looks full from above as well
      const g = new THREE.InstancedBufferGeometry(), p = [], n = [], u = [], idx = [], r = makeRng(61), W = cards > 4 ? 0.34 : 0.52; for (let k = 0; k < cards; k++) { const a = ((k + r.range(-0.3, 0.3)) / cards) * Math.PI * 2, R = cards > 4 && k % 2 ? 0.12 : 0.30, cx = Math.cos(a) * R, cz = Math.sin(a) * R, t = a + Math.PI / 2 + r.range(-0.7, 0.7), c = Math.cos(t) * W * 0.5, s = Math.sin(t) * W * 0.5, lx = Math.cos(a) * r.range(0.3, 0.75), lz = Math.sin(a) * r.range(0.3, 0.75), u0 = r.range(0.02, 0.98 - W), b = p.length / 3; for (const [x, y] of [[-1, 0], [1, 0], [1, 1], [-1, 1]]) { p.push(cx + c * x, y, cz + s * x); n.push(lx, 1, lz); u.push(u0 + (x + 1) * 0.5 * W, y); } idx.push(b, b + 1, b + 2, b, b + 2, b + 3); }
      g.setAttribute('position', new THREE.Float32BufferAttribute(p, 3)); g.setAttribute('normal', new THREE.Float32BufferAttribute(n, 3)); g.setAttribute('uv', new THREE.Float32BufferAttribute(u, 2)); g.setIndex(idx); return g; }, g = tuft(4), g2 = tuft(6);
    const c = new Float32Array(N * N * 2); for (let i = 0; i < N * N; i++) { // from the middle outwards, so fewer instances = smaller radius
      c[i * 2] = i % N - N / 2; c[i * 2 + 1] = Math.floor(i / N) - N / 2; } const order = Array.from({ length: N * N }, (_, i) => i).sort((a, b) => Math.hypot(c[a * 2], c[a * 2 + 1]) - Math.hypot(c[b * 2], c[b * 2 + 1])).filter((i) => Math.hypot(c[i * 2], c[i * 2 + 1]) < N / 2 - 1); const q = new Float32Array(order.length * 2); order.forEach((i, k) => { q[k * 2] = c[i * 2]; q[k * 2 + 1] = c[i * 2 + 1]; });
    const iG = new THREE.InstancedBufferAttribute(q, 2); g.setAttribute('iG', iG); g2.setAttribute('iG', iG); this.tufts = [g, g2]; this.grassMax = order.length; g.instanceCount = this.grassMax; this.reach = { value: 46 }; this.space = { value: 0.62 };
    const cells = ['grass0', 'grass1', 'grass2', 'wheat', 'flowers', 'reed'].map((k) => `vec4(${LEAF[k].map((v) => v.toFixed(5)).join(', ')})`);
    this.grassMat = makeMaterial({
      name: 'grass', foliage: true, side: THREE.DoubleSide, alphaToCoverage: this.samples > 0, uniforms: { uFoliage: G.uFoliage, uHeightMap: G.uHeightMap, uControl: G.uControl, uEye: this.eye, uReach: this.reach, uSp: this.space, uCarAt: G.uCarAt, uNoiseV: G.uNoise, uRect: G.uWorldRect },
      vertexPars: `attribute vec2 iG; uniform highp sampler2D uHeightMap, uControl; uniform sampler2D uNoiseV; uniform vec3 uEye; uniform float uReach, uSp; uniform vec4 uCarAt; uniform vec4 uRect; varying vec4 vGU; const vec4 kCell[6] = vec4[6](${cells.join(', ')});
        float gH(vec2 p) { vec2 g = (p - uRect.xy) / ${CELL.toFixed(1)}, i = floor(g), f = g - i; ivec2 c = ivec2(i); float a = texelFetch(uHeightMap, c, 0).r, b = texelFetch(uHeightMap, c + ivec2(1, 0), 0).r, d = texelFetch(uHeightMap, c + ivec2(0, 1), 0).r, e = texelFetch(uHeightMap, c + 1, 0).r; return f.x + f.y < 1.0 ? a + (b - a) * f.x + (d - a) * f.y : e + (d - e) * (1.0 - f.x) + (b - e) * (1.0 - f.y); }
        float h1(vec2 p) { p = fract(p * vec2(0.1031, 0.1173)); p += dot(p, p.yx + 33.33); return fract((p.x + p.y) * p.x * 7.1 + p.y); }`,
      vertex: /* glsl */ `
        vec2 cell = floor(uEye.xz / uSp) + iG; vec2 rn = vec2(h1(cell), h1(cell + 91.7)); vec2 w = (cell + rn) * uSp; float dist = distance(w, uEye.xz), fade = 1.0 - smoothstep(uReach * 0.72, uReach * 0.98, dist);
        vec4 ctl = texelFetch(uControl, ivec2((w - uRect.xy) / ${CELL.toFixed(1)} + 0.5), 0); float type = floor(ctl.g * 255.0 / 40.0 + 0.5), big = texture2D(uNoiseV, w * 0.0043).r, sm = texture2D(uNoiseV, w * 0.021 + 0.3).r, r3 = fract(rn.x * 17.3 + rn.y * 5.1);
        float grow = ctl.a, hgt = 0.0; int pic = 0; float dry = smoothstep(0.38, 0.62, big * 0.6 + sm * 0.4);
        if (type < 0.5) { grow *= 1.0 - 0.75 * ctl.b; grow *= 1.0 - smoothstep(0.2, 0.7, ctl.r); hgt = mix(0.16, 0.42, dry) * (0.45 + 1.0 * r3 * r3 + 0.3 * rn.y) * (0.55 + 0.9 * sm); pic = r3 < mix(0.10, 0.72, dry) ? 1 : (r3 > 0.93 ? 2 : 0); if (ctl.r > 0.35 && w.y > -200.0 && gH(w) < 1.6 && gH(w) > 0.0) { pic = 5; hgt = 1.0; grow = step(0.45, r3); } }
        else if (type < 1.5) { hgt = 0.82 + 0.16 * r3; pic = 3; grow = 1.0; } else if (type < 2.5) grow = 0.0; else if (type < 3.5) { hgt = 0.10 + 0.05 * r3; pic = 1; } else { hgt = 0.26 + 0.1 * r3; pic = 0; }
        grow *= step(rn.y * 0.55, grow); vec3 toC = normalize(vec3(w.x, uEye.y, w.y) - uEye); float s = fade * step(0.04, grow) * mix(0.6, 1.0, grow); float a = rn.x * 6.283; vec2 xz = vec2(position.x * cos(a) - position.z * sin(a), position.x * sin(a) + position.z * cos(a)) * (type > 0.5 && type < 1.5 ? 0.95 : 1.0) * (0.55 + 0.45 * rn.y);
        float y = gH(w); transformed = vec3(w.x + xz.x * s, y - 0.03 + position.y * hgt * s, w.y + xz.y * s); transformed.xz += vec2(normal.x * cos(a) - normal.z * sin(a), normal.x * sin(a) + normal.z * cos(a)) * position.y * hgt * s; float bendy = position.y * position.y; float gust = uWind.z * (0.4 + 0.9 * texture2D(uNoiseV, w * 0.013 - uWind.xy * uTime * 0.035).r); transformed.xz += (uWind.xy * gust * 0.55 + vec2(sin(uTime * 2.7 + rn.x * 40.0), cos(uTime * 2.3 + rn.y * 40.0)) * 0.05 * uWind.z) * bendy * hgt; { vec2 q = transformed.xz - uCarAt.xy; float c = cos(uCarAt.z), n = sin(uCarAt.z), al = q.x * n + q.y * c, la = q.x * c - q.y * n; float k = smoothstep(1.65, 0.9, abs(la)) * smoothstep(3.4, 2.3, abs(al)); transformed.y = mix(transformed.y, y + 0.02 + 0.05 * position.y, k * step(0.05, position.y)); transformed.xz += vec2(c, -n) * sign(la) * 0.30 * smoothstep(2.3, 1.0, abs(la)) * smoothstep(3.8, 2.4, abs(al)) * bendy; }
        if (s < 0.02) transformed = vec3(0.0, -500.0, 0.0);
        objectNormal = vec3(0.0, 1.0, 0.0); vec4 R = kCell[pic]; vGU = vec4(mix(R.x, R.z, uv.x), mix(R.w, R.y, uv.y * (pic == 0 ? 0.52 : pic == 2 ? 0.72 : pic == 1 ? 0.85 : 1.0)), dry, position.y);`,
      fragmentPars: `uniform sampler2D uFoliage; varying vec4 vGU;\n${ALPHA}`,
      surface: `vec4 t = texture2D(uFoliage, vGU.xy); float a = kCut(t.a, vGU.xy, 2048.0); ${CUTOUT} vec3 c = mix(mix(vec3(0.070, 0.088, 0.026), vec3(0.120, 0.112, 0.046), vGU.z), t.rgb * mix(vec3(0.88, 0.86, 0.84), vec3(1.06, 0.92, 0.84), vGU.z), smoothstep(0.02, 0.55, vGU.w)); kTrans = c * vec3(1.2, 1.3, 0.5) * vGU.w; diffuseColor = vec4(c * (1.0 - 0.2 * uWet), a); roughnessFactor = 0.7; metalnessFactor = 0.0; kAO = 0.72 + 0.28 * vGU.w; kSpecOcc = 0.3; normal = normalize((viewMatrix * vec4(normalize(vec3(0.0, 1.0, 0.0) + (vWP - cameraPosition) * -0.0), 0.0)).xyz);`,
    });
    this.grass = new THREE.Mesh(g, this.grassMat); this.grass.frustumCulled = false; this.grass.renderOrder = 22; this.group.add(this.grass);
  }
  setDensity(d) { this.density = d; this.grass.visible = d > 0.05; const base = Math.PI * 74 * 74, n = Math.min(this.grassMax, Math.round(d <= 1 ? base * d : base * (1 + (d - 1) * 3.05))); this.space.value = d <= 1 ? 0.62 : 0.62 / Math.sqrt(1 + (d - 1) * 1.5); this.grass.geometry = this.tufts[d > 1 ? 1 : 0]; this.grass.geometry.instanceCount = n; this.reach.value = Math.sqrt(n / Math.PI) * this.space.value; this.last.x = 1e9; }
  setSamples(s) { this.samples = s; for (const m of [...this.mats, this.grassMat]) m.alphaToCoverage = s > 0; }

  update(camera) {
    this.eye.value.copy(camera.position); camera.getWorldDirection(this.dir);
    if (this.last.distanceToSquared(camera.position) < 2.2 && this.lastDir.dot(this.dir) > 0.9995 && ++this.age < 30) return;
    this.last.copy(camera.position); this.lastDir.copy(this.dir); this.age = 0;
    this.m4.multiplyMatrices(camera.projectionMatrix, camera.matrixWorldInverse); this.frustum.setFromProjectionMatrix(this.m4);
    const { x: ex, z: ez } = camera.position, C = this.cell, nx = this.nx, near = 50 * this.far, mid = 135 * this.far, farD = 2600 * this.far, sh = 210, dens = this.density < 1 ? 0.35 + 0.65 * this.density : 1;
    const heroIn = Math.max(0, this.heroR - 3), nearIn = near * 0.9, midIn = mid * 0.84, bush = 300 * this.far, B = this.bands, F = 1e6; B[0].value.set(-2, -1, heroIn, this.heroR || 1); if (this.heroR) B[1].value.set(heroIn, this.heroR, nearIn, near); else B[1].value.set(-2, -1, nearIn, near); B[2].value.set(nearIn, near, midIn, mid); B[3].value.set(midIn, mid, farD * 0.88, farD); this.bush.value.set(bush * 0.7, bush); this.thin.value = dens < 1 ? dens : 2;
    this.imp.userData.n = 0; this.impNear.userData.n = 0; const heroR = this.heroR, H = this.hero; if (H) for (const l of [H, this.heroShadow]) for (const m of l) m.userData.n = 0; for (const l of this.lod) for (const m of l) m.userData.n = 0; for (const l of this.shadowLod) for (const m of l) m.userData.n = 0;
    for (let j = 0; j < this.nz; j++) for (let i = 0; i < nx; i++) {
      const c = j * nx + i, cx = WORLD.x0 + (i + 0.5) * C, cz = WORLD.z0 + (j + 0.5) * C, d = Math.hypot(cx - ex, cz - ez), R = C * 0.71; if (d - R > farD) continue;
      this.s.center.set(cx, this.cellY[c], cz); this.s.radius = R + 14 + d * 0.035; /* the view may turn a little before the next update */ const vis = this.frustum.intersectsSphere(this.s), cast = d - R < sh, refl = d - R < 150; if (!vis && !cast && !refl) continue;
      for (let k = 0; k < this.data.length; k++) {
        const D = this.data[k], a = D.a, e = D.start[c + 1]; if (k === 8 && d - R > bush) continue;
        for (let q = D.start[c]; q < e; q++) {
          const o = q * 8, dd = Math.hypot(a[o] - ex, a[o + 2] - ez); const thin = a[o + 7] > dens; if (thin && (k === 8 || !D.hard[q] || dd > THIN[1] + 2)) continue;
          if (vis) { if (heroR && dd < heroR + 2) this.push(H[k], a, o, -1); if (dd > heroIn - 2 && dd < near + 2) this.push(this.lod[0][k], a, o, -1); if (dd > nearIn - 2 && dd < mid + 2) this.push(this.lod[1][k], a, o, -1); if (dd > midIn - 2 && (k !== 8 || dd < bush + 2)) this.push(this.imp, a, o, k); }
          if (cast && dd < (thin ? 112 : sh)) this.push(dd < heroR ? this.heroShadow[k] : this.shadowLod[dd < 48 ? 0 : 1][k], a, o, -1); if (refl && k !== 8 && dd < 170) this.push(this.impNear, a, o, k);
        }
      }
    }
    if (H) for (const l of [H, this.heroShadow]) for (const m of l) this.flush(m); for (const l of this.lod) for (const m of l) this.flush(m); for (const l of this.shadowLod) for (const m of l) this.flush(m); this.flush(this.imp); this.flush(this.impNear);
  }
  /** How much sun reaches a point past the trees, 0 to 1: each crown is a ball that lets some light through. */
  sunAt(x, y, z, sun) {
    const C = this.cell, ci = Math.floor((x - WORLD.x0) / C), cj = Math.floor((z - WORLD.z0) / C); let light = 1;
    for (let j = Math.max(0, cj - 1); j <= Math.min(this.nz - 1, cj + 1); j++) for (let i = Math.max(0, ci - 1); i <= Math.min(this.nx - 1, ci + 1); i++) for (let k = 0; k < 8; k++) { const D = this.data[k], a = D.a, c = j * this.nx + i; for (let q = D.start[c]; q < D.start[c + 1]; q++) { const o = q * 8, s = a[o + 4], dx = a[o] - x, dy = a[o + 1] + 6.5 * a[o + 5] - y, dz = a[o + 2] - z, t = dx * sun.x + dy * sun.y + dz * sun.z; if (t < 0) continue; const d = Math.sqrt(Math.max(0, dx * dx + dy * dy + dz * dz - t * t)) / (3.6 * s); if (d < 1.4) light *= 1 - 0.75 * Math.min(1, (1.4 - d) / 0.8); } }
    return light;
  }
  push(m, a, o, kind) { const u = m.userData; if (u.n >= u.max) return; const t = u.ib.array, p = u.n++ * 8; for (let i = 0; i < 8; i++) t[p + i] = a[o + i]; if (kind >= 0) t[p + 7] = kind + a[o + 7] * 0.98; }
  flush(m) { const u = m.userData; m.geometry.instanceCount = u.n; m.visible = u.n > 0; if (u.n) { u.ib.clearUpdateRanges(); u.ib.addUpdateRange(0, u.n * 8); u.ib.needsUpdate = true; } }
}
