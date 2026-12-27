// Start-up and the main loop: decides what is running (menu, drive, pause) and passes time along.

import { Game } from './game.js';
import { Settings, PRESETS } from './settings.js';
import { Input } from './input.js';
import { GameAudio } from './audio/audio.js';
import { Trial } from './trial.js';
import { Bench } from './bench.js';
import { Menus } from './ui/menu.js';
import { Hud, Perf } from './ui/hud.js';
import { Touch } from './ui/touch.js';
import { Net, NameTags } from './net.js';
import { Chat } from './ui/chat.js';
import { Admin } from './ui/admin.js';
import { Fuel } from './fuel.js';
import { Vr, headsetReady } from './vr.js';
import { Walker } from './people/walker.js';
import { Ride } from './people/ride.js';
import { Fight } from './people/fight.js';
import { Folk } from './people/folk.js';
import { Rounds } from './rounds.js';
import { Watch } from './watch.js';
import { Items } from './people/items.js';
import { Guns } from './people/guns.js';
import { Holding } from './people/holding.js';
import { LOOKS } from './people/crowd.js';

const $ = (id) => document.getElementById(id);
const breathe = () => new Promise((done) => { const t = setTimeout(done, 60); requestAnimationFrame(() => { clearTimeout(t); setTimeout(done, 0); }); });

class App {
  async load() {
    const bar = document.querySelector('.lane'), paint = document.querySelector('.paint'), label = $('load-label'), percent = $('load-percent'); let last = 0;
    const tick = async (p, text) => { if (text) label.textContent = text; const n = Math.round(p * 100); percent.textContent = `${n}%`; bar.setAttribute('aria-valuenow', n); paint.style.clipPath = `inset(0 ${100 - p * 100}% 0 0)`; const now = performance.now(); if (now - last > 24) { await breathe(); last = performance.now(); } };
    this.settings = new Settings(); this.game = new Game($('view'), this.settings, await headsetReady()); this.audio = new GameAudio(this.settings);
    await this.game.init((p, text) => tick(p * 0.94, text)); await this.audio.prepare((p) => tick(0.94 + p * 0.05, 'Tuning the engines'));
    this.input = new Input(this.settings, $('view')); this.trial = new Trial(this.game); this.bench = new Bench(this.game); this.hud = new Hud(this.game, this.input); this.hud.trial = this.trial; this.perf = new Perf(this.game.engine); this.touch = new Touch(this.input, this.settings); this.menus = new Menus(this); this.net = new Net(this); this.hud.tags = new NameTags(this.net, $('hud')); this.chat = this.hud.chat = new Chat(this); this.admin = new Admin(this); this.input.onPad = (i) => (this.chat.pick < 0 && this.admin.pad(i)) || this.chat.pad(i); this.vr = new Vr(this);
    this.fuel = this.hud.fuel = new Fuel(this); this.game.fuelLevel = () => (this.fuel.on ? this.fuel.level : null); this.game.say = (t, s) => this.toast(t, s); this.game.onFresh = () => { this.fuel.level = Math.max(this.fuel.level, 0.5); this.toast('Here is a fresh car', 2); }; this.game.canShove = () => this.state === 'drive' && this.trial.state === 'off' && this.settings.v.online.solid;
    this.game.app = this; this.ride = new Ride(this); this.fight = new Fight(this); this.input.onHit = (k) => this.fight.swing(k); this.walker = this.game.walker = new Walker(this); this.folk = this.game.folk = new Folk(this); this.watch = this.game.watch = new Watch(this); this.rounds = this.hud.rounds = new Rounds(this); this.items = new Items(this); this.guns = this.hud.guns = new Guns(this); this.game.holding = new Holding(this); this.game.crowdSize(this.settings.v.graphics); if (!LOOKS.some((l) => l.id === this.settings.v.person)) { this.settings.v.person = LOOKS[Math.floor(Math.random() * LOOKS.length)].id; this.settings.save(); } this.walker.setLook(this.settings.v.person);
    this.wire(); this.settings.on((g, n) => this.changed(g, n)); this.perf.visible = this.settings.v.graphics.overlay; this.state = 'menu'; if (this.settings.v.graphics.detail) { await tick(0.985, 'Planting every last fern'); await this.game.world.fine.setOn(true, breathe); } if (!this.settings.v.detected) { await tick(0.99, 'Measuring your graphics'); await this.detect(true); }
    await tick(1, 'Ready'); this.toMenu(); this.last = performance.now(); this.due = this.last; requestAnimationFrame((t) => this.loop(t)); $('loading').classList.add('gone'); setTimeout(() => $('loading').remove(), 1000);
  }
  wire() {
    const I = this.input, G = this.game; I.nav = (d) => this.menus.nav(d); I.onDrag = (dx, dy) => { if (this.state === 'drive') G.rig.drag(dx, dy); }; I.onZoom = (d) => { if (this.state === 'drive') G.rig.zoom(d); };
    I.on('pause', () => { if (this.state === 'drive') this.pause(); else if (this.state === 'bench') this.stopBench(false); else this.menus.back(); }); I.on('camera', () => { if (this.vr.on) this.vr.recentre(); else { G.rig.next(); if (this.walker.on) this.toast(G.rig.first ? 'Through your own eyes' : 'Over the shoulder', 1.2); } }); I.on('reset', () => this.reset()); I.on('use', () => { const t = this.thing; if (t) t.take(); else this.walker.use(); }); I.on('weapon', () => this.nextWeapon(1)); I.onWeapon = (d) => this.nextWeapon(d); I.on('shove', () => { if (this.state === 'drive') this.ride.shove(); }); I.on('games', () => this.openGames()); I.onDigit = (k) => this.walker.gesture(k); I.onWatch = (a) => { if (a === 'left' || a === 'right') { this.watch.next(a === 'left' ? -1 : 1); return true; } if (a === 'use' || a === 'reset') { this.watch.stop(); return true; } return a === 'camera' || a === 'gearUp' || a === 'gearDown' || a === 'lights'; }; I.on('music', () => { const on = this.settings.v.audio.music > 0; if (on) this.musicWas = this.settings.v.audio.music; this.settings.set('audio', 'music', on ? 0 : this.musicWas || 50); this.toast(on ? 'Music off' : `Music on: ${this.audio.music?.name || ''}`, 1.6); }); I.on('gearUp', () => { G.input.gearUp = true; }); I.on('gearDown', () => { G.input.gearDown = true; });
    I.on('lights', () => { const H = G; if (!H.headOn) { H.lightsOn = true; H.high = false; this.toast('Headlights on'); } else if (!H.high) { H.high = true; this.toast('High beam'); } else { H.high = false; H.lightsOn = false; this.toast('Headlights off'); } });
    addEventListener('click', () => { this.audio.start(); }, { capture: true }); addEventListener('resize', () => this.resize()); document.addEventListener('fullscreenchange', () => { this.resize(); this.menus.refresh(); });
    document.addEventListener('visibilitychange', () => { if (document.hidden) { if (this.vr.on) return; if (this.state === 'drive') this.pause(); else if (this.state === 'bench') this.stopBench(false); this.audio.suspend(); } else { this.last = performance.now(); this.audio.resume(); } });
    addEventListener('keydown', (e) => { if (!this.menus.open || I.capture) return; const d = { ArrowUp: 'up', ArrowDown: 'down', ArrowLeft: 'left', ArrowRight: 'right' }[e.key]; if (!d) return; const type = document.activeElement?.type; if ((type === 'range' || type === 'text') && (d === 'left' || d === 'right')) return; e.preventDefault(); this.menus.nav(d); });
    const c = $('view'); c.addEventListener('webglcontextlost', (e) => { e.preventDefault(); this.lost = true; if (this.state === 'drive') this.pause(); this.toast('The graphics card was reset. Reload the page to go on.', 60); });
  }
  toast(text, time = 1.6) { const t = $('toast'); t.textContent = this.toastText = text; this.toastEnd = performance.now() + time * 1000; t.classList.add('show'); clearTimeout(this.toastT); this.toastT = setTimeout(() => t.classList.remove('show'), time * 1000); }
  resize() { this.game.engine.resize(false); this.hud.resize(); }
  fullscreen() { if (document.fullscreenElement) document.exitFullscreen(); else document.documentElement.requestFullscreen({ navigationUI: 'hide' }).then(() => navigator.keyboard?.lock?.(['ControlLeft', 'KeyW', 'KeyA', 'KeyS', 'KeyD', 'KeyQ']).catch(() => {})).catch(() => this.toast('Fullscreen is not allowed here')); }

  // ---------------------------------------------------------------- states
  /** Out of the car or back in it: other controls, other dials. */
  footing(on) { this.input.foot = on; if (!on) this.input.unlock(); document.body.classList.toggle('foot', on); this.touch.visible = this.state === 'drive'; if (this.state === 'drive') this.hud.footing(on); this.admin.mark(); this.net.send(true); }
  /** What the use button would take or buy, before anything else it does. */
  get thing() { const W = this.walker; return this.state === 'drive' && W.on && !W.change && !W.up && !(W.hurt > 0) && !this.ride.on && !this.ride.next && !this.watch.on && !this.rounds.playing && !this.guns.dead ? this.items.near : null; }
  nextWeapon(d) { if (this.state === 'drive' && !this.watch.on && !this.guns.dead) this.guns.next(d); }
  pickPerson(id) { this.settings.v.person = id; this.settings.save(); this.walker.setLook(id); this.admin.mark(); this.net.send(true); }
  drive(stay) { const G = this.game; this.walker.shown = null; if (!stay || this.fresh) this.walker.sit(); this.trial.stop(); this.menus.close(); this.enter('drive'); if (!stay && this.fresh) { G.repair(); this.fuel.fill(); G.toStart(); if (this.net.crowded()) G.resetToRoad(); this.fresh = false; } this.hud.welcome(); }
  startTrial(course) { this.rounds.leave(); this.watch.stop(true); this.walker.shown = null; this.walker.sit(); this.menus.close(); this.enter('drive'); this.fresh = false; this.hud.clearHints(); this.game.repair(); this.trial.begin(course); }
  enter(state) { const G = this.game; this.state = state; const on = state === 'drive'; G.showroom = false; G.frozen = !on; G.rig.snap = true; this.input.enabled = on; this.input.release(); if (!on) this.input.unlock(); this.hud.visible = on; this.touch.visible = on; this.chat.visible = on; if (!on) this.admin.close(); if (on) this.hud.resize(); this.game.demo = false; }
  /** The games button: join the round that is waiting, play the same again, or the list of games. */
  openGames() { if (this.state === 'drive') { if (this.rounds.use()) return; if (this.vr.on) { this.admin.open(); return; } this.enter('pause'); this.net.send(true); this.game.rig.snap = false; this.menus.show('games', 'drive'); } else if (this.menus.name === 'games') this.menus.back(); else if (this.state === 'menu' && this.menus.name === 'main') this.menus.show('games', 'main'); else if (this.state === 'pause' && this.menus.name === 'pause') this.menus.show('games', 'pause'); }
  pause() { this.enter('pause'); this.net.send(true); this.game.rig.snap = false; this.menus.show('pause'); }
  resume() { this.menus.close(); this.enter('drive'); }
  toMenu() { const G = this.game; this.rounds.leave(); this.watch.stop(true); this.walker.sit(); this.vr.end(); this.trial.stop(); this.enter('menu'); G.repair(); G.showroom = true; G.frozen = false; G.toLookout(); this.fresh = true; this.audio.setEngine(G.spec.id); this.menus.show('main'); }
  openSettings() { this.from = this.menus.name; this.menus.show('settingsScreen'); }
  leaveSettings() { this.menus.show(this.from || 'main'); }
  /** The measured drive. Afterwards everything goes back to how it was. */
  startBench() { this.rounds.leave(); this.watch.stop(true); this.vr.end(); this.walker.sit(); this.game.blast.clear(); this.game.phys.dry = false; this.benchFrom = this.state; this.menus.close(); this.enter('bench'); this.game.frozen = false; this.bench.begin(); this.perf.visible = true; this.toast(this.bench.label, 60); }
  stopBench(finished) { this.bench.end(); this.perf.visible = this.settings.v.graphics.overlay; this.toast('', 0); const back = this.benchFrom; this.enter(back); if (back === 'menu') { this.game.showroom = true; this.game.frozen = false; } this.menus.show(finished ? 'benchScreen' : 'settingsScreen'); }
  reset() { const G = this.game, S = this.guns; if (this.watch.on) { this.watch.stop(); return; } if (S.dead || (this.walker.on && S.drawn && (S.reloading || S.reload()))) return; if (!this.walker.on && !G.blast.stage && !this.rounds.canReset()) return; if (this.walker.on && !G.blast.stage) this.walker.fetch(); else if (G.blast.stage) G.blast.replace(); else if (G.phys.dry) this.fuel.tow(); else G.resetToRoad(); }
  pickCar(id) { const v = this.settings.v; v.car = id; this.settings.save(); this.game.selectCar(id, v.colors[id]); this.audio.setEngine(id); this.menus.garageUpdate?.(); }
  pickColor(hex) { this.settings.v.colors[this.game.spec.id] = hex; this.settings.save(); this.game.car.setColor(hex); this.game.engine.cubeFill = 6; }
  setTime(h) { this.net.choose(); this.game.setTime(h); clearTimeout(this.timeT); this.timeT = setTimeout(() => { this.settings.v.play.time = this.game.hour; this.settings.save(); }, 400); }

  // ---------------------------------------------------------------- settings
  changed(group, name) {
    const G = this.game; if (group === 'online') { this.net.configure(name); this.chat.apply(); } else if (group === 'audio') this.audio.applyVolumes(); else if (group === 'play') { if (name === 'weather' || name === 'flow') this.net.choose(); G.instant = this.state !== 'drive'; G.applyPlay(); G.jump = true; } else if (group === 'graphics') {
      this.perf.visible = this.settings.v.graphics.overlay; if (name === 'overlay' || name === 'none' || name === 'cap') return; clearTimeout(this.applyT); this.applyT = setTimeout(() => this.applyGraphics(), 60); }
  }
  async applyGraphics() {
    const G = this.game, g = this.settings.v.graphics, T = G.textures; if (this.applying) { this.again = true; return; } this.applying = true; const aniso = Math.min(g.aniso, G.engine.maxAniso);
    if (T.level !== g.textures) { this.toast('Loading textures', 30); await breathe(); await T.build(g.textures, aniso, breathe); G.world.foliage.rebake?.(); this.toast('Textures ready', 1); } T.setAnisotropy(aniso); if (g.detail && !G.world.fine.ready) { this.toast('Planting every last fern', 60); await breathe(); } await G.world.fine.setOn(g.detail, breathe); if ($('toast').textContent.startsWith('Planting')) this.toast('Extreme detail is on', 1.5); G.applyGraphics(); G.engine.dyn = 1; G.jump = true; this.applying = false; if (this.again) { this.again = false; this.applyGraphics(); }
  }
  /** Time a few frames of the real scene and pick the best preset that leaves headroom. */
  async detect(first) {
    const G = this.game, S = this.settings, E = G.engine, dyn = S.v.graphics.dynamic; const time = async (name) => { Object.assign(S.v.graphics, PRESETS[name], { preset: name }); S.v.graphics.dynamic = false; G.applyGraphics(); for (let i = 0; i < 6; i++) G.frame(1 / 60, i === 0); E.finish(); await breathe(); const t = performance.now(), n = 12; for (let i = 0; i < n; i++) { G.frame(1 / 60); if (performance.now() - t > 1400) { E.finish(); return (performance.now() - t) / (i + 1); } } E.finish(); return (performance.now() - t) / n; };
    const high = (this.measured = await time('high')); let pick = high < 5 ? 'ultra' : high < 15 ? 'high' : high < 26 ? 'medium' : 'low'; Object.assign(S.v.graphics, PRESETS[pick], { preset: pick }); S.v.graphics.dynamic = dyn; S.v.detected = true; await this.applyGraphics(); S.emit('graphics', 'preset'); S.save(); if (!first) this.toast(`${pick[0].toUpperCase()}${pick.slice(1)} suits this device`, 3);
  }

  // ---------------------------------------------------------------- the loop
  loop(now) {
    requestAnimationFrame((t) => this.loop(t)); if (this.lost || document.hidden || this.vr.on) return; const cap = this.bench.on ? 0 : this.settings.v.graphics.cap, step = cap ? 1000 / cap : 0;
    // With a cap below the display rate, skip refreshes until the next frame is due.
    if (step) { if (now < this.due - 2.5) return; this.due += step; if (this.due < now - step) this.due = now; } const ms = now - this.last; this.last = now; const dt = Math.min(ms / 1000, 0.1), t0 = performance.now(), G = this.game; this.step(dt); const cpu = performance.now() - t0; this.perf.frame(ms, cpu); if (this.bench.on) { const k = this.bench.k; if (this.bench.frame(ms)) this.stopBench(true); else if (this.bench.k !== k) this.toast(this.bench.label, 60); } this.refresh = Math.min(this.refresh || 99, Math.max(4, ms)); G.engine.adapt(ms, cap === 120 && this.refresh < 10 ? 1000 / 120 : Math.max(step, 1000 / 60), cpu);
  }
  /** The same for a headset, which calls at its own rate. `target` is ms per frame. */
  tick(now, target) { const ms = now - this.last; this.last = now; const t0 = performance.now(); this.step(Math.min(ms / 1000, 0.1)); const cpu = performance.now() - t0; this.perf.frame(ms, cpu); this.game.engine.adapt(ms, target, cpu); }
  step(dt) {
    const G = this.game, state = this.state, I = this.input, S = this.guns; I.armed = state === 'drive' && !!S.drawn && !S.dead; I.owns = this.hud.owns; I.update(dt, G); this.net.update(dt); this.rounds.update(dt);
    if (state === 'drive') { const T = this.trial; G.phys.held = T.held || this.rounds.held; G.rig.lookBack = this.input.back; this.audio.hornOn = this.input.horn; if (this.watch.on) G.events.length = 0; else { G.simulate(dt); this.walker.update(dt); this.ride.update(dt); this.fight.update(dt); this.fuel.update(dt); } this.watch.update(dt); this.folk.update(dt); S.update(dt); this.items.update(dt); const e = T.update(dt); if (e) this.lapEvent(e); } else if (state === 'bench') { G.demo = true; G.simulate(dt); this.audio.hornOn = false; } else { G.events.length = 0; if (state === 'menu') { G.input.throttle = G.input.brake = G.input.steer = 0; G.input.handbrake = 1; G.simulate(dt); this.walker.me.update(dt); } this.audio.hornOn = false; }
    this.items.draw(); G.frame(dt); if (state === 'drive') this.hud.update(dt); else if (this.menus.clockUi && this.menus.name && !this.menus.dragging) this.menus.clockUi(); G.locate(); this.audio.update(G, dt, state !== 'drive' && state !== 'bench');
  }
  lapEvent(e) {
    if (e.count) { this.hud.count(String(e.count)); this.audio.shot('beep', 0.5, 0.75); } else if (e.go) { this.hud.count('Go'); this.audio.shot('beep', 0.7, 1.5); } else if (e.gate) this.audio.shot('chime', 0.45); else if (e.done) { this.audio.shot('chime', 0.7, 0.8); e.prev = this.trial.prev; this.finished = e; setTimeout(() => { if (this.state === 'drive' && this.trial.state === 'done') { this.enter('result'); this.game.frozen = false; this.menus.show('result', e); } }, 1400); }
  }
}

const app = new App();
app.load().catch((e) => { console.error(e); const l = $('loading'); if (l) { l.querySelector('.lane').hidden = true; l.querySelector('p').replaceWith(Object.assign(document.createElement('p'), { className: 'error', textContent: `The game could not start: ${e.message || e}. It needs WebGL 2 and a connection to cdn.jsdelivr.net. Reload to try again.` })); } });
if (new URLSearchParams(location.search).has('debug')) window.app = app;
