// Hands in the headset: gloves where the controllers are, and a steering wheel they can take hold of.
// While a hand holds the rim, the wheel turns exactly as far as the hand goes round it.

import * as THREE from 'three';
import { mergeGeometries } from 'three/addons/utils/BufferGeometryUtils.js';
import { makeMaterial } from './render/shaders.js';
import { clamp, wrapAngle } from './util.js';

const FULL = 2.3;   // wheel angle, in radians, that asks for all the steering there is
const KNOB = 0.115; // the same for the gear stick
const REACH = 0.17; // how near the rim a squeezing hand has to be, in metres
const RIM = 0.185;

/** A closed right hand round a rod along z: thumb towards -z, back of the hand towards +x, wrist towards +y. */
export function glove() {
  const parts = [], up = new THREE.Vector3(0, 1, 0), bone = (a, b, r) => { const p = new THREE.Vector3(...a), q = new THREE.Vector3(...b), d = q.clone().sub(p), g = new THREE.CapsuleGeometry(r, d.length(), 3, 8); g.applyQuaternion(new THREE.Quaternion().setFromUnitVectors(up, d.clone().normalize())); g.translate((p.x + q.x) / 2, (p.y + q.y) / 2, (p.z + q.z) / 2); parts.push(g); };
  const palm = new THREE.SphereGeometry(1, 14, 10); palm.scale(0.019, 0.047, 0.044); palm.translate(0.032, 0.012, 0); parts.push(palm);
  for (let i = 0; i < 4; i++) { const z = -0.033 + 0.022 * i, k = i === 3 ? 0.9 : 1; bone([0.034, -0.020, z], [0.012, -0.043 * k, z], 0.0105); bone([0.012, -0.043 * k, z], [-0.020, -0.034 * k, z], 0.0098); bone([-0.020, -0.034 * k, z], [-0.028, -0.008, z], 0.009); }
  bone([0.024, 0.022, -0.036], [-0.006, 0.010, -0.050], 0.0125); bone([-0.006, 0.010, -0.050], [-0.026, -0.010, -0.047], 0.011); bone([0.031, 0.050, 0], [0.036, 0.105, 0.006], 0.028);
  return mergeGeometries(parts);
}

export class Hands {
  constructor() {
    const geo = glove(), mat = makeMaterial({ name: 'glove', indoor: true, color: 0x4a4e54, roughness: 0.85, surface: 'totalEmissiveRadiance *= 0.45 + 0.85 * pow(0.5 + 0.5 * normalize(vWN).y, 1.5);' }); this.mat = mat; this.dim = false; this.group = new THREE.Group(); this.turn = 0; this.near = false; this.count = 0;
    this.of = {}; for (const side of ['left', 'right']) { const m = new THREE.Mesh(geo, mat); m.frustumCulled = false; m.visible = false; m.renderOrder = 4; m.matrixAutoUpdate = false; this.group.add(m); this.of[side] = { mesh: m, held: false, stick: false, was: false, last: new THREE.Matrix4(), tight: false, at: 0, off: 0, seen: false }; }
    this.p = new THREE.Vector3(); this.v = new THREE.Vector3(); this.q = new THREE.Quaternion(); this.qi = new THREE.Quaternion(); this.e = new THREE.Euler(); this.x = new THREE.Vector3(); this.y = new THREE.Vector3(); this.z = new THREE.Vector3(); this.flip = new THREE.Matrix4().makeScale(-1, 1, 1);
  }
  /** Gloves in a room get its lamps and no sun. */
  shade(on, night) { const m = this.mat; if (on) m.emissiveIntensity = 1.3 - 0.96 * night; if (on === this.dim) return; this.dim = on; m.color.setHex(on ? 0x1b1c1f : 0x4a4e54); m.emissive.setRGB(...(on ? [0.075, 0.068, 0.058] : [0, 0, 0])); }
  /** The stick leaves the hand; what is still squeezed means nothing until it opens. */
  letGo(S) { for (const h of Object.values(this.of)) if (h.stick) { h.stick = false; h.spent = true; } S.held = false; }
  drop(car) { for (const h of Object.values(this.of)) { h.held = h.stick = h.was = h.tight = h.seen = false; h.mesh.visible = false; } car.stick.held = false; this.count = 0; car.grab = null; }
  /** `box`: the gearbox as the stick sees it, { select(gear), took(), no(gear) }. */
  /** `rows`: per hand { side, matrix (in the car's own space) or null, squeeze 0..1, pad }. Gives the steering, or null when no hand is on the wheel. `free`: not in the car, so nothing to hold. */
  update(car, rows, box, dt = 1 / 72, free = false) {
    const S = car.stick;
    const w = car.meta.wheel; this.p.set(w[0], w[1], w[2]); this.q.setFromEuler(this.e.set(w[3], Math.PI, 0, 'YXZ')); this.qi.copy(this.q).invert(); let sum = 0, n = 0; this.near = false; for (const h of Object.values(this.of)) h.seen = false;
    for (const r of rows) {
      const h = this.of[r.side]; h.tight = r.squeeze > (h.tight ? 0.3 : 0.55); h.pad = r.pad; const fresh = h.tight && !h.was; h.was = h.tight; if (!h.tight) h.spent = false; if (free) { h.held = h.stick = h.close = false; if (r.matrix) { h.seen = true; h.mesh.matrix.copy(r.matrix); } continue; } if (h.stick && !h.tight) { h.stick = S.held = false; buzz(r.pad, 0.25); } if (h.stick && !r.matrix) { h.seen = true; this.onKnob(h, S); continue; } if (!r.matrix) { if (h.held) { h.seen = true; if (!h.tight) h.held = false; } continue; } h.seen = true; // a hand out of the cameras' sight keeps its hold
      this.v.setFromMatrixPosition(r.matrix); h.last.copy(r.matrix); const far = S.near(this.v); if (fresh && !h.held && !S.held && far < KNOB) { h.stick = true; S.take(this.v); buzz(r.pad, 0.6); box?.took(); }
      if (h.stick) { h.close = true; if (box) { const g = S.move(this.v, dt, box.select); if (g === 'in') buzz(r.pad, 0.9, 45); else if (g === 'lane') buzz(r.pad, 0.25, 12); else if (g === 'out') buzz(r.pad, 0.3, 20); else if (g === 'no') { buzz(r.pad, 0.5, 20); box.no(S.w > 0 ? S.col * 2 + 1 : S.col === 3 ? -1 : S.col * 2 + 2); } } this.onKnob(h, S); continue; }
      this.v.sub(this.p).applyQuaternion(this.qi); const d = Math.hypot(this.v.x, this.v.y), a = Math.atan2(this.v.y, this.v.x), near = Math.hypot(d - RIM, this.v.z) < REACH; h.close = near || far < KNOB; if (near) this.near = true;
      if (!h.tight) { if (h.held) { h.held = false; buzz(r.pad, 0.25); } } else if (!h.held && !h.spent && near) { if (!Object.values(this.of).some((o) => o.held)) this.turn = clamp(car.steerAngle, -FULL, FULL); h.held = true; h.at = a; h.off = a - this.turn; buzz(r.pad, 0.6); }
      if (h.held) { if (d > 0.05) { sum += wrapAngle(a - h.at); n++; } h.at = a; } else h.mesh.matrix.copy(r.matrix);
    }
    if (n) this.turn = clamp(this.turn + sum / n, -FULL * 1.06, FULL * 1.06); this.count = 0;
    for (const [side, h] of Object.entries(this.of)) { if (!h.seen) { h.held = false; if (h.stick) h.stick = S.held = false; } h.mesh.visible = h.seen; if (h.held) { this.count++; this.hold(h, side === 'left'); } if (side === 'left') h.mesh.matrix.multiply(this.flip); }
    car.grab = this.count ? this.turn : null; return this.count ? clamp(-this.turn / FULL, -1, 1) : null; // the wheel's angle grows to the left
  }
  /** The glove stays on the knob, turned as the real hand is. */
  onKnob(h, S) { h.mesh.matrix.copy(h.last).setPosition(S.knob); }
  /** Lay the glove on the rim where it took hold, turned with the wheel. */
  hold(h, left) {
    const a = h.off + this.turn, c = Math.cos(a), s = Math.sin(a), k = left ? 1 : -1; this.z.set(-s * k, c * k, 0); this.x.set(c * 0.92, s * 0.92, 0.39).multiplyScalar(-k).normalize(); this.y.crossVectors(this.z, this.x); this.v.set(c * RIM, s * RIM, 0).applyQuaternion(this.q).add(this.p);
    h.mesh.matrix.makeBasis(this.x.applyQuaternion(this.q), this.y.applyQuaternion(this.q), this.z.applyQuaternion(this.q)).setPosition(this.v);
  }
}
export function buzz(pad, k, ms = 35) { try { pad?.hapticActuators?.[0]?.pulse?.(k, ms); } catch { /* no motor */ } }
