// Shared shading. Every surface in the game is a Three.js standard or physical
// material; this file adds the parts they all share: one sun with cascaded shadows,
// headlights, a baked street-light map, wet surfaces, screen-space reflections and haze.

import * as THREE from 'three';

const v2 = () => new THREE.Vector2(), v3 = () => new THREE.Vector3(), v4 = () => new THREE.Vector4();

/** Uniforms shared by reference between all materials. */
export const G = {
  uTime: { value: 0 },
  uSunDir: { value: new THREE.Vector3(0, 1, 0) },
  uSunCol: { value: new THREE.Vector3(1, 1, 1) },
  uCloudShade: { value: v4() }, // xy wind offset, z strength, w scale
  uShadowMap: { value: null },
  uShadowMat: { value: [0, 1, 2, 3].map(() => new THREE.Matrix4()) },
  uShadowBias: { value: v4() }, // normal offset per cascade, metres
  uShadowInfo: { value: v4() }, // cascades, texel in atlas uv, on/off, tile size
  uCabin: { value: new THREE.Vector2(0, 1) }, // in a headset: 1, and how much sun gets past the trees
  uSkyLut: { value: null },
  uSkyAz: { value: 0 }, // azimuth of the sun, so the table can be symmetric
  uFog: { value: v4() }, // mist density, height falloff, base height, unused
  uHaze: { value: v3() }, // extinction per metre
  uLampMap: { value: null },
  uLampOn: { value: 0 },
  uWorldRect: { value: v4() }, // x0, z0, 1/width, 1/depth
  uHeadPos: { value: [v3(), v3()] },
  uHeadFwd: { value: v3() }, uHeadRight: { value: v3() }, uHeadUp: { value: v3() },
  uHeadOk: { value: new THREE.Vector2(1, 1) }, // left and right lamp, 0 once broken
  uHeadCol: { value: v3() }, // black when the lamps are off
  uHeadHigh: { value: 0 },
  uWet: { value: 0 }, uPuddle: { value: 0 }, uRain: { value: 0 }, uNight: { value: 0 },
  uNoise: { value: null }, uRipples: { value: null },
  uTexC: { value: null }, uTexN: { value: null }, uRoadC: { value: null }, uRoadN: { value: null },
  uDecals: { value: null }, uSigns: { value: null }, uFoliage: { value: null },
  uHeightMap: { value: null }, uControl: { value: null },
  uPrevColor: { value: null }, uPrevDepth: { value: null }, uPrevVP: { value: new THREE.Matrix4() }, uPrevView: { value: new THREE.Matrix4() },
  uSSR: { value: 0 }, uPrevScale: { value: v2() },
  uCarCube: { value: null }, uCarCubeOn: { value: 0 },
  uWind: { value: v4() }, // direction xz, strength, gust phase
  uExposureHint: { value: 1 },
  uCarAt: { value: v4() }, // where the player's car stands: x, z, heading, speed
  uMud: { value: 0 }, // how dirty the player's car is
  uCabInv: { value: new THREE.Matrix4() }, // from the world into the player's car
  uPane: { value: [v4(), v4(), v4()] }, // its windows: the screen as (y, z) low and high; the side window's x low and high, y low and high; its z at the back, low front and high front, half width of the screen
  uRim: { value: v4() }, uRimUp: { value: v4() }, // steering wheel: middle and size; which way it faces and how thick the rim is
};

/** One broken pixel would spread through bloom and reflections into a black square, so none may leave a shader. */
export const SAFE = /* glsl */ `/** True for NaN and infinity. Looks at the bits, because graphics drivers may optimise isnan() away. */
bool kBad(vec3 c) { return any(equal(floatBitsToUint(c) & 0x7f800000u, uvec3(0x7f800000u))); }
`;
export const COMMON = /* glsl */ `
uniform float uTime, uSkyAz, uLampOn, uWet, uPuddle, uRain, uNight, uSSR, uHeadHigh;
uniform vec3 uSunDir, uSunCol, uHaze, uHeadFwd, uHeadRight, uHeadUp, uHeadCol; uniform vec2 uHeadOk;
uniform vec3 uHeadPos[2];
/** An even grain over the screen, 0 to 1, for fading things that are not transparent: one thing keeps the pixels below a level and its replacement those above. */
float kGrain() { return fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))); }
/** True for NaN and infinity. Looks at the bits, because graphics drivers may optimise isnan() away. */
bool kBad(vec3 c) { return any(equal(floatBitsToUint(c) & 0x7f800000u, uvec3(0x7f800000u))); }
uniform vec4 uCloudShade, uShadowBias, uShadowInfo, uFog, uWorldRect, uWind;
uniform mat4 uShadowMat[4];
uniform highp sampler2DShadow uShadowMap;
uniform sampler2D uSkyLut, uLampMap, uNoise;

float kHash(vec2 p) { p = fract(p * vec2(123.34, 456.21)); p += dot(p, p + 45.32); return fract(p.x * p.y); }
vec2 kHash2(vec2 p) { return vec2(kHash(p), kHash(p + 17.17)); }

/** Sky radiance without sun disc or clouds, from the small table the sky pass keeps up to date. */
vec3 kSky(vec3 d) {
  float el = asin(clamp(d.y, -1.0, 1.0)), az = abs(mod(atan(d.x, d.z) - uSkyAz + 3.14159265, 6.2831853) - 3.14159265);
  float v = 0.5 + 0.5 * sign(el) * sqrt(abs(el) / 1.5707963);
  return texture2D(uSkyLut, vec2(az / 3.14159265 * (191.0 / 192.0) + 0.5 / 192.0, clamp(v, 0.004, 0.996))).rgb;
}
/** Aerial perspective: haze everywhere, plus mist that settles in low ground. */
vec3 kFog(vec3 col, vec3 wp) {
  vec3 v = wp - cameraPosition; float d = length(v); vec3 dir = v / max(d, 1e-3);
  float k = uFog.y * v.y, h = abs(k) > 1e-3 ? (1.0 - exp(-k)) / k : 1.0;
  float mist = uFog.x * d * exp(-uFog.y * (cameraPosition.y - uFog.z)) * h;
  vec3 T = exp(-uHaze * d - min(mist, 60.0));
  vec3 air = kSky(normalize(vec3(dir.x, max(dir.y, 0.0) + 0.045, dir.z)));
  return col * T + air * (1.0 - T);
}
#define KSH(o) texture(uShadowMap, vec3(base + (o) * tx, z))
float kShadowTap(vec2 uv, float z, float tx, bool wide) {
  // Castano's bilinear-weighted kernels: smooth penumbra from few hardware taps.
  vec2 p = uv / tx, b = floor(p + 0.5); float s = p.x + 0.5 - b.x, t = p.y + 0.5 - b.y; vec2 base = (b - 0.5) * tx;
#if K_SHADOW_Q > 1
  if (wide) {
    float u0 = 4.0 - 3.0 * s, u1 = 7.0, u2 = 1.0 + 3.0 * s, a0 = (3.0 - 2.0 * s) / u0 - 2.0, a1 = (3.0 + s) / u1, a2 = s / u2 + 2.0;
    float w0 = 4.0 - 3.0 * t, w1 = 7.0, w2 = 1.0 + 3.0 * t, b0 = (3.0 - 2.0 * t) / w0 - 2.0, b1 = (3.0 + t) / w1, b2 = t / w2 + 2.0;
    return (u0 * w0 * KSH(vec2(a0, b0)) + u1 * w0 * KSH(vec2(a1, b0)) + u2 * w0 * KSH(vec2(a2, b0)) +
      u0 * w1 * KSH(vec2(a0, b1)) + u1 * w1 * KSH(vec2(a1, b1)) + u2 * w1 * KSH(vec2(a2, b1)) +
      u0 * w2 * KSH(vec2(a0, b2)) + u1 * w2 * KSH(vec2(a1, b2)) + u2 * w2 * KSH(vec2(a2, b2))) / 144.0;
  }
#endif
  float u0 = 3.0 - 2.0 * s, u1 = 1.0 + 2.0 * s, a0 = (2.0 - s) / u0 - 1.0, a1 = s / u1 + 1.0;
  float w0 = 3.0 - 2.0 * t, w1 = 1.0 + 2.0 * t, b0 = (2.0 - t) / w0 - 1.0, b1 = t / w1 + 1.0;
  return (u0 * w0 * KSH(vec2(a0, b0)) + u1 * w0 * KSH(vec2(a1, b0)) + u0 * w1 * KSH(vec2(a0, b1)) + u1 * w1 * KSH(vec2(a1, b1))) / 16.0;
}
float kShadow(vec3 wp, vec3 wn) {
  if (uShadowInfo.z < 0.5) return 1.0;
  float m = 6.0 * uShadowInfo.y / uShadowInfo.w; int n = int(uShadowInfo.x);
  for (int i = 0; i < 4; i++) {
    if (i >= n) break;
    vec3 p = (uShadowMat[i] * vec4(wp + wn * uShadowBias[i], 1.0)).xyz;
    vec2 e = min(p.xy, 1.0 - p.xy); float edge = min(e.x, e.y);
    if (edge < m || p.z > 1.0) continue;
    vec2 tile = vec2(float(i & 1), float(i >> 1));
    float s = kShadowTap((tile + p.xy) * uShadowInfo.w, p.z, uShadowInfo.y, i < 2);
    if (i == n - 1) s = mix(1.0, s, smoothstep(0.0, 0.12, edge));
    return s;
  }
  return 1.0;
}
/** Sun inside the player's car. Leaf shadows racing through the cabin would strobe in a headset, so there only the car itself casts them. */
uniform vec2 uCabin;
float kIndoors(vec3 wp, vec3 wn) {
  if (uCabin.x < 0.5) return kShadow(wp, wn);
  if (uShadowInfo.z < 0.5) return uCabin.y;
  vec3 p = (uShadowMat[3] * vec4(wp + wn * uShadowBias.w, 1.0)).xyz; vec2 e = min(p.xy, 1.0 - p.xy);
  if (min(e.x, e.y) < 0.01) return uCabin.y;
  return uCabin.y * kShadowTap((vec2(1.0) + p.xy) * uShadowInfo.w, p.z, uShadowInfo.y, false);
}
uniform mat4 uCabInv; uniform vec4 uPane[3];
/** Sun that comes in through the windows of the player's car, and what stands outside in its way. The car's own shadow is that of a closed box. */
float kThrough(vec3 wp) {
  if (uCabin.x > 0.5) return kIndoors(wp, uSunDir);
  vec3 p = (uCabInv * vec4(wp, 1.0)).xyz, d = mat3(uCabInv) * uSunDir; vec4 a = uPane[0], b = uPane[1], c = uPane[2]; float lit = 0.0, far = 0.0, e = 0.018;
  vec2 u = a.zw - a.xy, n = vec2(-u.y, u.x); float k = dot(n, d.yz), t = dot(n, a.xy - p.yz) / (abs(k) < 1e-4 ? 1e-4 : k);
  if (t > 0.0) { vec3 q = p + d * t; float h = (q.y - a.x) / u.x; lit = smoothstep(0.0, 0.05, h) * smoothstep(1.0, 0.95, h) * smoothstep(c.w + e, c.w - e, abs(q.x)); far = t; }
  float s = d.x < 0.0 ? -1.0 : 1.0; vec2 w = vec2(b.w - b.z, b.x - b.y); float ks = dot(w, vec2(s * d.x, d.y)), ts = dot(w, vec2(b.x - s * p.x, b.z - p.y)) / (abs(ks) < 1e-4 ? 1e-4 : ks);
  if (ts > 0.0) { vec3 q = p + d * ts; float h = (q.y - b.z) / (b.w - b.z), l = smoothstep(0.0, 0.06, h) * smoothstep(1.0, 0.94, h) * smoothstep(c.x - e, c.x + e, q.z) * smoothstep(e, -e, q.z - mix(c.y, c.z, h)); if (l > lit) { lit = l; far = ts; } }
  return lit < 0.004 ? 0.0 : lit * 0.82 * kShadow(wp + uSunDir * (far + 0.35), uSunDir);
}
float kCloudShade(vec3 wp) {
  float n = texture2D(uNoise, (wp.xz + uCloudShade.xy) * uCloudShade.w).r;
  return 1.0 - uCloudShade.z * smoothstep(0.42, 0.68, n);
}
/** Light from street lamps, baked into one top-down map. Alpha holds lamp height. */
vec3 kLamps(vec3 wp, vec3 wn) {
  if (uLampOn < 0.01) return vec3(0.0);
  vec2 uv = (wp.xz - uWorldRect.xy) * uWorldRect.zw;
  vec4 l = texture2D(uLampMap, uv); float top = l.a * 64.0;
  float up = 1.0 - smoothstep(top - 1.2, top + 0.8, wp.y);
  return l.rgb * l.rgb * (uLampOn * up * (0.62 + 0.38 * wn.y) * (1.0 + 0.10 * clamp(8.0 - (top - wp.y), 0.0, 6.0)));
}
/** Low beam with a sharp cutoff that kicks up to the right, or high beam. */
float kBeam(vec3 L, out float fwd) {
  fwd = dot(L, uHeadFwd); if (fwd < 0.2) return 0.0;
  float ax = dot(L, uHeadRight) / fwd, ay = dot(L, uHeadUp) / fwd;
  float cut = -0.014 + clamp(ax * 0.26, 0.0, 0.03);
  float wide = exp(-ax * ax * 3.6), hot = exp(-ax * ax * 26.0);
  float low = smoothstep(cut + 0.012, cut - 0.010, ay) * (hot * exp(-pow(ay + 0.022, 2.0) * 500.0) + 0.30 * wide * exp(-pow(ay + 0.05, 2.0) * 110.0) + 0.045 * wide * exp(-pow(ay + 0.20, 2.0) * 16.0));
  float high = 1.6 * exp(-(ax * ax * 30.0 + ay * ay * 60.0)) + 0.25 * wide * exp(-ay * ay * 30.0);
  return low + high * uHeadHigh + 0.0022 * wide;
}
`;

const SSR = /* glsl */ `
uniform sampler2D uPrevColor, uPrevDepth; uniform mat4 uPrevVP, uPrevView; uniform vec2 uPrevScale;
/** March the last frame's half-size picture. rgb = reflected colour, a = how much to trust it. */
vec4 kSSR(vec3 wp, vec3 R, float jitter, bool lake) {
  if (uSSR < 0.5 || R.y < -0.25) return vec4(0.0);
  float far = distance(wp, cameraPosition), keep = lake ? smoothstep(420.0, 160.0, far) : 1.0; if (keep <= 0.0) return vec4(0.0);
  float t = lake ? 0.6 + far * 0.015 : 0.35 + 0.35 * jitter, tp = 0.0; int steps = int(uSSR);
  for (int i = 0; i < 40; i++) {
    if (i >= steps) break;
    vec3 p = wp + R * t; vec4 c = uPrevVP * vec4(p, 1.0);
    if (c.w < 0.2) return vec4(0.0);
    vec2 uv = c.xy / c.w * 0.5 + 0.5;
    if (uv.x < 0.0 || uv.x > 1.0 || uv.y < 0.0 || uv.y > 1.0) return vec4(0.0);
    float z = c.w, s = texture2D(uPrevDepth, uv * uPrevScale).r, dz = z - s;
    // Seen from above, one pixel of far water spans metres of depth, so a depth test alone finds the lake itself.
    // Work out how high the thing in the picture stands and skip whatever lies at water level.
    bool low = lake && cameraPosition.y + (p.y - cameraPosition.y) * (s / z) < wp.y + 0.5;
    if (!low && dz > 0.0 && dz < (lake ? 0.6 + t * 0.36 : 0.6 + t * 0.14)) {
      float a = tp, b = t;
      for (int k = 0; k < 4; k++) { float m = (a + b) * 0.5; vec4 q = uPrevVP * vec4(wp + R * m, 1.0); vec2 w = q.xy / q.w * 0.5 + 0.5; if (q.w > texture2D(uPrevDepth, w * uPrevScale).r) { b = m; uv = w; } else a = m; }
      vec2 e = smoothstep(vec2(0.0), vec2(0.12, 0.10), uv) * smoothstep(vec2(0.0), vec2(0.12, 0.05), 1.0 - uv);
      return vec4(min(texture2D(uPrevColor, uv * uPrevScale).rgb, vec3(40.0)), e.x * e.y * keep * smoothstep(-0.25, 0.0, R.y));
    }
    tp = t; t *= uSSR > 24.0 ? 1.22 : 1.34;
    if (t > 260.0) break;
  }
  return vec4(0.0);
}
`;

const CAR_CUBE = /* glsl */ `
uniform samplerCube uCarCube; uniform float uCarCubeOn;
vec3 kCube(vec3 d, float rough) { return textureLod(uCarCube, d, rough * 6.5).rgb; }
`;

/** Rain rings on standing water: two layers of expanding circles. Returns a tilt in xz. */
export const RIPPLES = /* glsl */ `
vec2 kRipples(vec2 p) {
  vec2 n = vec2(0.0);
  for (int k = 0; k < 2; k++) {
    vec2 q = p * (k == 0 ? 3.1 : 4.7) + float(k) * 9.7, c = floor(q); vec2 r = kHash2(c);
    float life = fract(uTime * (1.1 + r.x * 0.5) + r.y); vec2 d = fract(q) - 0.5 - (r - 0.5) * 0.4; float l = length(d);
    float w = sin((l - life * 0.5) * 46.0) * smoothstep(0.09, 0.0, abs(l - life * 0.46)) * (1.0 - life);
    n += d / max(l, 0.02) * w;
  }
  return n * uRain;
}
`;

export const quality = { shadowQ: 2, ssr: true, detail: 1, msaa: true }; // detail: 0 plain, 1 tile-free, 2 with real depth in the ground
const live = new Set(); // patched materials, so a quality change can rebuild them

/**
 * Build a patched material.
 *  opts.surface   GLSL run once normals are ready; may change diffuseColor, roughnessFactor,
 *                 metalnessFactor, normal (view space), kAO, totalEmissiveRadiance, kSpecOcc
 *  opts.vertex    GLSL after `transformed` and `objectNormal` exist
 */
export function makeMaterial(opts) {
  const { physical, vertexPars = '', vertexNormal = '', vertex = '', vertexEnd = '', fragmentPars = '', surface = '', ssr = false, foliage = false, cube = false, indoor = false, cabin = '', lights = true, uniforms = {}, name, after = '', defines = {}, fade = null, ...params } = opts; // fade: { value: Vector2 }, metres where it starts to thin out and where it is gone
  const mat = physical ? new THREE.MeshPhysicalMaterial(params) : new THREE.MeshStandardMaterial(params);
  mat.name = name || 'surface';
  mat.userData.uniforms = uniforms; if (fade) mat.fade = fade;
  mat.onBeforeCompile = (s) => {
    Object.assign(s.uniforms, G, uniforms); if (fade) s.uniforms.uFade = fade;
    const useSSR = ssr && quality.ssr;
    s.vertexShader = s.vertexShader
      .replace('#include <common>', `#include <common>\nvarying highp vec3 vWP; varying vec3 vWN; uniform float uTime; uniform vec4 uWind;\n${vertexPars}`)
      .replace('#include <beginnormal_vertex>', `#include <beginnormal_vertex>\n${vertexNormal}`)
      .replace('#include <begin_vertex>', `#include <begin_vertex>\n${vertex}`)
      .replace('#include <project_vertex>', `vWP = (modelMatrix * vec4(transformed, 1.0)).xyz; vWN = normalize(mat3(modelMatrix) * objectNormal);\n#include <project_vertex>\n${vertexEnd}`);
    s.fragmentShader = s.fragmentShader
      .replace('#include <common>', `#define K_SHADOW_Q ${quality.shadowQ}\n#define K_DETAIL ${quality.detail}\n#define K_MSAA ${quality.msaa ? 1 : 0}\n#include <common>\nvarying highp vec3 vWP; varying vec3 vWN;\n${COMMON}${useSSR ? SSR : ''}${cube ? CAR_CUBE : ''}${fade ? 'uniform vec2 uFade;\n' : ''}${fragmentPars}`)
      .replace('#include <emissivemap_fragment>', `${fade ? 'if (kGrain() < (distance(vWP.xz, cameraPosition.xz) - uFade.x) / (uFade.y - uFade.x)) discard;\n' : ''}float kAO = 1.0, kSpecOcc = 1.0, kSun = 1.0; vec3 kTrans = vec3(0.0);
normal = normalize((viewMatrix * vec4(normalize(vWN), 0.0)).xyz) * faceDirection;
#ifdef USE_CLEARCOAT
  clearcoatNormal = normal;
#endif
${surface}`)
      .replace('#include <lights_fragment_maps>', lights ? `
#include <lights_fragment_maps>
{
  vec3 kN = inverseTransformDirection(geometryNormal, viewMatrix), kFace = normalize(vWN) * (gl_FrontFacing ? 1.0 : ${params.side === THREE.DoubleSide && !foliage ? '-1.0' : '1.0'});
  vec3 kV = normalize(cameraPosition - vWP);
  // Sun or moon
  float kNL = dot(${foliage ? 'kN' : 'kFace'}, uSunDir);
  ${foliage ? '' : 'if (kNL > -0.08)'} {
    float sh = ${cabin ? `(${cabin} ? kThrough(vWP) : kShadow(vWP, kFace))` : `${indoor ? 'kIndoors' : 'kShadow'}(vWP, ${foliage ? 'uSunDir * 0.8' : 'kFace'})`} * kCloudShade(vWP) * kSun;
    if (sh > 0.001) {
      ${foliage ? `
      vec3 sun = uSunCol * sh; float wrap = saturate(dot(kN, uSunDir) * 0.62 + 0.38);
      reflectedLight.directDiffuse += sun * wrap * BRDF_Lambert(material.diffuseColor);
      float back = pow(saturate(dot(-kV, uSunDir)), 3.0) * 0.55 + 0.16;
      reflectedLight.directDiffuse += sun * back * kTrans * RECIPROCAL_PI;` : `
      directLight.direction = normalize((viewMatrix * vec4(uSunDir, 0.0)).xyz); directLight.color = uSunCol * sh * smoothstep(-0.08, 0.06, kNL); directLight.visible = true;
      RE_Direct(directLight, geometryPosition, geometryNormal, geometryViewDir, geometryClearcoatNormal, material, reflectedLight);`}
    }
  }
  irradiance += kLamps(vWP, kN);
  if (uHeadCol.x > 0.001) {
    for (int i = 0; i < 2; i++) {
      vec3 L = uHeadPos[i] - vWP; float d2 = dot(L, L); L /= sqrt(d2); float f; float b = kBeam(-L, f);
      if (b > 0.0) {
        directLight.direction = normalize((viewMatrix * vec4(L, 0.0)).xyz); directLight.color = uHeadCol * uHeadOk[i] * b / max(d2, 0.6); directLight.visible = true;
        ${foliage ? 'reflectedLight.directDiffuse += directLight.color * (0.35 + 0.65 * abs(dot(kN, L))) * BRDF_Lambert(material.diffuseColor);' : 'RE_Direct(directLight, geometryPosition, geometryNormal, geometryViewDir, geometryClearcoatNormal, material, reflectedLight);'}
      }
    }
  }
  ${cube ? `if (uCarCubeOn > 0.0) {
    vec3 R = reflect(-kV, kN); radiance = mix(radiance, kCube(R, material.roughness), uCarCubeOn);
    #ifdef USE_CLEARCOAT
      vec3 Rc = reflect(-kV, inverseTransformDirection(geometryClearcoatNormal, viewMatrix)); clearcoatRadiance = mix(clearcoatRadiance, kCube(Rc, material.clearcoatRoughness * 0.6), uCarCubeOn);
    #endif
  }` : ''}
  ${useSSR ? `if (material.roughness < 0.45 && uSSR > 0.5) {
    vec3 R = reflect(-kV, ${ssr === 'lake' ? 'normalize(mix(kN, vec3(0.0, 1.0, 0.0), 0.72))' : 'kN'}); R.y = abs(R.y); vec4 h = kSSR(vWP + kFace * 0.02, R, kHash(gl_FragCoord.xy + fract(uTime) * 61.0), ${ssr === 'lake'});
    radiance = mix(radiance, h.rgb, h.a * smoothstep(0.45, 0.22, material.roughness));
  }` : ''}
  radiance *= kSpecOcc;
}` : '')
      .replace('#include <aomap_fragment>', `reflectedLight.indirectDiffuse *= kAO; reflectedLight.indirectSpecular *= saturate(kAO * 1.15);
#ifdef USE_CLEARCOAT
  clearcoatSpecularIndirect *= saturate(kAO * 1.25);
#endif`)
      .replace('#include <opaque_fragment>', `outgoingLight = min(outgoingLight, vec3(60.0));\n${after}\n#include <opaque_fragment>\ngl_FragColor.rgb = kFog(gl_FragColor.rgb, vWP); if (kBad(gl_FragColor.rgb)) gl_FragColor.rgb = kSky(vec3(0.0, 1.0, 0.0)) * 0.12; if (kBad(vec3(gl_FragColor.a))) gl_FragColor.a = 1.0;`);
  };
  const base = name + '|' + Object.keys(params).join();
  mat.customProgramCacheKey = () => `${base}|${quality.shadowQ}|${quality.ssr}|${quality.detail}|${quality.msaa}`;
  Object.assign(mat.defines, defines);
  live.add(mat);
  return mat;
}
/** Call after changing `quality`: programs that depend on it are rebuilt. */
export function refreshMaterials() {
  for (const m of live) { m.needsUpdate = true; if (m.userData.onQuality) m.userData.onQuality(m); }
}
export const patchedMaterials = live;

/** Compact instancing: position + turn, scale + tint + seed. */
export const INSTANCE_PARS = /* glsl */ `
attribute vec4 iA; attribute vec4 iB;
vec3 kTurn(vec3 v, float a) { float c = cos(a), s = sin(a); return vec3(v.x * c + v.z * s, v.y, v.z * c - v.x * s); }
`;
/** Depth-only material for the shadow scene, with the same vertex movement as its visible twin. */
export function depthMaterial({ vertexPars = '', vertex = '', fragment = '', side = THREE.FrontSide, uniforms = {}, polygonOffset = true } = {}) {
  return new THREE.ShaderMaterial({
    uniforms: { ...G, ...uniforms }, side, colorWrite: false, polygonOffset, polygonOffsetFactor: 1.6, polygonOffsetUnits: 3,
    vertexShader: `uniform float uTime; uniform vec4 uWind;\n${vertexPars}\nvoid main() { vec3 transformed = position; vec3 objectNormal = normal;\n${vertex}\n gl_Position = projectionMatrix * viewMatrix * modelMatrix * vec4(transformed, 1.0); }`,
    fragmentShader: fragment || 'void main() { gl_FragColor = vec4(1.0); }',
  });
}
