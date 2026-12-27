// Drives the player's car along the loop: used behind the main menu and by the test drive.

import { clamp } from '../util.js';

export class Autopilot {
  constructor(net) {
    this.net = net;
    this.p = {}; this.q = {};
    this.pace = 1; // 1 = brisk, 0.6 = Sunday drive
    this.dir = 1; // 1 clockwise, -1 the other way round
  }
  laneOffset(road, s) {
    const i = Math.round((((s % road.length) + road.length) % road.length) / road.ds) % road.n;
    return road.med[i] + road.shIn[i] + road.laneW[i] * 0.5;
  }
  drive(car, input) {
    const road = this.road || this.net.main, dir = this.dir;
    let hit = null;
    const n = this.net.project(car.x, car.z);
    for (let k = 0; k < n; k++) if (this.net.hits[k].road === road) hit = this.net.hits[k];
    const s = hit ? hit.s : road.sNear(car.x, car.z);
    this.s = s;
    const v = Math.max(2, car.vlong), look = clamp(4 + v * 0.62, 7, 34);
    const sa = s + dir * look, p = road.at(sa, dir * this.laneOffset(road, sa), this.p);
    const dx = p.x - car.x, dz = p.z - car.z;
    const lf = dx * car.fx + dz * car.fz_, ll = dx * car.fz_ - dz * car.fx; // ahead, left
    const angle = Math.atan2(ll, Math.max(lf, 1));
    const kappa = (2 * Math.sin(angle)) / Math.hypot(dx, dz);
    const lim = Math.atan((car.spec.wheelbase * car.spec.grip * 9.8) / (v * v)) + 0.1;
    input.steer = clamp((-Math.atan(kappa * car.spec.wheelbase) * 1.5) / Math.min(lim, 0.5), -1, 1);
    // Slow down for the tightest bend within braking distance.
    let vt = 40 * this.pace;
    for (let a = 0; a < 130; a += 6) {
      const i = Math.floor((((s + dir * a) % road.length) + road.length) % road.length / road.ds);
      const kr = Math.abs(road.kappa[i]) + 1e-4, vc = Math.sqrt((5.6 * this.pace * (1 - 0.3 * car.wet)) / kr);
      const top = road.kind[i] === 0 ? 13.5 : road.kind[i] === 2 ? 36 * this.pace : 25 * this.pace;
      vt = Math.min(vt, Math.sqrt(Math.min(vc, top) ** 2 + 2 * 3.2 * a));
    }
    if (this.limit !== undefined) vt = Math.min(vt, this.limit);
    this.target = vt;
    const e = vt - car.vlong;
    input.throttle = clamp(e * 0.35 + 0.12, 0, 1);
    input.brake = e < -1 ? clamp(-e * 0.16, 0, 1) : 0;
    input.handbrake = 0;
  }
}
