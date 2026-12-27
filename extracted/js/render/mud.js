// Mud, turf and stones thrown by the wheels. Each lump is a little body of its own: it flies in an
// arc, tumbles, hits the ground, bounces or sticks, and lies there until it is needed again.

import * as THREE from 'three';
import { G, makeMaterial, depthMaterial } from './shaders.js';
import { shadowScene } from './shadows.js';
import { SURF } from '../world/network.js';
import { lerp, makeRng, smoothstep } from '../util.js';

const N = 2600, F = 12; // lumps, and floats per lump: position + size, axis + angle, colour + squash
const _g = { y: 0, surf: 0 };
const TURN = /* glsl */ `attribute vec4 iA, iB, iC; vec3 kSpin(vec3 v) { float c = cos(iB.w), s = sin(iB.w); return v * c + cross(iB.xyz, v) * s + iB.xyz * dot(iB.xyz, v) * (1.0 - c); }`;
const POSE = 'transformed = kSpin(position); transformed.y *= 1.0 - iC.w; transformed = transformed * iA.w + iA.xyz; objectNormal = kSpin(normal);';

export class Mud {
  constructor(ground) {
    this.ground = ground; this.rng = makeRng(404); this.on = false; this.next = 0; this.live = 0; this.vel = new Float32Array(N * 3); this.spin = new Float32Array(N); this.floor = new Float32Array(N); this.state = new Uint8Array(N); this.age = new Float32Array(N); this.ride = new Float32Array(N); this.hits = 0; this.due = [0, 0, 0, 0];
    const ball = new THREE.IcosahedronGeometry(1, 1), p = ball.attributes.position, r = makeRng(9), seen = new Map(); for (let i = 0; i < p.count; i++) { const k = `${p.getX(i).toFixed(3)},${p.getY(i).toFixed(3)},${p.getZ(i).toFixed(3)}`; if (!seen.has(k)) seen.set(k, r.range(0.62, 1.25)); const s = seen.get(k); p.setXYZ(i, p.getX(i) * s, p.getY(i) * s * 0.8, p.getZ(i) * s); } ball.computeVertexNormals();
    const g = new THREE.InstancedBufferGeometry(); g.setAttribute('position', p); g.setAttribute('normal', ball.attributes.normal); this.ib = new THREE.InstancedInterleavedBuffer(new Float32Array(N * F), F).setUsage(THREE.DynamicDrawUsage); ['iA', 'iB', 'iC'].forEach((n, k) => g.setAttribute(n, new THREE.InterleavedBufferAttribute(this.ib, 4, k * 4))); g.instanceCount = N;
    this.mesh = new THREE.Mesh(g, makeMaterial({ name: 'mud', vertexPars: `${TURN} varying vec3 vMc, vMp;`, vertex: `${POSE} if (distance(iA.xyz, cameraPosition) < 0.45) transformed = iA.xyz; vMc = iC.rgb; vMp = position;`, fragmentPars: 'varying vec3 vMc, vMp;', surface: 'float mn = texture2D(uNoise, vMp.xz * 0.31 + vMp.y * 0.17).r; diffuseColor.rgb = vMc * (0.55 + 0.9 * mn); roughnessFactor = mix(0.95, 0.32, uWet); metalnessFactor = 0.0; kSpecOcc = mix(0.4, 1.0, uWet);' }));
    this.mesh.frustumCulled = false; this.mesh.visible = false; this.mesh.renderOrder = 6; this.shadow = new THREE.Mesh(g, depthMaterial({ vertexPars: TURN, vertex: POSE })); this.shadow.frustumCulled = false; this.shadow.visible = false; this.shadow.layers.mask = 1; this.shadow.matrixWorldAutoUpdate = false; shadowScene.add(this.shadow);
  }
  setOn(on) { this.on = on; if (!on) this.clear(); }
  clear() { this.ib.array.fill(0); this.state.fill(0); this.live = 0; this.mesh.visible = this.shadow.visible = false; G.uMud.value = 0; }
  toss(x, y, z, vx, vy, vz, size, c) {
    const r = this.rng, i = this.next, a = this.ib.array, o = i * F; this.next = (i + 1) % N; this.state[i] = 1; this.age[i] = this.ride[i] = 0; this.live = 5; a[o] = x; a[o + 1] = y; a[o + 2] = z; a[o + 3] = size; const u = r.range(-1, 1), q = r() * 6.283, w = Math.sqrt(1 - u * u); a[o + 4] = w * Math.cos(q); a[o + 5] = u; a[o + 6] = w * Math.sin(q); a[o + 7] = r() * 6.283; const k = r.range(0.65, 1.3); a[o + 8] = c[0] * k; a[o + 9] = c[1] * k; a[o + 10] = c[2] * k; a[o + 11] = 0;
    this.vel[i * 3] = vx; this.vel[i * 3 + 1] = vy; this.vel[i * 3 + 2] = vz; this.spin[i] = r.range(-22, 22); this.floor[i] = y - 0.3;
  }
  /** What each wheel tears loose: more when it spins or slides. `wet` is how damp the ground is: dry soil gives crumbs and dust, only wet soil gives mud. */
  wheels(p, dt, wet, particles, own = true) {
    if (!this.on) return; const r = this.rng, R = p.spec.radius, due = own ? this.due : p.due, muddy = smoothstep(0.10, 0.60, wet); let dirty = 0, most = 0;
    for (let i = 0; i < 4; i++) {
      const w = p.wheels[i]; if (!w.contact || !(w.surf === SURF.GRASS || w.surf === SURF.DIRT || w.surf === SURF.GRAVEL)) { due[i] = 0; continue; }
      const rim = w.omega * R, slip = Math.abs(rim - w.vlong), side = Math.abs(w.vlat), work = Math.min(16, slip * 0.9 + side * 1.1) + Math.max(0, p.speed - 6) * 0.10, soft = w.surf === SURF.DIRT ? 1.25 : w.surf === SURF.GRASS ? 0.8 + 0.6 * wet : 0.55; if (work < 0.7) continue; dirty = Math.max(dirty, work * soft * lerp(0.25, 1.4, muddy)); most = Math.max(most, w.surf === SURF.DIRT ? lerp(0.26, 1, muddy) : w.surf === SURF.GRASS ? lerp(0.12, 0.85, muddy) : lerp(0.10, 0.45, muddy));
      due[i] += work * soft * lerp(w.surf === SURF.GRAVEL ? 18 : 6, 40, muddy) * dt; const n = Math.min(30, Math.floor(due[i])); due[i] -= n; const spin = Math.sign(rim - w.vlong) || 1, throwV = Math.min(17, 1.6 + Math.abs(rim) * 0.34 + slip * 0.42), slideX = w.sdx * Math.sign(w.vlat), slideZ = w.sdz * Math.sign(w.vlat);
      for (let k = 0; k < n; k++) {
        const up = r.range(0.25, 1.05), v = throwV * r.range(0.35, 1.0), back = -spin * Math.cos(up) * v, h = Math.sin(up) * v * 0.72 + r.range(0.3, 1.2), sx = Math.min(7, side * 0.55) * r.range(0.2, 1), jx = r.range(-0.9, 0.9) + r.range(-0.12, 0.12) * v; const px = w.px - w.fwx * spin * R * 0.55 + w.sdx * r.range(-0.11, 0.11), pz = w.pz - w.fwz * spin * R * 0.55 + w.sdz * r.range(-0.11, 0.11);
        const big = r() ** 3.2, turf = w.surf === SURF.GRASS && r() < 0.34 - 0.18 * wet, stone = w.surf === SURF.GRAVEL || r() < 0.05, c = turf ? [0.050, 0.068, 0.018] : stone ? [0.17, 0.155, 0.135] : wet > 0.4 ? [0.036, 0.024, 0.014] : [0.066, 0.044, 0.027];
        this.toss(px, w.py + r.range(0.03, 0.16), pz, p.vx * 0.42 + w.fwx * back + slideX * sx + w.sdx * jx, h, p.vz * 0.42 + w.fwz * back + slideZ * sx + w.sdz * jx, (stone ? 0.007 : 0.011) + big * (stone ? 0.020 : lerp(0.026, 0.062, muddy)), c);
      }
      if (r() < dt * work * soft * 3.5) { const g = wet > 0.4 ? 0.10 : 0.20; particles.emit(px0(w, spin, R), w.py + 0.14, pz0(w, spin, R), p.vx * 0.35 - w.fwx * spin * throwV * 0.35, r.range(0.8, 2.2) + throwV * 0.12, p.vz * 0.35 - w.fwz * spin * throwV * 0.35, 0.16, 1.5 + throwV * 0.10, r.range(0.35, 0.85), 0.16 + 0.20 * wet, g * 1.25, g * 0.92, g * 0.64, 2); }
    }
    // The bodywork collects it; rain rinses it off again.
    if (!own) return; const m = G.uMud; if (dirty && m.value < most) m.value = Math.min(most, m.value + dirty * dt * 0.017); else m.value = Math.max(0, m.value - dt * (G.uRain.value * 0.006 * (dirty > 0.5 ? 0 : 1) + (1 - muddy) * smoothstep(3, 25, p.speed) * 0.0025)); // on dry ground it stays a film of dust, and old mud dries and flakes off
  }
  /** `cars` are the solid cars nearby: lumps rebound off them, or slide off if they land on top. */
  update(dt, cars) {
    if (!this.on) return; this.live -= dt; this.mesh.visible = this.shadow.visible = this.any(); if (this.live <= 0) return; const a = this.ib.array, V = this.vel; let flying = 0;
    for (let i = 0; i < N; i++) {
      if (this.state[i] !== 1) continue; const o = i * F, v = i * 3, drag = 1 - dt * (0.25 + 0.012 / (a[o + 3] + 0.006)) * 0.5; const x0 = a[o], y0 = a[o + 1], z0 = a[o + 2]; flying++; this.age[i] += dt; V[v + 1] -= 9.81 * dt; V[v] *= drag; V[v + 1] *= drag; V[v + 2] *= drag; a[o] += V[v] * dt; a[o + 1] += V[v + 1] * dt; a[o + 2] += V[v + 2] * dt; a[o + 7] += this.spin[i] * dt;
      for (const c of cars) if (c.near(a[o], a[o + 2]) && c.bounce(a, o, V, v, x0, y0, z0, Math.min(0.04, a[o + 3]), dt, this.age[i] > 0.10, 0.22)) { this.hits++; this.spin[i] *= -0.7; this.ride[i] += dt; if (this.ride[i] > 1.2) { a[o + 3] *= Math.exp(-dt * 6); if (a[o + 3] < 0.003) { a[o + 3] = 0; this.state[i] = 2; } } }
      if (V[v + 1] < 0 && a[o + 1] < this.floor[i] + 0.9) { const y = this.ground.sample(a[o], a[o + 2], a[o + 1] + 0.6, _g).y; this.floor[i] = y; if (a[o + 1] <= y + a[o + 3] * 0.4) { a[o + 1] = y + a[o + 3] * 0.35; const hard = _g.surf === SURF.ASPHALT || _g.surf === SURF.PAVING; if (V[v + 1] < -2.2 && this.rng() < (hard ? 0.7 : 0.35)) { V[v + 1] *= -0.24; V[v] *= 0.5; V[v + 2] *= 0.5; this.spin[i] *= 0.6; } else { this.state[i] = 2; a[o + 11] = lerp(0.25, 0.6, this.rng()); } } }
      for (const c of cars) if (c.near(a[o], a[o + 2]) && c.holds(a[o], a[o + 1], a[o + 2])) { a[o + 3] = 0; this.state[i] = 2; } // squeezed between wheel, floor and ground: gone before it is drawn
    }
    if (flying) this.live = Math.max(this.live, 0.5); this.ib.needsUpdate = true;
  }
  any() { return this.state[this.next === 0 ? N - 1 : this.next - 1] !== 0; }
}
const px0 = (w, s, R) => w.px - w.fwx * s * R * 0.7, pz0 = (w, s, R) => w.pz - w.fwz * s * R * 0.7;

