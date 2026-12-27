// Racing the clock through a fixed set of gates: one lap of the loop, or the climb up Ridge Road.

import * as THREE from 'three';
import { Builder } from './world/builder.js';
import { makeMaterial } from './render/shaders.js';

const KEY = 'kestrel-lake.trial.v1', LIGHTS = 3;
export const clock = (t) => { const m = Math.floor(t / 60), s = t - m * 60; return `${m}:${s < 10 ? '0' : ''}${s.toFixed(2)}`; };

export class Trial {
  constructor(game) {
    this.game = game; this.state = 'off'; this.time = 0; this.next = 0; this.splits = []; this.best = this.read(); this.flash = 0; const N = game.world.net;
    this.courses = { lap: this.course(N.main, N.main.zones.brOut + 250, N.main.length, 10, ''), climb: this.course(N.ridge, 24, N.ridge.length - 24 - 66, 6, 'climb:') }; this.use('lap');
    // A pair of tall banners marks the next gate.
    const b = new Builder(); b.paint([0.20, 0.21, 0.22]); b.post(0, 0, 0, 4.3, 0.045, 0.035, 20, 8); b.paint([0.9, 0.9, 0.88]); b.box(-0.35, 0, -0.35, 0.35, 0.14, 0.35, 10, 'y'); this.banners = []; this.group = new THREE.Group(); this.group.visible = false;
    for (const last of [false, true]) { const g = b.geometry(), set = new THREE.Group(); for (const side of [-1, 1]) { const o = new THREE.Group(), pole = new THREE.Mesh(g, game.world.static.items[0].mesh.material), cloth = new THREE.Mesh(bannerGeometry(), bannerMaterial(last)); cloth.position.set(-side * 0.06, 1.0, 0); cloth.scale.x = -side; o.add(pole, cloth); o.userData.side = side; set.add(o); } this.group.add(set); this.banners.push(set); } game.engine.scene.add(this.group);
  }
  course(road, start, length, count, key) {
    const gates = []; for (let k = 1; k <= count; k++) { const s = start + (length * k) / count, q = road.at(s, 0, {}), i = Math.round((s % road.length) / road.ds) % road.n; gates.push({ s: s % road.length, x: q.x, y: q.y, z: q.z, tx: q.tx, tz: q.tz, half: Math.max(road.edgeL[i], road.edgeR[i]), last: k === count }); }
    return { road, start, gates, key };
  }
  use(name) { this.name = name; const c = this.courses[name]; this.road = c.road; this.start = c.start; this.gates = c.gates; }
  read() { try { const v = JSON.parse(localStorage.getItem(KEY) || '{}'); return v && typeof v === 'object' ? v : {}; } catch { return {}; } }
  get id() { return this.courses[this.name].key + this.game.spec.id; }
  get record() { return this.best[this.id] || null; }
  /** Best time on a course in the car that is selected now. */
  bestOn(name) { return this.best[this.courses[name].key + this.game.spec.id] || null; }
  begin(name = this.name) {
    this.use(name); const g = this.game; g.placeOn(this.road, this.start, 1.8); g.traffic.clearNear?.(g.phys.x, g.phys.z, 60); this.state = 'count'; this.count = 3.4; this.time = 0; this.next = 0; this.splits = []; this.shown = 4; this.flash = 0; this.isBest = false; this.place();
  }
  stop() { this.state = 'off'; this.group.visible = false; }
  place() { const g = this.gates[this.next]; if (!g) { this.group.visible = false; return; } this.group.visible = true; this.banners.forEach((set, k) => { set.visible = (k === 1) === g.last; for (const o of set.children) { const d = o.userData.side * (g.half + 1.3), x = g.x - g.tz * d, z = g.z + g.tx * d; const q = this.game.world.ground.sample(x, z, g.y + 2, {}); o.position.set(x, q.y, z); o.rotation.y = Math.atan2(-g.tx, -g.tz); } }); }
  /** True while the car must wait for the start. */
  get held() { return this.state === 'count'; }
  update(dt) {
    if (this.state === 'off' || this.state === 'done') return null; const p = this.game.phys;
    if (this.state === 'count') { this.count -= dt; const n = Math.ceil(this.count - 0.4); if (n !== this.shown) { this.shown = n; if (n <= 0) { this.state = 'run'; return { go: true }; } return n <= LIGHTS ? { count: n } : null; } return null; }
    this.time += dt; this.flash = Math.max(0, this.flash - dt); const g = this.gates[this.next], dx = p.x - g.x, dz = p.z - g.z, along = dx * g.tx + dz * g.tz, side = -dx * g.tz + dz * g.tx; const near = Math.abs(side) < g.half + 5 && Math.abs(p.y - g.y) < 5, crossed = near && this.was !== undefined && this.was < 0 && along >= 0 && along < 25; this.was = near ? along : undefined; this.dist = Math.hypot(dx, dz);
    if (!crossed) return null; const late = along / Math.max(1, p.speed), t = this.time - Math.min(late, dt); this.splits.push(t); const rec = this.record; this.delta = rec ? t - rec.splits[this.next] : null; this.flash = 3.2; this.next++; this.was = undefined;
    if (this.next < this.gates.length) { this.place(); return { gate: this.next, delta: this.delta }; }
    this.time = t; this.state = 'done'; this.group.visible = false; const old = rec ? rec.time : null; this.prev = rec ? rec.splits : null; this.isBest = old === null || t < old; if (this.isBest) { this.best[this.id] = { time: t, splits: this.splits.slice() }; try { localStorage.setItem(KEY, JSON.stringify(this.best)); } catch { /* the time still counts for this visit */ } } return { done: true, time: t, old, best: this.isBest };
  }
}
function bannerGeometry() { const g = new THREE.PlaneGeometry(0.95, 3.1, 5, 1); g.translate(0.475, 1.55, 0); return g; }
function bannerMaterial(last) {
  const c = document.createElement('canvas'); c.width = 128; c.height = 416; const x = c.getContext('2d'); x.fillStyle = last ? '#f2f3f1' : '#f0b323'; x.fillRect(0, 0, 128, 416);
  if (last) { x.fillStyle = '#15181a'; for (let j = 0; j < 13; j++) for (let i = 0; i < 4; i++) if ((i + j) % 2) x.fillRect(i * 32, j * 32, 32, 32); } else { x.fillStyle = '#15181a'; for (let k = 0; k < 4; k++) { const y = 60 + k * 92; x.beginPath(); x.moveTo(22, y + 46); x.lineTo(64, y); x.lineTo(106, y + 46); x.lineTo(106, y + 74); x.lineTo(64, y + 28); x.lineTo(22, y + 74); x.fill(); } }
  const t = new THREE.CanvasTexture(c); t.colorSpace = THREE.SRGBColorSpace; t.anisotropy = 4;
  return makeMaterial({ name: 'banner', side: THREE.DoubleSide, uniforms: { uPic: { value: t } }, vertexPars: 'varying vec2 vBU;', vertex: 'vBU = uv; transformed.z += sin(uTime * 6.0 - position.x * 5.0 + position.y * 1.3) * 0.10 * position.x * uWind.z;', fragmentPars: 'uniform sampler2D uPic; varying vec2 vBU;', surface: 'diffuseColor.rgb = texture2D(uPic, vBU).rgb; roughnessFactor = 0.75; metalnessFactor = 0.0; totalEmissiveRadiance += diffuseColor.rgb * 0.30 * uNight;' });
}
