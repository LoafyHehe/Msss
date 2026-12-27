// The game itself: world, player, traffic, weather and time, advanced frame by frame.
// Menus and input live elsewhere and only talk to this through a few methods.

import { Ramps } from './world/ramps.js';
import * as THREE from 'three';
import { Engine } from './render/engine.js';
import { G, quality } from './render/shaders.js';
import { TextureLibrary } from './render/textures.js';
import { Sky } from './render/sky.js';
import { Weather, Rain, Particles, SkidMarks } from './render/weather.js';
import { SolidCars } from './vehicle/solid.js';
import { Mud } from './render/mud.js';
import { buildWorld } from './world/world.js';
import { CARS } from './vehicle/specs.js';
import { CarPhysics, STEP } from './vehicle/physics.js';
import { CarLibrary, MODELS, PlayerCar, TrafficView } from './vehicle/carModel.js';
import { Autopilot } from './vehicle/autopilot.js';
import { Traffic, Signals } from './traffic.js';
import { CameraRig } from './camera.js';
import { SMALL, forDevice, forHeadset } from './vr.js';
import { SCHEMA } from './settings.js';
import { dent } from './crash.js';
import { Blast } from './blast.js';
import { LAKE_LEVEL, TOWN } from './world/network.js';
import { Crowd } from './people/crowd.js';
import { clamp, damp, lerp, smoothstep } from './util.js';

const ASSETS = new URL('../assets/', import.meta.url).href;

export class Game {
  constructor(canvas, settings, xr) {
    this.settings = settings; this.engine = new Engine(canvas, xr); this.headset = null; this.input = { throttle: 0, brake: 0, steer: 0, handbrake: 0, gearUp: false, gearDown: false }; this.acc = 0; this.hour = settings.v.play.time; this.time = 0; this.lightsOn = null; this.showroom = true; this.demo = false; this.frozen = false; this.events = []; this.side = 0; this.carState = { x: 0, y: 0, z: 0, yaw: 0, v: 0 }; this.lamps = { head: 0, brake: 0, left: 0, right: 0, reverse: 0 }; this.env = { night: 0, rain: 0 }; this.dents = { dentA: 0, dentD: 0, dentB: 0, dentE: 0 }; this.blast = new Blast(this); this.instant = true; this.inTown = false; this.nearLake = 0;
  }
  async init(tick) {
    const E = this.engine, g = this.settings.v.graphics, stage = (a, b, text) => (p = 1, label) => tick(a + (b - a) * p, label || text); const t = stage(0, 0.30, 'Fetching textures'); await t(0);
    this.textures = new TextureLibrary(ASSETS); let cars = null; const parts = [0, 0, 0], report = () => t((parts[0] * 6 + parts[1] * 3 + parts[2] * 1.5) / 10.5);
    const fetchCars = async () => {
      const r = await fetch(ASSETS + 'cars.txt'); if (!r.ok) throw new Error(`Could not load the cars (${r.status})`); const rd = r.body.getReader(), got = []; let n = 0;
      for (;;) { const { done, value } = await rd.read(); if (done) break; got.push(value); n += value.length; parts[1] = Math.min(1, n / 7105000); report(); } parts[1] = 1;
      // Base64 text: four letters carry three bytes.
      const code = new Uint8Array(128); 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/'.split('').forEach((c, i) => { code[c.charCodeAt(0)] = i; }); const text = new Uint8Array(n); let o = 0; for (const c of got) { text.set(c, o); o += c.length; }
      const pad = text[n - 2] === 61 ? 2 : text[n - 1] === 61 ? 1 : 0, out = new Uint8Array((n / 4) * 3); for (let i = 0, k = 0; i < n; i += 4) { const v = (code[text[i]] << 18) | (code[text[i + 1]] << 12) | (code[text[i + 2] & 127] << 6) | code[text[i + 3] & 127]; out[k++] = v >> 16; out[k++] = v >> 8; out[k++] = v; } return out.buffer.slice(0, out.length - pad);
    };
    this.sky = null; this.crowd = new Crowd(E.scene); this.crowd.onPicture = (t) => E.r.initTexture(t); E.uploads.add(this.crowd.tex); [cars] = await Promise.all([fetchCars(), this.crowd.load((p) => { parts[2] = p; report(); }), this.textures.load((p) => { parts[0] = p; report(); })]);
    const t2 = stage(0.30, 0.42, 'Mixing surfaces'); let k = 0; const aniso = Math.min(g.aniso, E.maxAniso); await this.textures.build(g.textures, aniso, () => t2(Math.min(1, ++k / 28)));
    this.sky = new Sky(E.r, this.textures.cloudVolume()); const t3 = stage(0.42, 0.48, 'Reading the sky'); await this.sky.loadCaptures((p) => t3(p));
    this.weather = new Weather(); this.weather.set(this.settings.v.play.weather, true); const aa = forDevice(g).aa, samples = aa === 'msaa4' ? 4 : aa === 'msaa2' ? 2 : 0; quality.msaa = samples > 0; const t4 = stage(0.48, 0.84); this.world = await buildWorld(E.r, (p, l) => t4(p, l), { samples }); this.world.ramps = new Ramps(this.world); const W = this.world; E.scene.add(W.group, this.sky.dome);
    await tick(0.85, 'Rolling out the cars'); this.lib = new CarLibrary(cars); this.car = new PlayerCar(this.lib, W.static.items[0].mesh.material); E.scene.add(this.car.root); E.uploads.add(this.car.stick.tex).add(this.car.dials.tex).add(this.car.dials.stex); this.phys = new CarPhysics(CARS[0], W.ground, W.colliders); this.phys.puddleAt = (x, z) => this.puddle(x, z);
    this.solid = new SolidCars(this.lib, MODELS); this.signals = new Signals(W.town.lights); E.scene.add(this.signals.mesh); this.trafficView = new TrafficView(this.lib, 140); E.scene.add(this.trafficView.group); this.traffic = new Traffic(W.net, this.trafficView, W.colliders, this.signals, this.lib, W.ground); MODELS.forEach((m, k) => W.colliders.learn(k, this.lib.geometry(`${m}.lod1`))); this.traffic.setParked(W.town.parked, W.colliders);
    this.rain = new Rain(); this.particles = new Particles(); this.skids = new SkidMarks(); this.mud = new Mud(W.ground); this.ruts = new SkidMarks(900, true); E.scene.add(this.mud.mesh, this.ruts.mesh); E.scene.add(this.rain.mesh, this.particles.mesh, this.skids.mesh); this.rig = new CameraRig(E.camera, W.ground); this.pilot = new Autopilot(W.net); this.pilot.pace = 0.72;
    E.setProbeHidden([W.land.mesh, W.land.water, W.foliage.imp, W.foliage.grass, ...W.foliage.lod.flat(), W.foliage.heroGroup, this.car.root, W.fine.group, this.mud.mesh, this.ruts.mesh, this.rain.mesh, this.particles.mesh, this.skids.mesh, this.trafficView.pool, this.crowd.group]); this.landProbe();
    this.selectCar(this.settings.v.car, this.settings.v.colors[this.settings.v.car]); this.toStart(); this.applyAll(); this.sizes = [this.car.mGlass.userData.uniforms.uRes, this.car.mInner.userData.uniforms.uRes, this.particles.mesh.material.uniforms.uRes];
    await tick(0.90, 'Compiling shaders'); await this.warm(tick); await tick(1, 'Ready');
  }
  /** Nearby ground in every direction, seen only by the reflection cameras. */
  landProbe() { const L = this.world.land, m = new THREE.Mesh(L.shadow.geometry, L.mesh.material); m.frustumCulled = false; m.layers.set(3); this.engine.scene.add(m); }
  /** Compile every program and draw each part once, so nothing stutters on first sight. */
  async warm(tick) {
    const E = this.engine, cam = E.camera, hidden = []; this.simulate(0); this.sky.update(this.hour, this.weather.now, 0, true); E.scene.environment = this.sky.env.texture; E.scene.traverse((o) => { if (o.isMesh && !o.visible) { hidden.push(o); o.visible = true; } });
    cam.position.set(this.phys.x + 6, this.phys.y + 2, this.phys.z + 6); cam.lookAt(this.phys.x, this.phys.y, this.phys.z); cam.updateMatrixWorld(); await tick(0.91, 'Compiling shaders'); E.r.setRenderTarget(E.post.region()); if (E.r.compileAsync) await E.r.compileAsync(E.scene, cam); E.r.setRenderTarget(null); for (const o of hidden) o.visible = false;
    // Send all of the map to the graphics card now; otherwise each stretch of road would do so, with a hitch, when first seen.
    const culled = []; E.scene.traverse((o) => { if (o.isMesh && o.frustumCulled) { culled.push(o); o.frustumCulled = false; } if (o.isMesh && !o.visible) { hidden.push(o); o.visible = true; } }); E.r.setRenderTarget(E.post.region()); E.r.render(E.scene, cam); E.r.setRenderTarget(null); for (const o of culled) o.frustumCulled = true; for (const o of hidden) o.visible = false;
    await tick(0.96, 'Warming up'); const w = this.weather.now, save = { ...w }; for (const [rain, inside] of [[1, false], [0, true], [0, false]]) { w.rain = w.wet = w.puddle = rain; this.rig.mode = inside ? 'cockpit' : 'chase'; this.rig.snap = true; this.particles.emit(this.phys.x, this.phys.y, this.phys.z, 0, 0, 0, 0.1, 0, 0.2, 0.01, 1, 1, 1); this.frame(1 / 60, true); await tick(0.97, 'Warming up'); } Object.assign(w, save); this.car.settle(w.rain); this.rig.mode = 'chase'; this.instant = true;
  }

  /** Build every program for the settings now in force and draw a few pictures unseen. */
  async ready() {
    const E = this.engine, hidden = [], X = E.xr; E.scene.traverse((o) => { if (o.isMesh && !o.visible) { hidden.push(o); o.visible = true; } }); E.r.setRenderTarget(E.post.region()); const job = E.r.compileAsync?.(E.scene, E.camera); E.r.setRenderTarget(null); for (const o of hidden) o.visible = false; await job;
    // Drivers finish a program only when something is drawn with it, so draw all there is, whichever way it lies, and wait for the graphics card.
    const culled = []; E.xr = null; this.frame(1 / 90, true); E.scene.traverse((o) => { if (!o.isMesh) return; if (o.frustumCulled) { culled.push(o); o.frustumCulled = false; } if (hidden.includes(o) && !o.visible) o.visible = true; }); E.r.setRenderTarget(E.post.region()); E.r.render(E.scene, E.camera); E.r.setRenderTarget(null); for (const o of culled) o.frustumCulled = true; for (const o of hidden) o.visible = false; for (let i = 0; i < 2; i++) this.frame(1 / 90, true); E.xr = X; E.finish();
  }

  // ---------------------------------------------------------------- player car and place
  selectCar(id, color) { const spec = CARS.find((c) => c.id === id) || CARS[0]; this.spec = spec; this.blast.clear(); const p = this.phys, at = p.spec ? [p.x, p.z, p.yaw] : null; this.car.setCar(spec); this.car.setColor(color || spec.colors[0][0]); p.setSpec(spec); if (at) p.place(at[0], at[1], at[2], 60); this.applyPlay(); this.engine.cubeFill = 6; if (this.rig) this.rig.snap = true; }
  placeOn(road, s, d, dir = 1) { const q = road.at(s, d, {}); this.phys.place(q.x, q.z, Math.atan2(dir * q.tx, dir * q.tz), q.y + 2); this.rig.snap = true; this.engine.cubeFill = 6; this.particles.d.fill(0); }
  /** Where the car stands behind the menus: on the shoulder, with the bridge and the lake behind it. */
  toLookout() { const m = this.world.net.main; this.placeOn(m, m.zones.brIn - 30, -4.05, -1); }
  toStart() { const m = this.world.net.main; this.placeOn(m, m.zones.brOut + 250, 1.8); }
  /** Put the car back in the nearest lane, facing the way it was heading. */
  resetToRoad(nx, nz, gap = 7) {
    const p = this.phys, N = this.world.net; let best = null, bd = 1e9; const free = (x, z) => { for (const c of this.traffic.cars) if (c.on && Math.hypot(c.x - x, c.z - z) < 7) return false; for (const g of this.traffic.guests) if (Math.hypot(g.x - x, g.z - z) < 7) return false; return nx === undefined || Math.hypot(nx - x, nz - z) > gap; };
    for (const r of N.roads) { const s = r.sNear(p.x, p.z), q = r.at(s, 0, {}), d = Math.hypot(q.x - p.x, q.z - p.z) + Math.abs(q.y - p.y) * 2; if (d < bd) { bd = d; best = { r, s }; } } const { r, s } = best; let q = r.at(s, 0, {}); const dir = r.oneWay || p.fx * q.tx + p.fz_ * q.tz >= 0 ? 1 : -1;
    for (let k = 0; k < 12; k++) { const S = s + dir * k * 8, i = Math.round((((S % r.length) + r.length) % r.length) / r.ds) % r.n, d = r.oneWay ? 0 : dir * (r.med[i] + r.shIn[i] + r.laneW[i] * 0.5); q = r.at(S, d, q); if (free(q.x, q.z)) { this.placeOn(r, S, d, dir); return; } } this.placeOn(r, s, 0, dir);
  }
  /** The same puddles the road shader draws, for the tires to splash through. */
  puddle(x, z) {
    const w = this.weather.now.puddle; if (w < 0.02) return 0; const N = (this.noise ||= this.textures.noisePixels()), n = N.size, d = N.data;
    const at = (u, v) => { u = (u - Math.floor(u)) * n - 0.5; v = (v - Math.floor(v)) * n - 0.5; const i = Math.floor(u), j = Math.floor(v), f = u - i, g = v - j, p = (a, b) => d[(((b + n) % n) * n + ((a + n) % n)) * 4]; return (lerp(lerp(p(i, j), p(i + 1, j), f), lerp(p(i, j + 1), p(i + 1, j + 1), f), g)) / 255; };
    return smoothstep(0.585, 0.66, at(x * 0.0127 + 0.13, z * 0.0127 + 0.13) * 0.72 + at(x * 0.061, z * 0.061) * 0.28 - 0.01) * w;
  }
  /** Where the car is, as far as the ambient sound cares. */
  locate() { const p = this.walker?.at || this.phys; this.inTown = p.x > TOWN.x0 && p.x < TOWN.x1 && p.z > TOWN.z0 && p.z < TOWN.z1; if ((this.lookT = (this.lookT || 0) + 1) % 30 === 1) { let near = 0; for (let k = 0; k < 8; k++) { const a = (k * Math.PI) / 4; for (const r of [25, 60, 110]) if (this.world.terrain.heightAt(p.x + Math.cos(a) * r, p.z + Math.sin(a) * r) < LAKE_LEVEL) { near = Math.max(near, 1 - r / 140); break; } } this.nearLake = near; } }

  // ---------------------------------------------------------------- settings
  applyAll() { this.applyGraphics(); this.applyPlay(); }
  /** The graphics settings as they are used: held back by the device, and by a full lobby. What the player chose is not touched. */
  get graphics() { const v = this.settings.v.graphics, g = { ...(this.headset ? forHeadset(v, this.headset.easy) : forDevice(v)) }, most = this.lean?.most; for (const k in most) { const m = most[k], o = SCHEMA.graphics[k].options?.map((q) => q[0]); if (m === false) g[k] = false; else if (!o) g[k] = Math.min(g[k], m); else if (o.indexOf(g[k]) > o.indexOf(m)) g[k] = m; } return g; }
  applyGraphics() { const g = this.graphics; this.engine.apply(g, this.world, this.textures); this.traffic.setDensity(Math.round((g.traffic / 100) * 60 * (this.lean?.traffic ?? 1))); this.rain.level = g.weatherFx === 'high' ? 1 : g.weatherFx === 'low' ? 0.4 : 0; this.particles.level = g.weatherFx === 'off' ? 0 : 1; this.weather.effects = g.weatherFx === 'off' ? 0 : 1; this.particles.dust = g.mud === 'off' ? 0 : 1; this.mud.setOn(g.mud === 'full'); this.ruts.mesh.visible = g.mud === 'full'; this.rig.fov = g.fov; this.crowdSize(g); }
  /** How finely people are drawn, and how many. */
  crowdSize(g) { const C = this.crowd, vr = !!this.headset, [fine, mine] = { low: [0, 2048], medium: [2048, 2048], high: [2048, 4096], ultra: [4096, 4096] }[g.textures] || [2048, 4096], k = g.distance / 100; C.fine = SMALL ? Math.min(fine, 2048) : fine; C.fineMine = SMALL ? 2048 : mine; C.fineN = SMALL ? 1024 : 2048; const q = this.lean?.people ?? 1; C.near = vr ? 2.6 : 5 + 3 * k; C.mid = (vr ? 11 : 26 * k) * q; C.far = (vr ? (SMALL ? 45 : 65) : 40 + 65 * k) * q; if (this.world?.interiors) this.world.interiors.range = vr ? (SMALL ? 20 : 28) : SMALL ? 26 : 36; if (this.folk) this.folk.max = Math.round((SMALL ? (vr ? 9 : 14) : vr ? 16 : g.distance < 70 ? 20 : 34) * (this.lean?.folk ?? 1)); }
  /** A fuller lobby: less traffic and fewer townspeople, to make room for the players. See TIERS in net.js. */
  slim(t) { this.lean = t; if (this.world && this.crowd) { this.applyGraphics(); this.jump = true; } }
  applyPlay() { const s = this.settings.v.play, a = this.phys.assists; this.phys.auto = s.gearbox === 'auto'; if (this.traffic) this.traffic.dents = s.damage; if (!s.damage && this.damaged) this.repair(); a.abs = s.assists !== 'off'; a.tcs = s.assists === 'full'; a.esc = s.assists === 'full'; a.steer = s.assists === 'full' ? 1 : s.assists === 'sport' ? 0.7 : 0.35; if (this.rig) this.rig.shake = s.shake / 60; if (this.weather) { this.weather.set(s.weather, this.instant); if (this.instant) this.car.settle(this.weather.now.rain); } }
  setTime(h) { this.hour = ((h % 24) + 24) % 24; this.jump = true; }

  // ---------------------------------------------------------------- one frame
  simulate(dt) {
    const p = this.phys; p.wet = this.weather.now.wet; p.soil = this.weather.now.soil; this.acc = Math.min(this.acc + dt, 0.1); let n = 0; this.events.length = 0; while (this.acc >= STEP) { this.acc -= STEP; if (this.demo) { if (n === 0) this.keepDistance(); this.pilot.drive(p, this.input); } p.step(this.input); n++; for (let i = 0; i < p.impactCount; i++) { this.impact(p.impacts[i]); } } this.steps = n; return n;
  }
  /** A contact of my car: sound, sparks, dents, a jolt for the camera. */
  impact(e) {
    const p = this.phys; if (e.v > 0.8 || e.slide > 3) { if (this.settings.v.play.damage && !this.showroom) this.crumple(e); this.events.push({ v: e.v, slide: e.slide, x: e.x, y: e.y, z: e.z }); if (e.v > 2.5 || e.slide > 7) this.particles.sparks(e.x, e.y - 0.1, e.z, p.vx, p.vz, Math.min(9, 2 + Math.round(e.v))); this.rig.bump(Math.min(1.4, e.v * 0.12)); }
  }
  /** Another player ran into me: they felt it first and sent the push. `ox`, `oz` is where, from the middle of my car. */
  knock(jx, jz, ox, oz) {
    const p = this.phys, j = Math.hypot(jx, jz), dv = j / this.spec.mass; if (j < 1) return; p.impulse(jx, 0, jz, ox, 0, oz); this.impact({ x: p.x + ox, y: p.y, z: p.z + oz, nx: jx / j, nz: jz / j, v: dv * 1.8, dv, slide: 0, size: 0.6 });
  }
  /** Turn a contact into a dent: find it on the bodywork, in the car's own space. */
  crumple(e) {
    const p = this.phys, dx = e.x - p.x, dz = e.z - p.z, hw = this.spec.width / 2, hl = this.spec.length / 2; let x = dx * p.lx_ + dz * p.lz_, z = dx * p.fx + dz * p.fz_ + this.spec.com[1]; const nx = e.nx * p.lx_ + e.nz * p.lz_, nz = e.nx * p.fx + e.nz * p.fz_; x = clamp(x, -hw, hw); z = clamp(z, -hl, hl); if (Math.abs(nz) > Math.abs(nx)) z = -Math.sign(nz) * hl; else x = -Math.sign(nx) * hw;
    const D = this.car.damage; if (e.dv > 0.8) D.add(x, this.spec.height * 0.40, z, nx, nz, e.dv, e.size); else if (e.slide > 2.5 && this.time - D.scuffT > 0.08) { D.scuffT = this.time; D.add(x, this.spec.height * 0.42, z, nx, nz, 0.5, 0.3); }
    dent(this.dents, Math.atan2(x, z), e.dv);
    if (e.dv > 3.5) for (let i = 0; i < Math.min(16, e.dv * 1.4); i++) { const r = this.particles.rng, g = r.range(0.02, 0.5); this.particles.emit(e.x, p.y + r.range(-0.1, 0.4), e.z, p.vx * 0.5 + e.nx * r.range(0, 4) + r.range(-2.5, 2.5), r.range(1, 4.5), p.vz * 0.5 + e.nz * r.range(0, 4) + r.range(-2.5, 2.5), r.range(0.012, 0.035), 0, r.range(0.5, 1.1), 1, g, g, g * 1.05, 3); }
  }
  repair() { this.mend(); this.traffic.repair(); }
  /** My own car only. */
  mend() { this.blast.clear(); this.dents.dentD = this.dents.dentE = 0; this.mud.clear(); this.car.damage.reset(); this.engine.cubeFill = 6; }
  /** A blast nearby throws my car away from it. `dv` is the change of speed, m/s. */
  shove(x, z, dv) {
    if (dv < 0.5 || this.showroom || (this.canShove && !this.canShove())) return; const p = this.phys, dx = p.x - x, dz = p.z - z, l = Math.hypot(dx, dz) || 1, nx = dx / l, nz = dz / l, r = Math.min(1, l) * 0.8; p.vy += dv * 0.22; this.knock(nx * dv * this.spec.mass, nz * dv * this.spec.mass, -nx * r, -nz * r);
  }
  get damaged() { return this.car.damage.total > 0.5 || G.uMud.value > 0.05; }
  /** A hard knock on the nose lets the coolant out. */
  /** How dirty my car is, 0 to 1. */
  get mudLevel() { return G.uMud.value; }
  get steaming() { return clamp(Math.max((this.car.damage.front - 11) / 14, (this.blast.shots - 45) / 40), 0, 1); }
  /** What another player's car leaves behind: spray, dust, smoke, mud, ruts and rubber. */
  trail(p, dt) { if (this.frozen) return; const { wet, soil } = this.weather.now, w = p.spec.wheelWidth; p.wet = wet; p.soil = soil; this.particles.wheels(p, dt, wet); this.mud.wheels(p, dt, soil, this.particles, false); if (this.mud.on) this.ruts.update(p, w, p.ruts); this.skids.update(p, w, p.skids); this.steam(dt, p, p.steam); }
  steam(dt, p = this.phys, k = this.steaming) { if (k <= 0) return; const S = p.spec, P = this.particles, r = P.rng, z = S.length * 0.36, h = S.height * 0.62 - S.com[0]; if (r() < dt * (4 + 12 * k)) P.emit(p.x + p.fx * z + p.ux * h + r.range(-0.3, 0.3), p.y + p.fy * z + p.uy * h, p.z + p.fz_ * z + p.uz * h + r.range(-0.3, 0.3), p.vx * 0.45 + r.range(-0.3, 0.3), r.range(0.6, 1.5), p.vz * 0.45 + r.range(-0.3, 0.3), 0.14, 1.1, r.range(0.9, 1.8), 0.10 + 0.16 * k, 0.86, 0.88, 0.90, 1); }
  /** The autopilot looks for cars ahead in its lane. */
  keepDistance() { const p = this.phys; let v = Infinity; for (const c of this.traffic.cars) { if (!c.on) continue; const dx = c.x - p.x, dz = c.z - p.z, al = dx * p.fx + dz * p.fz_, la = Math.abs(dx * p.fz_ - dz * p.fx); if (al > 0 && al < 70 && la < 1.5 + al * 0.02 && Math.abs(c.y - p.y) < 3) v = Math.min(v, Math.max(0, c.v * Math.cos(c.yaw - p.yaw) + (al - 9) * 0.45)); } this.pilot.limit = v < 99 ? v : undefined; }
  frame(dt, instant = false) {
    const p = this.phys, S = this.settings.v.play, W = this.weather.now, c = this.car; this.time += dt; if (!this.frozen) { this.hour = (this.hour + (dt * S.flow) / 3600) % 24; this.weather.update(dt); G.uTime.value = this.time % 3600; }
    const force = instant || this.instant || (this.jump && this.engine.frame % 4 === 0); const light = (this.light = this.sky.update(this.hour, W, dt, force)); if (force) this.jump = false; const env = this.engine.scene; env.environment = this.sky.env.texture; env.environmentIntensity = 1; this.env.night = light.night; this.env.rain = W.rain;
    const alpha = clamp(this.acc / STEP, 0, 1), l = this.lamps, auto = light.night > 0.3 || W.rain > 0.4 || (W.mist > 0.004), on = !this.watch?.on && (this.lightsOn === null ? auto : this.lightsOn); l.head = damp(l.head, on ? 1 : 0, 14, dt); l.brake = p.brake > 0.04 && (p.gear >= 0 || p.speed > 1) && !this.showroom ? 1 : 0; l.reverse = p.gear < 0 ? 1 : 0; l.high = this.high ? 1 : 0; this.headOn = on;
    c.update(p, alpha, l, dt, this.env); const s = this.carState; s.x = c.root.position.x; s.y = c.root.position.y; s.z = c.root.position.z; s.yaw = p.yaw; s.v = p.vlong; s.parked = this.showroom; if (this.watch?.on) G.uCarAt.value.set(1e6, 1e6, 0, 0); else G.uCarAt.value.set(s.x, s.z, s.yaw, p.speed); this.world.fine.update(dt, this.engine.camera, this.env); c.setInside(this.rig.inside && !this.showroom);
    const me = this.walker?.at || s, room = this.watch?.on ? this.watch.spot.place : this.walker?.on ? this.walker.place : null; if (this.showroom && this.walker?.shown) this.rig.portrait(dt, this.walker.shown, this.time, this.side); else if (this.showroom) this.rig.showroom(dt, c, this.time, this.side); else if (this.watch?.on) this.rig.watch(dt, this.watch, this.world); else if (this.app?.ride.on) { this.rig.watch(dt, this.app.ride.view, this.world); this.app.ride.view.cut = false; } else if (this.walker?.on) this.rig.walk(dt, this.walker, this.world); else this.rig.update(dt, c, p, c.meta); this.headset?.aim(c, this.engine.camera); if (!this.frozen) { this.signals.update(dt, light.night, this.clock?.() ?? null); this.traffic.lampsOn = W.rain > 0.4 || W.mist > 0.004; this.traffic.wet = W.wet; this.traffic.soil = W.soil; this.traffic.mist = clamp(W.mist / 0.0078, 0, 1); this.steam(dt); this.blast.update(dt); this.traffic.update(dt, this.engine.camera, me, light.night); } this.traffic.draw(this.engine.camera, light.night);
    this.headlights(l.head, light); if (!this.frozen) { this.particles.wheels(p, dt, W.wet); this.mud.wheels(p, dt, W.soil, this.particles); const solid = this.solid.update(c.root, this.spec.model, this.traffic); this.mud.update(dt, solid); this.particles.mesh.material.uniforms.uNear.value = this.rig.inside ? 3.6 : 1.2; if (this.mud.on) this.ruts.update(p, this.spec.wheelWidth); if (W.wet > 0.25) this.sprayTraffic(dt, W.wet); this.particles.update(dt, solid); this.skids.update(p, this.spec.wheelWidth); this.rain.update(dt, room ? 0 : W.rain, this.walker?.on ? { x: this.walker.vx, z: this.walker.vz } : { x: p.vx, z: p.vz }, c.root.matrixWorld, c.half); }
    if (this.walker) { const cam = this.engine.camera; this.crowd.begin(cam, dt); this.walker.draw(); this.folk?.draw(); this.app?.ride.draw(); this.drawGuests?.(dt); this.crowd.end(); this.holding?.draw(); const B = (this.bodies ||= []); B.length = 0; if (this.walker.on) B.push(this.walker.state); for (const w of this.traffic.walkers) if (w.foot) B.push(w); this.world.interiors?.update(dt, cam.position, B); }
    c.root.updateMatrixWorld(true); (this.carBox ||= new THREE.Matrix4()).makeTranslation(0, this.spec.height / 2, 0).premultiply(c.root.matrixWorld);
    if (this.rig.inside && !this.showroom) c.dials.draw(dt, this.dialData()); this.engine.render({ car: c, phys: p, inside: this.rig.inside && !this.showroom, dt: Math.max(dt, 1e-3), light, instant: force, carBox: this.carBox, screenSized: this.sizes }); this.instant = false;
  }
  headlights(k, light) {
    const m = this.car.meta, r = this.car.root, q = r.quaternion, y = m.lamps.head[0][1], z = m.lamps.head[0][2] + 0.12, x = 0.68; G.uHeadPos.value[0].set(x, y, z).applyQuaternion(q).add(r.position); G.uHeadPos.value[1].set(-x, y, z).applyQuaternion(q).add(r.position); G.uHeadFwd.value.set(0, -0.006, 1).normalize().applyQuaternion(q); G.uHeadRight.value.set(-1, 0, 0).applyQuaternion(q); G.uHeadUp.value.set(0, 1, 0).applyQuaternion(q); const I = 1350 * k * lerp(0.6, 1, light.night); G.uHeadCol.value.set(I, I * 0.95, I * 0.86); G.uHeadHigh.value = this.high ? 1 : 0;
  }
  sprayTraffic(dt, wet) { const P = this.particles, r = P.rng; for (const c of this.traffic.cars) { if (!c.on || c.v < 8 || c.dist > 70) continue; if (r() < wet * c.v * 0.55 * dt) { const s = r.chance(0.5) ? 0.75 : -0.75, x = c.x - Math.sin(c.yaw) * 1.9 + Math.cos(c.yaw) * s, z = c.z - Math.cos(c.yaw) * 1.9 - Math.sin(c.yaw) * s; P.emit(x, c.y + 0.2, z, Math.sin(c.yaw) * c.v * 0.4, 0.8 + c.v * 0.04, Math.cos(c.yaw) * c.v * 0.4, 0.25, 2, r.range(0.4, 0.8), 0.13 * wet, 0.9, 0.94, 1); } } }
  dialData() { const p = this.phys, k = this.settings.v.play.units === 'mph' ? 2.23694 : 3.6, mph = k < 3, h = Math.floor(this.hour), mi = Math.floor((this.hour - h) * 60), d = (this._d ||= {}); d.rpm = p.rpm; d.maxRpm = Math.ceil(this.spec.engine.redline / 1000) + 1; d.red = this.spec.engine.redline / 1000; d.gear = p.gear < 0 ? 'R' : p.gear === 0 ? 'N' : String(p.gear); d.speed = Math.abs(p.vlong) * k; d.maxSpeed = mph ? (this.spec.id === 'sports' ? 200 : 160) : this.spec.id === 'sports' ? 320 : 240; d.unit = mph ? 'mph' : 'km/h'; d.clock = `${String(h).padStart(2, '0')}:${String(mi).padStart(2, '0')}`; d.trip = (p.trip / 1000) * (mph ? 0.621371 : 1); d.tripUnit = mph ? 'mi' : 'km'; d.abs = p.absActive; d.tcs = p.tcsActive || p.escActive; d.head = this.headOn; d.night = this.env.night; d.left = d.right = false; d.map = this.drawMap; d.fuel = this.fuelLevel?.() ?? null; return d; }
}
