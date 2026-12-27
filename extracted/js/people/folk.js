// The people of Harrow: behind the counters, at the tables, at home, and out on the pavements.
// Who lives where, and where each walk stands at this second, follows from the map and the shared
// clock, so everybody sees the same people. Only small things are my own page's: a look, a word, a step aside.

import * as THREE from 'three';
import { LOOKS, Person } from './crowd.js';
import { BLOCKS, LAKE_LEVEL, TOWN } from '../world/network.js';
import { clamp, damp, hash2, lerp, wrapAngle } from '../util.js';

const HALLO = {
  hardware: ['Morning. Screws are on the left, paint is at the back.', 'That shelf? Holds sixty kilos. I tested it myself.', 'You break it on the ridge, I have the part for it.'],
  cafe: ['Welcome to the Copper Kettle. Sit wherever you like.', 'The kettle never stops here.', 'Cake is fresh. The last one went in minutes.'],
  books: ['Take your time. Books do not mind waiting.', 'Try the shelf by the window. Local maps.', 'Everyone asks for the one about the lake.'],
  diner: ['Grab a seat, coffee is on its way.', 'Fish came in this morning.', 'Truckers love the corner table.'],
  pharmacy: ['Good day. Can I help you find something?', 'Motion sickness? Second shelf. Ridge Road does that.', 'Drink some water. It is a long drive.'],
  florist: ['Hello. The tulips opened today.', 'Those smell even better after rain.', 'Flowers fix most things. Not bumpers.'],
  bank: ['Welcome. Next, please.', 'We close when the clock says so.', 'Careful at the door, it is heavy.'],
  guns: ['Welcome to Harrow Arms. Look first, then touch.', 'Everything on the wall is for sale.', 'Keep it pointed at the floor in here.', 'Need rounds? They are on the table.', 'Mine is under the counter. Just so you know.'],
  theater: ['Tonight at eight. Two seats left.', 'The balcony has the best view.', 'No engines during the show, please.'],
  laundry: ['Mud? We can get that out.', 'Machine four rattles. It still works.', 'Come back in forty minutes.'],
  barber: ['Take a seat, you are next.', 'Just a trim, or something brave?', 'I hear everything in this chair.'],
  cycles: ['Two wheels are plenty, you know.', 'I can true that wheel by noon.', 'The lake road is lovely by bike.'],
  post: ['Letters on the left, parcels on the right.', 'That one goes over the bridge.', 'Post leaves at five.'],
  dental: ['Do you have an appointment?', 'Please, sit down. It will not hurt.', 'You floss, right?'],
  bakery: ['Bread is still warm.', 'The rye is best today.', 'Mind the flour.'],
  grocer: ['Apples are from up the valley.', 'Need a bag?', 'Milk is at the back, as always.'],
  clothes: ['That jacket would suit you.', 'Changing room is at the back.', 'Wool. It gets cold up on the ridge.'],
  restaurant: ['A table for one?', 'The soup is good tonight.', 'We cook with lake water. Joking.'],
  radio: ['If it hums, I can fix it.', 'That one still picks up the coast.', 'Your car radio? Bring it in.'],
  gas: ['Pump is open. Pull up and stop.', 'Check your oil while you are here.', 'Snacks are by the door.'],
  hall: ['Welcome to the Town Hall.', 'The archive goes back to 1874.', 'Please keep your voice down.'],
  living: ['Oh, hello. Come in, the door was open.', 'Make yourself at home.', 'Did you park on my hedge?', 'Dinner is nearly ready.'],
  any: ['Good day.', 'Can I help you?', 'Have a look around.'],
  guest: ['I come here every day.', 'Lovely place, this.', 'Just waiting for someone.', 'Is that your car outside?', 'I think it will rain later.'],
  street: ['Nice day for a walk.', 'Lovely car. Is it yours?', 'The lake is that way.', 'Slow down on the bends, will you.', 'Somebody jumped the kerb here yesterday.', 'Have you been up to the lookout?', 'You are new here, right?', 'Excuse me, I am late.'],
  jump: ['Hey!', 'Watch out!', 'Easy!', 'Look where you are going!'],
};
const NAMES = { m: ['Owen', 'Marcus', 'Theo', 'Isaac', 'Peter', 'Caleb', 'Hugo', 'Samir', 'Walter', 'Jonas', 'Elliot', 'Ravi'], f: ['Clara', 'Maya', 'Ruth', 'Ines', 'Hannah', 'Leila', 'Grace', 'Nora', 'Sofia', 'June', 'Alice', 'Tess'] };
const KEEPER = { cafe: 'rosa', bakery: 'rosa', diner: 'rosa', restaurant: 'victor', clothes: 'nina', radio: 'mike', hardware: 'mike', bank: 'daniel', theater: 'claire', pharmacy: 'claire', cycles: 'leo', books: 'victor', barber: 'frank', hall: 'daniel', grocer: 'emma', gas: 'leo', guns: 'frank', florist: 'zoe', dental: 'nina', post: 'ben', laundry: 'amira' };

/** A walk round a block, a metre per step, that keeps clear of posts, benches and walls. */
function round(b, world) {
  const pts = [], C = 5, side = (x0, z0, x1, z1) => { const l = Math.hypot(x1 - x0, z1 - z0), n = Math.round(l); for (let i = 0; i < n; i++) pts.push([lerp(x0, x1, i / n), lerp(z0, z1, i / n), (z1 - z0) / l, -(x1 - x0) / l]); }, corner = (x, z, a0) => { for (let i = 0; i < 7; i++) { const a = a0 + (i / 7) * Math.PI * 0.5; pts.push([x + Math.cos(a) * C, z + Math.sin(a) * C, -Math.cos(a), -Math.sin(a)]); } };
  side(b.x0 + C, b.z0, b.x1 - C, b.z0); corner(b.x1 - C, b.z0 + C, -Math.PI / 2); side(b.x1, b.z0 + C, b.x1, b.z1 - C); corner(b.x1 - C, b.z1 - C, 0); side(b.x1 - C, b.z1, b.x0 + C, b.z1); corner(b.x0 + C, b.z1 - C, Math.PI / 2); side(b.x0, b.z1 - C, b.x0, b.z0 + C); corner(b.x0 + C, b.z0 + C, Math.PI);
  const mx = (b.x0 + b.x1) / 2, mz = (b.z0 + b.z1) / 2, n = pts.length, off = new Float32Array(n), p = { x: 0, y: TOWN.y + TOWN.kerb, z: 0 }, tries = [2.0, 2.4, 1.6, 2.8, 1.25, 3.2, 3.7, 0.9]; let last = 2.0;
  for (const q of pts) if ((mx - q[0]) * q[2] + (mz - q[1]) * q[3] < 0) { q[2] = -q[2]; q[3] = -q[3]; } // the third and fourth point into the block
  const free = (q, d) => { p.x = q[0] + q[2] * d; p.z = q[1] + q[3] * d; const x = p.x, z = p.z; if (world.colliders.walk(p, 0.42, 0.3, 1.8) && Math.hypot(p.x - x, p.z - z) > 0.02) return false; p.x = x; p.z = z; return !(world.interiors?.push(p, 0.42) && Math.hypot(p.x - x, p.z - z) > 0.02); };
  for (let i = 0; i < n; i++) { let best = last, cost = 1e9; for (const d of tries) { const c = Math.abs(d - last) * 0.8 + Math.abs(d - 2) * 0.5; if (c < cost && free(pts[i], d) && free(pts[(i + 1) % n], d)) { cost = c; best = d; } } off[i] = last = best; }
  for (let k = 0; k < 3; k++) { const s = off.slice(); for (let i = 0; i < n; i++) off[i] = (s[(i + n - 1) % n] + s[i] * 2 + s[(i + 1) % n]) / 4; } const x = new Float32Array(n + 1), z = new Float32Array(n + 1), at = new Float32Array(n + 1); for (let i = 0; i <= n; i++) { const q = pts[i % n]; x[i] = q[0] + q[2] * off[i % n]; z[i] = q[1] + q[3] * off[i % n]; at[i] = i ? at[i - 1] + Math.hypot(x[i] - x[i - 1], z[i] - z[i - 1]) : 0; } return { x, z, at, n, length: at[n] };
}
function along(R, s, o) { s = ((s % R.length) + R.length) % R.length; let i = Math.min(R.n - 1, Math.floor((s / R.length) * R.n)); while (i > 0 && R.at[i] > s) i--; while (i < R.n - 1 && R.at[i + 1] < s) i++; const k = clamp((s - R.at[i]) / (R.at[i + 1] - R.at[i] || 1), 0, 1); o.x = lerp(R.x[i], R.x[i + 1], k); o.z = lerp(R.z[i], R.z[i + 1], k); o.yaw = Math.atan2(R.x[i + 1] - R.x[i], R.z[i + 1] - R.z[i]); return o; }

const HIT = ['Ow!', 'What is wrong with you?', 'You want some?', 'Stop that!', 'That hurt!'];
const FOE = ['Wrong person!', 'You picked the wrong town!', 'Drop it!', 'Not today!', 'Get away from here!'], THIEF = ['Hey! That is mine!', 'Put that back!', 'Thief!'];
const FEAR = ['Please do not shoot!', 'Easy! Easy!', 'I do not want any trouble!', 'Okay, okay! Hands are up!'], RUN = ['Run!', 'They have a gun!', 'Somebody call for help!', 'Get down!'], ROB = ['Take it! Take it!', 'Here, take it all!', 'Just take it and go!'], EMPTY = ['That is all there was!', 'The till is empty, I swear!'];
const FOES = 4, LEASH = 18, LOSE = 45, GIVEUP = 25000, HEAR = 45, FRESH = 1000; // foes at once; metres from their place; metres and ms until they give up; metres a shot is heard; ms another page's word counts
const pick = (L) => L[Math.floor(Math.random() * L.length)], num = (v, lo, hi) => typeof v === 'number' && Number.isFinite(v) && v >= lo && v <= hi, r2 = (v) => Math.round(v * 100) / 100;
/** What somebody carries: the same on every page. */
function carries(f) { if (f.kind === 'spot') { if (f.place.type === 'guns' && f.keeper) return 4; if (f.place.kind !== 'house') return 0; } if (hash2(f.k, 991) >= (f.kind === 'walk' ? 0.16 : 0.30)) return 0; const h = hash2(f.k, 992); return h < 0.66 ? 2 : h < 0.77 ? 3 : h < 0.88 ? 4 : 1; }
const OUCH = ['Watch where you are going!', 'Are you serious?!', 'My back...', 'Who gave you a licence?', 'I am fine. I think.'];

export class Folk {
  constructor(app) {
    this.app = app; this.game = app.game; this.all = []; this.active = []; this.t = 0; this.near = null; this.max = 30; this.q = { x: 0, z: 0, yaw: 0 }; this.g = { y: 0 }; this.v = new THREE.Vector3(); this.pool = []; this.lastPlace = null; const W = this.game.world, places = W.interiors?.places || [];
    for (const P of places) { const used = new Set(); let n = 0; P.spots.forEach((s, j) => { const h = hash2(P.id * 31 + 7, j * 17 + 3), keeper = s.pose === 'counter'; if (!keeper && h > (P.kind === 'house' ? 0.62 : 0.68)) return; if (!keeper && n >= (P.kind === 'house' ? 2 : P.kind === 'shop' ? 4 : 7)) return; let look = keeper && KEEPER[P.type] ? LOOKS.findIndex((l) => l.id === KEEPER[P.type]) : Math.floor(hash2(P.id * 13 + 1, j * 29 + 11) * 11.99); for (let k = 0; k < 12 && used.has(look); k++) look = (look + 5) % 12; if (!keeper) for (let k = 0; k < 12 && (used.has(look) || LOOKS[look].id === 'rosa' || LOOKS[look].id === 'mike'); k++) look = (look + 1) % 12; used.add(look); n++; this.all.push({ kind: 'spot', place: P, spot: s, look, keeper, x: s.x, y: s.y, z: s.z, yaw: s.yaw, name: this.named(look, P.id * 7 + j), seed: h, person: null, said: 0, lag: 0 }); }); }
    this.walks = BLOCKS.filter((b) => 'ABCD'.includes(b.id) && b.id.length === 1).map((b) => round(b, W)); this.walks.forEach((R, k) => { const n = Math.round(R.length / 34); for (let i = 0; i < n; i++) { const h = hash2(k * 91 + 5, i * 13 + 2), look = Math.floor(hash2(k * 7 + 3, i * 41 + 9) * 11.99), dir = i % 2 ? 1 : -1; this.all.push({ kind: 'walk', R, s0: (i + h * 0.7) * (R.length / n), dir, pace: lerp(0.85, 1.42, hash2(i, k + 77)), look: LOOKS[look].id === 'rosa' ? 0 : look, x: 0, y: 0, z: 0, yaw: 0, order: (i * 7 + k * 3) % 10, name: this.named(look, k * 50 + i), seed: h, person: null, said: 0, lag: 0, px: 0, pz: 0 }); } });
    this.all.forEach((f, k) => { f.k = k; f.armed = f.carry = carries(f); f.hp = 100; f.dead = 0; this.calmed(f); }); this.robbed = new Map(); this.aimF = null; this.aimT = this.aimC = 0; this.aimSee = false;
    const root = document.getElementById('hud'); this.tags = Array.from({ length: 4 }, () => { const e = document.createElement('div'), p = document.createElement('p'), n = document.createElement('span'); e.className = 'tag folk'; e.hidden = true; e.append(p, n); root.append(e); return { e, p, n, line: '', name: '' }; });
  }
  named(look, k) { const L = NAMES[LOOKS[look].sex]; return L[Math.floor(hash2(k, look + 5) * L.length)]; }
  get clock() { return (this.game.clock?.() ?? Date.now()) / 1000; }
  /** Which of them are close enough to be there at all. */
  choose(at, cam) {
    const night = this.game.env.night > 0.5, rain = this.game.env.rain > 0.3, out = night ? 3 : rain ? 5 : 10, L = []; for (const f of this.all) { if (f.dead && !f.person && !this.risen(f)) continue; if (f.kind === 'walk') { if (f.order >= out && !(f.person && (f.foe || f.dead || f.theirs || f.back))) { this.free(f); continue; } if (!f.person) { if (f.lag) f.lag -= clamp(f.lag, -0.6, 0.6); this.stand(f); } } f.d = Math.min(Math.hypot(f.x - at.x, f.z - at.z), Math.hypot(f.x - cam.x, f.z - cam.z)); if (f.d < (f.kind === 'spot' && !f.foe && !f.out ? this.rooms : Math.max(this.game.crowd.far, f.foe ? LOSE + 3 : 0))) L.push(f); else this.free(f); }
    L.sort((a, b) => a.d - b.d - (a.foe ? 99 : 0) + (b.foe ? 99 : 0)); for (const f of L.splice(this.max)) this.free(f); for (const f of L) if (!f.person) this.wake(f); this.active = L;
  }
  get rooms() { return this.game.world.interiors?.range ?? 36; }
  /** Nothing on their mind. */
  calmed(f) { f.foe = 0; f.theirs = f.trail = null; f.flee = f.scare = f.ready = f.fear = f.rollT = f.seenT = f.seeT = f.shotT = f.stuck = f.side = f.sideT = f.outT = f.mad = 0; f.sees = f.back = f.out = false; }
  free(f) { if (f.person) { const P = f.person; P.gun = null; P.scared = false; P.fall = null; if (f.kind === 'spot') { f.x = f.spot.x; f.y = f.spot.y; f.z = f.spot.z; } else f.px = f.pz = 0; this.calmed(f); if (!f.dead) f.hp = 100; this.pool.push(P); f.person = null; } }
  wake(f) { const P = (f.person = this.pool.pop() || new Person(this.game.crowd, f.look)); P.look = f.look; P.acts.length = 0; P.speed = 0; P.moves = f.kind === 'walk' ? 1 : 0; P.head = P.headWant = 0; P.idleT = f.seed * 40; P.phase = f.seed; P.tilt = 0; P.fall = P.board = P.strike = P.flinch = P.climb = P.track = null; P.gun = null; P.scared = false; this.calmed(f); P.airborne = false; P.air = 0; P.mine = false; P.noHead = false; P.seat = null; P.ik = null; P.indoor = f.kind === 'spot' ? 1 : 0; P.base = 'idle'; f.next = 1 + f.seed * 5; f.v = f.pace || 0; const s = f.spot; if (s) { P.base = s.pose === 'sit' ? 'sit' : s.pose === 'table' ? 'table' : f.seed < 0.4 ? 'idle' : f.seed < 0.7 ? 'breathe' : 'look'; P.x = s.x; P.y = s.y + (s.pose === 'sit' || s.pose === 'table' ? (s.seat || 0.45) - 0.47 : 0); P.z = s.z; P.yaw = s.yaw; } }
  /** Where a walk has got to by now. */
  stand(f) { const o = along(f.R, f.s0 + f.dir * (f.pace * this.clock % f.R.length) - f.dir * f.lag, this.q); f.x = o.x + f.px; f.z = o.z + f.pz; f.wayYaw = f.dir > 0 ? o.yaw : wrapAngle(o.yaw + Math.PI); f.y = TOWN.y + TOWN.kerb; }

  update(dt) {
    const G = this.game, A = this.app, w = A.walker, at = w.at, cam = G.engine.camera.position, now = performance.now(); if ((this.t -= dt) <= 0) { this.t = 0.3; this.choose(at, cam); } let near = null, best = 2.4; const cars = this.cars(at); this.menace(dt, now);
    for (const f of this.active) {
      const P = f.person; if (!P) continue; f.next -= dt; const busy = now < Math.max(f.until || 0, f.scare), dx = at.x - f.x, dz = at.z - f.z, gap = Math.hypot(dx, dz), close = w.on && Math.abs(at.y - f.y) < 1.6; f.gap = close ? gap : 99;
      if (f.dead) { this.lying(f, P, dt); continue; } P.scared = !f.foe && !f.theirs && now < f.scare; if (P.fall) { this.lie(f, P, dt); continue; }
      if (f.foe) { if (!this.struck(f, P, cars)) this.hunt(f, P, dt, now); continue; } if (f.theirs) { this.follow(f, P, dt, now); continue; } if (now < f.ready) this.hold(f, P, 0, P.yaw, -0.6); else if (P.gun) P.gun = null; if (f.back) { this.home(f, P, dt); continue; } if (f.mad) this.brawl(f, P, dt); if (f.kind === 'spot' && busy && f.mad > now && close) P.yaw = wrapAngle(P.yaw + clamp(wrapAngle(Math.atan2(dx, dz) - P.yaw), -6 * dt, 6 * dt)); else if (f.kind === 'spot' && P.yaw !== f.spot.yaw && P.base !== 'sit' && P.base !== 'table') P.yaw = wrapAngle(P.yaw + clamp(wrapAngle(f.spot.yaw - P.yaw), -3 * dt, 3 * dt)); if (f.kind === 'walk' && this.struck(f, P, cars)) continue; if (f.kind === 'walk') this.stroll(f, P, dt, busy, close, dx, dz, gap, cars); else { this.pastime(f, P, busy); if (close && gap < 0.62 && P.base !== 'sit' && P.base !== 'table') { const k = (0.62 - gap) / (gap || 1); w.x += dx * k; w.z += dz * k; } }
      const see = close && gap < (busy ? 6 : 3.4) ? wrapAngle(Math.atan2(dx, dz) - P.yaw) : 0; P.headWant = Math.abs(see) < 1.9 ? clamp(see, -1.15, 1.15) : 0; if (close && gap < best && !w.change && now >= f.scare && now >= f.flee) { const to = Math.abs(wrapAngle(Math.atan2(-dx, -dz) - (A.vr.on ? A.vr.facing : G.rig.first ? G.rig.fy : w.yaw))); if (to < 1.5) { best = gap; near = f; } } P.update(P.dist > 45 && !(this.odd ^= 1) ? 0 : dt);
    }
    this.near = near; const place = w.on ? w.place : null; if (place !== this.lastPlace) { this.lastPlace = place; if (place) this.greetT = 0.9; } if (place && this.greetT > 0 && (this.greetT -= dt) <= 0) { const free = (f) => f.place === place && !f.foe && !f.dead && !f.theirs && now >= f.scare, k = this.active.find((f) => free(f) && f.keeper) || this.active.find(free); if (k && now - (k.met || -1e9) > 90000) { k.met = now; this.talk(k, true); } }
  }
  /** Cars that move, and might come too close to somebody on the pavement. */
  cars(at) { const L = (this._c ||= []); L.length = 0; const G = this.game, p = G.phys; if (!this.app.walker.on && !G.showroom && p.speed > 2) L.push({ x: p.x, z: p.z, vx: p.vx, vz: p.vz, yaw: p.yaw, hx: G.spec.width / 2, hz: G.spec.length / 2 }); for (const c of G.traffic.guests) if (Math.hypot(c.cvx, c.cvz) > 2) L.push({ x: c.x, z: c.z, vx: c.cvx, vz: c.cvz, yaw: c.yaw, hx: c.wide, hz: c.len / 2 }); for (const c of G.traffic.cars) if (c.on && c.crash > 0 && Math.hypot(c.cvx, c.cvz) > 2 && Math.hypot(c.x - at.x, c.z - at.z) < 90) L.push({ x: c.x, z: c.z, vx: c.cvx, vz: c.cvz, yaw: c.yaw, hx: c.wide, hz: c.len / 2 }); return L; }
  /** Punched or kicked. */
  struckBy(f, power, dx, dz, fell) {
    const P = f.person, now = performance.now(), sat = P.base === 'sit' || P.base === 'table'; f.sore = Math.max(0, (f.sore || 0) - (now - (f.soreT || now)) / 2200) + power; f.soreT = now; f.fist = now; this.app.guns?.wound?.(f, power * 8, dx, dz, 0); if (f.dead || f.person !== P) return; if (f.armed) this.provoke(f, 'hit'); if (f.sore >= 3 && !sat) { f.sore = 0; f.mad = 0; if (!P.fall) fell(); return; } if (P.fall) return; P.flinch = { t: 0, x: dx, z: dz, s: clamp(power, 0.5, 2) }; P.act(null); if (now > (f.lineT || 0) - 600) this.say(f, HIT[Math.floor(Math.random() * HIT.length)], 1600); f.until = now + 5000; if (f.seed > 0.4 && !sat && !f.foe && !f.theirs) { f.mad = now + 7000; f.swing = 0.7; }
  }
  /** Some hit back. */
  brawl(f, P, dt) { if (!(performance.now() < f.mad)) return; const w = this.app.walker; if ((f.swing -= dt) > 0 || f.gap > 1.5 || w.hurt > 0) return; f.swing = 0.9 + Math.random() * 0.7; const k = Math.random() < 0.25 ? 2 : 1, s = Math.sin(P.yaw), c = Math.cos(P.yaw); P.strike = { k, side: Math.random() < 0.5 ? 1 : 0, t: 0, last: k === 1 ? 0.42 : 0.72 }; setTimeout(() => { if (f.person === P && !P.fall && P.strike && f.gap < 1.55) this.app.fight.taken(k === 1 ? 0.8 : 1.6, s, c); }, k === 1 ? 150 : 270); }
  /** Back to where they stood. */
  home(f, P, dt) {
    const T = f.trail, s = f.spot, n = T ? T.length : 0, to = n ? T[n - 1] : null, x = to ? to[0] : s ? s.x : P.x, z = to ? to[1] : s ? s.z : P.z, dx = x - P.x, dz = z - P.z, d = Math.hypot(dx, dz); if (n > 1 && d < 0.25) T.pop(); else if (d < 0.06) { f.back = f.out = false; f.trail = null; P.speed = 0; if (!s) { P.indoor = 0; this.rejoin(f, P); } else { P.x = f.x = s.x; P.z = f.z = s.z; f.y = s.y; this.settle(f, P); } P.update(dt); return; }
    const v = n ? 1.9 : 1.3, k = d > 1e-6 ? Math.min(d, v * dt) / d : 0; P.x += dx * k; P.z += dz * k; P.y = damp(P.y, n ? this.app.walker.env.floor(P.x, P.z, P.y + 0.3) : s ? s.y : f.y, n ? 10 : 6, dt); if (d > 0.02) P.yaw = wrapAngle(P.yaw + clamp(wrapAngle(Math.atan2(dx, dz) - P.yaw), -6 * dt, 6 * dt)); P.speed = v; f.x = P.x; f.z = P.z; if (n) { f.y = P.y; this.where(f, P, dt); } P.update(dt);
  }
  /** As they stood or sat before anything happened. */
  settle(f, P) { const s = f.spot, sat = s.pose === 'sit' || s.pose === 'table'; P.base = sat ? s.pose : f.seed < 0.4 ? 'idle' : f.seed < 0.7 ? 'breathe' : 'look'; P.y = s.y + (sat ? (s.seat || 0.45) - 0.47 : 0); P.yaw = s.yaw; P.indoor = 1; }
  /** Back on their walk at the nearest place; from there they catch up with their timetable. */
  rejoin(f, P) { const R = f.R; let b = 0, best = 1e9; for (let i = 0; i < R.n; i++) { const d = (R.x[i] - P.x) ** 2 + (R.z[i] - P.z) ** 2; if (d < best) { best = d; b = i; } } f.lag = f.dir * (f.s0 - R.at[b]) + ((f.pace * this.clock) % R.length); this.wrap(f); f.px = f.pz = 0; this.stand(f); f.px = P.x - f.x; f.pz = P.z - f.z; f.x = P.x; f.z = P.z; f.v = 0; }
  /** The shorter way round to where they should be. */
  wrap(f) { const L = f.R.length; f.lag %= L; if (f.lag > L / 2) f.lag -= L; else if (f.lag < -L / 2) f.lag += L; }

  // ---------------------------------------------------------------- guns
  /** Something was done to them: 'shot' | 'hit' | 'theft' | 'aim' | 'noise'. */
  provoke(f, why = 'shot') {
    const P = f?.person, now = performance.now(), at = this.app.walker.at; if (!P || f.dead) return; if (f.foe) { f.seenT = now; f.foe = now + GIVEUP; return; } if (f.theirs && now - f.theirs.t < FRESH && !this.first(f.theirs.g)) return;
    if (f.armed && !this.peace && this.active.reduce((n, o) => n + (o.foe ? 1 : 0), 0) < FOES) { f.theirs = null; f.back = false; f.flee = f.scare = f.fear = f.mad = 0; f.seenT = now; f.foe = now + GIVEUP; f.seeT = 0; f.sees = false; f.shotT = 0.7 + Math.random() * 0.6; this.leave(f, P); P.act(null); this.shout(f, why === 'theft' ? THIEF : FOE); return; }
    if (why === 'hit' || now - (f.fist || -1e9) < 60) return; if (f.kind === 'walk' && !f.back) this.run(f, at.x, at.z); else this.cower(f, 7000, why === 'theft' ? THIEF : FEAR);
  }
  /** Gunfire at a place. `mine`: I did it. */
  alarm(x, z, mine) {
    const now = performance.now(); for (const f of this.active) {
      if (!f.person || f.dead || f.foe || f.theirs) continue; const d = Math.hypot(f.x - x, f.z - z); if (!(d <= HEAR)) continue; if (f.armed) { f.ready = now + 9000; if (mine && d < 18 && now > f.rollT) { f.rollT = now + 5000; if (Math.random() < 0.45) this.provoke(f, 'noise'); } continue; } if (f.person.fall) continue; if (f.kind === 'walk' && !f.back) this.run(f, x, z); else this.cower(f, 6000 + f.seed * 3000, FEAR);
    }
  }
  shout(f, L) { const now = performance.now(); if (now - (f.shoutT || -1e9) < 5000) return; f.shoutT = now; this.say(f, pick(L), 1900); }
  cower(f, ms, L) { const P = f.person, now = performance.now(); if (now >= f.scare) { P.act(null); if (f.gap < 14) this.shout(f, L); } f.mad = 0; f.scare = Math.max(f.scare, now + ms); f.next = Math.max(f.next, ms / 1000 + 2); }
  /** Along their own walk, away from there. */
  run(f, x, z) { const now = performance.now(); if (now >= f.flee) { f.way = Math.sin(f.wayYaw) * (f.x - x) + Math.cos(f.wayYaw) * (f.z - z) >= 0 ? 1 : -1; f.person.act(null); if (f.seed > 0.5) this.shout(f, RUN); } f.flee = now + 7000 + f.seed * 5000; f.scare = f.fear = f.until = f.mad = 0; }
  /** Is my id the smaller one? Then I decide what this person does. */
  first(g) { return String(this.app.net?.me ?? '') < String(g?.id ?? ''); }
  /** Off their place: remember the way back. */
  leave(f, P) { f.trail ||= [f.spot ? [f.spot.x, f.spot.z] : [P.x, P.z]]; if (P.base === 'sit' || P.base === 'table') P.base = 'idle'; }
  crumb(f, P) { const T = f.trail, l = T[T.length - 1]; if (Math.hypot(P.x - l[0], P.z - l[1]) < 0.7) return; for (let i = 0; i < T.length - 1; i++) if (Math.hypot(P.x - T[i][0], P.z - T[i][1]) < 0.6) { T.length = i + 1; return; } if (T.length < 150) T.push([P.x, P.z]); }
  /** Indoors or out, now and then. */
  where(f, P, dt) { if ((f.outT -= dt) <= 0) { f.outT = 0.3; const I = this.game.world.interiors?.inside?.(P.x, P.z, P.y + 0.3) || null; f.out = I !== (f.place || null); f.room = I ? 1 : 0; } P.indoor = damp(P.indoor, f.room, 5, dt); }
  /** A weapon in their hand, low or raised. */
  hold(f, P, aim, yaw, pitch, k = f.armed) { if (!k) { P.gun = null; return; } const g = (P.gun ||= { k, aim, yaw, pitch, kick: 0 }); g.k = k; g.aim = aim; g.yaw = yaw; g.pitch = pitch; }
  /** Enough. Back to where they were. */
  calm(f, P) { f.foe = 0; f.theirs = null; P.gun = null; P.speed = 0; f.ready = 0; this.leave(f, P); f.back = true; }
  /** Guns count for nothing in games, timed runs and while watching, and nobody shoots at the dead. */
  get peace() { const A = this.app; return !!(A.guns?.dead || A.rounds?.playing || A.watch?.on || (A.trial && A.trial.state !== 'off') || (A.state !== undefined && A.state !== 'drive')); }
  /** One of my foes: come closer, aim, shoot. */
  hunt(f, P, dt, now) {
    const A = this.app, U = A.guns, w = A.walker, at = w.at, dx = at.x - P.x, dz = at.z - P.z, d = Math.hypot(dx, dz), bat = f.armed === 1; if (!f.armed || this.peace || d > LOSE || now > f.foe) { this.calm(f, P); P.update(dt); return; }
    if ((f.seeT -= dt) <= 0) { f.seeT = 0.2 + f.seed * 0.08; f.sees = !!U?.sees?.(f); if (f.sees && (w.on || !bat)) { f.seenT = now; f.foe = now + GIVEUP; } } const to = Math.atan2(dx, dz); P.yaw = wrapAngle(P.yaw + clamp(wrapAngle(to - P.yaw), -7 * dt, 7 * dt)); P.headWant = 0;
    const go = bat ? d > (w.on ? 1.15 : 2.6) : d > 9 || (!f.sees && d > 1.2); let v = 0; if (go && dt > 0) v = this.approach(f, P, to, Math.min((bat ? 4.6 : 2.9) * dt, d), dt); else f.stuck = 0; P.y = damp(P.y, w.env.floor(P.x, P.z, P.y + 0.3), 10, dt); P.speed = damp(P.speed, v, 12, dt); f.x = P.x; f.y = P.y; f.z = P.z; this.crumb(f, P); this.where(f, P, dt);
    this.hold(f, P, !bat && f.sees ? 1 : 0, to, Math.atan2(at.y + (w.on ? 1.2 : 0.8) - P.y - 1.45, Math.max(d, 0.5))); if ((f.shotT -= dt) <= 0 && f.sees && Math.abs(wrapAngle(to - P.yaw)) < 0.3) { if (bat) this.bat(f, P, d); else this.shoot(f, P, d, dx, dz); } P.update(dt);
  }
  shoot(f, P, d, dx, dz) {
    const A = this.app, w = A.walker, v = w.on ? w.v || 0 : A.game.phys?.speed || 0, hit = Math.random() < (lerp(0.6, 0.08, clamp((d - 3) / 27, 0, 1)) / (1 + v * 0.07)) * (w.on && w.hurt > 0 ? 0.5 : 1); f.shotT = 0.6 + Math.random() * 0.6; P.gun.kick = 1; A.guns?.foeShot?.(f, hit); if (hit) A.guns?.hurt?.(7 + Math.round(Math.random() * 5), { by: f, k: f.armed, dx: dx / (d || 1), dz: dz / (d || 1), head: false, car: !w.on });
  }
  bat(f, P, d) { const w = this.app.walker; if (!w.on || d > 1.7 || w.hurt > 0) return; f.shotT = 1 + Math.random() * 0.6; const s = Math.sin(P.yaw), c = Math.cos(P.yaw); P.strike = { k: 3, side: 0, t: 0, last: 0.6 }; setTimeout(() => { const at = w.at; if (f.person === P && f.foe && !P.fall && P.strike && w.on && Math.hypot(at.x - P.x, at.z - P.z) < 1.8) this.app.fight?.taken(1.6, s, c); }, 220); }
  /** A step towards somebody, round what is in the way. How fast it really went. */
  approach(f, P, to, l, dt) {
    const W = this.game.world, q = (this.p ||= { x: 0, y: 0, z: 0 }), h = f.trail[0]; if ((f.sideT -= dt) <= 0) f.side = 0; const a = to + f.side, was = Math.hypot(P.x - h[0], P.z - h[1]); q.x = P.x + Math.sin(a) * l; q.z = P.z + Math.cos(a) * l; q.y = P.y; W.interiors?.push(q, 0.27); W.colliders.walk(q, 0.27, 0.42, 1.8);
    let mx = q.x - P.x, mz = q.z - P.z; const m = Math.hypot(mx, mz), most = Math.max(l, 3 * dt); if (m > most) { mx *= most / m; mz *= most / m; } const x = P.x + mx, z = P.z + mz, y = this.app.walker.env.floor(x, z, P.y + 0.3), off = Math.hypot(x - h[0], z - h[1]), bad = !Number.isFinite(x + z + y) || (off > LEASH && off > was) || Math.abs(y - P.y) > 0.75 || y < LAKE_LEVEL - 0.4;
    const got = bad ? 0 : Math.min(m, most); f.stuck = got < l * 0.45 ? f.stuck + dt : Math.max(0, f.stuck - dt); if (f.stuck > 0.35 && off <= LEASH) { f.stuck = 0; f.side = (Math.random() < 0.5 ? -1 : 1) * (0.9 + Math.random() * 1.1); f.sideT = 0.6 + Math.random() * 1.1; } if (bad) return 0; P.x = x; P.z = z; return got / dt;
  }
  /** Somebody another player's page moves. */
  follow(f, P, dt, now) {
    const T = f.theirs; if (now - T.t > FRESH) { this.calm(f, P); P.update(dt); return; } this.leave(f, P); const dx = T.x - P.x, dz = T.z - P.z, d = Math.hypot(dx, dz), l = Math.min(d * (1 - Math.exp(-7 * dt)), 7 * dt); if (d > 1e-4) { P.x += (dx / d) * l; P.z += (dz / d) * l; } P.y = damp(P.y, this.app.walker.env.floor(P.x, P.z, P.y + 0.3), 10, dt); P.speed = damp(P.speed, dt > 0 ? Math.min(l / dt, 5) : 0, 10, dt); P.yaw = wrapAngle(P.yaw + wrapAngle(T.yaw - P.yaw) * (1 - Math.exp(-9 * dt))); P.headWant = 0; f.x = P.x; f.y = P.y; f.z = P.z; this.crumb(f, P); this.where(f, P, dt);
    const g = T.g, o = g.out || g.walking ? g.foot : g.body, ok = o && Number.isFinite(o.x + o.y + o.z), gx = ok ? o.x - P.x : 0, gz = ok ? o.z - P.z : 0; this.hold(f, P, T.k === 1 ? 0 : 1, ok ? Math.atan2(gx, gz) : T.yaw, ok ? Math.atan2(o.y + 1.2 - P.y - 1.45, Math.max(0.5, Math.hypot(gx, gz))) : 0, T.k); P.update(dt);
  }
  /** My foes, for the other pages. */
  foes() { const L = []; for (const f of this.active) if (L.length < FOES && f.foe && f.person && !f.person.fall && !f.dead) L.push([f.k, r2(f.person.x), r2(f.person.z), r2(f.person.yaw), f.armed]); return L; }
  /** Another player's foes. */
  heardFoes(g, list) {
    if (!g || !Array.isArray(list)) return; const now = performance.now(); for (const e of list.slice(0, FOES)) {
      if (!Array.isArray(e) || !Number.isInteger(e[0]) || !num(e[1], -1e5, 1e5) || !num(e[2], -1e5, 1e5) || !num(e[3], -7, 7) || !Number.isInteger(e[4]) || e[4] < 1 || e[4] > 7) continue; const f = this.all[e[0]]; if (!f || f.dead || !f.person || Math.hypot(e[1] - f.x, e[2] - f.z) > 60) continue; if (f.foe) { if (this.first(g)) continue; f.foe = 0; }
      const T = f.theirs; if (T && T.g !== g && now - T.t < FRESH && String(T.g.id) < String(g.id)) continue; if (!T) { f.back = false; f.flee = f.scare = f.fear = f.mad = 0; this.leave(f, f.person); f.person.act(null); } f.theirs = { g, t: now, x: e[1], z: e[2], yaw: e[3], k: e[4] };
    }
  }
  /** My gun is pointed at somebody. */
  menace(dt, now) {
    const A = this.app, U = A.guns, w = A.walker, G = w.me?.gun; if (!U?.drawn || !w.on || U.held === 1 || this.peace || !(A.vr?.on ? G?.aim : U.aiming)) { this.aimF = null; return; } const yaw = G?.aim ? G.yaw : this.game.rig.fy; let to = null, best = 14; for (const f of this.active) { if (!f.person || f.person.fall || f.dead || f.foe || f.theirs || !(f.gap < best)) continue; const a = wrapAngle(Math.atan2(f.x - w.x, f.z - w.z) - yaw); if (Math.abs(a) > 1.2 || Math.abs(Math.sin(a)) * f.gap > 0.5) continue; best = f.gap; to = f; }
    if (to !== this.aimF) { this.aimF = to; this.aimT = this.aimC = 0; } if (!to) return; if ((this.aimC -= dt) <= 0) { this.aimC = 0.25; this.aimSee = U.sees ? !!U.sees(to) : true; } if (!this.aimSee) { this.aimT = 0; return; } this.aimT += dt; const f = to; if (f.armed) { if (this.aimT > 0.5) this.provoke(f, 'aim'); return; }
    if (f.gap > 9) return; const till = f.keeper && f.place.kind !== 'house' && f.gap <= 5; this.cower(f, till ? 3000 : 1600, FEAR); if (f.kind === 'walk') { f.flee = 0; f.fear = 1; } if (!till || this.aimT < 2.5) return; this.aimT = -1e9; const last = this.robbed.get(f.place.id); if (last !== undefined && now - last < 240000) { this.say(f, pick(EMPTY)); return; } this.robbed.set(f.place.id, now); this.say(f, pick(ROB)); U.give?.('cash', 80 + Math.floor(Math.random() * 65) * 5);
  }
  /** Shot dead: they lie there for `ms`. The throw may come from whoever calls this, before or right after; without one they drop. */
  down(f, ms = 75000) { if (!f) return; const P = f.person; f.dead = performance.now() + (num(ms, 0, 300000) ? ms : 75000); this.calmed(f); f.hp = 0; f.line = ''; if (this.aimF === f) this.aimF = null; if (P) { P.gun = null; P.scared = false; P.strike = P.flinch = null; P.act(null); if (P.fall) P.fall.stay = true; } }
  /** The server says so. */
  fallen(k, dx, dz, ms) { const f = Number.isInteger(k) ? this.all[k] : null; if (!f) return; if (f.dead) { f.dead = performance.now() + (num(ms, 0, 300000) ? ms : 75000); return; } const P = f.person, x = num(dx, -2, 2) ? dx : 0, z = num(dz, -2, 2) ? dz : 0; if (P && !P.fall) P.hit({ x: x * 2.6, y: 0.9, z: z * 2.6 }, this.app.walker.env); this.down(f, ms); }
  /** Who was down already when I came. */
  setDown(list) { if (Array.isArray(list)) for (const e of list) if (Array.isArray(e) && num(e[1], 0, 300000)) this.fallen(e[0], 0, 0, e[1]); }
  /** A body. */
  lying(f, P, dt) { if (!P.fall && !P.hit({ x: 0.3, y: 0.2, z: 0.3 }, this.app.walker.env)) { this.free(f); return; } const F = P.fall; F.stay = true; if (F.up >= 0) F.up = -1; P.gun = null; P.scared = false; f.gap = 99; P.update(dt); if (P.fall) { P.x = f.x = F.px; P.z = f.z = F.pz; } if (performance.now() > f.dead) this.risen(f); }
  /** Can that place be seen from here? */
  seen(x, y, z) { const c = this.game.engine.camera; if (Math.hypot(x - c.position.x, z - c.position.z) > 25) return false; const v = this.v.set(x, y + 1, z).project(c); return v.z < 1 && v.z > -1 && Math.abs(v.x) < 1.25 && Math.abs(v.y) < 1.4; }
  /** Alive again at their own place, when nobody looks. */
  risen(f) { const now = performance.now(); if (now < f.dead) return false; const P = f.person, s = f.spot; let x = s?.x, y = s?.y, z = s?.z; if (!s) { const o = along(f.R, f.s0 + f.dir * ((f.pace * this.clock) % f.R.length), this.q); x = o.x; y = TOWN.y + TOWN.kerb; z = o.z; } if (now < f.dead + 30000 && ((P && this.seen(P.x, P.y, P.z)) || this.seen(x, y, z))) return false; f.dead = 0; this.free(f); f.hp = 100; f.armed = f.carry; f.lag = 0; f.sore = 0; f.x = x; f.y = y; f.z = z; return true; }
  /** Somebody who did not get out of the way in time. */
  struck(f, P, cars) { for (const c of cars) { const v = Math.hypot(c.vx, c.vz); if (v < 3 || P.dist > 60) continue; const s = Math.sin(c.yaw), k = Math.cos(c.yaw), dx = f.x - c.x, dz = f.z - c.z; if (Math.abs(dx * k - dz * s) > c.hx + 0.22 || Math.abs(dx * s + dz * k) > c.hz + 0.25 || (dx * c.vx + dz * c.vz) / v < 0.5) continue; if (P.hit({ x: c.vx * 0.85, y: clamp(v * 0.13, 0.3, 3), z: c.vz * 0.85 }, this.app.walker.env)) { this.app.audio.shot('thump', clamp(0.9 - P.dist / 40, 0.05, 0.6), 0.9); f.line = ''; return true; } } return false; }
  /** On the ground, or getting up: the walk goes on from there. */
  lie(f, P, dt) { const F = P.fall; if (f.foe || f.theirs || f.trail) { P.x = f.x = F.px; P.z = f.z = F.pz; P.gun = null; P.update(dt); if (!P.fall) { P.yaw = F.yaw; if (Number.isFinite(F.ground)) P.y = f.y = F.ground; if (!f.foe && !f.theirs) f.back = true; } return; } if (f.kind !== 'walk') { P.x = f.x = F.px; P.z = f.z = F.pz; P.update(dt); if (!P.fall) { P.yaw = F.yaw; f.back = true; this.say(f, HIT[Math.floor(Math.random() * HIT.length)]); } return; } f.x = P.x = F.px; f.z = P.z = F.pz; P.y = f.y; f.v = 0; f.lag = (f.lag + f.pace * dt) % f.R.length; P.update(dt); if (!P.fall) { P.yaw = F.yaw; f.px = f.pz = 0; const x = F.px, z = F.pz; this.wrap(f); this.stand(f); f.px = x - f.x; f.pz = z - f.z; f.x = x; f.z = z; f.until = performance.now() + 2500; this.say(f, OUCH[Math.floor(Math.random() * OUCH.length)]); } }
  stroll(f, P, dt, busy, close, dx, dz, gap, cars) {
    if (f.fear && performance.now() >= f.scare) this.run(f, this.app.walker.at.x, this.app.walker.at.z); const flee = performance.now() < f.flee; busy = busy && !flee; let hold = busy, run = 0; for (const c of cars) { const ax = f.x - c.x, az = f.z - c.z, v = Math.hypot(c.vx, c.vz), ux = c.vx / v, uz = c.vz / v, on = ax * ux + az * uz; if (on < -1.5 || on > 2.4 + v * (0.12 + 0.98 * ((f.seed * 7.31) % 1))) continue; /* some look up sooner than others */ const la = ax * uz - az * ux; if (Math.abs(la) > 1.75) continue; const sd = la === 0 ? 1 : Math.sign(la), s = clamp(4 * dt, 0, 1.9 - Math.abs(la)); f.px += uz * sd * s; f.pz += -ux * sd * s; run = 1; if (performance.now() - (f.shout || 0) > 6000) { f.shout = performance.now(); this.say(f, HALLO.jump[Math.floor(Math.random() * 4)], 1800); } }
    if (!run) { const l = Math.hypot(f.px, f.pz), k = l > 5 ? 1 - (3.5 * dt) / l : Math.exp(-0.7 * dt); f.px *= k; f.pz *= k; } if (close && gap < 1.5) { const ahead = dx * Math.sin(f.wayYaw) + dz * Math.cos(f.wayYaw); if (ahead > 0.2 && gap < 1.3) { f.wait = (f.wait || 0) + dt; if (f.wait < 2.2) hold = true; } if (gap < 0.75) { const k = ((0.75 - gap) / (gap || 1)) * Math.min(1, dt * 9); f.px -= dx * k; f.pz -= dz * k; } } else f.wait = 0;
    const want = flee ? f.way * (3.6 + f.seed) : hold ? 0 : f.lag > 0.05 ? f.pace + clamp(f.lag * 0.1, f.pace * 0.28, 1.3) : f.lag < -0.05 ? f.pace * (f.lag < -3 ? 0.4 : 0.75) : f.pace; f.v = damp(f.v, want, 6, dt); const lag = f.lag + (f.pace - f.v) * dt; f.lag = flee ? lag : f.lag >= 0 ? Math.max(0, lag) : hold ? lag : Math.min(0, lag); this.wrap(f); const x0 = f.x, z0 = f.z; this.stand(f); const v = Math.hypot(f.x - x0, f.z - z0) / Math.max(dt, 1e-3), way = f.v < -0.3 ? wrapAngle(f.wayYaw + Math.PI) : f.wayYaw; P.x = f.x; P.z = f.z; P.y = f.y; P.speed = v > 9 ? f.v : damp(P.speed, Math.min(v, 5), 12, dt); const to = busy && close ? Math.atan2(dx, dz) : run ? Math.atan2(f.x - x0, f.z - z0) : way; P.yaw = wrapAngle(P.yaw + wrapAngle(to - P.yaw) * (1 - Math.exp(-(busy ? 5 : 7) * dt))); if (v > 9) P.yaw = way;
    if (!busy && !flee && f.next < 0) { f.next = 14 + Math.random() * 30; if (f.seed > 0.7 && !P.doing) P.act('phone', { upper: true, loop: true, for: 12 }); }
  }
  /** Now and then somebody indoors does something else. */
  pastime(f, P, busy) { if (busy || f.next > 0) return; const s = f.spot; f.next = 6 + Math.random() * 12; if (P.base === 'sit' || P.base === 'table') { if (Math.random() < 0.4) P.act('talk', { upper: true, loop: true, for: 5 }); return; } const r = Math.random(); if (s.pose === 'counter') P.act(r < 0.4 ? 'work' : r < 0.7 ? 'listen' : 'look', { loop: true, for: 5 + r * 5, fade: 0.6 }); else P.act(r < 0.3 ? 'phone' : r < 0.6 ? 'talk' : r < 0.8 ? 'listen' : 'look', { loop: true, for: 5 + r * 8, fade: 0.6 }); }
  say(f, text, ms) { if (f.dead) return; f.line = text; f.lineT = performance.now() + (ms || 2200 + text.length * 55); if (this.app.vr.on && f.gap < 8) this.app.toast(`${f.name}: ${text}`, 3.5); }
  /** Say something to me. */
  talk(f, hello) { const now = performance.now(), P = f.person; if (!P || f.dead || f.foe || f.theirs || (!hello && now < (f.lineT || 0) - 900)) return; const T = f.kind === 'walk' ? HALLO.street : f.keeper || f.place.kind === 'house' ? HALLO[f.place.type] || HALLO.any : HALLO.guest, n = f.kind === 'walk' || !f.keeper ? (f.said + Math.floor(f.seed * T.length)) % T.length : f.said % T.length; f.said++; this.say(f, T[n]); f.until = f.lineT + 600; P.act(hello && P.base !== 'sit' && P.base !== 'table' ? 'wave' : 'talk', { upper: true, loop: !hello, for: hello ? 0 : (f.lineT - now) / 1000 }); }
  draw() { const C = this.game.crowd, rooms = this.rooms + 1; for (const f of this.active) if (f.person && (f.kind === 'walk' || f.out || (f.d < rooms && (f.place.dist ?? 0) < rooms))) C.add(f.person, f.kind === 'walk' || f.out ? 3 : 1); }
  /** What they say, above their heads. */
  labels() {
    const cam = this.game.engine.camera, now = performance.now(), say = this.app.vr.on ? [] : this.active.filter((f) => f.person && f.line && now < f.lineT && f.d < 22).slice(0, 4); for (let i = 0; i < 4; i++) { const t = this.tags[i], f = say[i]; let show = false; if (f) { const P = f.person, v = this.v.set(P.x, P.y + (P.base === 'sit' || P.base === 'table' ? 1.55 : 2.0), P.z).project(cam); if (v.z < 1 && v.z > -1 && Math.abs(v.x) < 1.1 && Math.abs(v.y) < 1.2) { show = true; if (t.line !== f.line) t.p.textContent = t.line = f.line; if (t.name !== f.name) t.n.textContent = t.name = f.name; t.e.style.transform = `translate(${((v.x * 0.5 + 0.5) * innerWidth).toFixed(1)}px, ${((0.5 - v.y * 0.5) * innerHeight).toFixed(1)}px) translate(-50%, -100%)`; } } if (t.e.hidden === show) t.e.hidden = !show; }
  }
}
