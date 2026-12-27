// GLSL shared by everything you can drive on: tile-free texturing, grass, wet film, puddles.

import { LAYER } from './textures.js';
import { RIPPLES } from './shaders.js';

export const GROUND = /* glsl */ `
precision highp sampler2DArray;
uniform sampler2DArray uTexC, uTexN, uRoadC, uRoadN; uniform sampler2D uRipples;
${RIPPLES}
struct KT { vec3 c; float h; vec2 n; float r; float ao; };
/** Sample a tiling layer without visible repeats: two shifted copies chosen by slow noise. */
KT kTile(sampler2DArray tc, sampler2DArray tn, vec2 uv, float layer) {
  KT o; vec4 a, m;
#if K_DETAIL > 0
  vec2 dx = dFdx(uv), dy = dFdy(uv); float l = texture2D(uNoise, uv * 0.037).g * 9.0, i = floor(l), f = l - i;
  vec2 o1 = sin(vec2(3.0, 7.0) * i) * 3.7, o2 = sin(vec2(3.0, 7.0) * (i + 1.0)) * 3.7;
  vec4 a1 = textureGrad(tc, vec3(uv + o1, layer), dx, dy), a2 = textureGrad(tc, vec3(uv + o2, layer), dx, dy);
  f = smoothstep(0.25, 0.75, f - 0.15 * (a1.a - a2.a)); a = mix(a1, a2, f);
  float wide = max(dot(dx, dx), dot(dy, dy)); a = mix(a, textureLod(tc, vec3(uv, layer), 9.0), smoothstep(0.010, 0.30, wide)); // far away only the average is left, so rows of tiles cannot show
  m = f < 0.5 ? textureGrad(tn, vec3(uv + o1, layer), dx, dy) : textureGrad(tn, vec3(uv + o2, layer), dx, dy);
#else
  a = texture(tc, vec3(uv, layer)); m = texture(tn, vec3(uv, layer));
#endif
  o.c = a.rgb; o.h = a.a; o.n = m.xy * 2.0 - 1.0; o.r = m.z; o.ao = m.w; return o;
}
#if K_DETAIL > 1
/** Height of a layer at uv, from the copy that kTile shows there. */
float kRelief(sampler2DArray tc, vec2 uv, vec2 shift, float layer, float lod) { return textureLod(tc, vec3(uv + shift, layer), lod).a; }
/** Real depth: follow the view ray down into the height map, then look back at the sun from where it lands.
    p in metres, V towards the eye with y up out of the surface. Returns the moved p; the sun value gets the self-shadow. */
vec2 kDig(sampler2DArray tc, vec2 p, float scale, float layer, vec3 V, vec3 S, float depth, float dist, out float sun) {
  sun = 1.0; float fade = 1.0 - smoothstep(11.0, 24.0, dist); if (fade <= 0.0 || depth <= 0.0) return p; vec2 uv = p * scale, dx = dFdx(uv), dy = dFdy(uv);
  float size = float(textureSize(tc, 0).x), lod = max(0.0, 0.5 * log2(max(dot(dx, dx), dot(dy, dy)) * size * size)); float l = texture2D(uNoise, uv * 0.037).g * 9.0, i = floor(l + 0.5); vec2 shift = sin(vec2(3.0, 7.0) * i) * 3.7;
  vec2 dir = -V.xz / max(V.y, 0.18) * depth * fade * scale; int n = int(mix(22.0, 8.0, clamp(V.y, 0.0, 1.0))); float st = 1.0 / float(n), t = 0.0, h = kRelief(tc, uv, shift, layer, lod), ph = h, pt = 0.0;
  for (int k = 0; k < 24; k++) { if (k >= n || 1.0 - t <= h) break; pt = t; ph = h; t += st; h = kRelief(tc, uv + dir * t, shift, layer, lod); }
  float a = h - (1.0 - t), b = (1.0 - pt) - ph; t = mix(t, pt, clamp(a / max(a + b, 1e-4), 0.0, 1.0)); uv += dir * t;
  if (S.y > 0.05 && dist < 14.0) { vec2 sd = S.xz / max(S.y, 0.22) * depth * scale; float h0 = 1.0 - t, dark = 0.0; for (int k = 1; k <= 7; k++) { float q = float(k) / 7.0; dark = max(dark, (kRelief(tc, uv + sd * q * (1.0 - h0), shift, layer, lod) - h0 - q * (1.0 - h0) - 0.03) * (1.0 - q * 0.6)); } sun = 1.0 - clamp(dark * 6.0, 0.0, 0.85) * (1.0 - smoothstep(8.0, 14.0, dist)); }
  return uv / scale;
}
/** Grit: the same surface again, much smaller, so nothing goes blurry right in front of the lens. */
void kGrit(inout KT k, sampler2DArray tc, sampler2DArray tn, vec2 uv, float layer, float dist) { float f = 1.0 - smoothstep(2.5, 9.0, dist); if (f <= 0.0) return; vec4 a = texture(tc, vec3(uv * 5.3 + 0.37, layer)), m = texture(tn, vec3(uv * 5.3 + 0.37, layer)); k.n += (m.xy * 2.0 - 1.0) * 0.55 * f; k.c *= 1.0 + (a.a - 0.5) * 0.55 * f; k.r = clamp(k.r + (m.z - 0.8) * 0.4 * f, 0.03, 1.0); }
#endif
KT kMix(KT a, KT b, float t) { a.c = mix(a.c, b.c, t); a.h = mix(a.h, b.h, t); a.n = mix(a.n, b.n, t); a.r = mix(a.r, b.r, t); a.ao = mix(a.ao, b.ao, t); return a; }
/** Height-aware blend: stones poke through sand, grass through gravel. */
float kOver(float t, float ha, float hb) { return smoothstep(0.0, 0.28, t * 1.28 - 0.14 + (hb - ha) * 0.35 * (1.0 - abs(t * 2.0 - 1.0))); }
/** Meadow and lawn: colour drifts over tens of metres so no two verges match. */
KT kGrass(vec2 p, float dry) {
  float a = texture2D(uNoise, p * 0.0043).r, b = texture2D(uNoise, p * 0.021 + 0.3).r, c = texture2D(uNoise, p * 0.0011 + 0.7).g;
  float t = smoothstep(0.38, 0.62, a * 0.6 + b * 0.4 + dry);
  KT g = kTile(uTexC, uTexN, p * 0.42, t > 0.5 ? ${LAYER.meadow}.0 : ${LAYER.grass}.0);
  float e = abs(t - 0.5) * 2.0; g.c = mix(vec3(0.107, 0.124, 0.038) * (0.6 + 0.8 * g.h), g.c, 0.45 + 0.55 * e);
  g.c *= mix(vec3(0.82, 0.80, 0.80), vec3(1.12, 0.96, 0.88), smoothstep(0.3, 0.7, b)) * mix(vec3(0.88, 0.94, 0.9), vec3(1.10, 1.03, 0.94), smoothstep(0.35, 0.65, c));
  return g;
}
float kPuddle(vec2 p, float bias) {
  float a = texture2D(uNoise, p * 0.0127 + 0.13).r, b = texture2D(uNoise, p * 0.061).r;
  return smoothstep(0.585, 0.66, a * 0.72 + b * 0.28 + bias) * uPuddle;
}
/** Water on a surface: darkens, smooths, and fills low spots. Changes albedo, roughness and tilt. */
void kSoak(inout vec3 c, inout float rough, inout vec2 n, vec2 p, float porous, float puddle, float flatness) {
  float w = uWet * flatness; if (w < 0.004) return;
  c *= mix(1.0, mix(0.82, 0.50, porous), w); rough = mix(rough, mix(rough * 0.55, 0.26, 0.62), w); n *= mix(1.0, 0.62, w);
  if (puddle > 0.0) { rough = mix(rough, 0.035, puddle); c *= mix(1.0, 0.62, puddle); n *= 1.0 - puddle * 0.97; vec2 rp = uRain > 0.01 ? kRipples(p) : vec2(0.0); n += rp * (0.10 + 0.28 * puddle) * w; }
}
`;
