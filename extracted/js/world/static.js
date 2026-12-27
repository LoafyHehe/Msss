// One material for all fixed scenery: masonry, concrete, metal, signs, and windows with
// rooms behind them. Chunks are culled by the camera and by distance.

import * as THREE from 'three';
import { makeMaterial, depthMaterial } from '../render/shaders.js';
import { castShadow } from '../render/shadows.js';
import { GROUND } from '../render/ground.glsl.js';
import { LAYER } from '../render/textures.js';
import { ChunkSet } from './builder.js';

export const SIGN = 100, SIGNBACK = 150, WINDOW = 200, SHOPWINDOW = 220, LAMP = 300, GLOWSIGN = 310, FOIL = 320, SCREEN = 330;
export const FAR = 400; // added to a layer: only seen from afar, because close by the building stands open (interiors.js)
export const openTo = { value: new THREE.Vector2(-9, 0) }; // metres from the eye up to which buildings stand open
const TILE = { concrete: [3, 3], cement: [3, 3], brick: [1.8, 1.8], brick_buff: [1.8, 1.8], stone: [2.4, 2.4], stucco: [3, 3], siding: [2, 1.6], shingle: [3.2, -3.2], seam: [2.6, 2.6], metal: [2, 2], plain: [2.5, 2.5], planks: [1.2, 0.9], bark: [1, 1], hedge: [1.7, 1.7], pavers: [1.6, 1.2], gravel: [2, 2], grass: [2.4, 2.4], rock: [4, 4], dirt: [2.4, 2.4], wheat: [2, 2] };
const scales = Object.keys(LAYER).map((k) => { const t = TILE[k] || [2, 2]; return `vec2(${(1 / t[0]).toFixed(4)}, ${(1 / t[1]).toFixed(4)})`; });
const METAL = [LAYER.metal];
const RELIEF = { brick: 0.014, brick_buff: 0.014, stone: 0.035, pavers: 0.010, shingle: 0.018, siding: 0.012, hedge: 0.09, planks: 0.010, concrete: 0.006, gravel: 0.04, grass: 0.04 }; // metres

/** `near`, `far`: metres over which it fades out. */
export function staticMaterial(near, far) {
  return makeMaterial({
    name: 'static', ssr: false, fade: { value: new THREE.Vector2(near, far) }, uniforms: { uOpenTo: openTo },
    vertexPars: 'attribute vec4 aTint; attribute float aLayer; varying vec2 vU; varying vec4 vTint; flat varying float vLayer;',
    vertex: 'vU = uv; vTint = vec4(aTint.rgb * aTint.rgb, aTint.a * aTint.a); vLayer = aLayer;',
    fragmentPars: /* glsl */ `varying vec2 vU; varying vec4 vTint; flat varying float vLayer; uniform vec2 uOpenTo; uniform sampler2D uSigns;\n${GROUND}
const vec2 kScale[${scales.length}] = vec2[${scales.length}](${scales.join(', ')});
const float kDepth[${scales.length}] = float[${scales.length}](${Object.keys(LAYER).map((k) => (RELIEF[k] || 0).toFixed(4)).join(', ')});
mat3 kFrame(vec3 n, vec2 u) { vec3 a = dFdx(vWP), b = dFdy(vWP); vec2 s = dFdx(u), t = dFdy(u); vec3 p = cross(b, n), q = cross(n, a), T = p * s.x + q * t.x, B = p * s.y + q * t.y; float k = inversesqrt(max(max(dot(T, T), dot(B, B)), 1e-12)); return mat3(T * k, B * k, n); }
/** A cheap room behind the glass: ray against an imaginary box, with furniture, curtains and a lamp. */
vec3 kRoom(vec2 u, vec3 v, float seed, bool shop, out float lit) {
  vec3 size = shop ? vec3(5.0, 3.1, 6.0) : vec3(3.6, 2.7, 3.8); vec2 cell = floor(u / size.xy); vec3 o = vec3(fract(u / size.xy) * size.xy, 0.0); vec2 id = cell + seed * 97.0;
  vec3 inv = 1.0 / (abs(v) + 1e-4) * sign(v), t1 = (vec3(0.0, 0.0, 0.0) - o) * inv, t2 = (size - o) * inv, tm = max(t1, t2); float t = min(tm.x, min(tm.y, tm.z)); vec3 h = o + v * t;
  float r = kHash(id + 1.3), r2 = kHash(id + 7.7); vec3 wall = mix(vec3(0.62, 0.56, 0.47), mix(vec3(0.42, 0.50, 0.52), vec3(0.60, 0.42, 0.34), r2), r * 0.7), c = wall;
  bool yy = tm.y <= tm.x && tm.y <= tm.z, zz = !yy && tm.z <= tm.x; if (yy) c = v.y > 0.0 ? vec3(0.50, 0.48, 0.45) : vec3(0.24, 0.16, 0.10); else if (zz) { vec2 w = h.xy / size.xy; c = wall * (0.8 + 0.2 * step(0.12, w.y)); if (shop) { vec2 s = vec2(w.x * 17.0, w.y * 7.5), g = floor(s), q = fract(s); float tall = 0.45 + 0.45 * kHash(g + id + 2.0), item = step(q.y, tall) * step(0.08, q.x) * step(0.12, kHash(g * 1.3 + id)); vec3 goods = mix(vec3(0.42, 0.33, 0.24), vec3(kHash(g + id), kHash(g + id + 3.0), kHash(g + id + 5.0)), 0.26); c = mix(wall * 0.55, goods * 0.8, item * step(w.y, 0.76)); c = mix(c, vec3(0.16, 0.11, 0.07), step(0.93, q.y) * step(w.y, 0.76)); } else { vec2 q = abs(w - vec2(0.3 + 0.4 * r, 0.6)); if (q.x < 0.12 && q.y < 0.14) c = mix(vec3(0.14, 0.2, 0.22), vec3(0.5, 0.35, 0.2), r2); if (w.y < 0.32 && abs(w.x - 0.55) < 0.32) c = vec3(0.16, 0.12, 0.10) + 0.1 * r2; } } else { c = wall * 0.85; if (shop && h.y < 1.6) c = vec3(0.30, 0.22, 0.15) * (0.6 + 0.8 * kHash(floor(h.yz * 3.0) + id)); }
  lit = shop ? step(0.16, r) : step(0.46, kHash(id * 1.7 + 0.4)); vec3 lampC = shop ? vec3(1.0, 0.86, 0.66) : mix(vec3(1.0, 0.66, 0.34), vec3(1.0, 0.84, 0.64), r2);
  vec3 lp = vec3(size.x * 0.5, size.y - 0.35, size.z * 0.5) - h; float glow = 1.6 / (1.0 + dot(lp, lp) * 0.45); vec3 col = c * lampC * glow;
  if (!shop && r2 > 0.45) { float s = min(o.x, size.x - o.x); float cur = smoothstep(0.75, 0.55, s) ; col = mix(col, vec3(0.62, 0.52, 0.40) * lampC * 0.55 * (0.85 + 0.15 * sin(o.x * 34.0)), cur * 0.85); }
  return col;
}`,
    surface: /* glsl */ `
  float kL = vLayer; if (kL > 399.0) { kL -= 400.0; if (kGrain() > (distance(vWP, cameraPosition) - uOpenTo.x + 3.0) / 3.0) discard; } // panes and doors that give way to the real room
  vec3 fN = normalize(vWN); vec2 p = vWP.xz; kAO = vTint.a; float up = smoothstep(0.35, 0.9, fN.y), macro = texture2D(uNoise, vec2(p.x + p.y, vWP.y * 1.3) * 0.031).r;
  if (kL < 99.0) {
    int L = int(kL + 0.5); vec2 u = vU * kScale[L];
#if K_DETAIL > 1
    float far = length(vWP - cameraPosition), dep = kDepth[L]; if (dep > 0.0 && far < 22.0) { mat3 F = kFrame(fN, u); vec3 V = normalize(cameraPosition - vWP); vec2 v = vec2(dot(V, normalize(F[0] + 1e-6)), dot(V, normalize(F[1] + 1e-6))) / max(dot(V, fN), 0.25) * dep * (1.0 - smoothstep(12.0, 22.0, far)) * abs(kScale[L]); vec2 d0 = u; float t = 0.0, hh = textureLod(uTexC, vec3(u, kL), 0.0).a, st = 1.0 / 14.0, lod = max(0.0, log2(length(fwidth(u)) * float(textureSize(uTexC, 0).x)) - 0.5); for (int i = 0; i < 14; i++) { if (1.0 - t <= hh) break; t += st; hh = textureLod(uTexC, vec3(d0 - v * t, kL), lod).a; } u = d0 - v * t; }
#endif
    vec4 a = texture(uTexC, vec3(u, kL)), m = texture(uTexN, vec3(u, kL)); vec2 n = m.xy * 2.0 - 1.0;
    vec3 c = a.rgb * vTint.rgb * (0.86 + 0.28 * macro); float r = m.z; kAO *= m.w;
    if (up > 0.02) { vec2 z = vec2(0.0); float pud = L == ${LAYER.concrete} ? kPuddle(p, 0.0) * step(0.97, fN.y) : 0.0; kSoak(c, r, n, p, 0.55, pud, 0.35 + 0.65 * up); } else { float w = uWet * 0.55; c *= 1.0 - 0.28 * w; r *= 1.0 - 0.28 * w; }
    diffuseColor.rgb = c; roughnessFactor = clamp(r, 0.05, 1.0); metalnessFactor = L == ${METAL[0]} ? 0.75 : 0.0;
    vec3 N = normalize(kFrame(fN, u) * vec3(n, 1.0)); normal = normalize((viewMatrix * vec4(N, 0.0)).xyz);
  } else if (kL < 199.0) {
    vec4 t = texture2D(uSigns, vU); if (t.a < 0.5) discard; bool back = kL > 140.0; diffuseColor.rgb = back ? vTint.rgb : t.rgb * vTint.rgb; roughnessFactor = 0.42; metalnessFactor = 0.0;
    if (!back && uHeadCol.x > 0.001) { vec3 L = vWP - uHeadPos[0]; float d2 = dot(L, L), f, b = kBeam(L / sqrt(d2), f); totalEmissiveRadiance += diffuseColor.rgb * uHeadCol * (b * 1.7 + 0.006) / d2 * step(0.2, f) * abs(dot(fN, L / sqrt(d2))); } // retroreflective film
  } else if (kL < 299.0) {
    bool shop = kL >= 219.5; float seed = fract(kL) + floor(kL) * 0.13; vec3 V = normalize(vWP - cameraPosition), T = normalize(cross(vec3(0.0, 1.0, 0.0), fN)); vec3 v = vec3(dot(V, T), V.y, -dot(V, fN)); float lit;
    vec3 room = kRoom(vU, v, seed, shop, lit); float F = 0.04 + 0.96 * pow(1.0 - clamp(-dot(V, fN), 0.0, 1.0), 5.0);
    float dayL = 0.10 + 0.05 * dot(uSunCol, vec3(0.06)); float e = mix(dayL * 0.55 * (1.0 + lit * (shop ? 1.6 : 0.2)), lit * (shop ? 0.42 : 0.26) + 0.003, uNight);
    totalEmissiveRadiance += room * e * (1.0 - F);  diffuseColor.rgb = vec3(0.92, 0.96, 1.0); roughnessFactor = 0.035; metalnessFactor = 0.13; kSpecOcc = 1.0; kAO = 1.0;
    vec2 w = vec2(kHash(floor(vU * 0.7) + seed), kHash(floor(vU * 0.7) + seed + 4.0)) - 0.5; normal = normalize((viewMatrix * vec4(normalize(fN + (T * w.x + vec3(0.0, w.y, 0.0)) * 0.018), 0.0)).xyz);
  } else if (kL < 309.0) { diffuseColor.rgb = vTint.rgb * 0.6; roughnessFactor = 0.3; metalnessFactor = 0.0; totalEmissiveRadiance += vTint.rgb * uLampOn * 9.0; }
  else if (kL < 319.0) { vec4 t = texture2D(uSigns, vU); if (t.a < 0.5) discard; diffuseColor.rgb = t.rgb * vTint.rgb * 0.7; roughnessFactor = 0.3; metalnessFactor = 0.0; totalEmissiveRadiance += t.rgb * vTint.rgb * mix(0.10, 0.85, uNight); }
  else { diffuseColor.rgb = vTint.rgb; roughnessFactor = 0.22; metalnessFactor = 1.0; }`,
    after: 'if (kL > 199.0 && kL < 299.0) outgoingLight -= totalDiffuse;', // panes reflect, they do not scatter
  });
}

/** Rooms you can walk into. No sun, no street lamps: the light of lamps (x) and of windows (y) was worked out per corner when the room was built. */
export function roomMaterial() {
  return makeMaterial({
    name: 'room', ssr: false, lights: false,
    vertexPars: 'attribute vec4 aTint; attribute float aLayer; attribute vec4 aRoom; varying vec2 vU; varying vec4 vTint; varying vec3 vRoom; flat varying float vLayer;',
    vertex: 'vU = uv; vTint = vec4(aTint.rgb * aTint.rgb, aTint.a * aTint.a); vLayer = aLayer; vRoom = aRoom.xyz * aRoom.xyz * 2.0;',
    fragmentPars: /* glsl */ `varying vec2 vU; varying vec4 vTint; varying vec3 vRoom; flat varying float vLayer; uniform sampler2D uSigns; uniform highp sampler2DArray uTexC, uTexN;
const vec2 kScale[${scales.length}] = vec2[${scales.length}](${scales.join(', ')});
mat3 kFrame(vec3 n, vec2 u) { vec3 a = dFdx(vWP), b = dFdy(vWP); vec2 s = dFdx(u), t = dFdy(u); vec3 p = cross(b, n), q = cross(n, a), T = p * s.x + q * t.x, B = p * s.y + q * t.y; float k = inversesqrt(max(max(dot(T, T), dot(B, B)), 1e-12)); return mat3(T * k, B * k, n); }`,
    surface: /* glsl */ `
  vec3 fN = normalize(vWN); kAO = vTint.a; float own = 0.0, bump = 1.0; vec3 glow = vTint.rgb; metalnessFactor = 0.0;
  if (vLayer < 99.0) {
    int L = int(vLayer + 0.5); vec2 u = vU * kScale[L]; vec4 a = texture(uTexC, vec3(u, vLayer)), m = texture(uTexN, vec3(u, vLayer)); diffuseColor.rgb = a.rgb * vTint.rgb; roughnessFactor = clamp(m.z, 0.12, 1.0); metalnessFactor = L == ${METAL[0]} ? 0.6 : 0.0; kAO *= m.w;
    vec3 N = normalize(kFrame(fN, u) * vec3(m.xy * 2.0 - 1.0, 1.0)); normal = normalize((viewMatrix * vec4(N, 0.0)).xyz); bump = 1.0 + 0.8 * dot(N - fN, vec3(0.45, 0.75, 0.35));
  } else if (vLayer < 199.0) { vec4 t = texture2D(uSigns, vU); if (t.a < 0.5) discard; diffuseColor.rgb = t.rgb * vTint.rgb; roughnessFactor = 0.5; }
  else if (vLayer < 309.0) { diffuseColor.rgb = vTint.rgb * 0.5; own = 1.0; roughnessFactor = 0.4; }
  else if (vLayer < 319.0) { vec4 t = texture2D(uSigns, vU); if (t.a < 0.5) discard; diffuseColor.rgb = glow = t.rgb * vTint.rgb; own = 0.3; roughnessFactor = 0.4; }
  else { diffuseColor.rgb = vTint.rgb; own = 0.45; roughnessFactor = 0.12; }
  vec3 sky = kSky(normalize(vec3(fN.x, 0.35, fN.z))); float k = mix(1.3, 0.34, uNight);
  totalEmissiveRadiance += diffuseColor.rgb * kAO * bump * (vRoom.x * vec3(1.0, 0.86, 0.68) * k + vRoom.y * sky * 1.5) + glow * own * k * 2.2;
  kAO *= 0.10 + 0.25 * vRoom.y;`,
  });
}

export class StaticScene {
  constructor(sets) {
    this.group = new THREE.Group(); this.items = [];
    const mats = { base: staticMaterial(1600, 1800), detail: staticMaterial(110, 190) }, depth = depthMaterial({ side: THREE.DoubleSide });
    for (const set of sets) for (const c of set.map.values()) for (const kind of ['base', 'detail']) {
      const b = c[kind]; if (b.empty) continue;
      const g = b.geometry(), m = new THREE.Mesh(g, mats[kind]); m.matrixAutoUpdate = false; m.updateMatrixWorld(); this.group.add(m);
      const s = castShadow(m, depth, { cascades: kind === 'base' ? 15 : 3 });
      this.items.push({ mesh: m, shadow: s, kind, c: g.boundingSphere.center, r: g.boundingSphere.radius }); c[kind] = null;
    }
    this.mats = mats; this.setFar(1800, 190);
  }
  setFar(base, detail) { this.baseFar = base; this.detailFar = detail; this.mats.base.fade.value.set(base * 0.86, base); this.mats.detail.fade.value.set(detail * 0.58, detail); }
  update(eye, shadowFar) {
    for (const it of this.items) {
      const d = Math.hypot(it.c.x - eye.x, it.c.z - eye.z) - it.r;
      it.mesh.visible = d < (it.kind === 'base' ? this.baseFar : this.detailFar);
      it.shadow.visible = d < (it.kind === 'base' ? shadowFar : 60);
    }
  }
}
export { ChunkSet, LAYER };

/** Window glass of the rooms people can enter: clear seen straight on, a reflection of the sky at a low angle. */
export function paneMaterial() {
  return makeMaterial({ name: 'pane', ssr: false, lights: false, transparent: true, depthWrite: false, side: THREE.DoubleSide, surface: /* glsl */ `
  vec3 gV = normalize(cameraPosition - vWP), gN = normalize(vWN); float gC = abs(dot(gV, gN)), gF = 0.05 + 0.95 * pow(1.0 - gC, 4.0); vec3 gR = reflect(-gV, dot(gV, gN) < 0.0 ? -gN : gN); gR.y = abs(gR.y) + 0.02;
  metalnessFactor = 0.0; roughnessFactor = 1.0; diffuseColor = vec4(0.0, 0.0, 0.0, clamp(gF, 0.0, 0.75)); totalEmissiveRadiance = kSky(normalize(gR)) * 0.8; kAO = 0.0;` });
}
