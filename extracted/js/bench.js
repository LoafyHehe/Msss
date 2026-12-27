// A short measured drive through the heaviest places, with the resolution held fixed.

const RUNS = [
  ['Main Street, afternoon', (z) => z.townIn + 60, 15.5, 'clear'],
  ['Hills and woods', (z) => z.brOut + 300, 10, 'clear'],
  ['Bridge at sunset', (z) => z.brIn - 140, 19.3, 'clear'],
  ['Highway in rain', (z) => z.hwFull + 200, 14, 'rain'],
  ['Main Street, rainy night', (z) => z.townIn + 60, 22, 'rain'],
];
const SETTLE = 1.6, LENGTH = 7;

export class Bench {
  constructor(game) { this.g = game; this.on = false; }
  get label() { return `Benchmark ${this.k + 1} of ${RUNS.length}: ${RUNS[this.k][0]}`; }
  begin() { const g = this.g, E = g.engine; this.saved = { hour: g.hour, dynamic: E.dynamic, lights: g.lightsOn, mode: g.rig.mode, x: g.phys.x, z: g.phys.z, yaw: g.phys.yaw, y: g.phys.y }; E.dynamic = false; E.dyn = 1; g.lightsOn = null; g.rig.mode = 'chase'; this.on = true; this.rows = []; this.k = 0; this.place(); }
  place() { const g = this.g, [, at, hour, sky] = RUNS[this.k], m = g.world.net.main; g.hour = hour; g.weather.set(sky, true); g.car.settle(g.weather.now.rain); g.placeOn(m, at(m.zones), 1.8); g.traffic.clearNear(g.phys.x, g.phys.z, 40); g.instant = true; this.t = 0; this.ms = []; this.gpu = []; }
  /** Returns true when the whole run is over. */
  frame(ms) {
    this.t += ms / 1000; if (this.t > SETTLE) { this.ms.push(ms); if (this.g.engine.gpuMs) this.gpu.push(this.g.engine.gpuMs); } if (this.t < SETTLE + LENGTH) return false;
    const a = this.ms.slice().sort((x, y) => x - y), sum = a.reduce((x, y) => x + y, 0), n = a.length || 1; this.rows.push({ name: RUNS[this.k][0], fps: (1000 * n) / sum, low: 1000 / (a[Math.min(n - 1, Math.floor(n * 0.99))] || 1), gpu: this.gpu.length ? this.gpu.reduce((x, y) => x + y, 0) / this.gpu.length : 0, calls: this.g.engine.stats.calls, tris: this.g.engine.stats.tris });
    if (++this.k < RUNS.length) { this.place(); return false; } this.end(); return true;
  }
  end() { if (!this.on) return; const g = this.g, s = this.saved; this.on = false; g.engine.dynamic = s.dynamic; g.lightsOn = s.lights; g.rig.mode = s.mode; g.hour = s.hour; g.weather.set(g.settings.v.play.weather, true); g.car.settle(g.weather.now.rain); g.phys.place(s.x, s.z, s.yaw, s.y + 1); g.engine.cubeFill = 6; g.rig.snap = g.instant = true; }
  report() { const E = this.g.engine, p = E.post, v = this.g.settings.v.graphics; return [`Kestrel Lake benchmark`, `${E.gpu}`, `${p.w} × ${p.h}, preset ${v.preset}, render scale ${v.scale}%`, ...this.rows.map((r) => `${r.name}: ${r.fps.toFixed(1)} fps, 1% low ${r.low.toFixed(1)}${r.gpu ? `, GPU ${r.gpu.toFixed(1)} ms` : ''}, ${r.calls} draw calls, ${(r.tris / 1e6).toFixed(2)} M triangles`)].join('\n'); }
}
