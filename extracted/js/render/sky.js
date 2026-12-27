// Physical sky: small atmosphere tables (after Hillaire 2020), ray-marched clouds painted a
// strip at a time into a panorama, sun, moon and stars, and the image-based lighting that
// follows from them, blended with real HDR captures.

import * as THREE from 'three';
import { EXRLoader } from 'three/addons/loaders/EXRLoader.js';
import { G } from './shaders.js';
import { draw, passMaterial, target } from './pass.js';
import { clamp, lerp, smoothstep } from '../util.js';

export const SUN_POWER = 13; // sunlight above the atmosphere, in scene units

const ATMOS = /* glsl */ `
#define PI 3.14159265
const float RG = 6.360, RT = 6.460; // megametres
const vec3 RAY = vec3(5.802, 13.558, 33.1), OZO = vec3(0.650, 1.881, 0.085);
uniform float uMie;
void medium(float h, out vec3 ray, out float mie, out vec3 ext) {
  float km = h * 1000.0; ray = RAY * exp(-km / 8.0); mie = 3.996 * uMie * exp(-km / 1.2);
  ext = ray + mie * 1.11 + OZO * max(0.0, 1.0 - abs(km - 25.0) / 15.0);
}
float hit(vec3 o, vec3 d, float r) { float b = dot(o, d), c = dot(o, o) - r * r, q = b * b - c; if (q < 0.0) return -1.0; q = sqrt(q); return (-b - q) > 0.0 ? -b - q : -b + q; }
vec2 tUv(vec3 p, vec3 s) { float h = length(p); return vec2(clamp(0.5 + 0.5 * dot(p / h, s), 0.0, 1.0), clamp((h - RG) / (RT - RG), 0.0, 1.0)); }
`;
const TRANS = /* glsl */ `${ATMOS} varying vec2 vUv;
void main() {
  float c = 2.0 * vUv.x - 1.0, th = acos(clamp(c, -1.0, 1.0)); vec3 p = vec3(0.0, mix(RG, RT, vUv.y) + 1e-5, 0.0), d = normalize(vec3(0.0, c, -sin(th)));
  if (hit(p, d, RG) > 0.0 && c < 0.0) { gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0); return; }
  float L = hit(p, d, RT), t = 0.0; vec3 od = vec3(0.0);
  for (int i = 0; i < 40; i++) { float n = (float(i) + 0.3) / 40.0 * L, dt = n - t; t = n; vec3 r, e; float m; medium(length(p + d * t) - RG, r, m, e); od += e * dt; }
  gl_FragColor = vec4(exp(-od), 1.0);
}`;
const MULTI = /* glsl */ `${ATMOS} varying vec2 vUv; uniform sampler2D uTrans;
void main() {
  float c = 2.0 * vUv.x - 1.0; vec3 sun = normalize(vec3(0.0, c, -sqrt(max(0.0, 1.0 - c * c)))), p = vec3(0.0, mix(RG, RT, vUv.y) + 1e-5, 0.0), lum = vec3(0.0), fms = vec3(0.0);
  for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) {
    float th = PI * (float(i) + 0.5) / 8.0, ph = acos(clamp(1.0 - 2.0 * (float(j) + 0.5) / 8.0, -1.0, 1.0)); vec3 d = vec3(sin(ph) * cos(2.0 * th), cos(ph), sin(ph) * sin(2.0 * th));
    float g = hit(p, d, RG), a = hit(p, d, RT), L = (g > 0.0 && dot(p, d) < 0.0) ? g : a, t = 0.0; vec3 T = vec3(1.0), l = vec3(0.0), f = vec3(0.0);
    for (int k = 0; k < 20; k++) {
      float n = (float(k) + 0.3) / 20.0 * L, dt = n - t; t = n; vec3 q = p + d * t, r, e; float m; medium(length(q) - RG, r, m, e);
      vec3 s = exp(-e * dt), sc = r + m, st = texture2D(uTrans, tUv(q, sun)).rgb; f += T * (sc - sc * s) / e; vec3 I = sc * st / (4.0 * PI); l += T * (I - I * s) / e; T *= s;
    }
    if (g > 0.0 && L == g) { vec3 q = normalize(p + d * g); l += T * texture2D(uTrans, tUv(q * RG, sun)).rgb * max(dot(q, sun), 0.0) * 0.3 / PI; }
    lum += l / 64.0; fms += f / 64.0;
  }
  gl_FragColor = vec4(lum / (1.0 - fms), 1.0);
}`;
const VIEW = /* glsl */ `${ATMOS} varying vec2 vUv; uniform sampler2D uTrans, uMulti; uniform float uSunEl, uMoonEl, uMoonPow, uOver, uGloom, uPower; uniform vec3 uGlow;
vec3 march(vec3 d, vec3 sun) {
  vec3 p = vec3(0.0, RG + 0.0002, 0.0), T = vec3(1.0), l = vec3(0.0); float g = hit(p, d, RG), L = (g > 0.0 && d.y < 0.0) ? g : hit(p, d, RT), t = 0.0, c = dot(d, sun);
  float pr = 3.0 / (16.0 * PI) * (1.0 + c * c), gg = 0.76, pm = 3.0 / (8.0 * PI) * (1.0 - gg * gg) * (1.0 + c * c) / ((2.0 + gg * gg) * pow(1.0 + gg * gg - 2.0 * gg * c, 1.5));
  for (int i = 0; i < 28; i++) {
    float u = (float(i) + 0.3) / 28.0, n = u * u * L, dt = n - t; t = n; vec3 q = p + d * t, r, e; float m; medium(length(q) - RG, r, m, e);
    vec3 s = exp(-e * dt), st = texture2D(uTrans, tUv(q, sun)).rgb, ms = texture2D(uMulti, tUv(q, sun)).rgb;
    vec3 I = r * (pr * st + ms) + m * (pm * st + ms); l += T * (I - I * s) / e; T *= s;
  }
  return l;
}
void main() {
  float az = vUv.x * PI, v = vUv.y * 2.0 - 1.0, el = sign(v) * v * v * PI * 0.5; el = max(el, -0.35);
  vec3 d = vec3(sin(az) * cos(el), sin(el), cos(az) * cos(el));
  vec3 col = march(d, vec3(0.0, sin(uSunEl), cos(uSunEl))) * uPower;
  col += march(d, vec3(sin(1.9) * cos(uMoonEl), sin(uMoonEl), cos(1.9) * cos(uMoonEl))) * uMoonPow;
  // A closed cloud deck: bright overhead, dimmer at the horizon, no blue.
  vec3 up = march(vec3(0.0, 1.0, 0.0), vec3(0.0, sin(uSunEl), cos(uSunEl))) * uPower;
  float day = smoothstep(-0.10, 0.45, uSunEl), y = max(d.y, 0.0);
  vec3 deck = (vec3(0.70, 0.74, 0.79) * uPower * 0.115 * day * day + dot(up, vec3(0.3, 0.5, 0.2)) * 0.8 + vec3(0.6, 0.7, 1.0) * uMoonPow * 0.02) * (0.62 + 0.55 * y) * (1.0 - 0.45 * uGloom);
  col = mix(col, deck, uOver);
  col += uGlow * (0.0035 + 0.018 * exp(-max(el, 0.0) * 9.0)); // town glow and airglow at night
  gl_FragColor = vec4(max(col, vec3(0.0)), 1.0);
}`;
const CLOUD = /* glsl */ `varying vec2 vUv; precision highp sampler3D;
uniform sampler3D uVol; uniform vec3 uSunD, uSunC, uAmb, uAmbLow; uniform vec2 uWindOff; uniform float uCover, uDense, uSharp; uniform vec2 uStrip;
const float B = 1300.0, H = 1900.0, R = 6360000.0;
float shellT(vec3 d, float h) { float b = R * d.y; return -b + sqrt(b * b + h * h + 2.0 * R * h); }
float dens(vec3 p, float h, bool fine) {
  float k = clamp(h / H, 0.0, 1.0); vec3 q = vec3(p.xz + uWindOff, h) * 0.000115; q = q.xzy;
  vec4 n = texture(uVol, q); vec4 big = texture(uVol, q * 0.23 + 0.31);
  float cov = uCover + (big.r - 0.5) * 0.75;
  float shape = n.r * smoothstep(0.0, 0.09, k) * (1.0 - smoothstep(0.25 + cov * 0.6, 0.55 + cov * 0.55, k));
  float d = clamp((shape - (1.0 - cov)) / max(cov, 0.05), 0.0, 1.0);
  if (d > 0.0 && fine) { vec4 e = texture(uVol, q * 5.3 + 0.17); d = clamp(d - (1.0 - d) * (e.g * 0.45 + e.b * 0.30) * uSharp, 0.0, 1.0); }
  return d;
}
void main() {
  if (vUv.x < uStrip.x || vUv.x > uStrip.y) discard;
  float az = vUv.x * 6.2831853, el = vUv.y * vUv.y * 1.5707963; vec3 d = vec3(sin(az) * cos(el), sin(el), cos(az) * cos(el));
  float a = shellT(d, B), b = min(shellT(d, B + H), a + 14000.0), n = 44.0, dt = (b - a) / n; float t = a + dt * fract(sin(dot(vUv, vec2(91.3, 47.7))) * 43758.5);
  float c = dot(d, uSunD), T = 1.0; vec3 L = vec3(0.0); float far = 0.0;
  float ph = mix(0.5 * (1.0 - 0.36) / pow(1.36 - 1.2 * c, 1.5), 0.5 * (1.0 - 0.0625) / pow(1.0625 + 0.5 * c, 1.5), 0.45) * 0.5;
  for (int i = 0; i < 44; i++) {
    vec3 p = d * t; float h = length(p + vec3(0.0, R, 0.0)) - R - B, x = dens(p, h, true);
    if (x > 0.001) {
      float od = 0.0, s = 60.0; vec3 q = p;
      for (int k = 0; k < 5; k++) { q += uSunD * s; od += dens(q, length(q + vec3(0.0, R, 0.0)) - R - B, k < 2) * s; s *= 1.8; }
      od *= uDense; float beer = max(exp(-od), 0.55 * exp(-od * 0.22)); float powder = 1.0 - 0.7 * exp(-x * uDense * 260.0);
      vec3 S = uSunC * ph * beer * powder * 3.2 + mix(uAmbLow, uAmb, clamp(h / H + 0.15, 0.0, 1.0)); float e = exp(-x * uDense * dt);
      L += T * S * (1.0 - e); far += T * (1.0 - e) * t; T *= e; if (T < 0.01) break;
    }
    t += dt;
  }
  gl_FragColor = vec4(L, T);
}`;

const DOME = /* glsl */ `
uniform sampler2D uSkyLut, uCloudA, uCloudB; uniform sampler2D uNoise; uniform float uOvercast, uSkyAz, uFade, uStars, uMoonLit, uSunVis, uCloudOn; uniform vec3 uSunD, uMoonD, uSunDisc, uMoonDisc; uniform vec3 uHaze; uniform vec4 uFog;
varying vec3 vDir;
vec3 kSky(vec3 d) {
  float el = asin(clamp(d.y, -1.0, 1.0)), az = abs(mod(atan(d.x, d.z) - uSkyAz + 3.14159265, 6.2831853) - 3.14159265), v = 0.5 + 0.5 * sign(el) * sqrt(abs(el) / 1.5707963);
  return texture2D(uSkyLut, vec2(az / 3.14159265 * (191.0 / 192.0) + 0.5 / 192.0, clamp(v, 0.004, 0.996))).rgb;
}
float h3(vec3 p) { p = fract(p * vec3(0.1031, 0.1030, 0.0973)); p += dot(p, p.yzx + 33.33); return fract((p.x + p.y) * p.z); }
float n3(vec3 p) { vec3 i = floor(p), f = fract(p); f = f * f * (3.0 - 2.0 * f); return mix(mix(mix(h3(i), h3(i + vec3(1,0,0)), f.x), mix(h3(i + vec3(0,1,0)), h3(i + vec3(1,1,0)), f.x), f.y), mix(mix(h3(i + vec3(0,0,1)), h3(i + vec3(1,0,1)), f.x), mix(h3(i + vec3(0,1,1)), h3(i + vec3(1,1,1)), f.x), f.y), f.z); }
void main() {
  vec3 d = normalize(vDir), col = kSky(d);
  float s = dot(d, uSunD);
  float disc = smoothstep(0.999955, 0.999972, s); col += uSunDisc * disc * uSunVis;
  col += uSunDisc * 0.0011 * uSunVis * (pow(max(s, 0.0), 1800.0) * 6.0 + pow(max(s, 0.0), 180.0));
  if (uStars > 0.01 && d.y > -0.05) {
    vec3 q = d * 210.0, c = floor(q); float r = h3(c);
    if (r > 0.988) { vec3 o = vec3(h3(c + 7.1), h3(c + 3.3), h3(c + 5.7)) * 0.6 + 0.2; float l = length(fract(q) - o), m = pow(fract(r * 917.0), 6.0); col += uStars * smoothstep(0.16, 0.0, l) * (0.06 + 1.6 * m) * mix(vec3(1.0, 0.85, 0.7), vec3(0.75, 0.86, 1.0), fract(r * 331.0)) * smoothstep(-0.05, 0.25, d.y); }
    float band = exp(-pow(dot(d, normalize(vec3(0.5, 0.45, -0.74))), 2.0) * 16.0); col += uStars * band * (0.35 + 0.65 * n3(d * 9.0)) * n3(d * 23.0) * vec3(0.026, 0.028, 0.036);
  }
  float m = dot(d, uMoonD);
  if (m > 0.9998) {
    vec3 r = normalize(cross(uMoonD, vec3(0.0, 1.0, 0.0))), u = cross(r, uMoonD); vec2 p = vec2(dot(d, r), dot(d, u)) / 0.0085; float rr = dot(p, p);
    if (rr < 1.0) { vec3 nn = vec3(p, sqrt(1.0 - rr)); float sea = smoothstep(0.42, 0.62, n3(nn * 2.3 + 4.0)) * 0.42 + n3(nn * 9.0) * 0.16; col += uMoonDisc * (1.0 - sea) * (0.5 + 0.5 * nn.z) * smoothstep(1.0, 0.93, rr); }
  }
  col += uMoonDisc * 0.0016 * pow(max(m, 0.0), 900.0);
  if (uCloudOn > 0.0 && d.y > 0.0) {
    vec2 uv = vec2(fract(atan(d.x, d.z) / 6.2831853), sqrt(asin(d.y) / 1.5707963)); uv.x = clamp(uv.x, 0.0006, 0.9994);
    vec4 c = mix(textureLod(uCloudA, uv, 0.0), textureLod(uCloudB, uv, 0.0), uFade);
    // Far cloud sinks into the haze.
    float k = exp(-length(uHaze) * 2600.0 / max(d.y, 0.012)) ; float hz = smoothstep(0.0, 0.05, d.y);
    vec3 cl = mix(kSky(d) * (1.0 - c.a), c.rgb, k * hz); col = col * mix(1.0, c.a, hz) + cl * hz;
  }
  if (uOvercast > 0.01 && d.y > 0.0) { vec2 q = d.xz / (d.y + 0.16) * 0.05; float n = textureLod(uNoise, q, 0.0).r * 0.62 + textureLod(uNoise, q * 2.7 + 0.3, 0.0).r * 0.38; col *= mix(1.0, 0.72 + 0.56 * smoothstep(0.30, 0.72, n), uOvercast * smoothstep(0.0, 0.22, d.y)); }
  if (d.y < 0.0) col = kSky(vec3(d.x, 0.045, d.z));
  float mist = uFog.x > 1e-5 ? 1.0 - exp(-uFog.x * 420.0 / max(d.y + 0.02, 0.02)) : 0.0;
  col = mix(col, kSky(normalize(vec3(d.x, max(d.y, 0.0) + 0.045, d.z))), mist);
  gl_FragColor = vec4(min(col, vec3(60.0)), 1.0);
}`;
/** The surroundings as light: sky and clouds above, land below, mixed with a real capture. */
const ENV = /* glsl */ `varying vec2 vUv; uniform int uFace; uniform sampler2D uHdrA, uHdrB; uniform float uHdrMix, uHdrOn, uHdrTurn, uHdrGainA, uHdrGainB; uniform vec3 uGround;
${DOME.replace('varying vec3 vDir;', '').replace('void main() {', 'vec3 dome(vec3 vDir) {').replace('gl_FragColor = vec4(min(col, vec3(60.0)), 1.0);', 'return min(col, vec3(14.0));')}
vec3 hdr(sampler2D t, vec3 d, float gain) { float u = fract(atan(d.z, d.x) / 6.2831853 + 0.5 + uHdrTurn), v = asin(clamp(d.y, -1.0, 1.0)) / 3.14159265 + 0.5; return min(textureLod(t, vec2(u, v), 0.0).rgb * gain, vec3(9.0)); }
void main() {
  vec2 p = vUv * 2.0 - 1.0; vec3 d;
  if (uFace == 0) d = vec3(1.0, -p.y, -p.x); else if (uFace == 1) d = vec3(-1.0, -p.y, p.x); else if (uFace == 2) d = vec3(p.x, 1.0, p.y); else if (uFace == 3) d = vec3(p.x, -1.0, -p.y); else if (uFace == 4) d = vec3(p.x, -p.y, 1.0); else d = vec3(-p.x, -p.y, -1.0);
  d = normalize(d); vec3 sky = dome(vec3(d.x, max(d.y, 0.004), d.z));
  float hill = 0.035 + 0.03 * n3(vec3(d.xz * 5.0, 1.0)); vec3 land = mix(uGround * 0.55, uGround, smoothstep(0.0, -0.35, d.y));
  vec3 mine = mix(land, sky, smoothstep(hill - 0.012, hill + 0.012, d.y));
  vec3 real = mix(hdr(uHdrA, d, uHdrGainA), hdr(uHdrB, d, uHdrGainB), uHdrMix);
  gl_FragColor = vec4(mix(mine, real, uHdrOn * smoothstep(-0.06, 0.05, d.y)), 1.0);
}`;

const HDRI = 'https://cdn.jsdelivr.net/npm/@pmndrs/assets@1.7.0/hdri/';
const CAPTURES = ['night', 'dawn', 'sunrise', 'park', 'sunset', 'city'];

export class Sky {
  constructor(renderer, volume) {
    this.r = renderer;
    const f = { type: THREE.HalfFloatType };
    this.trans = target(256, 64, f); this.multi = target(32, 32, f); this.view = target(192, 108, f);
    this.view.texture.wrapS = THREE.ClampToEdgeWrapping;
    this.mie = { value: 1 };
    this.mTrans = passMaterial(TRANS, { uMie: this.mie });
    this.mMulti = passMaterial(MULTI, { uMie: this.mie, uTrans: { value: this.trans.texture } });
    this.mView = passMaterial(VIEW, { uMie: this.mie, uTrans: { value: this.trans.texture }, uMulti: { value: this.multi.texture }, uSunEl: { value: 1 }, uMoonEl: { value: -1 }, uMoonPow: { value: 0 }, uOver: { value: 0 }, uGloom: { value: 0 }, uPower: { value: SUN_POWER }, uGlow: { value: new THREE.Vector3() } });
    G.uSkyLut.value = this.view.texture;

    const W = 2048, H = 640;
    this.clouds = [0, 1, 2].map(() => target(W, H, f));
    this.strips = 64; this.strip = 0; this.fade = 1;
    this.mCloud = passMaterial(CLOUD, { uVol: { value: volume }, uSunD: { value: new THREE.Vector3() }, uSunC: { value: new THREE.Vector3() }, uAmb: { value: new THREE.Vector3() }, uAmbLow: { value: new THREE.Vector3() }, uWindOff: { value: new THREE.Vector2() }, uCover: { value: 0.4 }, uDense: { value: 0.012 }, uSharp: { value: 1 }, uStrip: { value: new THREE.Vector2(0, 1) } });

    this.sunDir = new THREE.Vector3(); this.moonDir = new THREE.Vector3();
    const u = (this.u = { uNoise: G.uNoise, uOvercast: { value: 0 }, uSkyLut: G.uSkyLut, uSkyAz: G.uSkyAz, uHaze: G.uHaze, uFog: G.uFog, uCloudA: { value: null }, uCloudB: { value: null }, uFade: { value: 1 }, uStars: { value: 0 }, uMoonLit: { value: 0 }, uSunVis: { value: 1 }, uCloudOn: { value: 1 }, uSunD: { value: this.sunDir }, uMoonD: { value: this.moonDir }, uSunDisc: { value: new THREE.Vector3() }, uMoonDisc: { value: new THREE.Vector3() } });
    const g = new THREE.BufferGeometry();
    g.setAttribute('position', new THREE.BufferAttribute(new Float32Array([-1, -1, 0, 3, -1, 0, -1, 3, 0]), 3));
    this.dome = new THREE.Mesh(g, new THREE.ShaderMaterial({ uniforms: u, fragmentShader: DOME, depthWrite: false, depthFunc: THREE.LessEqualDepth,
      vertexShader: 'varying vec3 vDir; void main() { vec4 v = inverse(projectionMatrix) * vec4(position.xy, 1.0, 1.0); vDir = inverse(mat3(viewMatrix)) * (v.xyz / v.w); gl_Position = vec4(position.xy, 1.0, 1.0); }' }));
    this.dome.frustumCulled = false; this.dome.renderOrder = 50; // after everything solid, so hidden sky costs nothing

    this.envCube = new THREE.WebGLCubeRenderTarget(128, { type: THREE.HalfFloatType, generateMipmaps: false });
    this.mEnv = passMaterial(ENV, { ...u, uFace: { value: 0 }, uHdrA: { value: null }, uHdrB: { value: null }, uHdrMix: { value: 0 }, uHdrOn: { value: 0 }, uHdrTurn: { value: 0 }, uHdrGainA: { value: 1 }, uHdrGainB: { value: 1 }, uGround: { value: new THREE.Vector3() } });
    this.pmrem = new THREE.PMREMGenerator(renderer);
    this.env = null; this.hdr = {};
    this.last = { el: 9, over: -1, mist: -1, t: -1e9 };
    draw(renderer, this.mTrans, this.trans); draw(renderer, this.mMulti, this.multi);
  }
  /** Real sky captures from npm (CC0). The game still works, lit by the computed sky alone, if they fail to load. */
  async loadCaptures(tick) {
    let done = 0;
    await Promise.all(CAPTURES.map(async (name) => {
      try {
        const mod = await import(`${HDRI}${name}.exr.js`);
        const raw = atob(mod.default.slice(mod.default.indexOf(',') + 1)), bytes = new Uint8Array(raw.length);
        for (let i = 0; i < raw.length; i++) bytes[i] = raw.charCodeAt(i);
        const e = new EXRLoader().parse(bytes.buffer);
        const t = new THREE.DataTexture(e.data, e.width, e.height, e.format, e.type);
        t.minFilter = t.magFilter = THREE.LinearFilter; t.wrapS = THREE.RepeatWrapping; t.colorSpace = THREE.LinearSRGBColorSpace; t.needsUpdate = true;
        // Mean brightness of the upper half without the sun: used to match the computed sky.
        let sum = 0, n = 0; const from = THREE.DataUtils.fromHalfFloat;
        for (let y = Math.floor(e.height * 0.53); y < e.height; y += 4) for (let x = 0; x < e.width; x += 4) { const o = (y * e.width + x) * 4; sum += Math.min(4, (from(e.data[o]) + from(e.data[o + 1]) * 2 + from(e.data[o + 2])) / 4); n++; }
        t.userData.mean = Math.max(1e-3, sum / n);
        this.hdr[name] = t;
      } catch (err) { console.warn(`Sky capture "${name}" unavailable, using the computed sky.`); }
      tick(++done / CAPTURES.length);
    }));
  }

  /** Where sun and moon stand at an hour of the day (0..24). */
  static sunAngles(hour, out) {
    const lat = 0.75, dec = 0.30, h = ((hour - 12.6) / 12) * Math.PI;
    const sy = Math.sin(lat) * Math.sin(dec) + Math.cos(lat) * Math.cos(dec) * Math.cos(h);
    const ex = -Math.cos(dec) * Math.sin(h); // east
    const nz = Math.sin(dec) * Math.cos(lat) - Math.cos(dec) * Math.sin(lat) * Math.cos(h); // north
    return out.set(ex, sy, -nz).normalize();
  }
  /**
   * @param hour 0..24
   * @param w weather: {cover, over, mist, haze, gloom, rain}
   * @returns lighting summary used by the renderer
   */
  update(hour, w, dt, force) {
    const L = (this.light ||= { sun: new THREE.Vector3(), dir: new THREE.Vector3(), night: 0, exposure: 1, el: 0, amb: 0 });
    Sky.sunAngles(hour, this.sunDir);
    Sky.sunAngles(hour + 11.2, this.moonDir); this.moonDir.x = this.moonDir.x * 0.8 + 0.15; this.moonDir.normalize();
    const el = Math.asin(this.sunDir.y), mel = Math.asin(this.moonDir.y);
    const direct = 1 - smoothstep(0.35, 0.95, w.over);
    // Sunlight after the trip through the air.
    const t = this.airLight(Math.max(el, -0.02)), up = smoothstep(-0.035, 0.02, el);
    const sun = [0, 1, 2].map((k) => SUN_POWER * t[k] * up * direct);
    const moonUp = smoothstep(0.02, 0.2, mel) * smoothstep(-0.05, -0.16, el), moon = 0.085 * moonUp * (1 - 0.85 * w.over);
    L.night = smoothstep(0.06, -0.09, el) * 1; L.el = el;
    const useSun = sun[0] + sun[1] > moon * 0.6;
    if (useSun) { L.dir.copy(this.sunDir); L.sun.set(...sun); } else { L.dir.copy(this.moonDir); L.sun.set(moon * 0.72, moon * 0.86, moon * 1.15); }
    if (L.dir.y < 0.035) { L.dir.y = 0.035; L.dir.normalize(); }
    L.exposure = this.exposureFor(el, w);
    G.uSkyAz.value = Math.atan2(this.sunDir.x, this.sunDir.z);
    this.u.uSunDisc.value.set(t[0], t[1], t[2]).multiplyScalar(SUN_POWER * 160 * up);
    this.u.uSunVis.value = direct; this.u.uMoonDisc.value.set(1, 0.97, 0.9).multiplyScalar(0.55 * smoothstep(-0.02, 0.1, mel) * (1 - w.over));
    this.u.uOvercast.value = smoothstep(0.6, 1, w.over) * (1 - smoothstep(0.002, 0.006, w.mist)); this.u.uStars.value = smoothstep(-0.06, -0.22, el) * 0.16 * (1 - w.over);

    const P = this.last, now = (this.clock = (this.clock || 0) + dt);
    const moved = Math.abs(el - P.el) > 0.0012 || Math.abs(w.over - P.over) > 0.01 || Math.abs(w.gloom - P.gloom) > 0.01 || Math.abs(w.haze - P.haze) > 0.02;
    if (moved || force) {
      const mie = lerp(0.8, 3.4, clamp(w.haze, 0, 1));
      if (Math.abs(mie - this.mie.value) > 0.06) { this.mie.value = mie; draw(this.r, this.mTrans, this.trans); draw(this.r, this.mMulti, this.multi); }
      const v = this.mView.uniforms; v.uSunEl.value = el; v.uMoonEl.value = mel; v.uMoonPow.value = 0.11 * moonUp; v.uOver.value = smoothstep(0.25, 1, w.over); v.uGloom.value = w.gloom;
      v.uGlow.value.set(0.80, 0.72, 0.62).multiplyScalar(L.night * (0.8 + w.over * 0.9));
      draw(this.r, this.mView, this.view);
      P.el = el; P.over = w.over; P.gloom = w.gloom; P.haze = w.haze;
    }
    this.cloudStep(L, w, el, dt, force);
    const envMoved = Math.abs(el - (P.envEl ?? 9)) > 0.012 || Math.abs(w.over - (P.envOver ?? 9)) > 0.04;
    if (force || (envMoved && now - P.t > 0.4) || now - P.t > 25) { this.updateEnv(L, w, hour, el); P.t = now; P.envEl = el; P.envOver = w.over; }
    return L;
  }
  airLight(el) { // transmittance towards the sun, fitted to the same air as the tables
    const m = 1 / (Math.sin(el) + 0.15 * Math.pow(el * 57.3 + 3.885, -1.253)), k = this.mie.value;
    return [Math.exp(-m * (0.046 + 0.0056 * k)), Math.exp(-m * (0.108 + 0.0056 * k + 0.02)), Math.exp(-m * (0.265 + 0.0056 * k))];
  }
  exposureFor(el, w) {
    const day = lerp(0.44, 0.78, w.over), low = lerp(1.28, 2.3, w.over), dusk = 2.7, night = 3.3;
    let e = lerp(low, day, smoothstep(0.03, 0.32, el));
    e = lerp(dusk, e, smoothstep(-0.09, 0.05, el));
    return lerp(night, e, smoothstep(-0.20, -0.08, el));
  }
  cloudStep(L, w, el, dt, force) {
    const u = this.mCloud.uniforms; this.u.uCloudOn.value = w.over > 0.985 ? 0 : 1;
    (this.wind ||= new THREE.Vector2()).x += dt * 14; this.wind.y += dt * 5;
    if (this.strip === 0 || force) {
      u.uWindOff.value.copy(this.wind); u.uSunD.value.copy(L.dir); u.uSunC.value.copy(L.sun);
      const day = smoothstep(-0.12, 0.3, el), b = SUN_POWER * 0.062 * day + 0.006;
      u.uAmb.value.set(b * 0.86, b * 0.95, b * 1.12); u.uAmbLow.value.set(b * 0.46, b * 0.52, b * 0.62);
      if (el < 0.12) { const g = smoothstep(0.12, -0.02, el) * day; u.uAmb.value.x += b * 0.5 * g; u.uAmbLow.value.x += b * 0.7 * g; u.uAmbLow.value.y += b * 0.18 * g; }
      u.uCover.value = w.cover; u.uDense.value = lerp(0.010, 0.020, w.over);
    }
    const n = force ? this.strips : 1;
    u.uStrip.value.set(this.strip / this.strips, (this.strip + n) / this.strips); if (force) u.uStrip.value.set(0, 1);
    draw(this.r, this.mCloud, this.clouds[2]);
    this.strip += n; this.fade = Math.min(1, this.fade + 1 / this.strips);
    if (this.strip >= this.strips) {
      const [a, b, c] = this.clouds; this.clouds = [b, c, a]; this.strip = 0; this.fade = 0;
      if (force) { draw(this.r, this.mCloud, this.clouds[0]); this.fade = 1; }
    }
    this.u.uCloudA.value = this.clouds[0].texture; this.u.uCloudB.value = this.clouds[1].texture; this.u.uFade.value = this.fade;
    G.uCloudShade.value.set(this.wind.x * 6, this.wind.y * 6, smoothstep(0.30, 0.5, w.cover) * (1 - smoothstep(0.4, 0.8, w.over)) * 0.62 * smoothstep(0.05, 0.3, el), 0.00042);
  }
  updateEnv(L, w, hour, el) {
    const u = this.mEnv.uniforms, H = this.hdr;
    // Pick the two captures around this time of day.
    const night = H.night, morn = hour < 12.6 ? H.sunrise : H.sunset, twi = H.dawn, day = H.park;
    let a = night, b = night, m = 0;
    if (el > 0.42) { a = b = day; } else if (el > 0.06) { a = morn; b = day; m = smoothstep(0.06, 0.42, el); } else if (el > -0.07) { a = twi; b = morn; m = smoothstep(-0.07, 0.06, el); } else { a = night; b = twi; m = smoothstep(-0.22, -0.07, el); }
    const over = w.over > 0.5 && H.city && el > -0.05; if (over) { a = b = H.city; }
    const goal = lerp(SUN_POWER * 0.058 * smoothstep(-0.1, 0.35, el), SUN_POWER * 0.10 * smoothstep(-0.1, 0.45, el), w.over) + 0.0045 + 0.05 * smoothstep(-0.2, 0.0, el);
    if (a && b) { u.uHdrA.value = a; u.uHdrB.value = b; u.uHdrMix.value = m; u.uHdrGainA.value = goal / a.userData.mean; u.uHdrGainB.value = goal / b.userData.mean; u.uHdrOn.value = 0.42; } else u.uHdrOn.value = 0;
    // The captures have their sun at u = 0.6; turn them to match ours.
    u.uHdrTurn.value = 0.6 - (Math.atan2(this.sunDir.z, this.sunDir.x) / (Math.PI * 2) + 0.5);
    const g = (L.sun.x * L.dir.y * 0.10 + goal * 0.35), n = 0.0012 * L.night; u.uGround.value.set(g * 0.86 + n, g * 0.85 + n, g * 0.70 + n);
    for (let i = 0; i < 6; i++) { u.uFace.value = i; draw(this.r, this.mEnv, this.envCube, i); }
    this.env = this.pmrem.fromCubemap(this.envCube.texture, this.env);
  }
}
