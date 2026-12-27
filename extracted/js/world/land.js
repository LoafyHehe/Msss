// Drawing the land: one instanced grid at several sizes that reads its height from a
// texture, the mountains beyond the map, and the lake.

import * as THREE from 'three';
import { WORLD, LAKE_LEVEL } from './network.js';
import { CELL } from './terrain.js';
import { makeMaterial, depthMaterial, G } from '../render/shaders.js';
import { castShadow } from '../render/shadows.js';
import { GROUND } from '../render/ground.glsl.js';
import { LAYER } from '../render/textures.js';

const Q = 32; // quads along one side of a patch
const MAX = 260;

const LAND_VERT = /* glsl */ `
attribute vec4 iP; // corner x, corner z, cell size, morph range end
uniform highp sampler2D uHeightMap; uniform vec4 uWorldRect; uniform vec3 uEye;
float kH(ivec2 c) { return texelFetch(uHeightMap, clamp(c, ivec2(0), textureSize(uHeightMap, 0) - 1), 0).r; }
float kHeight(vec2 g) { vec2 i = floor(g), f = g - i; ivec2 c = ivec2(i); float a = kH(c), b = kH(c + ivec2(1, 0)), d = kH(c + ivec2(0, 1)), e = kH(c + 1); return f.x + f.y < 1.0 ? a + (b - a) * f.x + (d - a) * f.y : e + (d - e) * (1.0 - f.x) + (b - e) * (1.0 - f.y); }
`;
const LAND_POS = /* glsl */ `{
  vec2 gp = position.xz, w = iP.xy + gp * iP.z; float dist = distance(vec3(w.x, uEye.y, w.y), uEye);
  float mo = clamp((dist / iP.w - 0.72) / 0.24, 0.0, 1.0); gp -= fract(gp * 0.5) * 2.0 * mo; w = iP.xy + gp * iP.z;
  transformed = vec3(w.x, kHeight((w - uWorldRect.xy) / ${CELL.toFixed(1)}), w.y); }`;

export const FAR_GROUND = /* glsl */ `
/** Distant land: woods, clearings, rock and a little snow, by height and slope. */
void kFar(vec2 p, float y, vec3 n, float dist, out vec3 c, out float r) {
  float a = texture2D(uNoise, p * 0.0009).r, b = texture2D(uNoise, p * 0.0047).g, d = texture2D(uNoise, p * 0.027).r, e = texture2D(uNoise, p * 0.11).g;
  vec3 wood = vec3(0.026, 0.043, 0.020) * (0.55 + 0.95 * e) * (0.75 + 0.5 * d), open = vec3(0.095, 0.112, 0.042) * (0.8 + 0.4 * b);
  c = mix(open, wood, smoothstep(0.40, 0.52, a * 0.55 + b * 0.45 + smoothstep(60.0, 200.0, y) * 0.16 - smoothstep(380.0, 520.0, y) * 0.5));
  vec3 rock = vec3(0.19, 0.18, 0.165) * (0.55 + 0.8 * d) * (0.8 + 0.4 * e); float s = 1.0 - n.y; c = mix(c, rock, smoothstep(0.20, 0.36, s + (d - 0.5) * 0.16 + smoothstep(330.0, 560.0, y) * 0.2));
  float snow = smoothstep(500.0, 640.0, y + (b - 0.5) * 190.0) * smoothstep(0.52, 0.30, s + (e - 0.5) * 0.12); c = mix(c, vec3(0.78, 0.81, 0.85), snow); r = 0.95;
}`;

const LAND_SURFACE = /* glsl */ `
  vec2 p = vWP.xz, uv = (p - uWorldRect.xy) * uWorldRect.zw; vec2 ts = vec2(textureSize(uControl, 0)); vec2 tuv = (uv * (ts - 1.0) + 0.5) / ts;
  vec4 nt = texture2D(uLandN, tuv); vec3 fN; fN.xz = nt.xy * 2.0 - 1.0; fN.y = sqrt(max(0.05, 1.0 - dot(fN.xz, fN.xz)));
  vec4 ctl = texture2D(uControl, tuv); float dist = length(vWP - cameraPosition);
  float n1 = texture2D(uNoise, p * 0.021).r, n2 = texture2D(uNoise, p * 0.13).g;
  int type = int(texelFetch(uControl, ivec2(uv * (ts - 1.0) + 0.5 + (n2 - 0.5) * 1.1), 0).g * 255.0 / 40.0 + 0.5);
#if K_DETAIL > 1
  { vec3 V = normalize(cameraPosition - vWP); bool sand = vWP.y < 2.6; float br = ctl.r + (n2 - 0.5) * 0.25 * step(0.05, ctl.r);
    if (type == 0) p = br > 0.4 ? kDig(uTexC, p, 0.45, sand ? ${LAYER.shore}.0 : (fN.y + (n1 - 0.5) * 0.16 < 0.76 ? ${LAYER.rock}.0 : ${LAYER.dirt}.0), V, uSunDir, sand ? 0.02 : 0.055, dist, kSun) : ctl.b > 0.5 ? kDig(uTexC, p, 0.40, ${LAYER.forest}.0, V, uSunDir, 0.055, dist, kSun) : kDig(uTexC, p, 0.42, ${LAYER.grass}.0, V, uSunDir, 0.045, dist, kSun);
    else if (type == 3) p = kDig(uTexC, p, 0.42, ${LAYER.meadow}.0, V, uSunDir, 0.045, dist, kSun); }
#endif
  KT k; vec2 f = vec2(p.x * 0.99156 + p.y * 0.12963, -p.x * 0.12963 + p.y * 0.99156); float relief = 0.95;
  if (type == 1) { k = kTile(uTexC, uTexN, f * 0.33, ${LAYER.wheat}.0); k.c *= 0.86 + 0.28 * n1; float tr = abs(fract(f.y / 21.0) * 21.0 - 10.5); tr = min(abs(tr - 0.9), 9.0); k.c = mix(vec3(0.115, 0.085, 0.05), k.c, smoothstep(0.18, 0.34, tr)); }
  else if (type == 2) { vec4 a = texture(uTexC, vec3(f * 0.36, ${LAYER.plough}.0)), m = texture(uTexN, vec3(f * 0.36, ${LAYER.plough}.0)); k.c = a.rgb * (0.75 + 0.5 * n1); k.h = a.a; k.n = m.xy * 2.0 - 1.0; k.r = m.z; k.ao = m.w; relief = 1.2; }
  else if (type == 3) { k = kTile(uTexC, uTexN, p * 0.42, ${LAYER.meadow}.0); float st = smoothstep(-0.25, 0.25, sin(f.y * 0.785)); k.c = mix(k.c, vec3(0.205, 0.205, 0.085) * (0.5 + k.h), 0.42) * mix(0.88, 1.10, st) * (0.88 + 0.24 * n1); }
  else if (type == 4) { vec4 a = texture(uTexC, vec3(f * 0.33, ${LAYER.crop}.0)), m = texture(uTexN, vec3(f * 0.33, ${LAYER.crop}.0)); k.c = a.rgb * (0.78 + 0.44 * n1); k.h = a.a; k.n = m.xy * 2.0 - 1.0; k.r = m.z; k.ao = m.w; }
  else {
    k = kGrass(p, 0.0);
    float wd = smoothstep(0.25, 0.75, ctl.b + (n2 - 0.5) * 0.4); if (wd > 0.01) { KT q = kTile(uTexC, uTexN, p * 0.40, ${LAYER.forest}.0); q.c *= 0.8; k = kMix(k, q, kOver(wd, k.h, q.h)); }
    float br = ctl.r + (n2 - 0.5) * 0.25 * step(0.05, ctl.r); if (br > 0.08) { bool sand = vWP.y < 2.6; KT q = kTile(uTexC, uTexN, p * 0.45, sand ? ${LAYER.shore}.0 : (fN.y + (n1 - 0.5) * 0.16 < 0.76 ? ${LAYER.rock}.0 : ${LAYER.dirt}.0)); k = kMix(k, q, kOver(smoothstep(0.10, 0.75, br), k.h, q.h)); }
    if (dist > 260.0) { vec3 c2; float r2; kFar(p, vWP.y, fN, dist, c2, r2); c2 = mix(k.c, c2, 0.75); k.c = mix(k.c, c2, smoothstep(260.0, 900.0, dist) * smoothstep(20.0, 90.0, vWP.y)); }
  }
#if K_DETAIL > 1
  kGrit(k, uTexC, uTexN, p * 0.42, ctl.b > 0.5 ? ${LAYER.forest}.0 : ${LAYER.dirt}.0, dist);
#endif
  float shoreWet = smoothstep(0.9, 0.15, vWP.y - ${LAKE_LEVEL.toFixed(1)}); k.c *= 1.0 - 0.45 * shoreWet; k.r = mix(k.r, 0.35, shoreWet * 0.8);
  vec2 tilt = k.n * relief; float pud = (type == 2 || ctl.r > 0.4) ? kPuddle(p, -0.02) * smoothstep(0.97, 0.995, fN.y) : 0.0; kSoak(k.c, k.r, tilt, p, 0.55, pud, 0.8);
  diffuseColor.rgb = k.c; roughnessFactor = clamp(k.r, 0.04, 1.0); metalnessFactor = 0.0; kAO = mix(k.ao, 1.0, 0.2); kSpecOcc = 0.55;
  normal = normalize((viewMatrix * vec4(normalize(fN + vec3(tilt.x, 0.0, tilt.y)), 0.0)).xyz);
`;

export class Land {
  constructor(terrain) {
    this.t = terrain; const { w, h } = terrain;
    const hm = new THREE.DataTexture(terrain.height, w, h, THREE.RedFormat, THREE.FloatType); hm.needsUpdate = true; G.uHeightMap.value = hm;
    G.uWorldRect.value.set(WORLD.x0, WORLD.z0, 1 / (WORLD.x1 - WORLD.x0), 1 / (WORLD.z1 - WORLD.z0));
    const ctl = new THREE.DataTexture(terrain.control, w, h, THREE.RGBAFormat); ctl.minFilter = ctl.magFilter = THREE.LinearFilter; ctl.needsUpdate = true; G.uControl.value = ctl;
    const nd = new Uint8Array(w * h * 4), H = terrain.height;
    for (let j = 0; j < h; j++) for (let i = 0; i < w; i++) {
      const c = j * w + i, dx = (H[j * w + Math.max(0, i - 1)] - H[j * w + Math.min(w - 1, i + 1)]) / (2 * CELL), dz = (H[Math.max(0, j - 1) * w + i] - H[Math.min(h - 1, j + 1) * w + i]) / (2 * CELL), l = 1 / Math.hypot(dx, 1, dz);
      nd[c * 4] = (dx * l * 0.5 + 0.5) * 255; nd[c * 4 + 1] = (dz * l * 0.5 + 0.5) * 255; nd[c * 4 + 3] = 255;
    }
    const nt = new THREE.DataTexture(nd, w, h, THREE.RGBAFormat); nt.minFilter = THREE.LinearMipmapLinearFilter; nt.magFilter = THREE.LinearFilter; nt.generateMipmaps = true; nt.needsUpdate = true;

    this.eye = { value: new THREE.Vector3() }; this.group = new THREE.Group();
    const uniforms = { uHeightMap: G.uHeightMap, uControl: G.uControl, uLandN: { value: nt }, uEye: this.eye };
    this.mesh = new THREE.Mesh(this.patchGeometry(), makeMaterial({ name: 'land', ssr: false, uniforms, vertexPars: LAND_VERT, vertex: LAND_POS, fragmentPars: `uniform sampler2D uControl, uLandN;\n${GROUND}\n${FAR_GROUND}`, surface: LAND_SURFACE }));
    this.mesh.frustumCulled = false; this.mesh.renderOrder = 20; this.group.add(this.mesh);
    this.iP = this.mesh.geometry.getAttribute('iP');
    // Shadow twin with its own short list: only nearby ground can shade the road.
    const g2 = this.mesh.geometry.clone(); this.iS = new THREE.InstancedBufferAttribute(new Float32Array(64 * 4), 4).setUsage(THREE.DynamicDrawUsage); g2.setAttribute('iP', this.iS);
    this.shadow = castShadow(this.mesh, depthMaterial({ uniforms, vertexPars: LAND_VERT, vertex: `${LAND_POS} transformed.y -= 0.25 + iP.z * 0.12;` }), { geometry: g2, cascades: 14 });
    this.shadow.frustumCulled = false;
    this.frustum = new THREE.Frustum(); this.box = new THREE.Box3(); this.m4 = new THREE.Matrix4();
    this.buildBounds(); this.buildFar(); this.buildWater();
    this.detail = 1;
  }
  patchGeometry() {
    const g = new THREE.InstancedBufferGeometry(), n = Q + 1, p = new Float32Array(n * n * 3), nr = new Float32Array(n * n * 3), idx = [];
    for (let j = 0; j < n; j++) for (let i = 0; i < n; i++) { p.set([i, 0, j], (j * n + i) * 3); nr[(j * n + i) * 3 + 1] = 1; }
    for (let j = 0; j < Q; j++) for (let i = 0; i < Q; i++) { const a = j * n + i; idx.push(a, a + n, a + 1, a + 1, a + n, a + n + 1); }
    g.setAttribute('position', new THREE.BufferAttribute(p, 3)); g.setAttribute('normal', new THREE.BufferAttribute(nr, 3)); g.setIndex(idx);
    g.setAttribute('iP', new THREE.InstancedBufferAttribute(new Float32Array(MAX * 4), 4).setUsage(THREE.DynamicDrawUsage)); g.instanceCount = 0;
    return g;
  }
  /** Height range of every patch at every size, for culling. */
  buildBounds() {
    const { w, h, height } = this.t; this.levels = [];
    for (let l = 0; l < 4; l++) {
      const span = Q << l, nx = Math.ceil((w - 1) / span), nz = Math.ceil((h - 1) / span), lo = new Float32Array(nx * nz).fill(1e9), hi = new Float32Array(nx * nz).fill(-1e9);
      for (let j = 0; j < h; j++) for (let i = 0; i < w; i++) { const y = height[j * w + i], c = Math.min(nz - 1, Math.floor(j / span)) * nx + Math.min(nx - 1, Math.floor(i / span)); if (y < lo[c]) lo[c] = y; if (y > hi[c]) hi[c] = y; }
      this.levels.push({ nx, nz, lo, hi, size: span * CELL });
    }
  }
  update(camera) {
    this.eye.value.copy(camera.position);
    this.m4.multiplyMatrices(camera.projectionMatrix, camera.matrixWorldInverse); this.frustum.setFromProjectionMatrix(this.m4);
    this.n = 0; this.ns = 0;
    const L = this.levels[3]; for (let j = 0; j < L.nz; j++) for (let i = 0; i < L.nx; i++) this.visit(3, i, j, camera.position);
    this.mesh.geometry.instanceCount = this.n; this.iP.clearUpdateRanges(); this.iP.addUpdateRange(0, this.n * 4); this.iP.needsUpdate = true;
    this.shadow.geometry.instanceCount = this.ns; this.iS.needsUpdate = true;
  }
  visit(l, i, j, eye) {
    const L = this.levels[l]; if (i >= L.nx || j >= L.nz) return;
    const S = L.size, x = WORLD.x0 + i * S, z = WORLD.z0 + j * S, c = j * L.nx + i, lo = L.lo[c], hi = L.hi[c];
    const dx = Math.max(x - eye.x, 0, eye.x - x - S), dz = Math.max(z - eye.z, 0, eye.z - z - S), d = Math.sqrt(dx * dx + dz * dz);
    const range = S * 1.75 * this.detail; // a patch of this size is fine beyond half of this
    if (l > 0 && d < range * 0.5 * 1.0) { const a = i * 2, b = j * 2; this.visit(l - 1, a, b, eye); this.visit(l - 1, a + 1, b, eye); this.visit(l - 1, a, b + 1, eye); this.visit(l - 1, a + 1, b + 1, eye); return; }
    if (d < 150 && this.ns < 64) { this.iS.array.set([x, z, S / Q, 1e6], this.ns * 4); this.ns++; }
    this.box.min.set(x, lo - 1, z); this.box.max.set(x + S, hi + 1, z + S);
    if (this.n >= MAX || !this.frustum.intersectsBox(this.box)) return;
    this.iP.array[this.n * 4] = x; this.iP.array[this.n * 4 + 1] = z; this.iP.array[this.n * 4 + 2] = S / Q; this.iP.array[this.n * 4 + 3] = range; this.n++;
  }
  /** Rings of coarse land from just inside the map edge out to nine kilometres. */
  buildFar() {
    const per = [], cx = (WORLD.x0 + WORLD.x1) / 2, cz = (WORLD.z0 + WORLD.z1) / 2, hx = (WORLD.x1 - WORLD.x0) / 2, hz = (WORLD.z1 - WORLD.z0) / 2, n = 200;
    for (let i = 0; i < n; i++) { const a = (i / n) * Math.PI * 2, c = Math.cos(a), s = Math.sin(a), k = 1 / Math.max(Math.abs(c) / hx, Math.abs(s) / hz); per.push([c * k, s * k]); }
    const ms = [0.965, 0.995, 1.03, 1.075, 1.13, 1.2, 1.28, 1.38, 1.5, 1.63, 1.78, 1.95, 2.14, 2.35, 2.6, 2.9, 3.25, 3.65, 4.1, 4.7, 5.4], P = [], I = [];
    ms.forEach((m, r) => per.forEach(([x, z]) => { const X = cx + x * m, Z = cz + z * m; P.push(X, this.t.natural(X, Z) - (r === 0 ? 14 : r === 1 ? 1.2 : 0), Z); }));
    for (let r = 0; r < ms.length - 1; r++) for (let i = 0; i < n; i++) { const a = r * n + i, b = r * n + ((i + 1) % n), c = a + n, d = b + n; I.push(a, b, c, b, d, c); }
    const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute(P, 3)); g.setIndex(I); g.computeVertexNormals();
    this.far = new THREE.Mesh(g, makeMaterial({ name: 'far', fragmentPars: `${GROUND}\n${FAR_GROUND}`, surface: `vec3 c; float r; vec3 fN = normalize(vWN); vec2 p = vWP.xz;
      float a = texture2D(uNoise, p * 0.0033).r - 0.5, b = texture2D(uNoise, p * 0.0033 + 0.37).r - 0.5; fN = normalize(fN + vec3(a, 0.0, b) * 0.9 * smoothstep(60.0, 300.0, vWP.y) + vec3(texture2D(uNoise, p * 0.017).g - 0.5, 0.0, texture2D(uNoise, p * 0.017 + 0.4).g - 0.5) * 0.5);
      kFar(p, vWP.y, fN, 1.0, c, r); diffuseColor.rgb = c; roughnessFactor = r; metalnessFactor = 0.0; kSpecOcc = 0.2; normal = normalize((viewMatrix * vec4(fN, 0.0)).xyz);` }));
    this.far.renderOrder = 30; this.far.frustumCulled = false; this.far.updateMatrixWorld(); this.group.add(this.far);
  }
  buildWater() {
    const g = new THREE.PlaneGeometry(1350, 720, 1, 1); g.rotateX(-Math.PI / 2); g.translate(1200, LAKE_LEVEL, 140);
    this.water = new THREE.Mesh(g, makeMaterial({ name: 'water', ssr: 'lake', transparent: true, uniforms: { uHeightMap: G.uHeightMap }, fragmentPars: `uniform highp sampler2D uHeightMap; uniform vec4 uWindW;\n${GROUND}`.replace('uniform vec4 uWindW;\n', ''),
      surface: /* glsl */ `
      vec2 p = vWP.xz, g = (p - uWorldRect.xy) / ${CELL.toFixed(1)}, gi = floor(g), gf = g - gi; ivec2 c = ivec2(gi);
      float h = mix(mix(texelFetch(uHeightMap, c, 0).r, texelFetch(uHeightMap, c + ivec2(1, 0), 0).r, gf.x), mix(texelFetch(uHeightMap, c + ivec2(0, 1), 0).r, texelFetch(uHeightMap, c + 1, 0).r, gf.x), gf.y);
      float deep = vWP.y - h, dist = length(vWP - cameraPosition); if (deep < 0.0) discard;
      vec2 w = uWind.xy * uTime; vec3 a = texture2D(uRipples, p * 0.021 + w * 0.006).xyz * 2.0 - 1.0, b = texture2D(uRipples, p.yx * 0.067 - w * 0.011).xyz * 2.0 - 1.0, d = texture2D(uRipples, p * 0.23 + w.yx * 0.03).xyz * 2.0 - 1.0;
      float gust = 0.55 + 0.9 * texture2D(uNoise, p * 0.0035 + w * 0.0012).r; vec2 t = (a.xy * 0.45 + b.xy * 0.35 + d.xy * 0.30 * exp(-dist * 0.02)) * (0.075 + 0.05 * uWind.z) * gust; if (uRain > 0.01) t += kRipples(p) * 0.10 * exp(-dist * 0.03);
      vec3 body = mix(vec3(0.050, 0.062, 0.040), vec3(0.008, 0.024, 0.028), 1.0 - exp(-deep * 0.55));
      float foam = smoothstep(0.35, 0.05, deep + (texture2D(uNoise, p * 0.09 + w * 0.01).g - 0.5) * 0.35) * 0.35; body = mix(body, vec3(0.5), foam);
      diffuseColor = vec4(body, smoothstep(0.0, 0.7, deep)); roughnessFactor = mix(0.055, 0.16, smoothstep(60.0, 700.0, dist)) + foam * 0.5; metalnessFactor = 0.0;
      normal = normalize((viewMatrix * vec4(normalize(vec3(t.x, 1.0, t.y)), 0.0)).xyz);` }));
    this.water.renderOrder = 60; this.water.updateMatrixWorld(); this.group.add(this.water);
  }
}
