// The tank: how much is in it, how fast it empties, and filling it again at the station in Harrow
// (world/town.js, block D). Every car has its own tank. Timed runs and the graphics test are free.

import { TOWN } from './world/network.js';
import { torqueAt } from './vehicle/specs.js';

export const PUMPS = { x: -567.5, z: 617.4, x0: -580.5, x1: -554.5, z0: 611, z1: 624 }; // under the canopy
const SPOTS = [-571.2, -563.8, -558.2, -576.8]; // beside the pumps
const LOW = 0.15, FILL = 7, IDLE = 5400; // share of a tank; seconds to fill an empty one; seconds a full one lasts standing still
const THIRST = { sedan: 660, sports: 540, suv: 600 }; // seconds a full tank lasts at full power

export class Fuel {
  constructor(app) { this.app = app; this.game = app.game; this.tanks = {}; this.filling = false; this.warned = this.told = false; this.sayT = 0; }
  get on() { return this.app.settings.v.play.fuel; }
  get level() { return this.tanks[this.game.spec.id] ?? 1; }
  set level(v) { this.tanks[this.game.spec.id] = Math.min(1, Math.max(0, v)); }
  get low() { return this.on && this.level < LOW; }
  fill() { this.level = 1; this.filling = false; this.warned = false; this.game.phys.dry = false; }
  atPumps() { const p = this.game.phys, S = PUMPS; return p.x > S.x0 && p.x < S.x1 && p.z > S.z0 && p.z < S.z1 && Math.abs(p.y - TOWN.y) < 3; }
  /** Once per frame while driving. */
  update(dt) {
    const G = this.game, A = this.app, p = G.phys; if (!this.on || A.trial.state !== 'off' || A.state !== 'drive') { p.dry = false; this.filling = false; return; }
    const e = p.spec.engine, kw = (Math.max(0, p.load) * torqueAt(e, p.rpm) * p.rpm) / 9549; if (!p.dry && !p.dead) this.level -= dt * (1 / IDLE + kw / p.spec.stats.kw / (THIRST[p.spec.id] || 600));
    const here = this.atPumps(); if (!here) this.told = false;
    if (here && p.speed < 0.6 && !p.dead && this.level < (this.filling ? 1 : 0.97)) {
      this.filling = true; this.level += dt / FILL; if ((this.sayT -= dt) <= 0) { this.sayT = 0.2; A.toast(`Filling up: ${Math.round(this.level * 100)}%`, 0.6); }
      if (this.level >= 1) { this.filling = false; A.toast('Full tank', 2); A.audio.shot('chime', 0.5); }
    } else { if (this.filling) this.filling = false; if (here && !this.told && this.level < 0.9 && p.speed > 1) { this.told = true; A.toast('Stop beside a pump to fill up', 2.5); } }
    if (this.level > LOW + 0.05) this.warned = false; else if (this.level < LOW && !this.warned && !this.filling) { this.warned = true; A.toast('Low on fuel. The gas station is marked on the map.', 4); }
    const dry = this.level <= 0; if (dry && !p.dry) A.toast('Out of gas', 3); p.dry = dry;
  }
  /** Out of gas far from anywhere: straight to a pump. */
  tow() {
    const G = this.game, busy = (x) => G.traffic.guests.concat(G.traffic.cars.filter((c) => c.on)).some((c) => Math.hypot(c.x - x, c.z - PUMPS.z) < 5), x = SPOTS.find((s) => !busy(s)) ?? SPOTS[0]; G.phys.place(x, PUMPS.z, Math.PI, TOWN.y + 2); G.rig.snap = true; G.engine.cubeFill = 6; this.app.toast('Towed to the gas station', 2.5); this.sayT = 2.5;
  }
}
