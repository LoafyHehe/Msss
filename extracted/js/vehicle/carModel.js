// Car visuals: the detailed player car with its cockpit, and instanced traffic.

import * as THREE from 'three';
import { makeMaterial, depthMaterial, G } from '../render/shaders.js';
import { CABIN, castShadow, shadowScene } from '../render/shadows.js';
import { Builder } from '../world/builder.js';
import { SIGN as ATLAS } from '../render/atlas.js';
import { SIGN } from '../world/static.js';
import { Damage } from './damage.js';
import { Stick } from './stick.js';
import { DOOR, DOORS, WIDE, cabin, cut, leaf } from './door.js';
import { clamp, lerp, damp } from '../util.js';

const OPEN = { value: new THREE.Vector2() }, SWING = `${DOOR} uniform vec2 uDoor;`; // how far the player's own front doors stand open, radians
const RIMS = { sedan: 0.1853, sports: 0.1718, suv: 0.1853 }; // middle of the steering wheel's rim, metres from its hub

/** Reads the packed mesh file: JSON header, then vertex and index arrays. */
export class CarLibrary {
  constructor(buffer) {
    const len = new DataView(buffer).getUint32(0, true); this.buf = buffer; this.off = 4 + len;
    const h = JSON.parse(new TextDecoder().decode(new Uint8Array(buffer, 4, len))); this.parts = h.parts; this.meta = h.meta; this.cache = new Map();
    for (const m of Object.values(this.meta)) if (m.wheel) m.wheel[3] = -Math.abs(m.wheel[3]); // the wheel looks up at the driver, not down at his knees
  }
  geometry(name) {
    if (this.cache.has(name)) return this.cache.get(name);
    const p = this.parts[name], o = this.off, g = new THREE.BufferGeometry();
    const src = new Int16Array(this.buf, o + p.p, p.verts * 4), pos = new Float32Array(p.verts * 3), k = p.scale / 32767; for (let i = 0; i < p.verts; i++) { pos[i * 3] = src[i * 4] * k; pos[i * 3 + 1] = src[i * 4 + 1] * k; pos[i * 3 + 2] = src[i * 4 + 2] * k; }
    g.setAttribute('position', new THREE.BufferAttribute(pos, 3));
    g.setAttribute('normal', new THREE.BufferAttribute(new Int8Array(this.buf, o + p.n, p.verts * 4), 4, true)); g.setAttribute('aM', new THREE.BufferAttribute(new Uint8Array(this.buf, o + p.a, p.verts * 4), 4));
    g.setIndex(new THREE.BufferAttribute(p.big ? new Uint32Array(this.buf, o + p.i, p.tris * 3) : new Uint16Array(this.buf, o + p.i, p.tris * 3), 1)); g.computeBoundingSphere(); const [model, part] = name.split('.'), c = DOORS[model] && ['paint', 'trim', 'cab', 'glass', 'mid'].includes(part) ? cut(g, model, part) : g; this.cache.set(name, c); return c;
  }
}

// colour, roughness, metalness per material number (see the car builder)
const TABLE = { 0: [.5, .5, .5, .3, 0], 1: [.008, .009, .010, .04, 0], 2: [.012, .012, .013, .08, 0], 3: [.022, .022, .023, .62, 0], 4: [.018, .018, .018, .86, 0], 5: [.80, .81, .83, .09, 1], 6: [.16, .165, .175, .22, 1], 7: [.50, .51, .53, .24, 1], 8: [.42, .42, .42, .32, 1], 9: [.42, .045, .03, .38, 0], 10: [.6, .6, .6, .06, 0], 11: [.85, .87, .9, .18, 0], 12: [.30, .006, .008, .07, 0], 13: [.62, .20, .012, .10, 0], 14: [.040, .040, .042, .72, 0], 15: [.10, .082, .066, .60, 0], 16: [.36, .345, .32, .92, 0], 17: [.55, .55, .56, .30, 1], 18: [.8, .8, .8, .4, 0], 19: [.003, .003, .003, .95, 0], 20: [.007, .007, .007, .55, 0], 21: [.030, .031, .032, .70, 0] };
const rows = Array.from({ length: 22 }, (_, i) => TABLE[i]);
const PARTS = /* glsl */ `
const vec3 kMC[22] = vec3[22](${rows.map((r) => `vec3(${r[0]}, ${r[1]}, ${r[2]})`.replace(/(\D)\./g, '$10.')).join(', ')});
const vec2 kMR[22] = vec2[22](${rows.map((r) => `vec2(${r[3]}, ${r[4].toFixed(1)})`.replace(/(\D)\./g, '$10.')).join(', ')});
/** Lamp output by light number: head, day strip, tail, brake, left, right, reverse. */
vec3 kLampOut(int l, vec4 a, vec4 b) {
  float n = mix(1.0, 0.30, uNight);
  if (l == 1) return vec3(1.0, 0.95, 0.86) * a.x * 46.0 * n; if (l == 2) return vec3(0.92, 0.96, 1.0) * (0.5 + 0.5 * a.x) * a.y * 13.0 * n; if (l == 3) return vec3(1.0, 0.030, 0.018) * (a.x * 1.7 + a.z * 7.0) * mix(1.0, 0.55, uNight); if (l == 4) return vec3(1.0, 0.028, 0.016) * (a.x * 0.35 + a.z * 13.0) * n;
  if (l == 5) return vec3(1.0, 0.36, 0.02) * b.x * 12.0 * n; if (l == 6) return vec3(1.0, 0.36, 0.02) * b.y * 12.0 * n; if (l == 7) return vec3(1.0, 0.97, 0.9) * b.z * 7.0 * n; return vec3(0.0);
}`;
const MUD = /* glsl */ `
  if (uMud > 0.01) { // thrown up by the wheels: thick low down and behind the arches, spots higher up
    vec2 mu = abs(vON_.y) > 0.75 ? vOP.xz : vec2(vOP.z + vOP.x * 0.6, vOP.y); float a1 = texture2D(uNoise, mu * 0.62).r, a2 = texture2D(uNoise, mu * vec2(2.3, 1.9) + 0.31).g, a3 = texture2D(uNoise, mu * 7.1 + 0.7).r, low = smoothstep(1.15, 0.18, vOP.y), arch = exp(-pow(abs(abs(vOP.z + 0.25) - 1.45) * 1.3, 2.0)) * smoothstep(1.2, 0.5, vOP.y), back = smoothstep(-1.7, -2.3, vOP.z) * 0.35;
    float reach = uMud * (0.30 + 0.62 * low + 0.42 * arch + back), thick = smoothstep(0.0, 0.10, reach - 0.52 - (a1 - 0.5) * 0.9 - (a2 - 0.5) * 0.5), spots = smoothstep(0.0, 0.05, uMud * (0.25 + 0.5 * low) + (a3 - 0.5) * 1.5 + (a1 - 0.5) * 0.6 - 0.62), mu1 = max(thick, spots * 0.9);
    vec3 mc = mix(vec3(0.062, 0.041, 0.025), vec3(0.135, 0.098, 0.064), a2 * (1.0 - 0.7 * uWet)) * (0.7 + 0.6 * a3); diffuseColor.rgb = mix(diffuseColor.rgb, mc, mu1); roughnessFactor = mix(roughnessFactor, mix(0.92, 0.38, uWet), mu1); metalnessFactor *= 1.0 - mu1; kSpecOcc *= 1.0 - 0.85 * mu1; kMudOn = mu1; }`;
const PAINT_FLAKE = /* glsl */ `
vec3 kH3(vec3 p) { p = fract(p * vec3(0.1031, 0.1130, 0.0973)); p += dot(p, p.yxz + 33.33); return fract((p.xxy + p.yxx) * p.zyx); }
float kBead(vec2 p, out vec2 n) { vec2 c = floor(p), f = fract(p) - 0.5, r = kHash2(c); vec2 d = f - (r - 0.5) * 0.6; float s = 0.12 + 0.22 * r.x, l = length(d); n = d / max(s, 0.01) * step(l, s); return smoothstep(s, s * 0.7, l) * step(0.35, r.y); }`;

function paintMaterial(cube) {
  return makeMaterial({
    name: `paint${cube ? 'C' : ''}`, physical: true, cube, clearcoat: 1, clearcoatRoughness: 0.03, uniforms: { uDoor: OPEN, uPaint: { value: new THREE.Color() }, uFlake: { value: 0.6 } },
    vertexPars: `${SWING} attribute vec4 aM; varying vec3 vOP, vON; varying float vA, vDm;`, vertex: 'vOP = transformed; vON = objectNormal; vA = aM.y / 255.0; vDm = aM.w / 255.0; kDoor(transformed, objectNormal, uDoor);', fragmentPars: `varying vec3 vOP, vON; varying float vA, vDm; uniform float uMud; uniform vec3 uPaint; uniform float uFlake;\n${PAINT_FLAKE}`,
    surface: /* glsl */ `
      vec3 V = normalize(cameraPosition - vWP), wN = normalize(vWN); float nv = saturate(dot(V, wN));
      // Metallic flake: tiny tilted mirrors, fading out before they alias.
      float px = length(fwidth(vOP)) * 900.0, fl = uFlake * (1.0 - smoothstep(0.35, 1.3, px)); vec3 r = kH3(floor(vOP * 900.0)) - 0.5; vec3 fN = normalize(wN + r * 0.30 * fl);
      diffuseColor.rgb = uPaint * mix(1.12, 0.78, pow(1.0 - nv, 2.0)); metalnessFactor = 0.42 * uFlake; roughnessFactor = mix(0.42, 0.30, uFlake); diffuseColor.rgb *= 1.0 + fl * (r.x + r.y) * 0.5;
      normal = normalize((viewMatrix * vec4(fN, 0.0)).xyz); vec3 cN = wN; if (uWet > 0.05) { vec2 b, p = abs(vON.y) > 0.6 ? vOP.xz : vec2(vOP.z, vOP.y); vec2 q; float k = kBead(p * 70.0, b) * uWet * (1.0 - smoothstep(0.003, 0.012, length(fwidth(vOP)))); cN = normalize(cN + (abs(vON.y) > 0.6 ? vec3(b.x, 0.0, b.y) : vec3(0.0, b.y, b.x)) * k * 0.5); }
      clearcoatNormal = normalize((viewMatrix * vec4(cN, 0.0)).xyz); kAO = vA; float road = smoothstep(0.75, 0.22, vOP.y); diffuseColor.rgb = mix(diffuseColor.rgb, vec3(0.10, 0.09, 0.078), road * road * 0.14);
      if (vDm > 0.02) { // knocks and scrapes: long scratches first, then patches of primer and bare metal
        vec2 u = abs(vON.y) > 0.7 ? vOP.xz : vec2(vOP.z + vOP.x, vOP.y); float n1 = texture2D(uNoise, u * vec2(0.55, 2.9)).r, n2 = texture2D(uNoise, u * vec2(0.35, 9.0) + 0.37).g, n3 = texture2D(uNoise, u * 1.7 + 0.61).r; float line = smoothstep(0.60, 0.70, n2 + vDm * 0.16) * smoothstep(0.05, 0.35, vDm), chip = smoothstep(0.02, 0.10, vDm * 0.62 - 0.24 + (n1 * 0.6 + n3 * 0.4 - 0.5) * 0.9), bare = smoothstep(0.10, 0.22, vDm * 0.62 - 0.30 + (n1 * 0.6 + n3 * 0.4 - 0.5) * 0.9), hurt = max(line * 0.75, chip);
        diffuseColor.rgb = mix(diffuseColor.rgb, vec3(0.20, 0.20, 0.19), hurt); diffuseColor.rgb = mix(diffuseColor.rgb, vec3(0.30, 0.29, 0.28), bare); metalnessFactor = mix(metalnessFactor * (1.0 - hurt), 0.85, bare); roughnessFactor = mix(roughnessFactor, mix(0.75, 0.42, bare), hurt); kSpecOcc *= 1.0 - 0.55 * hurt;
      }
      float kMudOn = 0.0; ${MUD.replace('vON_', 'vON')}`,
    after: 'if (kMudOn > 0.01) outgoingLight -= (clearcoatSpecularIndirect + clearcoatSpecularDirect) * material.clearcoat * kMudOn * 0.94; if (vDm > 0.02) outgoingLight -= clearcoatSpecularIndirect * material.clearcoat * smoothstep(0.25, 0.9, vDm) * 0.7;',
  });
}
function partsMaterial(name, { cube = false, cabin = false } = {}) {
  return makeMaterial({
    name: `parts${cube ? 'C' : ''}${cabin ? 'I' : ''}`, cube, indoor: true, cabin: cabin ? 'true' : '', uniforms: { uDoor: OPEN, uLA: { value: new THREE.Vector4() }, uLB: { value: new THREE.Vector4() }, uGlowI: { value: 0 }, uLampOk: { value: new THREE.Vector4(1, 1, 1, 1) } }, vertexPars: `${SWING} attribute vec4 aM; varying vec3 vMt; varying vec3 vOP;`, vertex: 'vMt = vec3(aM.x, aM.y / 255.0, aM.z); vOP = transformed; kDoor(transformed, objectNormal, uDoor);',
    fragmentPars: `varying vec3 vMt; varying vec3 vOP; uniform vec4 uLA, uLB, uLampOk; uniform float uGlowI, uMud;\n${PARTS}`,
    surface: /* glsl */ `
      int m = clamp(int(vMt.x + 0.5), 0, 21), l = int(vMt.z + 0.5); diffuseColor.rgb = kMC[m]; roughnessFactor = kMR[m].x; metalnessFactor = kMR[m].y; kAO = ${cabin ? '0.38 + 0.62 * vMt.y' : 'vMt.y'};
      if (m == 20) { vec2 q = vOP.xy * 95.0; q.x += floor(q.y) * 0.5; vec2 f = abs(fract(q) - 0.5); float px = length(fwidth(q)); float w = mix(smoothstep(0.34, 0.46, max(f.x, f.y)), 0.35, smoothstep(0.4, 1.2, px)); diffuseColor.rgb = mix(vec3(0.002), vec3(0.03), w); }
      if (m == 14 || m == 15) { float g = kHash(floor(vOP.xy * 700.0) + floor(vOP.z * 700.0)); diffuseColor.rgb *= 0.88 + 0.24 * g * (1.0 - smoothstep(0.0004, 0.0016, length(fwidth(vOP)))); }
      ${cabin ? 'totalEmissiveRadiance += diffuseColor.rgb * uGlowI;' : 'if (l > 0) totalEmissiveRadiance += kLampOut(l, uLA, uLB) * (m == 5 ? 0.4 : 1.0) * (vOP.z > 0.0 ? (vOP.x > 0.0 ? uLampOk.x : uLampOk.y) : (vOP.x > 0.0 ? uLampOk.z : uLampOk.w));'}
      ${cabin ? '' : `float kMudOn = 0.0; vec3 vON_ = normalize(vWN); ${MUD} totalEmissiveRadiance *= 1.0 - 0.8 * kMudOn;`}`,
  });
}
/** Glass keeps its reflections at full strength while letting the view through. With rain: drops, streaks and the arcs the wipers clear. */
function glassMaterial({ inside = false } = {}) {
  const m = makeMaterial({
    name: `glass${inside ? 'I' : ''}`, cube: !inside, transparent: true, side: inside ? THREE.BackSide : THREE.FrontSide, depthWrite: false, blending: THREE.CustomBlending, blendSrc: THREE.OneFactor, blendDst: THREE.OneMinusSrcAlphaFactor,
    uniforms: { uDoor: OPEN, uTint: { value: 0.40 }, uWipe: { value: new THREE.Vector4() }, uPiv: { value: [new THREE.Vector3(), new THREE.Vector3()] }, uWx: { value: [new THREE.Vector3(), new THREE.Vector3()] }, uWy: { value: [new THREE.Vector3(), new THREE.Vector3()] }, uPrevColor: G.uPrevColor, uPrevScale: G.uPrevScale, uRes: { value: new THREE.Vector2() }, uDrop: { value: 0 }, uSpeedV: { value: 0 } },
    vertexPars: `${SWING} attribute vec4 aM; varying vec3 vOP, vON; varying float vDm;`, vertex: 'vOP = transformed; vON = objectNormal; vDm = aM.w / 255.0; kDoor(transformed, objectNormal, uDoor);',
    fragmentPars: `varying vec3 vOP, vON; varying float vDm; float kCrack(vec2 p) { vec2 c = floor(p), f = fract(p); float a = 9.0, b = 9.0; for (int j = -1; j <= 1; j++) for (int i = -1; i <= 1; i++) { vec2 g = vec2(float(i), float(j)), d = g + kHash2(c + g) - f; float l = dot(d, d); if (l < a) { b = a; a = l; } else if (l < b) b = l; } float e = sqrt(b) - sqrt(a), w = fwidth(e) + 0.004; return 1.0 - smoothstep(w, w * 2.2, e); } uniform float uTint, uDrop, uSpeedV; uniform vec4 uWipe; uniform vec3 uPiv[2], uWx[2], uWy[2]; uniform sampler2D uPrevColor; uniform vec2 uPrevScale, uRes; vec4 kDrops = vec4(0.0);
      vec3 dropLayer(vec2 p, float scale, float t, float wetness) { vec2 q = p * scale, c = floor(q); vec2 r = kHash2(c + scale); float age = fract(t * (0.10 + 0.22 * r.x) + r.y); vec2 d = fract(q) - 0.5 - (r - 0.5) * 0.55; d.y *= 0.82; float s = (0.10 + 0.24 * r.x * r.x) * smoothstep(0.0, 0.12, age) * smoothstep(1.0, 0.75, age) * step(1.0 - wetness, kHash(c + 9.1)), l = length(d); return l < s ? vec3(d / max(s, 1e-3), smoothstep(s, s * 0.8, l)) : vec3(0.0); }`,
    surface: /* glsl */ `
      diffuseColor.rgb = vec3(0.0); roughnessFactor = 0.03; metalnessFactor = 0.0; vec3 wN = normalize(vWN) * ${inside ? '-1.0' : '1.0'}; normal = normalize((viewMatrix * vec4(wN, 0.0)).xyz);
      if (uDrop > 0.01) {
        bool screen = vON.z > 0.3; vec2 p = abs(vON.x) > 0.75 ? vOP.zy : vOP.xy * vec2(1.0, 1.7); float clear = 1.0; if (screen) for (int i = 0; i < 2; i++) { vec3 d = vOP - uPiv[i]; vec2 a = vec2(dot(d, uWx[i]), dot(d, uWy[i])); float rr = length(a), th = atan(a.y, a.x); if (rr > uWipe.z * 0.16 && rr < uWipe.z && th > 0.0 && th < uWipe.y + 0.03) { float x = clamp(th / uWipe.y, 0.0, 1.0), ph = uWipe.x, k = 1.0; float up = x * 0.5, dn = 1.0 - x * 0.5; float since = ph > dn ? ph - dn : ph > up ? ph - up : ph + 1.0 - dn; if (uWipe.w > 0.5) k = clamp(since * 1.5 - 0.05, 0.0, 1.0) * 0.8; clear = min(clear, k); } }
        float slide = uSpeedV * 0.02 * (screen ? 1.0 : 0.4); vec2 q = p + (screen ? vec2(0.0, -uTime * slide * 0.0) : vec2(uTime * slide * 0.0, 0.0)); vec3 a = dropLayer(q, 34.0, uTime, uDrop * 0.9 * clear), b = dropLayer(q + 3.7, 78.0, uTime * 1.6, uDrop * clear), c = dropLayer(q + 9.1, 150.0, uTime * 2.1, uDrop * 0.8 * clear); vec3 s = a.z > 0.0 ? a : b.z > 0.0 ? b : c;
        if (s.z > 0.0) { vec2 uv = gl_FragCoord.xy / uRes; vec2 o = -s.xy * vec2(0.09, 0.13); vec3 bg = texture2D(uPrevColor, clamp(uv + o, 0.0, 1.0) * uPrevScale).rgb; float rim = dot(s.xy, s.xy); kDrops = vec4(bg * (1.0 - 0.55 * rim * rim), s.z * 0.88); }
      }`,
    after: /* glsl */ `
      float fres = 0.04 + 0.96 * pow(1.0 - saturate(abs(dot(geometryNormal, geometryViewDir))), 5.0); float al = ${inside ? 'uTint * 0.12 + fres * 0.5' : 'mix(uTint, 1.0, fres)'}; outgoingLight *= ${inside ? '0.35' : '1.0'}; outgoingLight = mix(outgoingLight, kDrops.rgb, kDrops.a); al = mix(al, 1.0, kDrops.a); if (vDm > 0.10) { vec2 u = abs(vON.x) > 0.75 ? vOP.zy : vOP.xy * vec2(1.0, 1.6); float cr = max(kCrack(u * 9.0), 0.7 * kCrack(u * 27.0 + 3.0) * smoothstep(0.45, 0.8, vDm)) * smoothstep(0.10, 0.45, vDm); outgoingLight = mix(outgoingLight, (irradiance * RECIPROCAL_PI) * 0.8, cr * 0.75); al = mix(al, 0.9, cr * 0.75); } diffuseColor.a = al;`,
  });
  return m;
}

export function plate(z, y, back, k) {
  const b = new Builder(); b.at(0, y, z, back ? Math.PI : 0).paint([1, 1, 1]); b.picture([-0.155, -0.078, 0], [0.155, -0.078, 0], [0.155, 0.078, 0], [-0.155, 0.078, 0], ATLAS[`plate${k}`], SIGN); b.paint([0.03, 0.03, 0.03]); b.quad([-0.165, -0.088, -0.004], [0.165, -0.088, -0.004], [0.165, 0.088, -0.004], [-0.165, 0.088, -0.004], 20); return b.geometry();
}

export class PlayerCar {
  constructor(library, staticMat) {
    this.lib = library; this.root = new THREE.Group(); this.body = new THREE.Group(); this.root.add(this.body); this.staticMat = staticMat;
    this.mPaint = paintMaterial(true); this.mParts = partsMaterial('trim', { cube: true }); this.mWheel = partsMaterial('trim', { cube: true }); this.mCab = partsMaterial('cab', { cabin: true }); this.mGlass = glassMaterial(); this.mInner = glassMaterial({ inside: true }); this.mLining = makeMaterial({ name: 'lining', indoor: true, color: 0x1b1b1c, roughness: 0.92, side: THREE.BackSide, uniforms: { uDoor: OPEN }, vertexPars: SWING, vertex: 'kDoor(transformed, objectNormal, uDoor);' }); this.mLens = glassMaterial(); this.mLens.userData.uniforms.uTint.value = 0.06;
    this.depth = depthMaterial({ side: THREE.DoubleSide }); this.shadows = []; this.q = new THREE.Quaternion(); this.q0 = new THREE.Quaternion(); this.dials = new Dials(); this.stick = new Stick(this.dials.gain); this.damage = new Damage(); this.wipe = 0; this.steerAngle = 0; this.id = null; this.color = '#888';
    const s = new THREE.PlaneGeometry(1, 1); s.rotateX(-Math.PI / 2); this.blob = new THREE.Mesh(s, blobMaterial()); this.blob.renderOrder = 5; this.root.add(this.blob);
  }
  dispose() { for (const s of this.shadows) shadowScene.remove(s); this.shadows = []; for (const c of [...this.body.children]) if (c !== this.blob) this.body.remove(c); if (this.wheels) for (const w of this.wheels) this.root.remove(w.hub); }
  setCar(spec) {
    if (this.id === spec.id) return; this.dispose(); this.id = spec.id; this.spec = spec; const m = (this.meta = this.lib.meta[spec.model]), g = (n) => this.lib.geometry(`${spec.model}.${n}`), mesh = (geo, mat, order = 0) => { const e = new THREE.Mesh(geo, mat); e.renderOrder = order; e.frustumCulled = false; this.body.add(e); return e; };
    this.paint = mesh(g('paint'), this.mPaint, 1); this.trim = mesh(g('trim'), this.mParts, 2); this.cab = mesh(g('cab'), this.mCab, 3); this.lens = mesh(g('lens'), this.mLens, 70); this.glass = mesh(g('glass'), this.mGlass, 71); this.inner = mesh(g('glass'), this.mInner, 72); this.inner.visible = false;
    // The body is a single skin. From the seats its back faces are drawn as dark trim, so there is nothing to see through.
    this.lining = ['paint', 'trim'].map((n) => { const e = mesh(g(n), this.mLining, 4); e.visible = false; return e; });
    this.cabs = [this.cab.geometry, this.stick.fit(spec, this.cab.geometry)]; this.stick.group.visible = false; this.body.add(this.stick.group); this.steer = mesh(g('steer'), this.mCab, 3); this.steer.position.set(m.wheel[0], m.wheel[1], m.wheel[2]); const plates = [mesh(plate(m.plateR[1] - 0.012, m.plateR[0], true, { sedan: 0, sports: 5, suv: 3 }[spec.id]), this.staticMat, 2)]; if (m.plateF) plates.push(mesh(plate(m.plateF[1] + 0.012, m.plateF[0], false, { sedan: 0, sports: 5, suv: 3 }[spec.id]), this.staticMat, 2));
    this.damage.attach([[this.paint, this.lining[0]], [this.trim, this.lining[1]], [this.lens], [this.glass, this.inner], ...plates.map((p) => [p])]);
    // Instruments, centre screen and mirror.
    const quad = ([x, y, z, hw, hh], mat, tilt) => { const p = new THREE.PlaneGeometry(hw * 2, hh * 2); const e = mesh(p, mat, 4); e.position.set(x, y, z); e.rotation.set(tilt, Math.PI, 0, 'YXZ'); return e; };
    this.dialMesh = quad(m.cluster, this.dials.material, 0.18); this.screenMesh = quad([m.screen[0], m.screen[1], m.screen[2] - 0.002, m.screen[3], m.screen[4]], this.dials.screenMaterial, 0); this.mirrorMat ||= new THREE.MeshBasicMaterial({ color: 0x222a30 }); this.mirrorMesh = quad([m.mirror[0], m.mirror[1], m.mirror[2] - 0.002, m.mirror[3], m.mirror[4]], this.mirrorMat, 0);
    const H = DOORS[spec.model].hinge; this.doors = [1, -1].map((sd) => { const pin = new THREE.Group(), leafAt = new THREE.Object3D(); pin.position.set(sd * H[0], 0, H[1]); leafAt.position.set(-sd * H[0], 0, -H[1]); leafAt.frustumCulled = false; pin.add(leafAt); this.body.add(pin); const s = castShadow(leafAt, this.depth, { geometry: (this.lib.geometry(`${spec.model}.paint`).userData[`leaf${sd}`] ||= leaf(this.lib.geometry(`${spec.model}.paint`), sd > 0 ? 1 : 2)), cascades: 7 }); s.frustumCulled = false; s.visible = false; this.shadows.push(s); return { pin, leafAt, s, sd }; });
    this.sideMirrors = [1, -1].map((sd, i) => { const e = mesh(mirrorGlass(sd), this.mirrorMat, 4); this.doors[i].leafAt.add(e); e.position.set(sd * m.door[0], m.door[1], m.door[2]); e.visible = false; return e; }); this.setDoors(0, 0); this.panes(m);
    this.wheels = []; for (let i = 0; i < 4; i++) { const front = i < 2, side = i % 2 === 0 ? 1 : -1, hub = new THREE.Group(), spin = new THREE.Group(), w = new THREE.Mesh(g('wheel'), this.mWheel), b = new THREE.Mesh(g('brake'), this.mWheel); w.renderOrder = b.renderOrder = 2; if (side < 0) { w.rotation.y = Math.PI; b.rotation.y = Math.PI; } spin.add(w); hub.add(spin, b); this.root.add(hub); this.wheels.push({ hub, spin, side, z: front ? m.axF : m.axR, x: side * (front ? spec.trackF : spec.trackR) / 2 }); const sw = castShadow(w, this.depth, { geometry: this.lib.geometry(`${spec.model}.wheel1`), cascades: 7 }); this.shadows.push(sw); }
    this.shadows.push(castShadow(this.trim, this.depth, { geometry: this.lib.geometry(`${spec.model}.lod1`), cascades: 15 })); for (const s of this.shadows) { s.frustumCulled = false; if (!this.doors.some((d) => d.s === s)) s.layers.enable(CABIN); }
    // Wipers: two arms that sweep in the plane of the windscreen.
    this.arms = m.wipers.map((w) => { const a = new THREE.Group(); const x = new THREE.Vector3(...w.rest), y = new THREE.Vector3(...w.up).addScaledVector(x, -x.dot(new THREE.Vector3(...w.up))).normalize(), nn = new THREE.Vector3().crossVectors(x, y); a.matrixAutoUpdate = false; const arm = new THREE.Mesh(armGeometry(w.len), this.mWiper || (this.mWiper = makeMaterial({ name: 'wiper', color: 0x0a0a0b, roughness: 0.55 }))); arm.frustumCulled = false; const g2 = new THREE.Group(); g2.add(arm); a.add(g2); a.matrix.makeBasis(x, y, nn).setPosition(...w.p); this.body.add(a); return { g: g2, x, y, p: new THREE.Vector3(...w.p), len: w.len, flip: nn.z < 0 ? -1 : 1 }; });
    for (const mat of [this.mGlass, this.mInner]) { const u = mat.userData.uniforms; this.arms.forEach((a, i) => { u.uPiv.value[i].copy(a.p); u.uWx.value[i].copy(a.x); u.uWy.value[i].copy(a.y); }); u.uWipe.value.set(0, 1.75, this.arms[0].len, 0); }
    this.half = new THREE.Vector3(spec.width / 2 + 0.25, spec.height / 2 + 0.25, spec.length / 2 + 0.3); this.blob.scale.set(spec.width * 1.28, 1, spec.length * 1.16); this.setColor(this.color);
  }
  /** Swing the front doors: left and right, radians. */
  setDoors(l, r) { OPEN.value.set(l, r); this.ajar = l > 0.002 || r > 0.002; for (const d of this.doors) { const a = d.sd > 0 ? l : r; d.pin.rotation.y = -d.sd * a; d.s.visible = a > 0.03; } }
  /** Where the windows are, so the sun can come in, and the steering wheel, which shades the hands. */
  panes(m) {
    const p = this.lib.geometry(`${this.spec.model}.glass`).attributes.position.array, u = G.uPane.value, W = { y0: 9, y1: -9, z0: 0, z1: 0, x: 0 }, S = { y0: 9, y1: -9, back: 9, lowF: -9, highF: -9, x0: 0, x1: 0 }, D = DOORS[this.spec.model]; for (let i = 0; i < p.length; i += 3) { const x = Math.abs(p[i]), y = p[i + 1], z = p[i + 2]; if (z > 0 && x < 0.3) { if (y < W.y0) { W.y0 = y; W.z0 = z; } if (y > W.y1) { W.y1 = y; W.z1 = z; } } if (x < 0.72 && z > 0.05 && x > W.x && y < D.top && Math.abs(z - lerp(0.9, 0.17, clamp((y - D.belt) / (D.top - D.belt), 0, 1))) < 0.12) W.x = x; if (x > 0.58 && z > D.rear + 0.02 && z < 0.65) { if (y < S.y0) { S.y0 = y; S.x0 = x; } if (y > S.y1) { S.y1 = y; S.x1 = x; } S.back = Math.min(S.back, z); } }
    for (let i = 0; i < p.length; i += 3) { const x = Math.abs(p[i]), y = p[i + 1], z = p[i + 2]; if (x < 0.58 || z < D.rear || z > 0.65) continue; if (y < S.y0 + 0.03) S.lowF = Math.max(S.lowF, z); if (y > S.y1 - 0.02) S.highF = Math.max(S.highF, z); }
    u[0].set(W.y0, W.z0, W.y1, W.z1); u[1].set(S.x0, S.x1, S.y0, S.y1); u[2].set(S.back, S.lowF, S.highF, Math.min(0.7, W.x || 0.62)); this.rim = RIMS[this.spec.model]; const w = m.wheel, t = w[3]; G.uRim.value.set(w[0], w[1], w[2], this.rim); G.uRimUp.value.set(0, -Math.sin(t), -Math.cos(t), 0.0165);
  }
  setColor(hex) { this.color = hex; const u = this.mPaint.userData.uniforms; u.uPaint.value.set(hex); const l = u.uPaint.value.getHSL({}); u.uFlake.value = l.l > 0.75 ? 0.25 : l.s > 0.75 && l.l < 0.3 ? 0.55 : 0.85; }
  /** Place everything for this frame from the interpolated physics state. */
  update(phys, alpha, lights, dt, env) {
    const s = this.spec, r = this.root, p = phys; this.q0.set(p.pqx, p.pqy, p.pqz, p.pqw); this.q.set(p.qx, p.qy, p.qz, p.qw); r.quaternion.copy(this.q0).slerp(this.q, alpha);
    const off = (this.off ||= new THREE.Vector3()).set(0, s.com[0], s.com[1]).applyQuaternion(r.quaternion); r.position.set(lerp(p.px, p.x, alpha) - off.x, lerp(p.py, p.y, alpha) - off.y, lerp(p.pz, p.z, alpha) - off.z);
    for (let i = 0; i < 4; i++) { const w = this.wheels[i], q = p.wheels[i]; w.x_ = damp(w.x_ ?? q.x, q.x, 45, dt); w.hub.position.set(w.x, s.radius + w.x_, w.z); w.hub.rotation.y = q.steer; w.spin.rotation.x = q.angle + q.omega * (alpha - 1) / 120; }
    this.stick.update(dt, p); this.steerAngle = this.grab ?? damp(this.steerAngle, p.delta * 7.5, 18, dt); const m = this.meta; this.steer.rotation.set(m.wheel[3], Math.PI, 0, 'YXZ'); this.steer.rotateZ(this.steerAngle); // the rim faces the driver, so turning left is a positive angle
    const a = this.mParts.userData.uniforms; a.uLA.value.set(lights.head, 1, lights.brake, 0); a.uLB.value.set(lights.left, lights.right, lights.reverse, 0); this.mCab.userData.uniforms.uGlowI.value = 0.012 * env.night; this.damage.flush(); a.uLampOk.value.fromArray(this.damage.lamps); G.uHeadOk.value.set(this.damage.lamps[0], this.damage.lamps[1]);
    r.updateMatrixWorld(); G.uCabInv.value.copy(r.matrixWorld).invert();
    // Rain on the glass and the wipers.
    const rain = env.rain; this.drops = damp(this.drops || 0, rain > 0.05 ? 0.35 + 0.65 * rain : 0, rain > 0.05 ? 0.8 : 0.25, dt); const on = rain > 0.05 || this.wipe > 0; if (on) { this.wipe += dt * (rain > 0.6 ? 0.95 : 0.62); if (this.wipe >= 1) this.wipe = rain > 0.05 ? this.wipe - 1 : 0; }
    const ph = this.wipe, tri = ph < 0.5 ? ph * 2 : 2 - ph * 2, th = (0.5 - 0.5 * Math.cos(tri * Math.PI)) * 1.75; for (const w of this.arms) w.g.rotation.z = th; for (const mat of [this.mGlass, this.mInner]) { const u = mat.userData.uniforms; u.uDrop.value = this.drops; u.uWipe.value.x = Math.acos(1 - 2 * (th / 1.75)) / Math.PI * (ph < 0.5 ? 0.5 : -0.5) + (ph < 0.5 ? 0 : 1); u.uWipe.value.w = on ? 1 : 0; u.uSpeedV.value = p.speed; }
    const h = Math.max(0, r.position.y - (p.wheels[0].py + p.wheels[3].py) / 2); this.blob.position.set(0, 0.018 + (p.wheels[0].contact || p.wheels[3].contact ? 0 : -0.5), 0); this.blob.visible = p.uy > 0.8 && p.airTime < 0.1;
  }
  /** Jump straight to dry or wet glass. */
  settle(rain) { this.drops = rain > 0.05 ? 0.35 + 0.65 * rain : 0; this.wipe = 0; }
  setInside(inside) { this.stick.group.visible = inside; this.cab.geometry = this.cabs[inside ? 1 : 0]; this.inner.visible = inside; for (const l of this.lining) l.visible = inside || this.ajar; for (const s of this.sideMirrors) s.visible = inside; this.glass.visible = !inside; this.lens.visible = !inside; }
}
/** Glass of a door mirror, showing the outer part of the rear view. */
function mirrorGlass(side) {
  const n = 28, p = [0, 0, 0], u = [side > 0 ? 0.37 : 0.63, 0.55], idx = []; for (let i = 0; i <= n; i++) { const a = (i / n) * Math.PI * 2, c = Math.cos(a), s = Math.sin(a), X = Math.sign(c) * Math.abs(c) ** 0.6, Y = Math.sign(s) * Math.abs(s) ** 0.6; p.push(-X * 0.110, Y * 0.054, 0); u.push(u[0] + X * 0.13, u[1] + Y * 0.27); if (i) idx.push(0, i, i + 1); }
  const g = new THREE.BufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute(p, 3)); g.setAttribute('uv', new THREE.Float32BufferAttribute(u, 2)); g.setIndex(idx); g.computeVertexNormals(); return g;
}
function armGeometry(len) { const b = new Builder(); b.box(0, -0.006, 0, len * 0.55, 0.006, 0.010, 20); b.box(len * 0.18, -0.0035, -0.010, len, 0.0035, 0.002, 20); return b.geometry(); }
function blobMaterial() { // soft contact shade, so cars sit on the road even without sun
  return new THREE.ShaderMaterial({ transparent: true, depthWrite: false, polygonOffset: true, polygonOffsetFactor: -3, polygonOffsetUnits: -8, uniforms: {}, vertexShader: 'varying vec2 vP; void main() { vP = position.xz * 2.0; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying vec2 vP; void main() { vec2 q = abs(vP); vec2 d = max(q - vec2(0.62, 0.78), 0.0) / vec2(0.38, 0.22); float a = 1.0 - clamp(length(d), 0.0, 1.0); gl_FragColor = vec4(0.0, 0.0, 0.0, a * a * 0.72); }' });
}

/** Dashboard instruments drawn on a canvas, refreshed a few times a second while you sit inside. */
class Dials {
  constructor() {
    this.c = document.createElement('canvas'); this.c.width = 640; this.c.height = 238; this.x = this.c.getContext('2d'); this.tex = new THREE.CanvasTexture(this.c); this.tex.colorSpace = THREE.SRGBColorSpace; this.tex.generateMipmaps = false; this.tex.minFilter = THREE.LinearFilter;
    this.s = document.createElement('canvas'); this.s.width = 512; this.s.height = 282; this.sx = this.s.getContext('2d'); this.stex = new THREE.CanvasTexture(this.s); this.stex.colorSpace = THREE.SRGBColorSpace; this.stex.generateMipmaps = false; this.stex.minFilter = THREE.LinearFilter;
    this.gain = { value: 1 }; const mk = (t) => new THREE.ShaderMaterial({ uniforms: { t: { value: t }, k: this.gain }, vertexShader: 'varying vec2 u; void main() { u = uv; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying vec2 u; uniform sampler2D t; uniform float k; void main() { gl_FragColor = vec4(texture2D(t, u).rgb * k + 0.002, 1.0); }' }); this.material = mk(this.tex); this.screenMaterial = mk(this.stex); this.t = 0;
  }
  draw(dt, d) {
    this.gain.value = lerp(2.6, 0.26, d.night); this.t += dt; if (this.t < 1 / 24) return; this.t = 0; const x = this.x, W = 640, H = 238; x.fillStyle = '#07090b'; x.fillRect(0, 0, W, H);
    const dial = (cx, val, max, step, big, unit, red) => { const R = 100, cy = 122, a0 = Math.PI * 0.78, a1 = Math.PI * 2.22, an = (v) => a0 + (a1 - a0) * clamp(v / max, 0, 1); x.lineCap = 'butt'; x.strokeStyle = '#262d33'; x.lineWidth = 3; x.beginPath(); x.arc(cx, cy, R, a0, a1); x.stroke(); if (red) { x.strokeStyle = '#c4281c'; x.lineWidth = 6; x.beginPath(); x.arc(cx, cy, R - 4, an(red), a1); x.stroke(); }
      x.font = '600 17px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.textAlign = 'center'; x.textBaseline = 'middle'; for (let v = 0; v <= max + 0.001; v += step) { const a = an(v), c = Math.cos(a), s = Math.sin(a); x.strokeStyle = '#e8edf0'; x.lineWidth = 2.4; x.beginPath(); x.moveTo(cx + c * (R - 13), cy + s * (R - 13)); x.lineTo(cx + c * R, cy + s * R); x.stroke(); x.fillStyle = '#dfe5e8'; x.fillText(String(Math.round(v)), cx + c * (R - 29), cy + s * (R - 29)); const b = an(v + step / 2); if (v + step / 2 < max) { x.strokeStyle = '#7d868c'; x.lineWidth = 1.4; x.beginPath(); x.moveTo(cx + Math.cos(b) * (R - 7), cy + Math.sin(b) * (R - 7)); x.lineTo(cx + Math.cos(b) * R, cy + Math.sin(b) * R); x.stroke(); } }
      const a = an(val); x.strokeStyle = '#ff5a2a'; x.lineWidth = 4; x.lineCap = 'round'; x.beginPath(); x.moveTo(cx + Math.cos(a) * 34, cy + Math.sin(a) * 34); x.lineTo(cx + Math.cos(a) * (R - 8), cy + Math.sin(a) * (R - 8)); x.stroke(); x.fillStyle = '#f4f7f8'; x.font = '700 58px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.fillText(big, cx, cy); x.font = '500 14px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.fillStyle = '#8e989e'; x.fillText(unit, cx, cy + 38); };
    dial(118, d.rpm / 1000, d.maxRpm, 1, d.gear, 'x1000', d.red); dial(522, d.speed, d.maxSpeed, d.maxSpeed > 200 ? 40 : 20, String(Math.round(d.speed)), d.unit, 0);
    x.fillStyle = '#c9d1d5'; x.font = '500 19px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.fillText(d.clock, 320, 62); x.fillText(`${d.trip.toFixed(1)} ${d.tripUnit}`, 320, 178); const icon = (px, on, c, t) => { x.fillStyle = on ? c : '#1b2126'; x.font = '700 15px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.fillText(t, px, 120); }; icon(262, d.left, '#36d05c', '◀'); icon(378, d.right, '#36d05c', '▶'); icon(296, d.abs, '#ffb02e', 'ABS'); icon(344, d.tcs, '#ffb02e', 'TC'); if (d.fuel !== null) { const low = d.fuel < 0.15; x.fillStyle = low ? '#ffb02e' : '#8e989e'; x.fillText('E', 262, 212); x.fillText('F', 378, 212); x.fillStyle = '#1b2126'; x.fillRect(272, 207, 96, 9); x.fillStyle = low ? '#ffb02e' : '#dfe5e8'; x.fillRect(272, 207, 96 * d.fuel, 9); } x.fillStyle = d.head ? '#4aa3ff' : '#1b2126'; x.fillText('LIGHTS', 320, 148); this.tex.needsUpdate = true;
    this.k = (this.k || 0) + 1; if (this.k % 3 === 0 && d.map) { // centre screen: speed and gear on the driver's side, the map beside them
      const y = this.sx, P = 176; y.fillStyle = '#0d1418'; y.fillRect(0, 0, 512, 282); y.save(); y.beginPath(); y.rect(P, 0, 512 - P, 282); y.clip(); y.translate(P, 0); d.map(y, 512 - P, 282); y.restore();
      const F = '"Barlow Semi Condensed", "Arial Narrow", sans-serif', c = P / 2; y.textAlign = 'center'; y.textBaseline = 'middle'; y.fillStyle = '#f4f7f8'; y.font = `700 104px ${F}`; y.fillText(String(Math.round(d.speed)), c, 92); y.fillStyle = '#9aa5ab'; y.font = `600 27px ${F}`; y.fillText(d.unit, c, 154); y.fillStyle = '#f0b323'; y.font = `700 58px ${F}`; y.fillText(d.gear, c, 214);
      y.fillStyle = '#2a343a'; y.fillRect(20, 256, P - 40, 8); y.fillStyle = d.rpm / 1000 > d.red - 0.35 ? '#ff6a52' : '#eef2f3'; y.fillRect(20, 256, (P - 40) * clamp(d.rpm / 1000 / d.maxRpm, 0, 1), 8); this.stex.needsUpdate = true;
    }
  }
}

// ---------------------------------------------------------------- traffic
const TI = `attribute vec4 iA, iB, iC, iD; attribute vec4 aM; ${DOOR}`;
/** Up to two dents per car, each a direction round the body and a depth. Moves vertices inwards, folds the metal and measures the harm done. */
const TDENT = /* glsl */ `float harm = 0.0; for (int e = 0; e < 2; e++) { vec2 dt = e == 0 ? iB.zw : iD.xy; if (dt.y < 0.01) continue; vec2 d = vec2(sin(dt.x), cos(dt.x)); vec3 h = vec3(d * min(0.93 / max(abs(d.x), 0.01), 2.25 / max(abs(d.y), 0.01)), 0.66).xzy, q = (position - h) * vec3(1.0, 0.72, 1.0); float R = 0.62 + dt.y * 1.9, k = 1.0 - dot(q, q) / (R * R); if (k > 0.0) { vec3 in3 = abs(d.x) * 2.25 > abs(d.y) * 0.93 ? vec3(-sign(d.x), 0.0, 0.0) : vec3(0.0, 0.0, -sign(d.y)); float fold = sin(position.x * 17.0 + position.y * 11.0) * sin(position.z * 15.0 + position.y * 19.0), w = k * (0.35 + 0.65 * k) * (0.80 + 0.50 * fold); vec3 g = -3.4 * k * q / (R * R); transformed += in3 * dt.y * w; transformed.y -= dt.y * w * 0.12; objectNormal = normalize(objectNormal - g * dt.y * dot(objectNormal, in3) + vec3(cos(position.y * 23.0), sin(position.z * 19.0), cos(position.x * 21.0)) * 0.45 * k * smoothstep(0.02, 0.15, dt.y)); harm = max(harm, k * smoothstep(0.0, 0.26, dt.y)); } }`;
const TPOS = /* glsl */ `${TDENT} if (iC.a > 31.5) { float kf = floor(iC.a / 32.0 + 0.001), kr = floor(kf / 64.0); kDoor(transformed, objectNormal, vec2(kf - kr * 64.0, mod(kr, 64.0)) * ${(WIDE / 63).toFixed(6)}); } { float cp = cos(iB.x), sp = sin(iB.x), cr = cos(iB.y), sr = sin(iB.y), cy = cos(iA.w), sy = sin(iA.w); vec3 v = transformed, n = objectNormal; v = vec3(v.x * cr - v.y * sr, v.x * sr + v.y * cr, v.z); n = vec3(n.x * cr - n.y * sr, n.x * sr + n.y * cr, n.z); v = vec3(v.x, v.y * cp - v.z * sp, v.y * sp + v.z * cp); n = vec3(n.x, n.y * cp - n.z * sp, n.y * sp + n.z * cp); transformed = vec3(v.x * cy + v.z * sy, v.y, v.z * cy - v.x * sy) + iA.xyz; objectNormal = vec3(n.x * cy + n.z * sy, n.y, n.z * cy - n.x * sy); }`;
export const MODELS = ['sedan', 'hatch', 'suv', 'van', 'sports'];
const NM = 5;

export class TrafficView {
  constructor(library, max) {
    this.lib = library; this.max = max; this.group = new THREE.Group();
    this.mat = makeMaterial({ name: 'traffic', physical: true, clearcoat: 1, clearcoatRoughness: 0.05, vertexPars: `${TI} varying vec4 vC; varying vec3 vMt; varying vec3 vOP; varying float vDm, vMud, vGone;`, vertex: `vC = iC; vMud = iD.z; vGone = iD.w; vMt = vec3(aM.x, aM.y / 255.0, aM.z); vOP = position; ${TPOS} vDm = harm;`,
      fragmentPars: `varying vec4 vC; varying vec3 vMt, vOP; varying float vDm, vMud, vGone;\n${PARTS}`, surface: /* glsl */ `if (kGrain() < vGone) discard;
      int m = clamp(int(vMt.x + 0.5), 0, 21), l = int(vMt.z + 0.5), f = int(vC.a + 0.5) & 31; vec4 la = vec4(float(f & 1), 1.0, float((f >> 1) & 1), 0.0), lb = vec4(float((f >> 2) & 1), float((f >> 3) & 1), 0.0, 0.0); kAO = vMt.y; if (m == 1 && vC.a > 131071.0 && kGrain() < 0.66) discard; // somebody we know is in there
      if (m == 0) { diffuseColor.rgb = vC.rgb * vC.rgb; roughnessFactor = 0.36; metalnessFactor = 0.25; float road = smoothstep(0.75, 0.22, vOP.y); diffuseColor.rgb = mix(diffuseColor.rgb, vec3(0.10, 0.09, 0.078), road * road * 0.22); } else { diffuseColor.rgb = kMC[m]; roughnessFactor = kMR[m].x; metalnessFactor = kMR[m].y; }
      if (vDm > 0.02) { // scratches, then primer and bare metal; crazed glass; dead lamps
        vec2 u = vec2(vOP.z + vOP.x, vOP.y); float n1 = texture2D(uNoise, u * vec2(0.55, 2.9)).r, n2 = texture2D(uNoise, u * vec2(0.35, 9.0) + 0.37).g, n3 = texture2D(uNoise, u * 1.7 + 0.61).r, n = (n1 * 0.6 + n3 * 0.4 - 0.5) * 0.9;
        if (m == 0) { float line = smoothstep(0.58, 0.68, n2 + vDm * 0.16) * smoothstep(0.05, 0.35, vDm), chip = smoothstep(0.02, 0.10, vDm * 0.70 - 0.24 + n), bare = smoothstep(0.10, 0.22, vDm * 0.70 - 0.32 + n), hurt = max(line * 0.75, chip); diffuseColor.rgb = mix(mix(diffuseColor.rgb, vec3(0.17, 0.17, 0.16), hurt), vec3(0.30, 0.29, 0.28), bare); metalnessFactor = mix(metalnessFactor * (1.0 - hurt), 0.85, bare); roughnessFactor = mix(roughnessFactor, 0.55, hurt); kSpecOcc *= 1.0 - 0.5 * hurt; }
        else if (m == 1) { float web = smoothstep(0.035, 0.0, abs(fract(n1 * 7.0 + n3 * 3.0) - 0.5) - 0.02) * smoothstep(0.12, 0.45, vDm); diffuseColor.rgb = mix(diffuseColor.rgb, vec3(0.42, 0.45, 0.46), web * 0.8); roughnessFactor = mix(roughnessFactor, 0.6, web); }
      }
      if (f == 16) { la = vec4(0.0); lb = vec4(0.0); } if (l > 0) { totalEmissiveRadiance += kLampOut(l, la, lb) * (1.0 - smoothstep(0.42, 0.46, vDm)); diffuseColor.rgb *= 1.0 - 0.6 * smoothstep(0.42, 0.46, vDm); } if (m == 3 || m == 4 || m > 18) kSpecOcc = 0.25; float kMudOn = 0.0; vec3 vON_ = normalize(vWN); ${MUD.replaceAll('uMud', 'vMud')} totalEmissiveRadiance *= 1.0 - 0.8 * kMudOn;`, after: 'if (vMt.x > 1.5 && vMt.x < 21.5 && !(vMt.x > 9.5 && vMt.x < 13.5)) outgoingLight -= clearcoatSpecularIndirect * material.clearcoat * 0.85;' });
    this.depth = depthMaterial({ vertexPars: TI, vertex: TPOS, side: THREE.DoubleSide }); const mk = (geo, mat, cap) => { const g = new THREE.InstancedBufferGeometry(); for (const n of ['position', 'normal', 'aM', 'aD']) if (geo.getAttribute(n)) g.setAttribute(n, geo.getAttribute(n)); g.setIndex(geo.index); const ib = new THREE.InstancedInterleavedBuffer(new Float32Array(cap * 16), 16).setUsage(THREE.DynamicDrawUsage); g.setAttribute('iA', new THREE.InterleavedBufferAttribute(ib, 4, 0)); g.setAttribute('iB', new THREE.InterleavedBufferAttribute(ib, 4, 4)); g.setAttribute('iC', new THREE.InterleavedBufferAttribute(ib, 4, 8)); g.setAttribute('iD', new THREE.InterleavedBufferAttribute(ib, 4, 12)); g.instanceCount = 0; const m = new THREE.Mesh(g, mat); m.frustumCulled = false; m.matrixAutoUpdate = false; m.userData = { ib, n: 0, cap }; return m; };
    const geo = (n) => library.geometry(n); this.body = ['mid', 'lod1', 'lod2'].map((l, k) => MODELS.map((m) => mk(geo(`${m}.${l}`), this.mat, k === 0 ? 8 : max))); this.wheel = ['wheel1', 'wheel2'].map((l, k) => MODELS.map((m) => mk(geo(`${m}.${l}`), this.mat, k === 0 ? 160 : max * 4))); this.shadow = MODELS.map((m) => { const s = mk(geo(`${m}.lod2`), this.depth, max); s.layers.mask = 7; s.matrixWorldAutoUpdate = false; shadowScene.add(s); return s; });
    this.rooms = MODELS.map((m) => (DOORS[m] ? mk(cabin(geo(`${m}.cab`), geo(`${m}.steer`), library.meta[m], m), this.mat, 8) : null)); this.roomy = this.rooms.filter(Boolean); // seen through the open doors of others
    for (const l of [...this.body, ...this.wheel, this.roomy]) for (const m of l) { m.renderOrder = 3; this.group.add(m); }
    const bg = new THREE.PlaneGeometry(1, 1); bg.rotateX(-Math.PI / 2); bg.setAttribute('aM', new THREE.BufferAttribute(new Uint8Array(16), 4)); const bm = blobMaterial(); bm.vertexShader = `varying vec2 vP; attribute vec4 iA, iB, iC; void main() { vP = position.xz * 2.0; vec3 v = vec3(position.x * iB.z, 0.02, position.z * iB.w); float c = cos(iA.w), s = sin(iA.w); v.y += v.z * -iB.x; gl_Position = projectionMatrix * viewMatrix * vec4(vec3(v.x * c + v.z * s, v.y, v.z * c - v.x * s) + iA.xyz, 1.0); }`; this.blob = mk(bg, bm, max); this.blob.renderOrder = 6; this.group.add(this.blob);
    // Glow quads on the road ahead of headlights, and flares at the lamps.
    const pg = new THREE.PlaneGeometry(1, 1); pg.rotateX(-Math.PI / 2); pg.setAttribute('aM', new THREE.BufferAttribute(new Uint8Array(16), 4)); this.pool = mk(pg, new THREE.ShaderMaterial({ transparent: true, depthWrite: false, blending: THREE.AdditiveBlending, polygonOffset: true, polygonOffsetFactor: -4, polygonOffsetUnits: -10, uniforms: { uNight: G.uNight, uWet: G.uWet }, vertexShader: 'varying vec2 vP; attribute vec4 iA, iB, iC; void main() { vP = position.xz * 2.0; vec3 v = vec3(position.x * 8.0, 0.05, position.z * 22.0 + 13.2); float c = cos(iA.w), s = sin(iA.w); v.y -= v.z * iB.x; gl_Position = projectionMatrix * viewMatrix * vec4(vec3(v.x * c + v.z * s, v.y, v.z * c - v.x * s) + iA.xyz, 1.0); }', fragmentShader: 'varying vec2 vP; uniform float uNight, uWet; void main() { float z = vP.y * 0.5 + 0.5, w = mix(0.28, 0.95, z), x = vP.x / w; float a = exp(-x * x * 2.4) * smoothstep(0.0, 0.10, z) * exp(-z * 3.1) * smoothstep(1.0, 0.72, z); gl_FragColor = vec4(vec3(1.0, 0.92, 0.78) * a * 0.075 * uNight * (1.0 - 0.5 * uWet), 1.0); }' }), max); this.pool.renderOrder = 65; this.group.add(this.pool);
  }
  begin() { for (const l of [...this.body, ...this.wheel, this.roomy, this.shadow, [this.blob, this.pool]]) for (const m of l) m.userData.n = 0; this.mids = 0; }
  put(m, a, b, c, d2 = 0, e2 = 0, mud = 0, gone = 0) { const u = m.userData; if (u.n >= u.cap) return; const t = u.ib.array, p = u.n++ * 16; t[p] = a[0]; t[p + 1] = a[1]; t[p + 2] = a[2]; t[p + 3] = a[3]; t[p + 4] = b[0]; t[p + 5] = b[1]; t[p + 6] = b[2]; t[p + 7] = b[3]; t[p + 8] = c[0]; t[p + 9] = c[1]; t[p + 10] = c[2]; t[p + 11] = c[3]; t[p + 12] = d2; t[p + 13] = e2; t[p + 14] = mud; t[p + 15] = gone; }
  /** Queue one car. model index, pose, square-root colour, light flags (1 lamps, 2 brake, 4 left, 8 right, 16 all off; from 32 up, how far the front doors stand open). */
  add(k, x, y, z, yaw, pitch, roll, color, flags, spin, steer, dist, head, dentA = 0, dentD = 0, dentB = 0, dentE = 0, mud = 0, gone = 0) {
    const A = (this._a ||= [0, 0, 0, 0]), B = (this._b ||= [0, 0, 0, 0]), C = (this._c ||= [0, 0, 0, 0]), M = this.lib.meta[MODELS[k]]; A[0] = x; A[1] = y; A[2] = z; A[3] = yaw; B[0] = pitch; B[1] = roll; B[2] = dentA; B[3] = dentD; C[0] = color[0]; C[1] = color[1]; C[2] = color[2]; C[3] = flags; let lod = dist < 20 && this.mids < 4 ? 0 : dist < 58 ? 1 : 2; if (flags > 31 && this.rooms[k] && dist < 90) { lod = 0; this.put(this.rooms[k], A, B, C, dentB, dentE, mud, gone); } if (lod === 0) this.mids++; this.put(this.body[lod][k], A, B, C, dentB, dentE, mud, gone); if (dist < 130) this.put(this.shadow[k], A, B, C, dentB, dentE);
    if (dist < 150) { B[2] = M.half * 2.5; B[3] = (M.L[1] - M.L[0]) * 1.14; this.put(this.blob, A, B, C); } if (head && dist < 260) this.put(this.pool, A, B, C);
    if (dist < 260) { const c = Math.cos(yaw), s = Math.sin(yaw), wl = dist < 40 ? 0 : 1; B[2] = B[3] = 0; for (let i = 0; i < 4; i++) { const sd = i & 1 ? -1 : 1, lx = sd * M.track, lz = i < 2 ? M.axF : M.axR, ly = M.R - lz * pitch + lx * roll; A[0] = x + lx * c + lz * s; A[1] = y + ly; A[2] = z - lx * s + lz * c; A[3] = yaw + (sd < 0 ? Math.PI : 0) + (i < 2 ? steer : 0); B[0] = sd < 0 ? -spin : spin; B[1] = 0; this.put(this.wheel[wl][k], A, B, C, 0, 0, mud, gone); } }
  }
  end() { for (const l of [...this.body, ...this.wheel, this.roomy, this.shadow, [this.blob, this.pool]]) for (const m of l) { const u = m.userData; m.geometry.instanceCount = u.n; m.visible = u.n > 0; if (u.n) { u.ib.clearUpdateRanges(); u.ib.addUpdateRange(0, u.n * 16); u.ib.needsUpdate = true; } } }
}
