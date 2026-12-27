// Weather states and everything that moves through the air: rain, spray, dust, tire smoke,
// plus the marks tires leave behind.

import * as THREE from 'three';
import { G } from './shaders.js';
import { clamp, damp, lerp, makeRng } from '../util.js';

export const WEATHER = {
  clear: { cover: 0.35, over: 0.0, mist: 0, haze: 0.12, gloom: 0, rain: 0, wet: 0, soil: 0, puddle: 0, wind: 0.7 },
  overcast: { cover: 0.86, over: 0.94, mist: 0.00012, haze: 0.38, gloom: 0.15, rain: 0, wet: 0, soil: 0.04, puddle: 0, wind: 1.0 },
  fog: { cover: 0.80, over: 0.97, mist: 0.0078, haze: 0.5, gloom: 0.10, rain: 0, wet: 0.16, soil: 0.14, puddle: 0, wind: 0.25 },
  rain: { cover: 0.95, over: 1.0, mist: 0.00075, haze: 0.6, gloom: 0.75, rain: 1, wet: 1, soil: 1, puddle: 1, wind: 1.7 },
};
export class Weather {
  constructor() { this.now = { ...WEATHER.clear }; this.kind = 'clear'; this.effects = 1; }
  set(kind, instant) { this.kind = kind; if (instant) Object.assign(this.now, WEATHER[kind]); }
  update(dt) {
    const w = this.now, t = WEATHER[this.kind]; for (const k in t) { const rate = k === 'wet' || k === 'puddle' ? (t[k] > w[k] ? 0.16 : 0.035) : k === 'soil' ? (t[k] > w[k] ? 0.04 : 0.008) : 0.35; /* the ground soaks and dries slower than the road */ w[k] = damp(w[k], t[k], rate, dt); if (Math.abs(w[k] - t[k]) < 1e-5) w[k] = t[k]; }
    G.uWet.value = w.wet; G.uPuddle.value = w.puddle; G.uRain.value = w.rain * (this.effects > 0 ? 1 : 0); G.uWind.value.set(0.83, 0.55, w.wind, 0); const h = lerp(0.5, 2.6, w.haze); G.uHaze.value.set(0.000030 * h + 0.0000075, 0.000034 * h + 0.000015, 0.000040 * h + 0.000034).multiplyScalar(1); G.uFog.value.set(w.mist, w.mist > 0.003 ? 0.012 : 0.004, 8, 0);
  }
}

/** Falling rain: a box of streaks that wraps round the camera, computed on the GPU. */
export class Rain {
  constructor() {
    const N = 9000, g = new THREE.InstancedBufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute([-1, 0, 0, 1, 0, 0, 1, 1, 0, -1, 1, 0], 3)); g.setIndex([0, 1, 2, 0, 2, 3]); const r = makeRng(5), s = new Float32Array(N * 4); for (let i = 0; i < N * 4; i++) s[i] = r(); g.setAttribute('iS', new THREE.InstancedBufferAttribute(s, 4)); this.max = N;
    this.u = { uTime: G.uTime, uSkyLut: G.uSkyLut, uVel: { value: new THREE.Vector3() }, uAmt: { value: 0 }, uHeadPos: G.uHeadPos, uHeadFwd: G.uHeadFwd, uHeadCol: G.uHeadCol, uFall: { value: new THREE.Vector3() }, uCarInv: { value: new THREE.Matrix4() }, uCarHalf: { value: new THREE.Vector3() } };
    this.mesh = new THREE.Mesh(g, new THREE.ShaderMaterial({ uniforms: this.u, transparent: true, depthWrite: false, vertexShader: /* glsl */ `attribute vec4 iS; uniform float uTime, uAmt; uniform vec3 uVel, uFall; uniform mat4 uCarInv; uniform vec3 uCarHalf; varying float vA; varying vec3 vP;
      void main() { vec3 box = vec3(26.0, 16.0, 26.0); vec3 p = iS.xyz * box + uFall; p = mod(p - cameraPosition + box * 0.5, box) - box * 0.5; vec3 w = p + cameraPosition, dir = normalize(uVel), toC = normalize(-p); vec3 side = normalize(cross(dir, toC)); float d = length(p), L = 0.42 + 0.025 * length(uVel); w += dir * (position.y - 0.5) * L + side * position.x * (0.0016 + d * 0.00042);
        vec3 q = abs((uCarInv * vec4(w, 1.0)).xyz) - uCarHalf; vA = uAmt * smoothstep(13.0, 6.0, d) * smoothstep(0.8, 3.2, d) * step(0.0, max(q.x, max(q.y, q.z))) * (0.35 + 0.65 * iS.w); vP = w; gl_Position = projectionMatrix * viewMatrix * vec4(w, 1.0); }`,
      fragmentShader: /* glsl */ `uniform sampler2D uSkyLut; uniform vec3 uHeadPos[2], uHeadFwd, uHeadCol; varying float vA; varying vec3 vP; void main() { vec3 c = texture2D(uSkyLut, vec2(0.4, 0.72)).rgb * 1.25; vec3 L = vP - uHeadPos[0]; float d2 = dot(L, L), f = dot(L / sqrt(d2), uHeadFwd); c += uHeadCol * pow(max(f, 0.0), 40.0) / max(d2, 4.0) * 0.18; gl_FragColor = vec4(c, vA * 0.26); }` }));
    this.mesh.frustumCulled = false; this.mesh.renderOrder = 90; this.fall = new THREE.Vector3(); this.level = 1;
  }
  update(dt, amount, carVel, car, half) {
    const u = this.u; this.mesh.visible = amount > 0.02 && this.level > 0; if (!this.mesh.visible) return; this.mesh.geometry.instanceCount = Math.round(this.max * clamp(amount, 0, 1) * this.level); u.uVel.value.set(1.6, -10.5, 1.0); this.fall.addScaledVector(u.uVel.value, dt); this.fall.y %= 16; this.fall.x %= 26; this.fall.z %= 26; u.uFall.value.copy(this.fall); u.uVel.value.x -= carVel.x * 0.85; u.uVel.value.z -= carVel.z * 0.85; u.uAmt.value = clamp(amount, 0, 1); u.uCarInv.value.copy(car).invert(); u.uCarHalf.value.copy(half);
  }
}

/** Soft sprites for spray, smoke, dust and sparks. Fixed pool, one draw call. */
export class Particles {
  constructor(n = 1400) {
    this.n = n; const g = new THREE.InstancedBufferGeometry(); g.setAttribute('position', new THREE.Float32BufferAttribute([-1, -1, 0, 1, -1, 0, 1, 1, 0, -1, 1, 0], 3)); g.setIndex([0, 1, 2, 0, 2, 3]); this.ib = new THREE.InstancedInterleavedBuffer(new Float32Array(n * 8), 8).setUsage(THREE.DynamicDrawUsage); g.setAttribute('iP', new THREE.InterleavedBufferAttribute(this.ib, 4, 0)); g.setAttribute('iC', new THREE.InterleavedBufferAttribute(this.ib, 4, 4)); g.instanceCount = 0;
    this.d = new Float32Array(n * 14); this.next = 0; this.live = 0; this.rng = makeRng(17); this.level = 1;
    this.mesh = new THREE.Mesh(g, new THREE.ShaderMaterial({ transparent: true, depthWrite: false, uniforms: { uSkyLut: G.uSkyLut, uSunCol: G.uSunCol, uNoise: G.uNoise, uPrevDepth: G.uPrevDepth, uPrevScale: G.uPrevScale, uNear: { value: 1.2 }, uRes: { value: new THREE.Vector2(1, 1) } }, vertexShader: 'attribute vec4 iP, iC; varying vec2 vQ; varying vec4 vC; varying float vZ, vS; void main() { vQ = position.xy; vC = iC; vec4 m = viewMatrix * vec4(iP.xyz, 1.0); m.xy += position.xy * iP.w; vZ = -m.z; vS = iP.w; gl_Position = projectionMatrix * m; }',
      fragmentShader: 'uniform sampler2D uSkyLut, uNoise, uPrevDepth; uniform vec3 uSunCol; uniform vec2 uPrevScale, uRes; uniform float uNear; varying vec2 vQ; varying vec4 vC; varying float vZ, vS; void main() { float r = dot(vQ, vQ); if (r > 1.0) discard; float n = texture2D(uNoise, vQ * 0.09 + vC.xy * 7.0 + vC.a * 0.13).g; float a = pow(1.0 - r, 1.5) * (0.45 + 0.9 * n) * vC.a; float z = texture2D(uPrevDepth, gl_FragCoord.xy / uRes * uPrevScale).r; a *= clamp((z - vZ) / (vS * 0.6 + 0.05), 0.0, 1.0) * smoothstep(uNear * 0.35, uNear, vZ); vec3 l = texture2D(uSkyLut, vec2(0.5, 0.80)).rgb * 2.6 + uSunCol * 0.13; gl_FragColor = vC.r > 2.5 ? vec4(mix(vec3(1.0, 0.13, 0.015) * 3.0, vec3(1.0, 0.56, 0.16) * 9.0, vC.g * (1.0 - r)), min(a * 1.5, 1.0)) : vC.r > 1.5 ? vec4(vec3(1.0, 0.55, 0.16) * 9.0, vC.a * (1.0 - r)) : vec4(vC.rgb * l, a); if (!(gl_FragColor.a >= 0.0)) discard; }' }));
    this.mesh.frustumCulled = false; this.mesh.renderOrder = 80;
  }
  /** kind: 0 spray, 1 smoke, 2 dust, 3 spark (r = 2), 4 flame (r = 3, g = how hot) */
  emit(x, y, z, vx, vy, vz, size, grow, life, alpha, r, g, b, kind = 0) { if (this.level <= 0) return; const i = this.next, o = i * 14, d = this.d; this.next = (i + 1) % this.n; d[o] = x; d[o + 1] = y; d[o + 2] = z; d[o + 3] = vx; d[o + 4] = vy; d[o + 5] = vz; d[o + 6] = size; d[o + 7] = grow; d[o + 8] = life; d[o + 9] = life; d[o + 10] = alpha; d[o + 11] = r; d[o + 12] = g; d[o + 13] = b; }
  update(dt, cars) {
    const d = this.d, a = this.ib.array; let k = 0; for (let i = 0; i < this.n; i++) { const o = i * 14; if (d[o + 8] <= 0) continue; d[o + 8] -= dt; if (d[o + 8] <= 0) continue; const spark = d[o + 11] > 1.5 && d[o + 11] < 2.5, f = Math.exp(-dt * (spark ? 0.4 : 1.9)); d[o + 3] *= f; d[o + 4] = d[o + 4] * f - (spark ? 9.8 : 0) * dt; d[o + 5] *= f; d[o] += (d[o + 3] + (spark ? 0 : G.uWind.value.x * G.uWind.value.z * 0.5)) * dt; d[o + 1] += d[o + 4] * dt; d[o + 2] += (d[o + 5] + (spark ? 0 : G.uWind.value.y * G.uWind.value.z * 0.5)) * dt; if (cars) for (const c of cars) c.push(d, o); d[o + 6] += d[o + 7] * dt; const t = d[o + 8] / d[o + 9], q = k++ * 8; a[q] = d[o]; a[q + 1] = d[o + 1]; a[q + 2] = d[o + 2]; a[q + 3] = d[o + 6]; a[q + 4] = d[o + 11]; a[q + 5] = d[o + 12]; a[q + 6] = d[o + 13]; a[q + 7] = d[o + 10] * Math.min(1, t * 1.6) * Math.min(1, (1 - t) * 9); }
    this.mesh.geometry.instanceCount = k; this.mesh.visible = k > 0; if (k) { this.ib.clearUpdateRanges(); this.ib.addUpdateRange(0, k * 8); this.ib.needsUpdate = true; }
  }
  /** Sprays, smoke and dust from one set of wheels. */
  wheels(phys, dt, wet) {
    const r = this.rng, v = phys.speed; for (let i = 0; i < 4; i++) { const w = phys.wheels[i]; if (!w.contact) continue; const paved = w.surf === 0 || w.surf === 4; const back = -0.25;
      if (paved && wet > 0.25 && v > 6) { const rate = wet * (v - 5) * 1.5 * (1 + w.puddle * 2.2); if (r() < rate * dt) { const h = 0.10 + 0.0012 * v; this.emit(w.px - w.fwx * 0.35, w.py + 0.1, w.pz - w.fwz * 0.35, phys.vx * 0.45 + r.range(-1, 1), 0.7 + v * 0.045 * (1 + w.puddle) * r(), phys.vz * 0.45 + r.range(-1, 1), 0.16 + h, 1.6 + v * 0.03, r.range(0.35, 0.75), clamp(0.05 + v * 0.0042, 0, 0.21) * wet, 0.9, 0.94, 1.0); } }
      const slide = w.slideSpeed; if (paved && slide > 3.2 && wet < 0.4) { if (r() < Math.min(1, slide * 0.10) * dt * 26) this.emit(w.px, w.py + 0.12, w.pz, phys.vx * 0.2 + r.range(-0.6, 0.6), r.range(0.4, 1.2), phys.vz * 0.2 + r.range(-0.6, 0.6), 0.22, 1.5, r.range(0.8, 1.7), clamp(slide * 0.016, 0.05, 0.26), 0.88, 0.89, 0.92, 1); }
      if (!paved && v > 3 && phys.soil < 0.35 && this.dust !== 0) { const grass = w.surf === 2, rate = (grass ? 0.35 : 1.7) * (1 - phys.soil * 2.8) * (v * 0.5 + slide * 2); if (r() < rate * dt) this.emit(w.px + w.fwx * back, w.py + 0.08, w.pz + w.fwz * back, phys.vx * 0.25 + r.range(-0.8, 0.8), r.range(0.3, 1.4), phys.vz * 0.25 + r.range(-0.8, 0.8), 0.2, 1.3, r.range(0.6, 1.4), clamp(0.05 + v * 0.004, 0, grass ? 0.09 : 0.22), 0.52, 0.43, 0.32, 2); } }
  }
  sparks(x, y, z, vx, vz, n) { const r = this.rng; for (let i = 0; i < n; i++) this.emit(x, y, z, vx * 0.6 + r.range(-3, 3), r.range(0.5, 4), vz * 0.6 + r.range(-3, 3), r.range(0.010, 0.022), 0, r.range(0.25, 0.7), 1, 2, 1, 0, 3); }
}

/** Black lines on the road: four ribbons in one ring buffer. */
export class SkidMarks {
  constructor(max = 1400, soft = false) {
    this.soft = soft; // ruts in soil and grass instead of rubber on asphalt
    this.max = max; const g = new THREE.BufferGeometry(); this.p = new THREE.BufferAttribute(new Float32Array(max * 12), 3).setUsage(THREE.DynamicDrawUsage); this.a = new THREE.BufferAttribute(new Float32Array(max * 4), 1).setUsage(THREE.DynamicDrawUsage); g.setAttribute('position', this.p); g.setAttribute('aA', this.a); const idx = new Uint32Array(max * 6); for (let i = 0; i < max; i++) idx.set([i * 4, i * 4 + 1, i * 4 + 2, i * 4 + 1, i * 4 + 3, i * 4 + 2], i * 6); g.setIndex(new THREE.BufferAttribute(idx, 1));
    this.mesh = new THREE.Mesh(g, new THREE.ShaderMaterial({ transparent: true, depthWrite: false, side: THREE.DoubleSide, polygonOffset: true, polygonOffsetFactor: -3, polygonOffsetUnits: -8, uniforms: { uNoise: G.uNoise }, vertexShader: 'attribute float aA; varying float vA; varying vec3 vW; void main() { vA = aA; vW = position; gl_Position = projectionMatrix * viewMatrix * vec4(position, 1.0); }', fragmentShader: 'uniform sampler2D uNoise; varying float vA; varying vec3 vW; void main() { float n = texture2D(uNoise, vW.xz * 0.9).g; gl_FragColor = vec4(RUBBER, vA * (0.55 + 0.6 * n)); }'.replace('RUBBER', soft ? '0.030, 0.020, 0.012' : '0.004, 0.004, 0.005') })); this.mesh.frustumCulled = false; this.mesh.renderOrder = 7; this.i = 0; this.last = [0, 1, 2, 3].map(() => ({ on: false, x0: 0, y0: 0, z0: 0, x1: 0, y1: 0, z1: 0, a: 0, px: 0, pz: 0 }));
  }
  /** `last` remembers where each wheel was: one set per car. */
  update(phys, width, last = this.last) {
    let dirty = false; for (let k = 0; k < 4; k++) {
      const w = phys.wheels[k], L = last[k], on = w.contact && (this.soft ? (w.surf === 2 || w.surf === 3) && phys.speed + w.slideSpeed > 1.5 : (w.surf === 0 || w.surf === 4) && w.slideSpeed > 1.8 && phys.wet < 0.45); if (!on) { L.on = false; continue; }
      const a = this.soft ? clamp((w.surf === 3 ? 0.10 : 0.02) + w.slideSpeed * lerp(0.05, 0.10, phys.soil) + phys.soil * (w.surf === 3 ? 0.50 : 0.36), 0, 0.85) /* dry ground hardly takes a print */ : clamp(w.slideSpeed * 0.07, 0.05, 0.62) * (1 - phys.wet), hx = w.sdx * width * 0.42, hz = w.sdz * width * 0.42, x0 = w.px + hx, z0 = w.pz + hz, x1 = w.px - hx, z1 = w.pz - hz, y = w.py + 0.014; if (L.on && (w.px - L.px) ** 2 + (w.pz - L.pz) ** 2 < 0.09) continue;
      if (L.on && (w.px - L.px) ** 2 + (w.pz - L.pz) ** 2 < 25) { const i = this.i; this.i = (i + 1) % this.max; this.p.array.set([L.x0, L.y0, L.z0, L.x1, L.y1, L.z1, x0, y, z0, x1, y, z1], i * 12); this.a.array.set([L.a, L.a, a, a], i * 4); this.p.addUpdateRange(i * 12, 12); this.a.addUpdateRange(i * 4, 4); dirty = true; }
      L.on = true; L.x0 = x0; L.z0 = z0; L.x1 = x1; L.z1 = z1; L.y0 = L.y1 = y; L.a = a; L.px = w.px; L.pz = w.pz;
    }
    if (dirty) { this.p.needsUpdate = true; this.a.needsUpdate = true; }
  }
  clear() { this.a.array.fill(0); this.a.clearUpdateRanges(); this.a.needsUpdate = true; for (const l of this.last) l.on = false; }
}
