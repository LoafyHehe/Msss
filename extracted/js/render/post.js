// Everything between the lit scene and the screen: ambient occlusion, bloom, motion blur,
// exposure, tone mapping, anti-aliasing and dynamic resolution. All targets are allocated
// once at full size; dynamic resolution only shrinks the part that is used.

import * as THREE from 'three';
import { SMAAPass } from 'three/addons/postprocessing/SMAAPass.js';
import { FXAAShader } from 'three/addons/shaders/FXAAShader.js';
import { draw, passMaterial, target, VERT } from './pass.js';
import { COMMON, G, SAFE } from './shaders.js';

const V = 'varying vec2 vUv;\n';
const DEPTH = `${V} uniform sampler2D tDepth; uniform vec2 uScale, uTexel; uniform vec2 uNF;
float lin(float d) { float z = d * 2.0 - 1.0; return 2.0 * uNF.x * uNF.y / (uNF.y + uNF.x - z * (uNF.y - uNF.x)); }
void main() { vec2 uv = vUv * uScale, o = uTexel * 0.5;
  gl_FragColor = vec4(lin(texture2D(tDepth, uv - o).r), 0.0, 0.0, 1.0); }`;
const AO = `${V} uniform sampler2D tZ; uniform vec2 uScale, uTexel, uProj; uniform float uRadius, uStrength, uFrame; uniform int uDirs, uSteps; uniform vec4 uSunV;
// Each half-size texel holds the depth of one exact full-size pixel; rebuild the position of that pixel.
vec3 pos(vec2 uv) { vec2 sz = uScale / uTexel, i = floor(uv * sz); float z = texelFetch(tZ, ivec2(i), 0).r; return vec3(((i + 0.25) / sz * 2.0 - 1.0) * uProj * z, -z); }
void main() {
  vec3 P = pos(vUv); if (-P.z > 130.0) { gl_FragColor = vec4(1.0); return; }
  vec2 t = uTexel / uScale; vec3 r = pos(vUv + vec2(t.x, 0.0)) - P, l = P - pos(vUv - vec2(t.x, 0.0)), u = pos(vUv + vec2(0.0, t.y)) - P, d = P - pos(vUv - vec2(0.0, t.y));
  vec3 N = normalize(cross(abs(r.z) < abs(l.z) ? r : l, abs(u.z) < abs(d.z) ? u : d)), Vv = normalize(-P);
  float rnd = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))), rad = uRadius * (1.0 + -P.z * 0.018), occ = 0.0;
  vec2 k = rad / (uProj * -P.z) * 0.5; k = min(k, vec2(0.18));
  for (int i = 0; i < 4; i++) { if (i >= uDirs) break;
    float a = (float(i) + rnd) * 3.14159265 / float(uDirs); vec2 dir = vec2(cos(a), sin(a)); float h0 = -1.0, h1 = -1.0;
    for (int j = 0; j < 6; j++) { if (j >= uSteps) break;
      float s = (float(j) + fract(rnd * 7.0 + 0.3)) / float(uSteps); s = s * s + 0.02; vec2 o = dir * max(k * s, t * (1.0 + float(j))); // never closer than the next pixel: a sample of the pixel itself has no direction
      vec3 A = pos(vUv + o) - P, B = pos(vUv - o) - P; float la = length(A), lb = length(B);
      h0 = max(h0, mix(-1.0, dot(A, Vv) / max(la, 1e-4) - 0.03, clamp(1.6 - 1.6 * la / rad, 0.0, 1.0))); h1 = max(h1, mix(-1.0, dot(B, Vv) / max(lb, 1e-4) - 0.03, clamp(1.6 - 1.6 * lb / rad, 0.0, 1.0)));
    }
    vec3 D = vec3(dir, 0.0), ax = normalize(cross(D, Vv)), T = cross(Vv, ax), pn = N - ax * dot(N, ax); float w = length(pn), g = atan(dot(pn, T), dot(pn, Vv));
    float a0 = min(acos(clamp(h0, -1.0, 1.0)), g + 1.5707963), a1 = max(-acos(clamp(h1, -1.0, 1.0)), g - 1.5707963);
    occ += w * 0.25 * ((-cos(2.0 * a0 - g) + cos(g) + 2.0 * a0 * sin(g)) + (-cos(2.0 * a1 - g) + cos(g) + 2.0 * a1 * sin(g)));
  }
  float ao = clamp(occ / float(uDirs), 0.0, 1.0); ao = pow(ao, uStrength); float px = k.x / t.x; // reach in pixels: too few of them say nothing
  if (uSunV.w > 0.0 && -P.z < 40.0) { // short march towards the sun, for shade too small for the shadow map
    float reach = 0.10 + 0.022 * -P.z, hit = 0.0; for (int i = 0; i < 12; i++) { vec3 q = P + N * 0.006 * (1.0 - P.z * 0.1) + uSunV.xyz * reach * (float(i) + rnd + 0.15) / 12.0; vec2 s = q.xy / (-q.z * uProj) * 0.5 + 0.5; if (s.x < 0.0 || s.y < 0.0 || s.x > 1.0 || s.y > 1.0) break; float dz = -q.z - texelFetch(tZ, ivec2(s * uScale / uTexel), 0).r; if (dz > 0.004 - P.z * 0.0012 && dz < reach * 0.9) { hit = 1.0; break; } }
    ao *= 1.0 - 0.55 * hit * uSunV.w * smoothstep(40.0, 24.0, -P.z); }
  gl_FragColor = vec4(mix(ao, 1.0, max(smoothstep(45.0, 110.0, -P.z), smoothstep(7.0, 3.0, px))));
}`;
const BLUR = `${V} uniform sampler2D tA, tZ; uniform vec2 uScale, uDir;
void main() { vec2 uv = vUv * uScale; float z = texture2D(tZ, uv).r, w = 0.0; vec2 s = vec2(0.0);
  for (int i = -3; i <= 3; i++) { vec2 q = uv + uDir * float(i); float dz = abs(texture2D(tZ, q).r - z) / (0.03 * z + 0.02), k = exp(-float(i * i) * 0.13 - dz * dz); s += texture2D(tA, q).rg * k; w += k; }
  gl_FragColor = vec4(s / w, 0.0, 1.0); }`;
/** Sunlight and headlight beams made visible by the air: march each view ray through the shadow map. */
const RAYS = `${V} precision highp sampler2DShadow;\n#define K_SHADOW_Q 0\n${COMMON}
uniform sampler2D tZ; uniform vec2 uScale, uTexel, uProj; uniform mat4 uCamW; uniform vec3 uEye; uniform float uAir;
float lit(vec3 wp) { int n = int(uShadowInfo.x); for (int i = 0; i < 4; i++) { if (i >= n) break; vec3 p = (uShadowMat[i] * vec4(wp, 1.0)).xyz; vec2 e = min(p.xy, 1.0 - p.xy); if (min(e.x, e.y) < 0.002 || p.z > 1.0) continue; return texture(uShadowMap, vec3((vec2(float(i & 1), float(i >> 1)) + p.xy) * uShadowInfo.w, p.z)); } return 1.0; }
void main() {
  float z = texture2D(tZ, vUv * uScale).r; vec3 v = vec3((vUv * 2.0 - 1.0) * uProj, -1.0); float len = length(v), far = min(z * len, 170.0); vec3 d = normalize((uCamW * vec4(v, 0.0)).xyz);
  float rnd = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))), sun = 0.0, lamp = 0.0, prev = 0.0; const int N = 26;
  float mu = dot(d, uSunDir), g = 0.72, phase = 0.0796 * (0.30 + 0.70 * (1.0 - g * g) / pow(1.0 + g * g - 2.0 * g * mu, 1.5));
  for (int i = 0; i < N; i++) {
    float t = (float(i) + rnd) / float(N); t = far * t * (0.35 + 0.65 * t); float dt = t - prev; prev = t; vec3 p = uEye + d * t; float air = uAir * exp(-max(p.y - uFog.z, 0.0) * 0.018) + uFog.x * exp(-uFog.y * max(p.y - uFog.z, 0.0)), T = exp(-t * uFog.x);
    if (uShadowInfo.z > 0.5) sun += lit(p) * air * dt * T;
    if (uHeadCol.x > 0.001) for (int k = 0; k < 2; k++) { vec3 L = p - uHeadPos[k]; float d2 = dot(L, L), f, b = kBeam(L / sqrt(max(d2, 1e-3)), f); lamp += uHeadOk[k] * b / max(d2, 3.0) * (air + uRain * 0.0012) * dt * T; }
  }
  gl_FragColor = vec4(sun * phase, lamp * 0.09, 0.0, 1.0); if (kBad(gl_FragColor.rgb)) gl_FragColor = vec4(0.0);
}`;
const DOWN = `${V}${SAFE} uniform sampler2D tC; uniform vec2 uScale, uTexel, uMax; uniform float uFirst;
vec3 S(vec2 o) { return texture2D(tC, min(vUv * uScale + o * uTexel, uMax)).rgb; }
float k(vec3 c) { return 1.0 / (1.0 + max(c.r, max(c.g, c.b)) * 0.25); }
void main() {
  vec3 a = S(vec2(-1.0, -1.0)), b = S(vec2(1.0, -1.0)), c = S(vec2(-1.0, 1.0)), d = S(vec2(1.0));
  if (uFirst > 0.5) { a = S(vec2(-0.5, -0.5)); b = S(vec2(0.5, -0.5)); c = S(vec2(-0.5, 0.5)); d = S(vec2(0.5)); float x = k(a), y = k(b), z = k(c), w = k(d); if (kBad(a)) { a = vec3(0.0); x = 0.0; } if (kBad(b)) { b = vec3(0.0); y = 0.0; } if (kBad(c)) { c = vec3(0.0); z = 0.0; } if (kBad(d)) { d = vec3(0.0); w = 0.0; } gl_FragColor = vec4(min((a * x + b * y + c * z + d * w) / max(x + y + z + w, 1e-6), vec3(4000.0)), 1.0); return; }
  gl_FragColor = vec4(S(vec2(0.0)) * 0.5 + (a + b + c + d) * 0.125, 1.0); }`;
const UP = `${V} uniform sampler2D tC, tB; uniform vec2 uScale, uTexel, uScaleB, uMax; uniform float uMix;
vec3 S(vec2 o) { return texture2D(tC, min(vUv * uScale + o * uTexel, uMax)).rgb; }
void main() { vec3 c = S(vec2(0.0)) * 4.0 + (S(vec2(1.0, 0.0)) + S(vec2(-1.0, 0.0)) + S(vec2(0.0, 1.0)) + S(vec2(0.0, -1.0))) * 2.0 + S(vec2(1.0)) + S(vec2(-1.0)) + S(vec2(1.0, -1.0)) + S(vec2(-1.0, 1.0));
  gl_FragColor = vec4(mix(texture2D(tB, vUv * uScaleB).rgb, c / 16.0, uMix), 1.0); }`;

const FINAL = `${V}${SAFE} uniform sampler2D tC, tAO, tBloom, tDepth, tZ, tHalf, tRays; uniform vec2 uScale, uHalf, uBloomScale, uTexel, uMax, uOut; uniform float uAO, uBloom, uExposure, uBlur, uTime, uVignette, uSuper, uSat, uRays, uGrain; uniform vec3 uSunCol, uHeadCol; uniform mat4 uReproj, uCarInv, uInvVP; uniform vec3 uCarHalf;
vec3 agx(vec3 c) { // AgX, after Troy Sobotka; fit by Benjamin Wrensch
  const mat3 A = mat3(0.842479062253094, 0.0423282422610123, 0.0423756549057051, 0.0784335999999992, 0.878468636469772, 0.0784336, 0.0792237451477643, 0.0791661274605434, 0.879142973793104);
  const mat3 B = mat3(1.19687900512017, -0.0528968517574562, -0.0529716355144438, -0.0980208811401368, 1.15190312990417, -0.0980434501171241, -0.0990297440797205, -0.0989611768448433, 1.15107367264116);
  c = A * max(c, 1e-7); c = clamp((log2(c) + 12.47393) / 16.5, 0.0, 1.0); vec3 x2 = c * c, x4 = x2 * x2;
  c = 15.5 * x4 * x2 - 40.14 * x4 * c + 31.96 * x4 - 6.868 * x2 * c + 0.4298 * x2 + 0.1191 * c - 0.00232;
  float l = dot(c, vec3(0.2126, 0.7152, 0.0722)); c = pow(max(c, 0.0), vec3(1.26)) * 1.04; c = mix(vec3(l * 1.0), c, 1.0); float g = dot(c, vec3(0.2126, 0.7152, 0.0722)); c = g + uSat * (c - g);
  return clamp(B * c, 0.0, 1.0);
}
vec3 src(vec2 uv) {
  vec2 q = min(uv * uScale, uMax);
  if (uSuper > 0.5) { vec2 o = uTexel * uSuper; return 0.25 * (texture2D(tC, q + vec2(o.x, o.y)).rgb + texture2D(tC, q + vec2(-o.x, o.y)).rgb + texture2D(tC, q + vec2(o.x, -o.y)).rgb + texture2D(tC, q - o).rgb); }
  return texture2D(tC, q).rgb;
}
void main() {
  vec3 c = src(vUv); if (kBad(c)) c = texture2D(tHalf, vUv * uHalf).rgb; vec3 c0 = c;
  if (uBlur > 0.0) {
    vec4 h = vec4(vUv * 2.0 - 1.0, texture2D(tDepth, vUv * uScale).r * 2.0 - 1.0, 1.0), w = uInvVP * h; w /= w.w;
    vec3 q = abs((uCarInv * w).xyz) - uCarHalf;
    if (max(q.x, max(q.y, q.z)) > 0.0) {
      vec4 p = uReproj * h; vec2 v = (vUv - (p.xy / p.w * 0.5 + 0.5)) * uBlur; float l = length(v * uOut); v *= min(1.0, 26.0 / max(l, 1e-3));
      if (l > 1.2) { float n = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))), t = 1.0; for (int i = 0; i < 7; i++) { vec2 u = clamp(vUv - v * ((float(i) + n) / 7.0 - 0.5), 0.001, 0.999); c += texture2D(tC, min(u * uScale, uMax)).rgb; t += 1.0; } c /= t; if (kBad(c)) c = c0; }
    }
  }
  if (uAO > 0.0) { float a = texture2D(tAO, vUv * uHalf).r; float lum = dot(c, vec3(0.3, 0.6, 0.1)) * uExposure; c *= mix(1.0, a, uAO * (1.0 - 0.55 * smoothstep(0.35, 2.0, lum))); }
  if (uRays > 0.0) { vec2 s = texture2D(tRays, vUv * uHalf).rg; c += uSunCol * s.r + uHeadCol * s.g; }
  if (uBloom > 0.0) c = mix(c, texture2D(tBloom, vUv * uBloomScale).rgb, uBloom);
  vec2 e = vUv - 0.5; c *= 1.0 - uVignette * dot(e, e);
  c = agx(c * uExposure);
  float n = fract(sin(dot(gl_FragCoord.xy + fract(uTime) * 91.7, vec2(12.9898, 78.233))) * 43758.5453) - 0.5; c += n * (0.010 + 0.006 * (1.0 - c)) * uGrain;
  gl_FragColor = vec4(c, 1.0);
}`; // AgX output is already display-encoded

export class Post {
  constructor(renderer) {
    this.r = renderer;
    this.w = this.h = 0; this.scale = 1; this.ao = 'half'; this.aa = 'fxaa'; this.samples = 4; this.bloom = 0.045; this.blur = 0.5;
    const u = (o) => Object.fromEntries(Object.entries(o).map(([k, v]) => [k, { value: v }])), v2 = () => new THREE.Vector2(1, 1);
    this.mDepth = passMaterial(DEPTH, u({ tDepth: null, uScale: v2(), uTexel: v2(), uNF: v2() }));
    this.mAO = passMaterial(AO, u({ tZ: null, uScale: v2(), uTexel: v2(), uProj: v2(), uRadius: 1.3, uStrength: 1.35, uFrame: 0, uDirs: 2, uSteps: 4, uSunV: new THREE.Vector4() }));
    this.mRays = new THREE.ShaderMaterial({ vertexShader: VERT, fragmentShader: RAYS, depthTest: false, depthWrite: false, toneMapped: false, uniforms: { ...G, tZ: { value: null }, uScale: { value: v2() }, uTexel: { value: v2() }, uProj: { value: v2() }, uCamW: { value: new THREE.Matrix4() }, uEye: { value: new THREE.Vector3() }, uAir: { value: 0 } } }); this.rays = false; this.air = 0.0006;
    this.mBlur = passMaterial(BLUR, u({ tA: null, tZ: null, uScale: v2(), uDir: v2() }));
    this.mDown = passMaterial(DOWN, u({ tC: null, uScale: v2(), uTexel: v2(), uMax: v2(), uFirst: 0 }));
    this.mUp = passMaterial(UP, u({ tC: null, tB: null, uScale: v2(), uTexel: v2(), uScaleB: v2(), uMax: v2(), uMix: 0.5 }));
    this.mFinal = passMaterial(FINAL, { ...u({ tC: null, tAO: null, tBloom: null, tDepth: null, tZ: null, tHalf: null, tRays: null, uRays: 0, uScale: v2(), uHalf: v2(), uBloomScale: v2(), uTexel: v2(), uMax: v2(), uOut: v2(), uAO: 1, uBloom: 0, uExposure: 1, uBlur: 0, uVignette: 0.35, uSuper: 0, uSat: 1.04, uGrain: 1 }), uTime: G.uTime, uSunCol: G.uSunCol, uHeadCol: G.uHeadCol, uReproj: { value: new THREE.Matrix4() }, uCarInv: { value: new THREE.Matrix4() }, uInvVP: { value: new THREE.Matrix4() }, uCarHalf: { value: new THREE.Vector3() } });
    this.mFxaa = new THREE.ShaderMaterial({ fragmentShader: FXAAShader.fragmentShader, vertexShader: VERT.replace('void main() {', 'uniform vec2 uPart; void main() {').replace('* 0.5 + 0.5;', '* 0.5 + 0.5; vUv *= uPart;'), uniforms: { ...THREE.UniformsUtils.clone(FXAAShader.uniforms), uPart: { value: v2() } }, depthTest: false, depthWrite: false });
    this.vp = new THREE.Matrix4(); this.prevVP = new THREE.Matrix4(); this.invVP = new THREE.Matrix4(); this.first = true; this.out = null;
  }
  /** Where the finished picture goes: the canvas (null) or the headset. Corner shade and grain would differ between the eyes. */
  show(out) { this.out = out; const f = this.mFinal.uniforms; f.uVignette.value = out ? 0 : 0.35; f.uGrain.value = out ? 0.3 : 1; }
  /** (Re)allocate for a render size and an output size. */
  resize(w, h, outW, outH, samples) {
    if (w === this.w && h === this.h && outW === this.outW && outH === this.outH && samples === this.samples && this.main) return;
    Object.assign(this, { w, h, outW, outH, samples });
    for (const t of [this.main, this.z, this.a0, this.a1, this.v0, this.v1, this.ldr, ...(this.mips || [])]) if (t) { t.depthTexture?.dispose(); t.dispose(); }
    const depthTexture = new THREE.DepthTexture(w, h, THREE.UnsignedIntType);
    this.main = new THREE.WebGLRenderTarget(w, h, { type: THREE.HalfFloatType, samples, depthTexture, minFilter: THREE.LinearFilter, magFilter: THREE.LinearFilter });
    this.main.scissorTest = true; this.r.properties.get(this.main).__useRenderToTexture = false; // three.js would use a mobile extension here whose depth cannot be relied on
    const hw = Math.ceil(w / 2), hh = Math.ceil(h / 2);
    this.z = target(hw, hh, { type: THREE.FloatType, format: THREE.RedFormat, minFilter: THREE.NearestFilter, magFilter: THREE.NearestFilter });
    this.a0 = target(hw, hh, { type: THREE.UnsignedByteType, format: THREE.RedFormat }); this.a1 = this.a0.clone(); this.v0 = this.v1 = null;
    this.mips = []; let a = hw, b = hh;
    for (let i = 0; i < 7 && b > 6; i++) { this.mips.push(target(a, b)); if (i > 0) this.mips.push(target(a, b)); a = Math.ceil(a / 2); b = Math.ceil(b / 2); }
    this.ldr = target(outW, outH, { type: THREE.UnsignedByteType });
    this.ldr.texture.colorSpace = THREE.NoColorSpace;
    this.smaa?.dispose(); this.smaa = null;
    G.uPrevColor.value = this.mips[0].texture; G.uPrevDepth.value = this.z.texture;
    this.first = true;
    this.r.setRenderTarget(this.mips[0]); this.r.clear(); this.clearZ();
  }
  /** No depth known: nothing is near, so smoke and spray fade against nothing instead of vanishing. */
  clearZ() { const r = this.r, c = r.getClearColor(this._c ||= new THREE.Color()).clone(), a = r.getClearAlpha(); r.setRenderTarget(this.z); r.setClearColor(new THREE.Color().setRGB(1e6, 0, 0, THREE.LinearSRGBColorSpace), 1); r.clear(true, false, false); r.setClearColor(c, a); this.hasZ = false; }
  /** Limit drawing to the part of the targets that the current dynamic scale uses. */
  region() {
    this.vw = Math.max(2, Math.round((this.w * this.scale) / 2) * 2); this.vh = Math.max(2, Math.round((this.h * this.scale) / 2) * 2);
    this.main.viewport.set(0, 0, this.vw, this.vh); this.main.scissor.copy(this.main.viewport);
    return this.main;
  }
  sub(t, div) { t.viewport.set(0, 0, Math.max(1, Math.round(this.vw / div)), Math.max(1, Math.round(this.vh / div))); return t; }
  /** Matrices used by reflections this frame come from the frame before. */
  begin(camera) {
    this.vp.multiplyMatrices(camera.projectionMatrix, camera.matrixWorldInverse);
    if (this.first) this.prevVP.copy(this.vp);
    G.uPrevVP.value.copy(this.prevVP); G.uPrevScale.value.set((this.pw || this.vw) / this.w, (this.ph || this.vh) / this.h);
  }
  render(camera, { exposure, car, carHalf, dt }) {
    const r = this.r, s = [this.vw / this.w, this.vh / this.h];
    const needZ = this.rays || this.ao !== 'off' || G.uSSR.value > 0;
    if (!needZ && this.hasZ) this.clearZ(); this.hasZ = needZ;
    if (needZ) {
      const u = this.mDepth.uniforms; u.tDepth.value = this.main.depthTexture; u.uScale.value.set(...s); u.uTexel.value.set(1 / this.w, 1 / this.h); u.uNF.value.set(camera.near, camera.far);
      draw(r, this.mDepth, this.sub(this.z, 2));
    }
    if (this.ao !== 'off') {
      const u = this.mAO.uniforms; u.tZ.value = this.z.texture; u.uScale.value.set(...s); u.uTexel.value.set(1 / this.z.width, 1 / this.z.height);
      u.uProj.value.set(1 / camera.projectionMatrix.elements[0], 1 / camera.projectionMatrix.elements[5]); u.uDirs.value = this.ao === 'high' ? 4 : 2; u.uSteps.value = this.ao === 'high' ? 6 : 4; const S = G.uSunDir.value, k = G.uSunCol.value.y; this._s ||= new THREE.Vector3(); this._s.copy(S).transformDirection(camera.matrixWorldInverse); u.uSunV.value.set(this._s.x, this._s.y, this._s.z, this.ao === 'high' ? Math.min(1, k * 0.25) : 0);
      draw(r, this.mAO, this.sub(this.a0, 2));
      const b = this.mBlur.uniforms; b.tZ.value = this.z.texture; b.uScale.value.set(...s);
      b.tA.value = this.a0.texture; b.uDir.value.set(1 / this.z.width, 0); draw(r, this.mBlur, this.sub(this.a1, 2));
      b.tA.value = this.a1.texture; b.uDir.value.set(0, 1 / this.z.height); draw(r, this.mBlur, this.a0);
    }
    if (this.rays) {
      if (!this.v0) { this.v0 = target(this.z.width, this.z.height); this.v1 = target(this.z.width, this.z.height); }
      const u = this.mRays.uniforms; u.tZ.value = this.z.texture; u.uScale.value.set(...s); u.uTexel.value.set(1 / this.z.width, 1 / this.z.height); u.uProj.value.set(1 / camera.projectionMatrix.elements[0], 1 / camera.projectionMatrix.elements[5]); u.uCamW.value.copy(camera.matrixWorld); u.uEye.value.copy(camera.position); u.uAir.value = this.air; draw(r, this.mRays, this.sub(this.v0, 2));
      const b = this.mBlur.uniforms; b.tZ.value = this.z.texture; b.uScale.value.set(...s); for (const k of [1, 2]) { b.tA.value = this.v0.texture; b.uDir.value.set(k / this.z.width, 0); draw(r, this.mBlur, this.sub(this.v1, 2)); b.tA.value = this.v1.texture; b.uDir.value.set(0, k / this.z.height); draw(r, this.mBlur, this.v0); }
    }
    const M = this.mips, needHalf = true; // the half-size picture also stands in for any broken pixel
    if (needHalf) {
      const u = this.mDown.uniforms, max = (t) => u.uMax.value.set(s[0] - 0.6 / t.width, s[1] - 0.6 / t.height);
      u.uScale.value.set(...s); u.uFirst.value = 1; u.tC.value = this.main.texture; u.uTexel.value.set(1 / this.w, 1 / this.h); max(this.main); draw(r, this.mDown, this.sub(M[0], 2)); u.uFirst.value = 0;
      if (this.bloom > 0) {
        let src = M[0], div = 4; const n = (M.length - 1) / 2;
        for (let i = 0; i < n; i++) { const d = M[1 + i * 2]; u.tC.value = src.texture; u.uTexel.value.set(1 / src.width, 1 / src.height); max(src); draw(r, this.mDown, this.sub(d, div)); src = d; div *= 2; }
        const p = this.mUp.uniforms; p.uScale.value.set(...s); p.uScaleB.value.set(...s); let low = M[1 + (n - 1) * 2]; div = 2 ** (n);
        for (let i = n - 2; i >= 0; i--) { const d = M[2 + i * 2]; p.tC.value = low.texture; p.tB.value = M[1 + i * 2].texture; p.uTexel.value.set(1 / low.width, 1 / low.height); p.uMax.value.set(s[0] - 0.6 / low.width, s[1] - 0.6 / low.height); p.uMix.value = 0.62; draw(r, this.mUp, this.sub(d, div)); low = d; div /= 2; }
        this.bloomTex = low;
      }
    }
    const f = this.mFinal.uniforms;
    f.tC.value = this.main.texture; f.tDepth.value = this.main.depthTexture; f.tAO.value = this.a0.texture; f.tBloom.value = this.bloom > 0 ? this.bloomTex.texture : null;
    f.uScale.value.set(...s); f.uHalf.value.set(...s); f.uBloomScale.value.set(...s); f.uTexel.value.set(1 / this.w, 1 / this.h); f.uMax.value.set(s[0] - 0.6 / this.w, s[1] - 0.6 / this.h); f.uOut.value.set(this.outW, this.outH);
    f.uAO.value = this.ao === 'off' ? 0 : 0.9; f.uBloom.value = this.bloom; f.tHalf.value = M[0].texture; f.uRays.value = this.rays ? 1 : 0; f.tRays.value = this.rays ? this.v0.texture : null; f.uExposure.value = exposure; f.uSuper.value = this.vw > this.outW * 1.25 ? Math.min(1, this.vw / this.outW / 4 + 0.25) : 0;
    f.uBlur.value = this.first ? 0 : this.blur * Math.min(1.5, (1 / 60) / Math.max(dt, 1 / 240));
    this.invVP.copy(this.vp).invert(); f.uInvVP.value.copy(this.invVP); f.uReproj.value.multiplyMatrices(this.prevVP, this.invVP);
    if (car) { f.uCarInv.value.copy(car).invert(); f.uCarHalf.value.copy(carHalf); } else f.uCarHalf.value.set(-1, -1, -1);
    if (this.aa === 'off') draw(r, this.mFinal, this.out);
    else {
      // In a headset, smooth the edges before the picture is enlarged: afterwards the stairs are too wide to find.
      const L = this.ldr, first = this.out && this.aa === 'fxaa'; L.viewport.set(0, 0, first ? this.vw : L.width, first ? this.vh : L.height); this.mFxaa.uniforms.uPart.value.set(first ? (this.vw - 1.5) / L.width : 1, first ? (this.vh - 1.5) / L.height : 1);
      draw(r, this.mFinal, L);
      if (this.aa === 'smaa') {
        if (!this.smaa) { this.smaa = new SMAAPass(); this.smaa.setSize(this.outW, this.outH); this.smaa.renderToScreen = true; }
        this.smaa.render(r, null, this.ldr);
      } else { this.mFxaa.uniforms.tDiffuse.value = this.ldr.texture; this.mFxaa.uniforms.resolution.value.set(1 / this.outW, 1 / this.outH); draw(r, this.mFxaa, this.out); }
    }
    this.prevVP.copy(this.vp); this.pw = this.vw; this.ph = this.vh; this.first = false;
  }
}
