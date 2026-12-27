// Cameras: chase, bonnet, cockpit, free orbit, and the slow camera behind the menus.

import * as THREE from 'three';
import { clamp, damp, lerp, smoothstep, wrapAngle, noise2 } from './util.js';

export const MODES = ['chase', 'hood', 'cockpit', 'orbit'];

export class CameraRig {
  constructor(camera, ground) {
    this.cam = camera; this.ground = ground; this.mode = 'chase'; this.fov = 62; this.shake = 1; this.yaw = 0; this.pitch = 0.22; this.dist = 6; this.orbitYaw = 0.6; this.orbitPitch = 0.22; this.orbitDist = 6.2; this.lookYaw = 0; this.lookBack = false; this.g = { y: 0 }; this.p = new THREE.Vector3(); this.t = new THREE.Vector3(); this.v = new THREE.Vector3(); this.q = new THREE.Quaternion(); this.qe = new THREE.Quaternion(); this.e = new THREE.Euler(); this.tilt = 0; this.dive = 0; this.kick = 0; this.showAngle = -0.42; this.clock = 0; this.snap = true; this.height = 0; this.yv = 0; this.fovNow = 62;
  }
  /** Out of the car (looking that way) or back in: the view glides over. */
  step(yaw) { const c = this.cam; if (yaw === null) { this.foot = null; this.snap = true; } else { this.fy = yaw; this.fp = 0.16; this.fd = 1.2; this.footY = null; } this.fromP = c.position.clone(); this.fromQ = c.quaternion.clone(); this.glide = 1; }
  /** Behind somebody's shoulder, or through their eyes. */
  walk(dt, W, world) {
    const c = this.cam, fast = smoothstep(2.5, 5.4, W.v); this.foot = W; this.clock += dt; this.footY = this.footY === null || this.footY === undefined || Math.abs(this.footY - W.y) > 2.5 ? W.y : damp(this.footY, W.y, 13, dt); this.kick = damp(this.kick, 0, 6, dt); const y = this.footY, back = this.lookBack ? Math.PI : 0, a = this.fy + back, s = Math.sin(a), k = Math.cos(a), sh = this.shake * this.kick * 0.05, sx = noise2(this.clock * 17, 1.3) * sh, sy = noise2(this.clock * 19, 7.7) * sh, aim = (W.aimK = W.aiming || W.aimK > 0.002 ? damp(W.aimK || 0, W.aiming ? 1 : 0, 11, dt) : 0); let fov = this.fov;
    const down = smoothstep(0, 0.7, W.hurt > 0.55 ? 1 : 0); if (this.first && !W.change && !W.up && !(W.me.fall && !this.headset)) { const bob = Math.sin(W.me.phase * Math.PI * 4) * 0.018 * Math.min(1, W.v / 2) * (this.shake > 0 ? 1 : 0); this.t.set(W.x + s * 0.07 + sx, y + lerp(1.64, 0.45, down) + bob + sy, W.z + k * 0.07); c.position.copy(this.t); this.e.set(-this.fp, a + Math.PI, 0, 'YXZ'); c.quaternion.setFromEuler(this.e); c.near = 0.05; fov = this.fov + 6 + fast * 4; } else {
      const me = W.change ? W.me : W, px = me.x, pz = me.z, cp = Math.cos(this.fp), sp = Math.sin(this.fp), room = W.place, far = lerp(room ? 1.9 : lerp(2.7, 3.3, fast), 1.35, aim), side = lerp(room ? -0.28 : -0.38, -0.55, aim), tx = px + k * side, tz = pz - s * side, ty = y + (this.low = damp(this.low ?? 1.52, W.me.fall && W.me.fall.w < 0.6 ? 0.85 : 1.52, 4, dt)) + (W.me.fall && W.me.fall.up < 0 ? Math.max(0, W.me.fall.py - y - 1) : 0); let d = far; const q = (this.pt ||= { x: 0, y: 0, z: 0 });
      for (let u = 0.25; u <= far + 0.24; u += 0.17) { const x = px + (tx - px) * Math.min(1, u * 1.5) - s * cp * u, z = pz + (tz - pz) * Math.min(1, u * 1.5) - k * cp * u, h = ty + sp * u; q.x = x; q.z = z; q.y = h - 0.6; if (world.interiors?.push(q, 0.13) || world.colliders.blocks(x, h, z, 0.13)) { d = Math.max(W.me.fall ? 1.7 : 0.35, u - 0.24); break; } } this.fd = d < (this.fd ?? far) ? d : damp(this.fd, d, 5, dt); d = this.fd;
      const x = px + (tx - px) * Math.min(1, d * 1.5) - s * cp * d, z = pz + (tz - pz) * Math.min(1, d * 1.5) - k * cp * d; let h = ty + sp * d; this.ground.sample(x, z, h + 0.6, this.g); h = Math.max(h, this.g.y + 0.22); const b = W.box; if (b?.active) { const ex = x - b.x, ez = z - b.z, k = Math.min(1, (b.hx + 0.55 - Math.abs(ex * b.c - ez * b.s)) / 0.45, (b.hz + 0.55 - Math.abs(ex * b.s + ez * b.c)) / 0.45); if (k > 0 && h < b.y1 + 0.45) h = lerp(h, b.y1 + 0.45, k); } /* over my own car, not through it */ if (room) h = Math.min(h, room.floor + (room.high || 2.45) - 0.15); c.position.set(x + sx, h + sy, z); this.e.set(-this.fp * 0.92, a + Math.PI, 0, 'YXZ'); c.quaternion.setFromEuler(this.e); c.near = 0.08; fov = this.fov - 4 + fast * 5;
    }
    if (aim) fov /= lerp(1, W.zoom || 1.25, aim); this.fovNow = damp(this.fovNow, fov, aim ? 14 : 6, dt); this.ease(dt); this.setLens(this.fovNow); c.updateMatrixWorld();
  }
  /** Behind another player, in their car or on foot. */
  watch(dt, W, world) {
    const c = this.cam, s = W.spot; if (s.foot) { if (W.cut) { this.fy = s.yaw; this.fp = 0.16; this.fd = 1.2; this.footY = null; this.first = false; W.cut = false; } const w = W.walker; if ((w.look = (w.look ?? 9) + dt) > 1.6) this.fy = wrapAngle(this.fy + wrapAngle(s.yaw - this.fy) * (1 - Math.exp(-1.6 * dt))); this.first = false; this.walk(dt, w, world); return; } this.foot = null; this.clock += dt;
    if ((this.lookHold = (this.lookHold || 0) - dt) < 0) this.lookYaw = damp(this.lookYaw, 0, 2, dt); const want = s.yaw + wrapAngle(s.travel - s.yaw) * 0.62, fast = smoothstep(18, 62, s.v); if (W.cut) { this.yaw = want; W.cut = false; } this.yaw += wrapAngle(want - this.yaw) * (1 - Math.exp(-dt * lerp(2.6, 5.4, smoothstep(2, 22, s.v)))); const a = this.yaw + this.lookYaw, d = 6.3 + fast * 0.8, y = (s.tall || 1.5) * 0.95 + 0.9; this.p.set(s.x - Math.sin(a) * d, s.y + y, s.z - Math.cos(a) * d); this.ground.sample(this.p.x, this.p.z, this.p.y + 1, this.g); this.p.y = Math.max(this.p.y, this.g.y + 0.55); c.position.copy(this.p); this.t.set(s.x + Math.sin(a) * 2.2, s.y + (s.tall || 1.5) * 0.62 + 0.1, s.z + Math.cos(a) * 2.2); c.up.set(0, 1, 0); c.lookAt(this.t); c.near = 0.2; this.fovNow = damp(this.fovNow, this.fov + fast * 9, 5, dt); this.setLens(this.fovNow); c.updateMatrixWorld();
  }
  ease(dt) { if (!(this.glide > 0)) return; this.glide -= dt / 0.6; const c = this.cam, k = smoothstep(0, 1, Math.max(0, this.glide)); if (c.position.distanceTo(this.fromP) > 25) { this.glide = 0; return; } c.position.lerp(this.fromP, k); c.quaternion.slerp(this.fromQ, k); }
  /** The menu's view of a person. */
  portrait(dt, at, t, side) { const c = this.cam, a = at.yaw + 0.25 + Math.sin(t * 0.23) * 0.3, d = 3.1, x = Math.sin(a), z = Math.cos(a); c.position.set(at.x + x * d + z * side * 0.45, at.y + 1.28, at.z + z * d - x * side * 0.45); this.t.set(at.x + z * side * 0.45, at.y + 0.98, at.z - x * side * 0.45); c.up.set(0, 1, 0); c.lookAt(this.t); c.near = 0.1; this.setLens(38); c.updateMatrixWorld(); this.snap = true; }
  next() { if (this.foot) { this.first = !this.first; return; } this.mode = MODES[(MODES.indexOf(this.mode) + 1) % MODES.length]; this.snap = true; }
  get inside() { return !this.foot && this.mode === 'cockpit'; }
  drag(dx, dy) { if (this.foot) { const k = 1 / lerp(1, this.foot.zoom || 1.25, this.foot.aimK || 0); /* finer the closer it looks */ this.fy = wrapAngle(this.fy - dx * 0.0042 * k); this.fp = clamp(this.fp + dy * 0.0036 * k, -1.1, 1.25); this.foot.look = 0; } else if (this.mode === 'orbit') { this.orbitYaw -= dx * 0.005; this.orbitPitch = clamp(this.orbitPitch + dy * 0.004, -0.08, 1.35); } else { this.lookYaw = clamp(this.lookYaw - dx * 0.004, -2.6, 2.6); this.lookHold = 1.2; } }
  /** Through my own eyes: chosen, or because of a scope. */
  get first() { return this.eyes || !!this.scope; }
  set first(v) { this.eyes = v; }
  zoom(d) { if (this.foot) this.first = d < 0; else if (this.mode === 'orbit') this.orbitDist = clamp(this.orbitDist * (1 + d * 0.0012), 3.4, 22); }
  bump(amount) { this.kick = Math.min(1.6, this.kick + amount); }

  update(dt, car, phys, meta) {
    const c = this.cam, r = car.root, spec = car.spec; this.clock += dt; const v = phys.speed, fast = smoothstep(18, 62, v); if ((this.lookHold = (this.lookHold || 0) - dt) < 0) this.lookYaw = damp(this.lookYaw, 0, 3.5, dt); let fov = this.fov; const back = this.lookBack ? Math.PI : 0;
    const rough = phys.surface === 0 || phys.surface === 4 ? 0.15 : 1; const sh = this.shake * (0.0016 * fast + 0.0055 * rough * smoothstep(2, 16, v)) + this.shake * this.kick * 0.05; this.kick = damp(this.kick, 0, 6, dt); const n = this.clock * 17, sx = noise2(n, 1.3) * sh, sy = noise2(n * 1.1, 7.7) * sh;
    const heading = Math.atan2(phys.fx, phys.fz_);
    if (this.mode === 'chase') {
      // Trail behind the direction of travel, so a slide shows the car's flank.
      const travel = v > 3 && phys.vlong > 0 ? Math.atan2(phys.vx, phys.vz) : heading, want = heading + wrapAngle(travel - heading) * 0.62 + (phys.vlong < -2 ? 0 : 0); if (this.snap) { this.yaw = want; this.height = r.position.y; } this.yaw += wrapAngle(want - this.yaw) * (1 - Math.exp(-dt * lerp(3.2, 6.2, smoothstep(2, 22, v)))); const base = lerp(5.15, 5.75, smoothstep(4.3, 4.9, spec.length)) + spec.height * 0.35; this.dist = damp(this.snap ? base : this.dist, base + fast * 0.55 + clamp(phys.longG, -1, 1) * 0.38, 3.5, dt); this.height = damp(this.height, r.position.y, 16, dt);
      const a = this.yaw + this.lookYaw + back, y = spec.height * 0.95 + 0.62; this.p.set(r.position.x - Math.sin(a) * this.dist, this.height + y, r.position.z - Math.cos(a) * this.dist); this.t.set(r.position.x + Math.sin(a) * 2.2, this.height + spec.height * 0.62 + 0.1, r.position.z + Math.cos(a) * 2.2); this.ground.sample(this.p.x, this.p.z, this.p.y + 1, this.g); this.p.y = Math.max(this.p.y, this.g.y + 0.55); c.position.copy(this.p); c.position.x += sx; c.position.y += sy; c.up.set(0, 1, 0); c.lookAt(this.t); this.tilt = damp(this.tilt, clamp(phys.latG, -1.2, 1.2) * -0.012 * this.shake, 4, dt); c.rotateZ(this.tilt); fov += fast * 9; c.near = 0.25;
    } else if (this.mode === 'orbit') {
      const a = this.orbitYaw, p = this.orbitPitch, d = this.orbitDist; this.p.set(r.position.x + Math.sin(a) * Math.cos(p) * d, r.position.y + 0.7 + Math.sin(p) * d, r.position.z + Math.cos(a) * Math.cos(p) * d); this.ground.sample(this.p.x, this.p.z, this.p.y + 1, this.g); this.p.y = Math.max(this.p.y, this.g.y + 0.3); c.position.copy(this.p); this.t.set(r.position.x, r.position.y + spec.height * 0.45, r.position.z); c.up.set(0, 1, 0); c.lookAt(this.t); c.near = 0.15;
    } else {
      const inside = this.mode === 'cockpit'; this.dive = damp(this.dive, clamp(phys.longG, -1.2, 1.2), 7, dt); this.sway = damp(this.sway || 0, clamp(phys.latG, -1.4, 1.4), 7, dt);
      if (inside) this.p.set(meta.eye[0] - this.sway * 0.022, meta.eye[1], meta.eye[2] - this.dive * 0.03); else this.p.set(0, spec.height * 0.72 + (spec.id === 'sports' ? 0.12 : 0.16), (meta.L[1] || 2) * (spec.id === 'sports' ? 0.27 : 0.32)); this.p.x += sx * 0.5; this.p.y += sy * 0.5; this.p.applyQuaternion(r.quaternion).add(r.position); c.position.copy(this.p);
      const steer = inside ? clamp(-phys.delta * 0.35, -0.16, 0.16) * smoothstep(2, 9, v) : 0; this.e.set((inside ? -0.055 : -0.02) - this.dive * 0.010, Math.PI + this.lookYaw - steer + back, this.sway * 0.008, 'YXZ'); this.q.setFromEuler(this.e); // stay level-headed: take only part of the body's roll and pitch
      this.e.setFromQuaternion(r.quaternion, 'YXZ'); this.e.x *= 0.9; this.e.z *= 0.72; this.qe.setFromEuler(this.e); c.quaternion.copy(this.qe).multiply(this.q); fov = (inside ? this.fov + 2 : this.fov) + fast * 6; c.near = inside ? 0.055 : 0.12;
    }
    this.fovNow = this.snap ? fov : damp(this.fovNow, fov, 5, dt); this.snap = false; this.ease(dt); this.setLens(this.fovNow); c.updateMatrixWorld();
  }
  setLens(fov) { const c = this.cam; if (Math.abs(c.fov - fov) > 0.01 || c.near !== this._n || c.aspect !== this._a) { c.fov = fov; this._n = c.near; this._a = c.aspect; c.updateProjectionMatrix(); } }
  /** Slow studio-style move round the parked car for the menus. */
  showroom(dt, car, t, side) {
    const c = this.cam, r = car.root, a = r.rotation.y || 0, h = Math.atan2(2 * (r.quaternion.y * r.quaternion.w + r.quaternion.x * r.quaternion.z), 1 - 2 * (r.quaternion.x ** 2 + r.quaternion.y ** 2)); const ang = h + this.showAngle + Math.sin(t * 0.07) * 0.22, d = 6.9 + Math.sin(t * 0.11) * 0.5, x = Math.sin(ang), z = Math.cos(ang); this.p.set(r.position.x + x * d, r.position.y + 1.15 + Math.sin(t * 0.09) * 0.25, r.position.z + z * d); this.ground.sample(this.p.x, this.p.z, this.p.y + 1, this.g); this.p.y = Math.max(this.p.y, this.g.y + 0.5); c.position.copy(this.p); this.t.set(r.position.x + z * side, r.position.y + 0.62, r.position.z - x * side); c.up.set(0, 1, 0); c.lookAt(this.t); c.near = 0.2; this.setLens(38); c.updateMatrixWorld(); this.snap = true;
  }
}
