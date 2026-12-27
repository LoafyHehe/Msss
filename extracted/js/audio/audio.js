// Plays the sounds: decides how loud each one is from what the car, weather and traffic do.
// Nothing sounds until start() is called from a click or key press.

import { SOUNDS, LAYERS, engineSet, toBuffer } from './synth.js';
import { Music } from './music.js';
import { CARS } from '../vehicle/specs.js';
import { SURF } from '../world/network.js';
import { clamp, lerp, smoothstep } from '../util.js';

const LOOPS = { squeal: 'effects', roll: 'effects', loose: 'effects', hiss: 'effects', scrape: 'effects', horn: 'effects', wind: 'ambience', rain: 'ambience', roof: 'ambience', birds: 'ambience', crickets: 'ambience', water: 'ambience' };
const VOICES = 4;

export class GameAudio {
  constructor(settings) { this.settings = settings; this.buffers = {}; this.engines = {}; this.ctx = null; this.hornOn = false; this.gear = 1; this.puddle = 0; this.scrapeT = 0; this.vol = {}; }

  /** Compute every buffer. Needs no permission, so it runs behind the loading screen. */
  async prepare(tick) {
    if (typeof AudioBuffer === 'undefined') return; const names = Object.keys(SOUNDS); let k = 0; const total = names.length + CARS.length;
    for (const n of names) { this.buffers[n] = toBuffer(SOUNDS[n]()); await tick(++k / total); }
    for (const c of CARS) { this.engines[c.id] = engineSet(c.id, c.engine.idle, c.engine.redline); await tick(++k / total); }
  }
  start() {
    if (this.ctx) { this.ctx.resume(); return; } const AC = window.AudioContext || window.webkitAudioContext; if (!AC || !this.buffers.roll) return;
    let c; try { c = this.ctx = new AC({ latencyHint: 'interactive' }); } catch { return; }
    const gain = (to, v = 1) => { const g = c.createGain(); g.gain.value = v; g.connect(to); return g; };
    const limit = c.createDynamicsCompressor(); limit.threshold.value = -9; limit.ratio.value = 8; limit.attack.value = 0.004; limit.release.value = 0.18; limit.connect(c.destination); this.master = gain(limit, 0);
    this.cabin = c.createBiquadFilter(); this.cabin.type = 'lowpass'; this.cabin.frequency.value = 18000; this.cabin.Q.value = 0.4; this.cabin.connect(this.master); // shut the doors
    this.bus = { engine: gain(this.cabin), effects: gain(this.cabin), ambience: gain(this.cabin) }; this.loops = {};
    for (const [n, bus] of Object.entries(LOOPS)) { const s = c.createBufferSource(); s.buffer = this.buffers[n]; s.loop = true; const g = gain(n === 'roof' ? this.master : this.bus[bus], 0); s.connect(g); s.start(0, Math.random() * s.buffer.duration); this.loops[n] = { s, g: g.gain, r: s.playbackRate, v: 0, k: 1 }; }
    this.others = []; for (let i = 0; i < VOICES; i++) { const s = c.createBufferSource(); s.buffer = this.buffers.passing; s.loop = true; const g = c.createGain(); g.gain.value = 0; const p = c.createStereoPanner ? c.createStereoPanner() : null; s.connect(g); if (p) { g.connect(p); p.connect(this.bus.effects); } else g.connect(this.bus.effects); s.start(0, i * 0.4); this.others.push({ g: g.gain, r: s.playbackRate, p: p?.pan, car: null, d: 0 }); }
    this.music = new Music(c, this.master); this.setEngine(this.car || CARS[0].id); this.applyVolumes(); c.resume();
  }
  setEngine(id) {
    this.car = id; if (!this.ctx || this.playing === id) return; this.playing = id; const c = this.ctx, now = c.currentTime;
    if (this.layers) for (const l of this.layers) for (const n of [l.on, l.off]) { n.g.setTargetAtTime(0, now, 0.05); n.s.stop(now + 0.4); }
    this.layers = this.engines[id].map((e) => { const mk = (b) => { const s = c.createBufferSource(); s.buffer = b; s.loop = true; const g = c.createGain(); g.gain.value = 0; s.connect(g); g.connect(this.bus.engine); s.start(); return { s, g: g.gain, r: s.playbackRate, v: 0 }; }; return { rpm: e.rpm, on: mk(e.on), off: mk(e.off) }; });
  }
  applyVolumes() { if (!this.ctx) return; const a = this.settings.v.audio, sq = (x) => (x / 100) ** 2, t = this.ctx.currentTime; this.masterGain = sq(a.master); for (const k of ['engine', 'effects', 'ambience']) this.bus[k].gain.setTargetAtTime(sq(a[k]) * (k === 'engine' ? 0.95 : 1.1), t, 0.05); this.roofGain = sq(a.ambience); this.music.volume(sq(a.music)); }
  suspend() { this.ctx?.suspend(); }
  resume() { this.ctx?.resume(); }

  to(node, v, tau = 0.06) { if (Math.abs(node.v - v) < 0.0015 && !(v === 0 && node.v !== 0)) return; node.v = v; node.g.setTargetAtTime(v, this.ctx.currentTime, tau); }
  rate(node, k) { if (Math.abs((node.k ?? 1) - k) < 0.004) return; node.k = k; node.r.setTargetAtTime(k, this.ctx.currentTime, 0.04); }
  shot(name, volume, rate = 1, pan = 0, bus = 'effects') {
    if (!this.ctx || volume < 0.01 || this.ctx.state !== 'running') return; const c = this.ctx, s = c.createBufferSource(), g = c.createGain(); s.buffer = this.buffers[name]; s.playbackRate.value = rate; g.gain.value = Math.min(1.4, volume); s.connect(g); if (pan && c.createStereoPanner) { const p = c.createStereoPanner(); p.pan.value = clamp(pan, -1, 1); g.connect(p); p.connect(this.bus[bus]); } else g.connect(this.bus[bus]); s.start(); if (name === 'horn') { s.loop = true; g.gain.setTargetAtTime(0, c.currentTime + 0.42, 0.03); s.stop(c.currentTime + 0.7); }
  }

  /** Once per frame. `quiet` fades the driving sounds out behind menus. */
  update(game, dt, quiet) {
    const c = this.ctx; if (!c || c.state !== 'running') return; const p = game.phys, v = p.speed, L = this.loops, inside = game.rig.inside && !game.showroom, foot = !!game.walker?.on || !!game.watch?.on, room = foot && (game.watch?.on ? game.watch.spot.place : game.walker.place), W = game.weather.now, night = game.env.night, now = c.currentTime; this.music.update();
    this.master.gain.setTargetAtTime(this.masterGain * (game.frozen ? 0 : 1), now, 0.08); this.cabin.frequency.setTargetAtTime(inside ? 1500 : room ? 1900 : 18000, now, 0.08);
    // Engine: two neighbouring notes, each a blend of pulling and coasting.
    const rpm = Math.max(300, p.rpm), load = clamp(p.load * 1.15 + p.throttle * 0.15, 0, 1), loud = (quiet ? 0.16 : lerp(0.30, 0.95, load) * lerp(0.6, 1, smoothstep(600, 6500, rpm))) * (inside ? 0.85 : 1) * (foot ? 0 : 1) * (p.dry || p.dead ? smoothstep(260, 900, p.rpm) : 1), E = this.layers;
    for (let k = 0; k < LAYERS; k++) { const e = E[k], lo = k ? E[k - 1].rpm : 0, hi = k < LAYERS - 1 ? E[k + 1].rpm : 1e9; let w = rpm <= e.rpm ? (k ? clamp((rpm - lo) / (e.rpm - lo), 0, 1) : 1) : k < LAYERS - 1 ? clamp((hi - rpm) / (hi - e.rpm), 0, 1) : 1; w = Math.sin(w * Math.PI * 0.5); const on = Math.sin(load * Math.PI * 0.5), off = Math.cos(load * Math.PI * 0.5); this.to(e.on, w * on * loud, 0.03); this.to(e.off, w * off * loud, 0.03); if (w > 0) { const r = rpm / e.rpm; this.rate(e.on, r); this.rate(e.off, r); } }
    if (p.gear !== this.gear) { if (!quiet && p.gear > 0) this.shot('shift', inside ? 0.30 : 0.12, 0.9 + Math.random() * 0.2, 0, 'engine'); this.gear = p.gear; }
    // Tires on whatever is under them.
    let slide = 0, loose = 0, touch = 0, pud = 0; for (let i = 0; i < 4; i++) { const w = p.wheels[i]; if (!w.contact) continue; touch += 0.25; const paved = w.surf === SURF.ASPHALT || w.surf === SURF.PAVING; if (paved) slide = Math.max(slide, w.slideSpeed); else loose += 0.25 * (1 + Math.min(2, w.slideSpeed * 0.3)); pud = Math.max(pud, w.puddle || 0); }
    const go = quiet ? 0 : 1, roll = touch * smoothstep(1, 45, v); this.to(L.roll, go * roll * 0.62); this.rate(L.roll, 0.7 + v / 62); this.to(L.loose, go * clamp(loose, 0, 1.4) * smoothstep(0.6, 16, v) * 0.75); this.rate(L.loose, 0.6 + v / 40);
    this.to(L.squeal, go * smoothstep(1.6, 7, slide) * (1 - 0.8 * W.wet) * 0.62, 0.05); this.rate(L.squeal, clamp(0.86 + slide * 0.012 + v * 0.002, 0.8, 1.35)); this.to(L.hiss, go * touch * (W.wet * smoothstep(3, 32, v) * 0.55 + pud * smoothstep(3, 14, v) * 0.5)); this.rate(L.hiss, 0.8 + v / 90);
    if (pud > 0.3 && this.puddle <= 0.3 && v > 6 && go) this.shot('splash', smoothstep(5, 25, v) * 0.6, 0.85 + Math.random() * 0.3); this.puddle = pud;
    for (const d of game.blast.heard) this.shot('boom', 1.35 / (1 + d / 70), clamp(1.05 - d / 1500, 0.7, 1) * (0.94 + Math.random() * 0.1)); game.blast.heard.length = 0;
    // Knocks and scrapes.
    this.scrapeT = Math.max(0, this.scrapeT - dt * 5); for (const e of game.events) { if (e.v > 1.0) { const k = smoothstep(0.8, 14, e.v); this.shot('thump', 0.25 + k, 0.85 + Math.random() * 0.3); if (e.v > 3) this.shot('crunch', k * 1.1, 0.8 + Math.random() * 0.4); } if (e.slide > 2) this.scrapeT = Math.max(this.scrapeT, smoothstep(2, 16, e.slide)); } if (game.traffic.events.bang > 1) { const k = smoothstep(1, 12, game.traffic.events.bang) * go; this.shot('thump', 0.15 + k * 0.5, 0.8 + Math.random() * 0.3); this.shot('crunch', k * 0.6, 0.8 + Math.random() * 0.4); } game.traffic.events.bang = 0; this.to(L.scrape, go * this.scrapeT * 0.55, 0.03);
    this.to(L.horn, this.hornOn && go ? 0.55 : 0, 0.012);
    // Air and place.
    this.to(L.wind, go * (inside ? 0.8 : 1) * Math.min(0.95, (v / 62) ** 1.7) + 0.035 * W.wind); this.rate(L.wind, 0.8 + v / 80); const fx = game.weather.effects; this.to(L.rain, W.rain * (inside ? 0.45 : 0.72) * fx); this.to(L.roof, W.rain * (inside ? 0.55 : 0) * fx * this.roofGain, 0.1);
    const town = game.inTown, day = clamp(1 - night * 1.4, 0, 1) * (1 - W.rain) * (1 - 0.6 * smoothstep(6, 26, v)), dark = smoothstep(0.55, 0.95, night) * (1 - W.rain) * (1 - 0.6 * smoothstep(6, 26, v)); this.to(L.birds, day * (town ? 0.4 : 1) * (inside ? 0.3 : 0.9), 0.4); this.to(L.crickets, dark * (town ? 0.25 : 1) * (inside ? 0.3 : 0.8), 0.4); this.to(L.water, game.nearLake * (inside ? 0.2 : 0.8) * (1 - smoothstep(8, 30, v)), 0.3);
    this.passing(game, go, inside);
  }
  /** The nearest few cars, with distance, side and Doppler shift. */
  passing(game, go, inside) {
    const cam = game.engine.camera, e = cam.matrixWorld.elements, ex = cam.position.x, ez = cam.position.z, rx = e[0], rz = e[2], p = game.phys, O = this.others, now = this.ctx.currentTime;
    for (const o of O) if (o.car && (!o.car.on || Math.hypot(o.car.x - ex, o.car.z - ez) > 75)) o.car = null;
    for (const set of [game.traffic.guests, game.traffic.cars]) for (const c of set) { if (!c.on) continue; const d = Math.hypot(c.x - ex, c.z - ez); c.ear = d; if (d > 60) continue; let used = false, far = null; for (const o of O) { if (o.car === c) used = true; if (!o.car) far = o; else if (!far || (far.car && o.car.ear > far.car.ear)) far = o; } if (!used && far && (!far.car || far.car.ear > d + 6)) { far.car = c; } if (c.honk && !c.honked) this.shot('horn', go * clamp(14 / (d + 6), 0, 0.9), 0.86 + (c.i % 7) * 0.05, ((c.x - ex) * rx + (c.z - ez) * rz) / (d + 4)); c.honked = c.honk; }
    for (const o of O) { const c = o.car; let g = 0, r = 1, pan = 0; if (c) { const dx = c.x - ex, dz = c.z - ez, d = Math.max(2, Math.hypot(dx, dz)), vr = ((Math.sin(c.yaw) * c.v - p.vx) * dx + (Math.cos(c.yaw) * c.v - p.vz) * dz) / d; r = clamp(343 / (343 + vr), 0.7, 1.5) * (0.62 + c.v / 42); g = go * clamp((7 / (d + 3)) * (0.12 + c.v / 26), 0, 0.85) * (inside ? 0.7 : 1); pan = clamp(((dx * rx + dz * rz) / d) * 0.85, -1, 1); } o.g.setTargetAtTime(g, now, 0.06); o.r.setTargetAtTime(r, now, 0.05); o.p?.setTargetAtTime(pan, now, 0.06); }
  }
}
