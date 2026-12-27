// Tag and hide and seek. The server (src/index.js) starts a round, picks who is it, keeps the clock and
// says who won; this page shows it, keeps its own player inside the playing field, and reports a touch.

import * as THREE from 'three';
import { makeMaterial } from './render/shaders.js';
import { TOWN } from './world/network.js';

/** Where a round is played. The whole map is 3.5 by 3.3 km: tag gets a sixth of it, hide and seek only the town. */
export const AREAS = { tag: { x0: -1270, x1: 70, z0: -60, z1: 1240 }, seek: { x0: TOWN.x0 - 35, x1: TOWN.x1 + 35, z0: TOWN.z0 - 35, z1: TOWN.z1 + 35 } };
export const NAMES = { tag: 'Tag', seek: 'Hide and seek' };
const MID = { x: -600, z: 600 }, LEASH = 50, NEAR = 25, GONE = 29; // the middle of town; how far from the car one may walk in tag; how close the seeker has to be before a hider may move, and how far before they freeze again
const mmss = (ms) => { const s = Math.max(0, Math.ceil(ms / 1000)); return `${Math.floor(s / 60)}:${String(s % 60).padStart(2, '0')}`; };
const list = (names) => (names.length < 2 ? names.join('') : `${names.slice(0, -1).join(', ')} and ${names[names.length - 1]}`);

export class Rounds {
  constructor(app) {
    this.app = app; this.game = app.game; this.r = null; this.line = this.sub = ''; this.sent = 0; this.beep = 0; this.resetAt = -1e9; this.warned = 0; this.body = { x: 0, y: 0, z: 0, yaw: 0, hx: 1, hz: 2 }; this.box = { x: 0, z: 0, hx: 1, hz: 2, c: 1, s: 0 };
    const m = makeMaterial({ name: 'edge', side: THREE.DoubleSide, uniforms: { uEdge: { value: new THREE.Color(0.95, 0.42, 0.10) } }, fragmentPars: 'uniform vec3 uEdge;', surface: /* glsl */ `
  if (abs(vWN.y) > 0.5) discard; vec2 eP = vec2(abs(vWN.x) > 0.5 ? vWP.z : vWP.x, vWP.y); float eD = distance(vWP, cameraPosition), eK = smoothstep(150.0, 20.0, eD) * smoothstep(16.0, 3.0, abs(vWP.y - cameraPosition.y));
  if (length(fract(eP / 1.5 + vec2(0.0, uTime * 0.08)) - 0.5) > 0.36 * eK) discard; diffuseColor.rgb = uEdge * 0.4; totalEmissiveRadiance += uEdge * mix(1.6, 0.5, uNight); roughnessFactor = 1.0; metalnessFactor = 0.0;` });
    this.wall = new THREE.Mesh(new THREE.BoxGeometry(1, 1, 1), m); this.wall.frustumCulled = false; this.wall.visible = false; this.game.engine.scene.add(this.wall);
    // A red arrow over whoever is it, so that nobody needs a name tag to know.
    this.arrow = new THREE.Mesh(new THREE.ConeGeometry(0.34, 0.8, 4), makeMaterial({ name: 'it', surface: 'diffuseColor.rgb = vec3(0.75, 0.03, 0.02); totalEmissiveRadiance += vec3(0.9, 0.05, 0.03) * mix(1.0, 0.45, uNight); roughnessFactor = 0.6; metalnessFactor = 0.0;' })); this.arrow.rotation.x = Math.PI; this.arrow.visible = false; this.game.engine.scene.add(this.arrow);
    const R = (this.room = app.net.room); R.onRound = (g, why) => this.hear(g, why); if (R.round) this.hear(R.round);
  }
  // ---------------------------------------------------------------- what is going on
  get now() { const t = this.room.time; return t === null ? 0 : t * 1000; }
  get id() { return this.room.me; }
  get mine() { return this.r?.who[this.id] || null; }
  get kind() { return this.r?.kind || null; }
  /** The round itself, from the head start to the end. */
  get live() { return !!this.r && (this.r.phase === 'hide' || this.r.phase === 'run'); }
  get playing() { const m = this.mine; return this.live && !!m && !m.out; }
  get it() { return this.playing && this.r.it === this.id; }
  /** It has to wait while the others get away. */
  get held() { return (this.it && this.r.phase === 'hide') || this.frozen; }
  /** Hidden, and the seeker is nowhere near: no moving. */
  get frozen() { return this.playing && this.r.kind === 'seek' && !this.it && this.r.phase === 'run' && !this.close; }
  get blind() { return this.it && this.r.phase === 'hide' && this.r.kind === 'seek'; }
  get noExit() { return this.playing && this.r.kind === 'seek'; }
  get leash() { return this.playing && this.r.kind === 'tag' ? LEASH : 0; }
  get area() { return this.live && this.mine ? AREAS[this.r.kind] : null; }
  name(id) { return id === this.id ? 'You' : this.r?.who[id]?.n || 'Someone'; }
  left() { return Object.entries(this.r.who).filter(([id, p]) => id !== this.r.it && !p.out); }
  /** May I not see where this player is? */
  hides(g) { const r = this.r, p = r?.who[g.id]; return this.playing && r.kind === 'seek' && !!p && !p.out && !this.app.watch?.on; }
  /** Free to join? */
  get open() { return this.r?.phase === 'lobby' && !this.mine; }

  // ---------------------------------------------------------------- what one can do
  start(kind) {
    const A = this.app, N = A.net; if (!N.on || !N.linked) { A.toast(N.on ? 'Not connected yet' : 'Multiplayer is turned off in Settings, Online', 3); return; } if (this.r && this.r.phase !== 'over') { if (this.open) this.join(); return; }
    if (!N.people.some((g) => g.state)) { A.toast(`${NAMES[kind]} needs at least one more player on the road`, 3.5); return; } this.ready(); N.send(true); this.room.game({ game: 'start', kind });
  }
  join() { if (!this.open) return; this.ready(); this.app.net.send(true); this.room.game({ game: 'join' }); }
  leave() { if (this.mine && this.r.phase !== 'over') this.room.game({ game: 'leave' }); }
  /** On the road, out of menus and timed runs. */
  ready() { const A = this.app; if (A.state === 'menu') A.drive(); else if (A.state !== 'drive') A.resume(); if (A.trial.state !== 'off') A.trial.stop(); A.watch?.stop(); }
  /** The games button: join, or play the same again. True when that was it. */
  use() { if (this.open) { this.join(); return true; } if (this.r?.phase === 'over' && this.mine && this.now > this.r.since + 1500) { this.start(this.r.kind); return true; } return false; }
  get prompt() { if (this.open) return `Join ${NAMES[this.r.kind].toLowerCase()}`; return this.r?.phase === 'over' && this.mine ? 'Play again' : ''; }
  /** Putting the car back on the road is no way to escape. */
  canReset() { if (!this.playing) return true; if (this.frozen) { this.app.toast('You are frozen until the seeker comes close', 1.6); return false; } const wait = 12 - (performance.now() - this.resetAt) / 1000; if (wait > 0) { this.app.toast(`You can do that again in ${Math.ceil(wait)} s`, 1.6); return false; } this.resetAt = performance.now(); return true; }

  // ---------------------------------------------------------------- news from the server
  hear(g, why) {
    const A = this.app, old = this.r, was = old && g && old.no === g.no ? old : null; this.r = g; if (!g) { if (old) this.finish(); if (why === 'few') A.toast('Nobody else joined, so the round is off', 3); this.news(); return; }
    const me = this.mine, name = NAMES[g.kind]; if (!was && g.phase === 'lobby' && !me && A.state === 'drive') { A.toast(`${g.by} wants to play ${name.toLowerCase()}. ${A.input.name('games')} to join`, 5); A.audio.shot('chime', 0.4); }
    if (me && g.phase === 'hide' && was?.phase !== 'hide') this.begin(); if (me && g.phase === 'run' && was?.phase === 'hide') { if (A.state === 'drive') A.hud.count('Go'); A.audio.shot('beep', 0.7, 1.5); }
    if (was && was.it !== g.it && g.kind === 'tag' && this.live && g.it) { if (g.it === this.id) { A.audio.shot('beep', 0.6, 0.6); A.toast(`${was.it ? `${was.who[was.it]?.n || 'Someone'} got you. ` : ''}You are it!`, 3); } else if (me) { A.toast(`${g.who[g.it]?.n || 'Someone'} is it`, 2.5); if (was.it === this.id) A.audio.shot('chime', 0.5); } }
    if (was && g.kind === 'seek') for (const [id, p] of Object.entries(g.who)) if (p.out && was.who[id] && !was.who[id].out) { if (id === this.id) { A.toast('You were found. Now you can watch the others', 4); A.audio.shot('beep', 0.6, 0.6); if (g.phase === 'run') this.sitOut(); } else if (me) { A.toast(`${p.n} was found`, 2.5); A.audio.shot('chime', 0.4); } }
    if (g.phase === 'over' && was?.phase !== 'over') { if (me) { A.audio.shot('chime', 0.7, 0.8); this.finish(); } } this.news();
  }
  news() { this.app.menus?.refresh(); this.app.admin?.mark(); this.app.touch.visible = this.app.state === 'drive'; }
  /** Everyone starts in town, spread out in a ring; whoever is it stands in the middle. */
  begin() {
    const A = this.app, G = this.game, r = this.r; this.ready(); A.walker.sit(); G.mend(); A.fuel.fill(); if (A.admin.isOpen) A.admin.close(); const ids = Object.keys(r.who).filter((id) => id !== r.it).sort(), i = ids.indexOf(this.id), a = ((i + 0.35) / Math.max(1, ids.length)) * Math.PI * 2, d = i < 0 ? 0 : r.kind === 'tag' ? 150 : 90, x = MID.x + Math.sin(a) * d * 1.35, z = MID.z + Math.cos(a) * d; G.phys.place(x, z, i < 0 ? Math.PI / 2 : a, 14); A.net.crowded(); G.resetToRoad(); G.rig.snap = true; this.resetAt = -1e9; A.hud.clearHints(); this.beep = 0;
    A.toast(r.kind === 'tag' ? (r.it === this.id ? 'You are it! Touch somebody, with your car or on foot' : 'Get away! You can leave your car, but stay within 50 m of it') : r.it === this.id ? 'You are looking for the others. Drive right up to a car to find it' : 'Hide somewhere in town! When the time is up you freeze, and can only move while the seeker is within 25 m', 6);
  }
  sitOut() { const A = this.app; if (A.state !== 'drive') return; A.watch.start(null, false); }
  finish() { const A = this.app; if (A.watch?.on && !A.watch.free) A.watch.stop(); }

  // ---------------------------------------------------------------- every frame
  update(dt) {
    const A = this.app, G = this.game, r = this.r, W = this.wall, cam = G.engine.camera.position, a = this.area; G.phys.held = G.phys.held || this.held; const net = A.net; if (this.live && r.kind === 'seek' && !this.it) { const s = net.guests.get(r.it), c = G.carState, d = s?.body.on ? Math.hypot(s.body.x - c.x, s.body.z - c.z) : 1e9, was = this.close; this.close = d < (was ? GONE : NEAR); if (this.close && !was && this.playing && r.phase === 'run') { A.toast('The seeker is close. You can move!', 2); A.audio.shot('beep', 0.5, 1.2); } } else this.close = false; for (const g of net.guests.values()) { const it = this.live && r.it === g.id ? '#ff3b30' : null; g.body.mark = g.foot.mark = it; } const w = this.live && r.kind === 'tag' && r.it !== this.id ? net.shown.find((g) => g.id === r.it) : null; this.arrow.visible = !!w; if (w) { const b = w.walking ? w.foot : w.body; this.arrow.position.set(b.x, b.y + b.tall + 1.15 + Math.sin(this.game.time * 3) * 0.1, b.z); this.arrow.rotation.y = this.game.time * 1.6; }
    if (a) { if (W.for !== r.kind) { W.for = r.kind; W.position.set((a.x0 + a.x1) / 2, 60, (a.z0 + a.z1) / 2); W.scale.set(a.x1 - a.x0, 400, a.z1 - a.z0); } W.visible = Math.min(cam.x - a.x0, a.x1 - cam.x, cam.z - a.z0, a.z1 - cam.z) < 160; if (this.playing && A.state === 'drive') this.fence(a, dt); } else W.visible = false;
    if (this.playing && this.live && this.app.state === 'drive') { if (this.it && r.phase === 'run') this.touch(); const s = Math.ceil((r.at - this.now) / 1000); if (r.phase === 'hide' && s !== this.beep && s > 0 && s <= 3) { this.beep = s; A.hud.count(String(s)); A.audio.shot('beep', 0.5, 0.75); } if (r.phase === 'run' && s === 30 && this.beep !== 30) { this.beep = 30; A.toast('30 seconds left', 2); } } this.say();
  }
  /** The edge of the playing field: a strong wind back in for a car, a wall for a walker. */
  fence(a, dt) {
    const p = this.game.phys, W = this.app.walker, k = Math.exp(-11 * dt); let out = false; const side = (v, lo, hi) => (v < lo ? lo - v : v > hi ? hi - v : 0), dx = side(p.x, a.x0 + 3, a.x1 - 3), dz = side(p.z, a.z0 + 3, a.z1 - 3); if (dx) { if (p.vx * dx < 0) p.vx *= k; p.vx += Math.sign(dx) * 9 * dt; out = true; } if (dz) { if (p.vz * dz < 0) p.vz *= k; p.vz += Math.sign(dz) * 9 * dt; out = true; } if (Math.abs(dx) > 40 || Math.abs(dz) > 40) { p.place(p.x + dx, p.z + dz, p.yaw, p.y + 3); this.game.resetToRoad(); }
    if (W.on && !W.change) { const ex = side(W.x, a.x0 + 1, a.x1 - 1), ez = side(W.z, a.z0 + 1, a.z1 - 1); if (ex || ez) { W.x += ex; W.z += ez; out = true; } } if (out && performance.now() - this.warned > 3500) { this.warned = performance.now(); this.app.toast('That is the edge of the playing field', 2); }
  }
  /** Is somebody within reach? A car reaches half a metre, an arm a little further; seekers find a car they pull up to. */
  touch() {
    const A = this.app, G = this.game, r = this.r, now = performance.now(); if (now - this.sent < 350) return; const w = A.walker, on = w.on && !w.change, c = G.carState, S = G.spec, me = on ? w : c, hx = on ? 0.3 : S.width / 2, hz = on ? 0.3 : S.length / 2, fx = Math.sin(me.yaw), fz = Math.cos(me.yaw), B = this.box, col = G.world.colliders;
    for (const g of A.net.shown) { const p = r.who[g.id]; if (!p || p.out || (r.back === g.id && this.now < r.free) || now - g.heard > 2500) continue; const b = g.walking ? g.foot : g.body, more = r.kind === 'seek' ? 2 : on || g.walking ? 0.8 : 0.5; if (Math.abs(b.y - me.y) > 3.5 || Math.hypot(b.x - me.x, b.z - me.z) > 12) continue; B.x = b.x; B.z = b.z; B.c = Math.cos(b.yaw); B.s = Math.sin(b.yaw); B.hx = (g.walking ? 0.3 : b.wide) + more; B.hz = (g.walking ? 0.3 : b.len / 2) + more; if (!col.boxTest(me.x, me.z, fx, fz, hx, hz, B)) continue; this.sent = now; this.room.game({ game: 'touch', id: g.id }); return; }
  }
  /** Two short lines for the top of the screen, the headset's board and the menu. */
  say() {
    const r = this.r; let a = '', b = ''; if (r) {
      const me = this.mine, t = mmss(r.at - this.now), n = Object.keys(r.who).length; if (r.phase === 'lobby') { a = `${NAMES[r.kind]} starts in ${t}`; b = me ? `${n} playing${n < 2 ? ', waiting for one more' : ''}` : `${list(Object.values(r.who).map((p) => p.n))} ${n > 1 ? 'are' : 'is'} in`; } else if (r.phase === 'over') { a = r.win.length ? `${list(r.win.map((id) => this.name(id)))} ${r.win.length > 1 || r.win[0] === this.id ? 'win' : 'wins'}` : 'Round over'; b = this.score(r); } else if (r.kind === 'tag') { a = this.it ? 'You’re it!' : `${this.name(r.it)} is it`; b = r.phase === 'hide' ? `Head start ${t}` : `${t}${me ? `, you were it for ${mmss(me.s + (this.it ? Math.max(0, this.now - r.since) : 0))}` : ''}`; } else { const k = this.left().length; a = this.blind ? 'No peeking!' : this.it ? `${k} still hidden` : me && !me.out ? (r.phase === 'hide' ? 'Hide!' : this.frozen ? 'Frozen' : 'You can move!') : `${this.name(r.it)} is seeking`; b = this.blind ? `You start looking in ${t}` : r.phase === 'hide' ? t : `${t}${this.it ? '' : `, ${k} still hidden`}`; }
    } this.line = a; this.sub = b; const H = this.app.hud; H.roundText = a ? `${a}  ${b}` : ''; if (this.el === undefined) { this.el = document.getElementById('round'); this.eyes = document.getElementById('blind'); } const key = `${a}|${b}`; if (key !== this.key) { this.key = key; this.el.hidden = !a; this.el.children[0].textContent = a; this.el.children[1].textContent = b; } const it = this.it; if (it !== this.wasIt) { this.wasIt = it; this.el.classList.toggle('it', it); } const dark = this.blind && this.app.state === 'drive'; if (this.eyes.hidden === dark) this.eyes.hidden = !dark;
  }
  score(r) { const all = Object.entries(r.who); if (r.kind === 'tag') return all.sort((p, q) => p[1].s - q[1].s).slice(0, 5).map(([id, p]) => `${id === this.id ? 'You' : p.n} ${mmss(p.s)}`).join(', '); const f = all.filter(([, p]) => p.out).length; return `${this.name(r.it)} found ${f} of ${all.length - 1}`; }
}
