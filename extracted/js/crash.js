// What happens to other people's cars when something hits them: they slide, spin, bounce off
// walls and each other, follow the ground and stay dented. Shared by traffic and parked cars.

import { clamp, damp, wrapAngle } from './util.js';
import { surfaceGrip } from './vehicle/physics.js';

const GRAVITY = 9.81, _g = { y: 0 }, _o = { nx: 0, nz: 0, pen: 0, px: 0, pz: 0 };

export function makeBody(extra) {
  return { x: 0, y: 0, z: 0, yaw: 0, pitch: 0, roll: 0, v: 0, a: 0, spin: 0, steer: 0, cvx: 0, cvz: 0, cw: 0, vy: 0, crash: 0, air: false, dentA: 0, dentD: 0, dentB: 0, dentE: 0, hurt: 0, len: 4.5, wide: 0.92, tall: 1.5, model: 0, mass: 1500, dist: 0, box: null, ...extra };
}
/** Collision box of a body; `onHit` is called with the impulse that the player's car gave it. */
export function makeBox(c, strike) {
  return (c.box = { active: false, x: 0, z: 0, hx: c.wide, hz: c.len / 2, c: 1, s: 0, y0: 0, y1: 1.5, vx: 0, vz: 0, w: 0, mass: c.mass, car: c, onHit: (jx, jz, px, pz, dx, dz) => strike(c, jx, jz, px, pz, dx, dz) });
}
export function syncBox(c, active = true) {
  const b = c.box; b.active = active; b.x = c.x; b.z = c.z; b.c = Math.cos(c.yaw); b.s = Math.sin(c.yaw); b.y0 = c.y + 0.1; b.y1 = c.y + c.tall; b.hx = c.wide; b.hz = c.len / 2; b.mass = c.mass; b.shape = c.model;
  if (c.crash > 0) { b.vx = c.cvx; b.vz = c.cvz; b.w = c.cw; } else { b.vx = b.s * c.v; b.vz = b.c * c.v; b.w = 0; }
}
/** Mark a knock from direction `a` round the body: the nearest of two dents deepens, or a second one opens elsewhere. */
export function dent(c, a, dv) {
  if (dv <= 0.7) return; const more = 0.03 + dv * 0.042, far = (b) => Math.abs(wrapAngle(a - b));
  if (c.dentD < 0.01 || far(c.dentA) < 0.6) { if (c.dentD < 0.01) c.dentA = a; c.dentD = Math.min(0.44, c.dentD + more); }
  else { if (c.dentE < 0.01 || (far(c.dentB) > 0.6 && more > c.dentE)) { c.dentB = a; c.dentE = Math.max(0, c.dentE * 0.5); } c.dentE = Math.min(0.44, c.dentE + more); }
}
/** An impulse at a point: changes speed and spin, and leaves a dent. Returns the change of speed. */
export function strike(c, jx, jz, px, pz, dx, dz, dents) {
  if (!c.crash) { c.cvx = Math.sin(c.yaw) * c.v; c.cvz = Math.cos(c.yaw) * c.v; c.cw = 0; c.crash = 0.01; }
  const dv = Math.hypot(jx, jz) / c.mass, rx = px - c.x, rz = pz - c.z; c.cvx += jx / c.mass; c.cvz += jz / c.mass; c.cw = clamp(c.cw + (rz * jx - rx * jz) / (c.mass * 2.1), -5, 5); c.x += dx; c.z += dz;
  if (dv > 5 && !c.air) c.vy = Math.min(2.2, (dv - 4) * 0.22);
  if (dents) dent(c, Math.atan2(rx * Math.cos(c.yaw) - rz * Math.sin(c.yaw), rx * Math.sin(c.yaw) + rz * Math.cos(c.yaw)), dv);
  c.hurt += dv; return dv;
}
/** Rest on the ground, or fall to it. `fine` also tilts the car with the slope. */
export function settle(c, ground, dt, fine) {
  const y = ground.sample(c.x, c.z, c.y + 0.9, _g).y, drop = c.y - y;
  if (c.vy > 0 || drop > 0.14) { c.air = true; c.vy -= GRAVITY * dt; c.y += c.vy * dt; if (c.y <= y) { c.y = y; c.vy = c.vy < -2.5 ? -c.vy * 0.18 : 0; if (c.vy === 0) c.air = false; } } else { c.air = false; c.vy = 0; c.y = drop < 0 ? damp(c.y, y, 18, dt) : damp(c.y, y, 12, dt); if (y - c.y > 0.2) c.y = y - 0.2; }
  if (!fine || c.air) return; const s = Math.sin(c.yaw), k = Math.cos(c.yaw), q = (f, l) => ground.sample(c.x + s * f + k * l, c.z + k * f - s * l, c.y + 0.9, _g).y; const f = q(1.35, 0), b = q(-1.35, 0), l = q(0, 0.8), r = q(0, -0.8);
  c.pitch = damp(c.pitch, -Math.atan(clamp(f - b, -1.6, 1.6) / 2.7) - clamp(c.a, -7, 3) * -0.0055 * -1, 9, dt); c.roll = damp(c.roll, Math.atan(clamp(l - r, -1, 1) / 1.6) + (c.lean || 0), 9, dt);
}
/** One step of a car nobody is driving. It slides as far as the ground under it lets it. Returns its speed. */
export function tumble(c, dt, ground, solids, wet, soil) {
  const grip = 7.4 * surfaceGrip(ground.sample(c.x, c.z, c.y + 0.9, _g).surf, wet, soil);
  const sp = Math.hypot(c.cvx, c.cvz), s = Math.sin(c.yaw), k = Math.cos(c.yaw), along = c.cvx * s + c.cvz * k, side = c.cvx * k - c.cvz * s;
  if (!c.air) { // tires scrub off sideways speed faster than locked wheels slow the car
    const da = Math.min(Math.abs(along), grip * 0.75 * dt) * Math.sign(along), ds = Math.min(Math.abs(side), grip * dt) * Math.sign(side); c.cvx -= da * s + ds * k; c.cvz -= da * k - ds * s; c.cw *= Math.exp(-dt * (1.1 + 1.6 / (1 + sp * 0.25))); if (sp < 0.6) c.cw *= Math.exp(-dt * 6);
  }
  c.x += c.cvx * dt; c.z += c.cvz * dt; c.yaw = wrapAngle(c.yaw + c.cw * dt); c.v = along; c.steer = damp(c.steer, clamp(side * 0.05, -0.4, 0.4), 3, dt);
  if (sp > 0.25 && solids) solids.against(c, _o, (o, bounce) => { c.x += o.nx * o.pen; c.z += o.nz * o.pen; const rx = o.px - c.x, rz = o.pz - c.z, vx = c.cvx + c.cw * rz, vz = c.cvz - c.cw * rx, vn = vx * o.nx + vz * o.nz; if (vn >= 0) return; const arm = rz * o.nx - rx * o.nz, j = (-(1 + bounce) * vn) / (1 / c.mass + (arm * arm) / (c.mass * 2.1)); strike(c, o.nx * j, o.nz * j, o.px, o.pz, 0, 0, true); });
  return sp;
}
/** Two bodies touching: push apart and trade momentum. */
export function clash(a, b, solids, dents) {
  if ((a.x - b.x) ** 2 + (a.z - b.z) ** 2 > 36 || Math.abs(a.y - b.y) > 1.6) return 0; syncBox(b, b.box.active); const o = solids.pair(a, b.box); if (!o) return 0;
  const va = a.crash > 0 ? [a.cvx, a.cvz, a.cw] : [Math.sin(a.yaw) * a.v, Math.cos(a.yaw) * a.v, 0], rx = o.px - a.x, rz = o.pz - a.z, qx = o.px - b.x, qz = o.pz - b.z; const vx = va[0] + va[2] * rz - (b.box.vx + b.box.w * qz), vz = va[1] - va[2] * rx - (b.box.vz - b.box.w * qx), vn = vx * o.nx + vz * o.nz, nx = o.nx, nz = o.nz, px = o.px, pz = o.pz, half = o.pen * 0.5;
  if (vn >= -0.05) { if (o.pen > 0.03) { a.x += nx * half; a.z += nz * half; b.x -= nx * half; b.z -= nz * half; } return 0; }
  const ra = rz * nx - rx * nz, rb = qz * nx - qx * nz, j = (-1.18 * vn) / (1 / a.mass + 1 / b.mass + (ra * ra) / (a.mass * 2.1) + (rb * rb) / (b.mass * 2.1)); strike(a, nx * j, nz * j, px, pz, nx * half, nz * half, dents); strike(b, -nx * j, -nz * j, px, pz, -nx * half, -nz * half, dents); return -vn;
}
