// Vehicle dynamics. Runs at a fixed 120 Hz with four finer steps for the wheels.
// Rigid body + raycast suspension + slip-based tires + engine, clutch and gearbox.
// Allocation-free after construction and independent of the renderer.

import { clamp, lerp, saturate, smoothstep, approach, damp } from '../util.js';
import { torqueAt } from './specs.js';
import { SURF } from '../world/network.js';

export const STEP = 1 / 120;
const SUB = 4;
const G = 9.81;
const RAD2RPM = 60 / (2 * Math.PI);

// How each surface treats a tire, dry and soaked. Paved ground follows the water on it; the rest
// follows how damp the ground itself is, which takes longer to change.
//                    asphalt gravel grass dirt paving water
const GRIP_DRY =     [1.00,   0.58,  0.48, 0.62, 0.94,  0.30];
const GRIP_WET =     [0.74,   0.52,  0.27, 0.36, 0.66,  0.30];
const DRAG_DRY =     [0.012,  0.030, 0.060, 0.040, 0.013, 0.6];
const DRAG_WET =     [0.013,  0.036, 0.090, 0.100, 0.014, 0.6]; // soft ground lets the wheels sink in
const SOFTNESS =     [1.0,    2.0,   2.0,  2.1,  1.05,  2.5]; // how far slip goes before peak grip
const PLOUGH =       [0,      0.95,  0.86, 0.92, 0,     0.9]; // grip left when sliding: loose stuff piles up in front of the wheel
const ROUGH =        [0.0,    0.010, 0.022, 0.024, 0.002, 0.02];
const KIND = ['road', 'gravel', 'grass', 'dirt', 'road', 'grass']; // which part of a car's `tires` counts
/** Grip of a surface for an ordinary road tire. */
export const surfaceGrip = (surf, wet, soil) => lerp(GRIP_DRY[surf], GRIP_WET[surf], surf === SURF.ASPHALT || surf === SURF.PAVING ? wet : soil);

/** Grip share for a normalised slip: rises to 1 at the peak, then falls to the sliding level. */
const gripShape = (r, slide) =>
  r < 1 ? r * (1.5 - 0.5 * r * r) : slide + (1 - slide) * Math.exp(-(r - 1) * 0.75);

class Wheel {
  constructor(spec, axle, side) {
    this.axle = axle; this.side = side; // axle 0 front, side +1 left
    const track = axle === 0 ? spec.trackF : spec.trackR;
    this.lx = (side * track) / 2;
    this.lz = (axle === 0 ? 1 : -1) * spec.wheelbase / 2;
    this.x = 0; // suspension travel from rest, + = compressed
    this.omega = 0; this.angle = 0; this.steer = 0;
    this.u = 0; this.v = 0; // tire carcass deflection
    this.fz = 0; this.fx = 0; this.fy = 0;
    this.contact = false; this.surf = SURF.ASPHALT;
    this.slip = 0; this.kappa = 0; this.alpha = 0; this.slideSpeed = 0;
    this.grip = spec.grip; this.slide = spec.slide; this.soft = 1; this.mu = spec.grip;
    this.abs = 1; this.brakeT = 0; this.driveT = 0; this.escT = 0;
    this.nx = 0; this.ny = 1; this.nz = 0;
    this.px = 0; this.py = 0; this.pz = 0; // contact point
    this.puddle = 0; this.puddlePull = 0;
    this.fwx = 0; this.fwy = 0; this.fwz = 1; this.sdx = 1; this.sdy = 0; this.sdz = 0;
    this.vlong = 0; this.vlat = 0; this.lock = false;
  }
}

export class CarPhysics {
  constructor(spec, ground, colliders) {
    this.ground = ground; this.colliders = colliders;
    this.g = { y: 0, surf: 0, road: null, d: 0, s: 0 };
    this.g2 = { y: 0, surf: 0, road: null, d: 0, s: 0 };
    this.assists = { abs: true, tcs: true, esc: true, steer: 1 };
    this.wet = 0; // 0 dry .. 1 soaked: the road
    this.soil = 0; // the same for grass, dirt and gravel
    this.puddleAt = null; // (x, z) => 0..1 standing water
    this.auto = true;
    this.impacts = []; for (let i = 0; i < 8; i++) this.impacts.push({ v: 0, x: 0, y: 0, z: 0, nx: 0, nz: 0, soft: 0 });
    this.impactCount = 0;
    this.setSpec(spec);
  }
  setSpec(spec) {
    this.spec = spec;
    this.wheels = [new Wheel(spec, 0, 1), new Wheel(spec, 0, -1), new Wheel(spec, 1, 1), new Wheel(spec, 1, -1)];
    this.m = spec.mass;
    this.iix = 1 / spec.inertia[0]; this.iiy = 1 / spec.inertia[1]; this.iiz = 1 / spec.inertia[2];
    const wb = spec.wheelbase, cz = spec.com[1];
    this.staticF = (spec.mass * G * (wb / 2 + cz)) / wb / 2;
    this.staticR = (spec.mass * G * (wb / 2 - cz)) / wb / 2;
    this.driven = spec.drive === 'fwd' ? [0, 1] : spec.drive === 'rwd' ? [2, 3] : [0, 1, 2, 3];
    this.place(0, 0, 0, 0);
  }
  /** Put the car at rest at a map position, facing `yaw` (0 = +z). */
  place(x, z, yaw, yRef = 1e4) {
    this.ground.sample(x, z, yRef, this.g);
    this.reset(x, this.g.y, z, yaw);
  }
  reset(x, y, z, yaw) {
    const s = this.spec;
    this.qx = 0; this.qy = Math.sin(yaw / 2); this.qz = 0; this.qw = Math.cos(yaw / 2);
    this.updateAxes();
    // Lie flat on the slope.
    const L = s.wheelbase / 2, W = s.trackF / 2, g = this.g;
    const h = (a, b) => { this.ground.sample(x + this.fx * a + this.lx_ * b, z + this.fz_ * a + this.lz_ * b, y + 1, g); return g.y; };
    const f = h(L, 0), b = h(-L, 0), l = h(0, W), r = h(0, -W);
    const pitch = -Math.atan2(f - b, 2 * L), roll = Math.atan2(l - r, 2 * W);
    this.rotateLocal(pitch, 0, roll);
    const cy = s.com[0], cz = s.com[1], base = (f + b + l + r) / 4;
    this.x = x + this.ux * cy + this.fx * cz; this.y = base + this.uy * cy + this.fy * cz; this.z = z + this.uz * cy + this.fz_ * cz;
    this.vx = this.vy = this.vz = 0; this.wx = this.wy = this.wz = 0;
    this.px = this.x; this.py = this.y; this.pz = this.z;
    this.pqx = this.qx; this.pqy = this.qy; this.pqz = this.qz; this.pqw = this.qw;
    this.engineW = s.engine.idle / RAD2RPM;
    this.gear = 1; this.shiftT = 0; this.shiftHold = 0; this.nextGear = 1; this.clutch = 0;
    this.throttle = 0; this.brake = 0; this.hand = 0; this.steer = 0; this.delta = 0;
    this.load = 0; this.limiter = 0; this.absActive = false; this.tcsActive = false; this.escActive = false;
    this.airTime = 0; this.flipTime = 0; this.ax = 0; this.ay = 0; this.az = 0; this.speed = 0; this.vlong = 0;
    this.latG = 0; this.longG = 0; this.tcsCut = 1; this.reverseArm = 0; this.time = 0;
    this.trip = this.trip || 0; this.bodyHit = 0; this.surface = SURF.ASPHALT;
    for (const w of this.wheels) {
      w.x = 0; w.omega = 0; w.u = w.v = 0; w.abs = 1; w.fz = 0; w.escT = 0; w.slip = 0; w.slideSpeed = 0; w.steer = 0;
    }
  }
  updateAxes() {
    const { qx: x, qy: y, qz: z, qw: w } = this;
    this.lx_ = 1 - 2 * (y * y + z * z); this.ly_ = 2 * (x * y + w * z); this.lz_ = 2 * (x * z - w * y); // left (+x)
    this.ux = 2 * (x * y - w * z); this.uy = 1 - 2 * (x * x + z * z); this.uz = 2 * (y * z + w * x); // up
    this.fx = 2 * (x * z + w * y); this.fy = 2 * (y * z - w * x); this.fz_ = 1 - 2 * (x * x + y * y); // forward
  }
  rotateLocal(ax, ay, az) {
    const hx = ax / 2, hy = ay / 2, hz = az / 2;
    const { qx, qy, qz, qw } = this;
    this.qx = qx + qw * hx + qy * hz - qz * hy;
    this.qy = qy + qw * hy + qz * hx - qx * hz;
    this.qz = qz + qw * hz + qx * hy - qy * hx;
    this.qw = qw - qx * hx - qy * hy - qz * hz;
    this.normQ(); this.updateAxes();
  }
  normQ() {
    const l = 1 / Math.sqrt(this.qx ** 2 + this.qy ** 2 + this.qz ** 2 + this.qw ** 2);
    this.qx *= l; this.qy *= l; this.qz *= l; this.qw *= l;
  }
  get rpm() { return this.engineW * RAD2RPM; }
  get yaw() { return Math.atan2(this.fx, this.fz_); }
  ratio(gear) {
    const s = this.spec;
    return gear > 0 ? s.gears[gear - 1] * s.final : gear < 0 ? -s.reverse * s.final : 0;
  }

  // ------------------------------------------------------------ force helpers
  /** Accumulate a force at a world-space offset from the centre of mass. */
  addForce(fx, fy, fz, rx, ry, rz) {
    this.Fx += fx; this.Fy += fy; this.Fz += fz;
    this.Tx += ry * fz - rz * fy; this.Ty += rz * fx - rx * fz; this.Tz += rx * fy - ry * fx;
  }
  /** World angular impulse -> angular velocity change through the body inertia. */
  applyAngular(tx, ty, tz) {
    const a = (tx * this.lx_ + ty * this.ly_ + tz * this.lz_) * this.iix;
    const b = (tx * this.ux + ty * this.uy + tz * this.uz) * this.iiy;
    const c = (tx * this.fx + ty * this.fy + tz * this.fz_) * this.iiz;
    this.wx += a * this.lx_ + b * this.ux + c * this.fx;
    this.wy += a * this.ly_ + b * this.uy + c * this.fy;
    this.wz += a * this.lz_ + b * this.uz + c * this.fz_;
  }
  invMassAt(rx, ry, rz, nx, ny, nz) {
    const cx = ry * nz - rz * ny, cy = rz * nx - rx * nz, cz = rx * ny - ry * nx;
    const a = cx * this.lx_ + cy * this.ly_ + cz * this.lz_;
    const b = cx * this.ux + cy * this.uy + cz * this.uz;
    const c = cx * this.fx + cy * this.fy + cz * this.fz_;
    return 1 / this.m + a * a * this.iix + b * b * this.iiy + c * c * this.iiz;
  }
  impulse(jx, jy, jz, rx, ry, rz) {
    this.vx += jx / this.m; this.vy += jy / this.m; this.vz += jz / this.m;
    this.applyAngular(ry * jz - rz * jy, rz * jx - rx * jz, rx * jy - ry * jx);
  }

  // ------------------------------------------------------------ one fixed step
  step(input) {
    const dt = STEP, s = this.spec, W = this.wheels;
    this.time += dt;
    this.px = this.x; this.py = this.y; this.pz = this.z;
    this.pqx = this.qx; this.pqy = this.qy; this.pqz = this.qz; this.pqw = this.qw;
    this.updateAxes();
    this.vlong = this.vx * this.fx + this.vy * this.fy + this.vz * this.fz_;
    const vlat = this.vx * this.lx_ + this.vy * this.ly_ + this.vz * this.lz_;
    this.speed = Math.sqrt(this.vx ** 2 + this.vy ** 2 + this.vz ** 2);

    this.controls(input, dt);
    this.steering(input, vlat, dt);

    this.Fx = 0; this.Fy = -this.m * G; this.Fz = 0; this.Tx = this.Ty = this.Tz = 0;
    this.suspension(dt);
    this.stability(vlat);
    this.wheelsAndEngine(dt);
    this.aero();
    this.bodyGround();

    const vx0 = this.vx, vy0 = this.vy, vz0 = this.vz;
    this.vx += (this.Fx / this.m) * dt; this.vy += (this.Fy / this.m) * dt; this.vz += (this.Fz / this.m) * dt;
    this.applyAngular(this.Tx * dt, this.Ty * dt, this.Tz * dt);
    const wmax = 9, wl = Math.hypot(this.wx, this.wy, this.wz);
    if (wl > wmax) { const k = wmax / wl; this.wx *= k; this.wy *= k; this.wz *= k; }

    this.integrate(dt);
    this.impactCount = 0;
    if (this.colliders) this.colliders.collide(this);

    // Felt acceleration, for cameras, sound and the G meter.
    const ax = (this.vx - vx0) / dt, ay = (this.vy - vy0) / dt, az = (this.vz - vz0) / dt;
    this.longG = damp(this.longG, (ax * this.fx + ay * this.fy + az * this.fz_) / G, 12, dt);
    this.latG = damp(this.latG, (ax * this.lx_ + ay * this.ly_ + az * this.lz_) / G, 12, dt);
    this.trip += this.speed * dt;
    const grounded = W[0].contact || W[1].contact || W[2].contact || W[3].contact;
    this.airTime = grounded ? 0 : this.airTime + dt;
    this.flipTime = this.uy < 0.35 && this.speed < 2.5 ? this.flipTime + dt : 0;
    if (!Number.isFinite(this.x + this.vx + this.qx + this.wx + this.y)) this.place(this.lastX || 0, this.lastZ || 0, 0);
    else if (grounded) { this.lastX = this.x; this.lastZ = this.z; }
  }
  integrate(dt) {
    this.x += this.vx * dt; this.y += this.vy * dt; this.z += this.vz * dt;
    const { qx, qy, qz, qw } = this, hx = (this.wx * dt) / 2, hy = (this.wy * dt) / 2, hz = (this.wz * dt) / 2;
    this.qx = qx + hx * qw + hy * qz - hz * qy;
    this.qy = qy + hy * qw + hz * qx - hx * qz;
    this.qz = qz + hz * qw + hx * qy - hy * qx;
    this.qw = qw - hx * qx - hy * qy - hz * qz;
    this.normQ(); this.updateAxes();
  }

  // ------------------------------------------------------------ driver inputs
  controls(input, dt) {
    let thr = saturate(input.throttle), brk = saturate(input.brake);
    const v = this.vlong;
    this.hand = saturate(input.handbrake);
    if (this.held) { this.gear = Math.max(1, this.gear); this.shiftT = 0; this.throttle = 0; this.brake = 1; input.gearUp = input.gearDown = false; return; } // waiting for the start
    if (this.auto) {
      // The brake pedal becomes reverse once the car has stopped, like most driving games.
      if (this.gear > 0 && brk > 0.1 && thr < 0.05 && v < 0.6) {
        this.reverseArm += dt;
        if (this.reverseArm > 0.18) { this.gear = -1; this.shiftT = 0; this.reverseArm = 0; }
      } else if (this.gear < 0 && thr > 0.05 && v > -0.6) {
        this.reverseArm += dt;
        if (this.reverseArm > 0.1) { this.gear = 1; this.shiftT = 0; this.reverseArm = 0; }
      } else this.reverseArm = 0;
      if (this.gear < 0) { const t = thr; thr = brk; brk = t; }
    }
    this.throttle = approach(this.throttle, thr, dt * (thr > this.throttle ? 7 : 11));
    this.brake = approach(this.brake, brk, dt * (brk > this.brake ? 9 : 14));
    // Hold the car on hills when nobody touches the pedals.
    if (thr < 0.02 && Math.abs(v) < 0.5 && this.speed < 0.8) this.brake = Math.max(this.brake, 0.5);

    if (this.shiftT > 0) {
      this.shiftT -= dt;
      if (this.shiftT <= 0) this.gear = this.nextGear;
    }
    this.shiftHold = Math.max(0, this.shiftHold - dt);
    if (this.auto) this.autoShift();
    else {
      if (input.gearUp) this.shift(1);
      if (input.gearDown) this.shift(-1);
    }
    input.gearUp = input.gearDown = false;
  }
  /** Straight into a gear, as a stick does it. False: the gearbox will not take it at this speed. */
  select(to) {
    if (this.held || to === (this.shiftT > 0 ? this.nextGear : this.gear)) return true; const s = this.spec; if (to < -1 || to > s.gears.length || (to === -1 && this.vlong > 1.5)) return false; if (to > 0 && Math.abs(this.vlong / s.radius * this.ratio(to)) * RAD2RPM > s.engine.redline * 1.04) return false;
    this.nextGear = to; if (to === 0) { this.gear = 0; this.shiftT = 0; } else this.shiftT = 0.06; return true;
  }
  shift(dir) {
    if (this.shiftT > 0) return;
    const s = this.spec, to = clamp(this.gear + dir, -1, s.gears.length);
    if (to === this.gear) return;
    if (to === -1 && this.vlong > 1.5) return;
    if (to > 0 && dir < 0) { // refuse a downshift that would over-rev
      const w = Math.abs(this.vlong / s.radius * this.ratio(to)) * RAD2RPM;
      if (w > s.engine.redline * 1.04) return;
    }
    this.nextGear = to; this.shiftT = s.shiftTime * (this.auto ? 1 : 0.8); this.shiftHold = this.shiftT + 0.45;
  }
  autoShift() {
    if (this.gear === 0 && this.shiftT <= 0) { for (let g = 1; g <= this.spec.gears.length && !this.select(g); g++); return; } // handed over in neutral
    if (this.gear <= 0 || this.shiftT > 0 || this.shiftHold > 0) return;
    const s = this.spec, e = s.engine, rpmAt = (g) => Math.abs(this.vlong / s.radius) * this.ratio(g) * RAD2RPM;
    const t = this.throttle, r = rpmAt(this.gear);
    const sport = s.id === 'sports' ? 0.12 : 0;
    const up = lerp(lerp(0.33, 0.42, sport * 4), 0.957, Math.pow(t, 1.35)) * e.redline;
    const spin = Math.max(...[0, 1].map((k) => Math.abs(this.wheels[this.driven[k]].kappa)));
    const seen = spin < 0.22 ? Math.max(r, this.rpm) : r;
    if (seen > up && this.gear < s.gears.length && this.brake < 0.1) {
      if (rpmAt(this.gear + 1) > e.idle * 1.35 && Math.abs(this.latG) < 1.2) { this.shift(1); return; }
    }
    if (this.gear > 1) {
      const landing = up * (s.gears[this.gear - 1] / s.gears[this.gear - 2]); // rpm just after shifting into this gear
      const low = Math.min(lerp(0.19, 0.52, Math.pow(t, 1.6)) * e.redline + (this.brake > 0.25 ? 0.12 * e.redline : 0), landing * 0.86);
      if (r < low && rpmAt(this.gear - 1) < e.redline * lerp(0.62, 0.9, t) && spin < 0.4) this.shift(-1);
    }
  }
  /**
   * Steering asks for a slip angle at the front tires instead of a raw wheel angle.
   * With no input the wheels follow the direction of travel, as caster does in a real car.
   */
  steering(input, vlat, dt) {
    const s = this.spec, v = Math.abs(this.vlong), a = this.assists.steer;
    this.steer = clamp(input.steer, -1, 1);
    const yawRate = this.wx * this.ux + this.wy * this.uy + this.wz * this.uz;
    const front = Math.atan2(vlat + (yawRate * s.wheelbase) / 2, Math.max(v, 3));
    const A = this.wheels[0], B = this.wheels[1], hold = (A.grip + B.grip) / 2, soft = lerp(1, (A.soft + B.soft) / 2, 0.6); // loose ground needs less speed and more lock
    const geo = Math.atan((s.wheelbase * hold * 0.9 * G) / Math.max(v * v, 1));
    const lim = Math.min(s.steerMax, geo * (1 - 0.55 * a * smoothstep(6, 16, v)) + s.slipPeak[1] * soft * lerp(1.7, 1.15, a));
    const follow = this.vlong > 0 ? a * 0.72 * smoothstep(4, 14, v) : 0;
    const target = clamp(-this.steer * lim + clamp(front, -0.6, 0.6) * follow, -s.steerMax, s.steerMax);
    const rate = lerp(5.2, 3.4, smoothstep(10, 45, v)) * s.steerRate;
    this.delta = approach(this.delta, target, rate * dt);
    // Ackermann: the inside wheel turns a little more.
    const k = this.delta;
    for (let i = 0; i < 2; i++) {
      const w = this.wheels[i];
      w.steer = Math.abs(k) < 1e-4 ? k : Math.atan(1 / (1 / Math.tan(k) - (w.side * s.trackF * 0.4) / s.wheelbase));
    }
  }

  // ------------------------------------------------------------ suspension
  suspension(dt) {
    const s = this.spec, W = this.wheels, g = this.g, cy = s.com[0], cz = s.com[1], R = s.radius;
    for (let i = 0; i < 4; i++) {
      const w = W[i], ax = w.axle;
      // Hub position with the suspension at rest, relative to the centre of mass.
      const ox = w.lx, oy = R - cy, oz = w.lz - cz;
      const rx = ox * this.lx_ + oy * this.ux + oz * this.fx;
      const ry = ox * this.ly_ + oy * this.uy + oz * this.fy;
      const rz = ox * this.lz_ + oy * this.uz + oz * this.fz_;
      const hx = this.x + rx, hy = this.y + ry, hz = this.z + rz;
      const c = Math.cos(w.steer), n = Math.sin(w.steer);
      let fx = this.fx * c + this.lx_ * n, fy = this.fy * c + this.ly_ * n, fz = this.fz_ * c + this.lz_ * n;
      const fl = Math.hypot(fx, fz) || 1, hfx = fx / fl, hfz = fz / fl;
      // Follow the ground with the curve of the tire, so kerbs lift the wheel gradually.
      const yRef = hy + 0.1, o = R * 0.62, lift = R - Math.sqrt(R * R - o * o);
      this.ground.sample(hx + hfx * o, hz + hfz * o, yRef, g); const gf = g.y;
      this.ground.sample(hx - hfx * o, hz - hfz * o, yRef, g); const gb = g.y;
      this.ground.sample(hx - hfz * 0.22, hz + hfx * 0.22, yRef, g); const gr = g.y;
      this.ground.sample(hx, hz, yRef, g);
      let gy = g.y;
      w.surf = g.surf;
      const rough = ROUGH[w.surf];
      if (rough > 0 && this.speed > 0.5) {
        gy += rough * (Math.sin(hx * 2.9 + hz * 1.7) + Math.sin(hx * 1.3 - hz * 4.1) * 0.7) * 0.5;
      }
      const slopeF = clamp((gf - gb) / (2 * o), -0.7, 0.7), slopeR = clamp((gr - gy) / 0.22, -0.7, 0.7);
      gy = Math.max(gy, gf - lift, gb - lift);
      // Ground normal from the two slopes (right = -left, in the ground plane).
      let nx = -(slopeF * hfx - slopeR * hfz), nz = -(slopeF * hfz + slopeR * hfx), ny = 1;
      const nl = 1 / Math.hypot(nx, ny, nz);
      nx *= nl; ny *= nl; nz *= nl;
      w.nx = nx; w.ny = ny; w.nz = nz;
      const up = Math.max(0.25, this.ux * nx + this.uy * ny + this.uz * nz);
      const dist = (hy - gy) * ny;
      let x = (R - dist) / up;
      const airborne = x < -s.droop || this.uy < 0.1;
      w.contact = !airborne;
      if (airborne) {
        w.x = approach(w.x, -s.droop, dt * 3); w.fz = 0;
        w.fwx = fx; w.fwy = fy; w.fwz = fz;
        continue;
      }
      x = Math.min(x, s.bump + 0.06);
      // Contact point and its velocity.
      const cxp = rx + this.ux * x - nx * R, cyp = ry + this.uy * x - ny * R, czp = rz + this.uz * x - nz * R;
      const vx = this.vx + this.wy * czp - this.wz * cyp, vy = this.vy + this.wz * cxp - this.wx * czp, vz = this.vz + this.wx * cyp - this.wy * cxp;
      const rate = -(vx * nx + vy * ny + vz * nz) / up;
      const other = W[i ^ 1];
      let f = (ax === 0 ? this.staticF : this.staticR) + s.spring[ax] * x + s.arb[ax] * (x - other.x);
      f += rate > 0 ? s.damp[ax] * Math.min(rate, 1.6) : s.rebound[ax] * rate;
      if (x > s.bump) f += (x - s.bump) * 420000 + Math.max(0, rate) * 9000;
      f = clamp(f, 0, this.m * G * 2.6);
      w.x = x; w.fz = f;
      w.px = this.x + cxp; w.py = this.y + cyp; w.pz = this.z + czp;
      w.rx = cxp; w.ry = cyp; w.rz = czp;
      this.addForce(nx * f, ny * f, nz * f, cxp, cyp, czp);
      // Wheel axes projected on the ground.
      const d = fx * nx + fy * ny + fz * nz;
      fx -= nx * d; fy -= ny * d; fz -= nz * d;
      const l = 1 / (Math.hypot(fx, fy, fz) || 1);
      w.fwx = fx * l; w.fwy = fy * l; w.fwz = fz * l;
      w.sdx = ny * w.fwz - nz * w.fwy; w.sdy = nz * w.fwx - nx * w.fwz; w.sdz = nx * w.fwy - ny * w.fwx; // left
      w.vlong = vx * w.fwx + vy * w.fwy + vz * w.fwz;
      w.vlat = vx * w.sdx + vy * w.sdy + vz * w.sdz;
      // Grip of this patch of ground.
      const paved = w.surf === SURF.ASPHALT || w.surf === SURF.PAVING;
      let mu = surfaceGrip(w.surf, this.wet, this.soil) * s.grip * s.tires[KIND[w.surf]];
      w.puddle = paved && this.wet > 0.05 && this.puddleAt ? this.puddleAt(w.px, w.pz) * this.wet : 0;
      if (w.puddle > 0.05) mu *= 1 - w.puddle * 0.45 * smoothstep(8, 32, this.speed);
      const stat = ax === 0 ? this.staticF : this.staticR;
      w.grip = mu; w.slide = PLOUGH[w.surf] || s.slide;
      w.mu = mu * (1 - s.loadSens * clamp(f / stat - 1, -1, 2.5));
      w.soft = SOFTNESS[w.surf];
      w.drag = lerp(DRAG_DRY[w.surf], DRAG_WET[w.surf], paved ? this.wet : this.soil) + w.puddle * 0.05 * smoothstep(3, 25, this.speed);
    }
    this.surface = W[2].contact ? W[2].surf : W[0].surf;
  }

  // ------------------------------------------------------------ driver aids
  stability(vlat) {
    const s = this.spec, W = this.wheels, v = this.vlong;
    for (const w of W) w.escT = 0;
    this.escActive = false;
    if (this.assists.esc && v > 7 && this.hand < 0.1) {
      const yawRate = this.wx * this.ux + this.wy * this.uy + this.wz * this.uz;
      const limit = (1.02 * 0.25 * (W[0].grip + W[1].grip + W[2].grip + W[3].grip) * G) / v; // no more turn than this ground can give
      const want = clamp((v * this.delta) / (s.wheelbase * (1 + v * v * 0.0011)), -limit, limit);
      const beta = Math.atan2(vlat, v);
      const err = yawRate - want;
      const over = Math.abs(yawRate) > Math.abs(want) + 0.10 || Math.abs(beta) > 0.10;
      if (over && Math.abs(err) > 0.10) {
        // Spinning left (+): brake the right front wheel, and the reverse.
        const w = err > 0 ? W[1] : W[0];
        w.escT = clamp((Math.abs(err) - 0.10) * 5200 + Math.abs(beta) * 2600, 0, 2600);
        this.escActive = true;
      }
    }
  }

  // ------------------------------------------------------------ tires, engine, gearbox
  wheelsAndEngine(dt) {
    const s = this.spec, e = s.engine, W = this.wheels, h = dt / SUB, R = s.radius, Iw = s.wheelInertia;
    const driven = this.driven, nd = driven.length;
    const lx = 0.16, ly = 0.42; // relaxation lengths
    this.absActive = false;
    // Traction control trims the throttle when driven wheels run away.
    let worst = 0;
    for (let k = 0; k < nd; k++) { const w = W[driven[k]]; if (w.contact) worst = Math.max(worst, (w.kappa * Math.sign(this.ratio(this.gear) || 1)) / (s.slipPeak[0] * w.soft)); }
    if (this.assists.tcs && this.throttle > 0) {
      this.tcsCut = worst > 1.15 ? Math.max(0.12, this.tcsCut - (worst - 1.1) * dt * 14) : Math.min(1, this.tcsCut + dt * 3.2);
    } else this.tcsCut = 1;
    this.tcsActive = this.tcsCut < 0.93 && this.throttle > 0.1;
    let thr = this.throttle * this.tcsCut;
    if (this.escActive) thr *= 0.55;
    const off = this.dry || this.dead; if (off) thr = 0; // no fuel, or no engine left
    if (this.shiftT > 0) thr *= this.nextGear < this.gear ? 0.6 : 0.05;
    const G_ = this.shiftT > 0 ? 0 : this.ratio(this.gear);
    const front = s.brake * s.brakeBias, rear = s.brake * (1 - s.brakeBias);

    for (let i = 0; i < 4; i++) {
      const w = W[i];
      let b = this.brake * (w.axle === 0 ? front : rear);
      if (this.assists.abs && w.contact && Math.abs(w.vlong) > 2.5 && b > 0) {
        const lock = -w.kappa * Math.sign(w.vlong) / (s.slipPeak[0] * w.soft);
        if (lock > 1.12) w.abs = Math.max(0.15, w.abs - (lock - 1.05) * dt * 16);
        else if (lock < 1) w.abs = Math.min(1, w.abs + dt * 6);
        if (w.abs < 0.94) this.absActive = true;
        b *= w.abs;
      } else w.abs = 1;
      w.brakeT = b + w.escT + (w.axle === 1 ? this.hand * s.handbrake : 0);
      w.sfx = 0; w.sfy = 0;
    }

    for (let q = 0; q < SUB; q++) {
      // Engine torque, with idle control and a hard limiter.
      const rpm = this.engineW * RAD2RPM;
      if (rpm > e.redline) this.limiter = 0.045;
      this.limiter -= h;
      const cut = this.limiter > 0 ? 0 : 1;
      const full = torqueAt(e, rpm), drag = -e.brake * (0.35 + 0.65 * (rpm / e.redline));
      const idle = !off && rpm < e.idle ? clamp((e.idle - rpm) * 0.9, 0, 90) : 0;
      let te = lerp(drag * smoothstep(e.idle * 0.6, e.idle * 1.4, rpm), full, thr * cut) + idle;

      // Clutch: locks the engine to the driven wheels, slips when pulling away.
      let axle = 0;
      for (let k = 0; k < nd; k++) axle += W[driven[k]].omega;
      axle /= nd;
      let tc = 0;
      if (G_ !== 0) {
        const wg = axle * G_, shaft = wg * RAD2RPM;
        const locked = smoothstep(e.idle * 0.9, e.idle * 1.35, shaft);
        const bite = smoothstep(e.idle * 0.95, e.idle * 2.5, rpm) * e.peakTorque * 1.9 * Math.min(1, thr * 4);
        const cap = Math.max(bite, locked * e.peakTorque * 2.6);
        const inv = 1 / e.inertia + (G_ * G_) / (Iw * nd);
        tc = clamp((this.engineW - wg + (te / e.inertia) * h) / (inv * h) * 0.55, -cap, cap);
      }
      this.engineW = Math.max(20, this.engineW + ((te - tc) / e.inertia) * h);
      this.load = lerp(this.load, clamp(te / Math.max(full, 1), -0.3, 1), 0.03);
      const perWheel = (tc * G_ * 0.93) / nd;

      // Limited-slip differential: torque from the faster to the slower wheel.
      for (let k = 0; k < nd; k += 2) {
        const a = W[driven[k]], b = W[driven[k + 1]];
        const d = clamp((a.omega - b.omega) * s.lsd * 0.12, -s.lsd, s.lsd);
        a.driveT = perWheel - d; b.driveT = perWheel + d;
      }
      if (nd === 4) {
        const f = (W[0].omega + W[1].omega) / 2, r = (W[2].omega + W[3].omega) / 2, d = clamp((f - r) * 60, -900, 900) / 2;
        W[0].driveT -= d; W[1].driveT -= d; W[2].driveT += d; W[3].driveT += d;
      }

      for (let i = 0; i < 4; i++) {
        const w = W[i];
        let fx = 0, fy = 0;
        if (w.contact && w.fz > 1) {
          const Vx = w.vlong, Vy = w.vlat, av = Math.abs(Vx), vsx = Vx - w.omega * R;
          w.u = (w.u - vsx * h) / (1 + (av * h) / lx);
          w.v = (w.v - Vy * h) / (1 + (av * h) / ly);
          const px = s.slipPeak[0] * w.soft, py = s.slipPeak[1] * w.soft;
          let sx = w.u / lx / px, sy = w.v / ly / py, r = Math.hypot(sx, sy);
          if (r > 5) { const k = 5 / r; w.u *= k; w.v *= k; sx *= k; sy *= k; r = 5; }
          const F = w.mu * w.fz;
          if (r > 1e-6) { const f = (F * gripShape(r, w.slide)) / r; fx = f * sx; fy = f * sy; }
          // Damp the carcass near standstill so the car settles.
          const slow = 1 - smoothstep(0.8, 4, av);
          if (slow > 0) {
            fx -= slow * vsx * 2600; fy -= slow * Vy * 5200;
            const m = Math.hypot(fx, fy);
            if (m > F) { fx *= F / m; fy *= F / m; }
          }
          w.kappa = w.u / lx; w.alpha = w.v / ly; w.slip = r;
          w.slideSpeed = r > 0.9 ? Math.hypot(vsx, Vy) : 0;
        } else {
          w.u *= 0.9; w.v *= 0.9; w.slip = 0; w.kappa = 0; w.alpha = 0; w.slideSpeed = 0;
        }
        // Wheel spin: drive and tire torque first, then friction torques that can only slow it.
        w.omega += ((w.driveT || 0) - fx * R) / Iw * h;
        const tb = w.brakeT + (w.contact ? w.drag * w.fz * R : 0.6);
        w.omega = approach(w.omega, 0, (tb / Iw) * h);
        w.driveT = 0;
        w.sfx += fx; w.sfy += fy;
      }
    }

    const rc = s.rollCentre;
    for (let i = 0; i < 4; i++) {
      const w = W[i];
      w.angle += w.omega * dt;
      if (w.angle > 1e4) w.angle -= Math.PI * 2 * Math.floor(w.angle / (Math.PI * 2));
      const fx = (w.fx = w.sfx / SUB), fy = (w.fy = w.sfy / SUB);
      if (!w.contact) continue;
      // Lateral force acts a little above the road, as real suspension geometry does.
      this.addForce(w.fwx * fx, w.fwy * fx, w.fwz * fx, w.rx + this.ux * rc * 0.4, w.ry + this.uy * rc * 0.4, w.rz + this.uz * rc * 0.4);
      this.addForce(w.sdx * fy, w.sdy * fy, w.sdz * fy, w.rx + this.ux * rc, w.ry + this.uy * rc, w.rz + this.uz * rc);
    }
  }

  aero() {
    const s = this.spec, v = this.speed, q = 0.5 * 1.2 * v;
    const d = -q * s.drag;
    this.Fx += d * this.vx; this.Fy += d * this.vy; this.Fz += d * this.vz;
    const vf = Math.max(0, this.vlong), qq = 0.6 * vf * vf * 2.1, a = s.wheelbase / 2;
    for (let k = 0; k < 2; k++) {
      const f = qq * s.lift[k], z = (k === 0 ? a : -a) - s.com[1];
      this.addForce(this.ux * f, this.uy * f, this.uz * f, this.fx * z, this.fy * z, this.fz_ * z);
    }
    // Air resists yaw and roll slightly, which keeps long slides readable.
    const k = 30 + 6 * v;
    this.Tx -= this.wx * k; this.Ty -= this.wy * k; this.Tz -= this.wz * k;
  }

  /** Body shell against the ground: sills, bumpers and roof corners. */
  bodyGround() {
    const s = this.spec, g = this.g2, hw = s.width / 2 - 0.08, hl = s.length / 2 - 0.12, cy = s.com[0], cz = s.com[1];
    this.bodyHit = 0;
    for (let i = 0; i < 8; i++) {
      const top = i > 3, ox = (i & 1 ? 1 : -1) * (top ? hw * 0.72 : hw), oy = (top ? s.height - 0.03 : 0.2) - cy, oz = (i & 2 ? 1 : -1) * (top ? hl * 0.3 : hl) - cz;
      const rx = ox * this.lx_ + oy * this.ux + oz * this.fx, ry = ox * this.ly_ + oy * this.uy + oz * this.fy, rz = ox * this.lz_ + oy * this.uz + oz * this.fz_;
      const y = this.y + ry;
      this.ground.sample(this.x + rx, this.z + rz, this.y + 0.3, g);
      const pen = g.y - y;
      if (pen <= 0) continue;
      const vx = this.vx + this.wy * rz - this.wz * ry, vy = this.vy + this.wz * rx - this.wx * rz, vz = this.vz + this.wx * ry - this.wy * rx;
      const f = clamp(pen * 90000 - vy * 7000, 0, this.m * 45);
      const vt = Math.hypot(vx, vz) || 1, fr = Math.min(f * 0.5, (vt * this.m) / 8 / STEP);
      this.addForce((-vx / vt) * fr, f, (-vz / vt) * fr, rx, ry, rz);
      this.bodyHit = Math.max(this.bodyHit, Math.max(0, -vy) + vt * 0.12);
    }
  }

  /** Resolve a contact with a solid object. Normal points away from the obstacle. */
  hit(px, pz, nx, nz, pen, ovx, ovz, invMassOther, restitution, friction, size = 0.6) {
    const rx = px - this.x, rz = pz - this.z, ry = -0.04;
    this.x += nx * pen; this.z += nz * pen;
    const vx = this.vx + this.wy * rz - this.wz * ry - ovx, vz = this.vz + this.wx * ry - this.wy * rx - ovz;
    const vn = vx * nx + vz * nz;
    if (vn >= 0) return 0;
    const j = (-(1 + (vn < -1.5 ? restitution : 0)) * vn) / (this.invMassAt(rx, ry, rz, nx, 0, nz) + invMassOther);
    this.impulse(nx * j, 0, nz * j, rx, ry, rz);
    const tx = -nz, tz = nx, vt = vx * tx + vz * tz;
    const jt = clamp(-vt / (this.invMassAt(rx, ry, rz, tx, 0, tz) + invMassOther), -j * friction, j * friction);
    this.impulse(tx * jt, 0, tz * jt, rx, ry, rz);
    if (this.impactCount < this.impacts.length) {
      const e = this.impacts[this.impactCount++];
      e.v = -vn; e.slide = Math.abs(vt); e.x = px; e.y = this.y; e.z = pz; e.nx = nx; e.nz = nz; e.dv = j / this.m; e.size = size;
    }
    return j;
  }
}
