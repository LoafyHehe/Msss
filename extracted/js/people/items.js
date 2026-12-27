// Things to find and to buy: what lies in people's homes and stock rooms, what hangs in the gun shop,
// and what somebody drops who falls. What a place holds follows from its number and how often it was
// taken, so everybody sees the same; the server only says who was first.

import * as THREE from 'three';
import { WEAPONS, thingGeometry, gunMaterial } from './armory.js';
import { clamp, hash2 } from '../util.js';

const SIGHT = 30, REACH = 1.9, AGAIN = 240000, LIE = 60, MOST = 12, COST = { armor: 400, aid: 80 }, FULL = { armor: 100, aid: 50 }, CHESTY = 1.1; // metres; ms; seconds; pieces; dollars; points; height that things are reached from
const LOW = (k) => (WEAPONS[k].name === 'SMG' ? 'SMG' : WEAPONS[k].name.toLowerCase()), WORD = { ammo: 'ammo', aid: 'first aid', armor: 'body armor' };

/** What lies at a place after it was taken n times: { what, amount } or null. The same on every page. */
export function content(key, n, bed) {
  const a = hash2(key + 17, n * 7 + 3), b = hash2(key * 3 + 101, n * 11 + 5), c = hash2(key * 5 + 211, n * 13 + 9);
  if (bed) { if (a >= 0.75) return null; const k = b < 0.46 ? 2 : b < 0.76 ? 1 : b < 0.87 ? 4 : b < 0.97 ? 3 : 5, W = WEAPONS[k]; return { what: k, amount: W.melee ? 0 : W.mag * (c < 0.5 ? 1 : 2) }; }
  if (a < 0.45) return null; if (a < 0.72) return { what: 'cash', amount: 40 + 10 * Math.floor(b * 21.99) }; if (a < 0.85) return { what: 'ammo', amount: 0 }; return a < 0.94 ? { what: 'aid', amount: FULL.aid } : { what: 'armor', amount: FULL.armor };
}

export class Items {
  constructor(app) {
    this.app = app; this.near = null; this.group = new THREE.Group(); this.pool = []; this.used = 0; this.lots = new Map(); /* place -> what lies there */ this.gone = new Map(); /* key -> { n, until } */ this.asked = new Map(); this.drops = []; this.close = []; this.t = 0; this.look = 0;
    this.at = new THREE.Vector3(); this.up = new THREE.Vector3(0, 1, 0); this.v = new THREE.Vector3(); this.q = new THREE.Quaternion(); this.e = new THREE.Euler(); this.one = new THREE.Vector3(1, 1, 1); app.game.engine?.scene?.add(this.group);
    for (const w of ['item', 'room', 'drop']) this.mesh({ geo: thingGeometry(2), mat: gunMaterial(w), m: new THREE.Matrix4() }); this.hide(0); // so that their programs can be made ahead of time
  }
  get places() { return this.app.game.world?.interiors?.places || []; }
  /** Something lying or hanging somewhere: guns on the floor lie on their side. */
  thing(o, look) { const gun = typeof o.what === 'number', g = thingGeometry(o.what), tilt = o.tilt ?? (gun ? Math.PI / 2 : 0), lift = gun && o.tilt === undefined ? g.boundingBox.max.x + 0.002 : 0; o.geo = g; o.mat = gunMaterial(look); o.m = new THREE.Matrix4().compose(this.v.set(o.x, o.y + lift, o.z), this.q.setFromEuler(this.e.set(0, o.yaw || 0, tilt, 'YXZ')), this.one); return o; }
  lot(P) {
    let L = this.lots.get(P); if (L) return L; L = { sale: (P.sale || []).map((s) => this.thing({ ...s, P, sale: true }, 'room')), loot: (P.loot || []).map((s) => ({ s, n: -1, it: null })) }; this.lots.set(P, L); return L;
  }
  /** What can be found at this spot now, or null. */
  found(P, l, now) { const g = this.gone.get(l.s.key), n = g?.n || 0; if (g && now < g.until) return null; if (l.n !== n) { l.n = n; const c = content(l.s.key, n, l.s.bed); l.it = c && this.thing({ x: l.s.x, y: l.s.y, z: l.s.z, yaw: l.s.yaw, ...c, P, key: l.s.key, n }, 'item'); } return l.it; }

  // ---------------------------------------------------------------- told by the server
  /** For somebody who just came: [[key, how often taken, ms until it is back], ...]. */
  setTaken(list) { this.gone.clear(); this.asked.clear(); if (!Array.isArray(list)) return; const now = performance.now(); for (const q of list.slice(0, 2000)) if (Array.isArray(q) && Number.isInteger(q[0]) && Number.isInteger(q[1]) && q[1] >= 0 && Number.isFinite(q[2])) this.gone.set(q[0], { n: q[1], until: now + clamp(q[2], 0, AGAIN) }); }
  /** Somebody took it. n counts this time too; by '' = it was gone before I asked. */
  taken(key, n, ms, by) {
    if (!Number.isInteger(key) || !Number.isInteger(n) || n < 0 || !Number.isFinite(ms)) return; const ask = this.asked.get(key); this.asked.delete(key); this.gone.set(key, { n, until: performance.now() + clamp(ms, 0, AGAIN) }); this.look = 0; if (!ask) return;
    if (by !== this.app.net?.me || by === '' || by === undefined) { this.app.toast('Somebody was faster', 1.8); return; } this.win(ask.P, key, n);
  }
  win(P, key, n) { const s = P.loot.find((q) => q.key === key), c = s && content(key, n - 1, s.bed); if (c) this.give(c.what, c.amount); this.theft(P); }
  theft(P) { if (P.kind !== 'house') return; const F = this.app.folk; for (const f of F?.active || []) if (f.place === P && f.person && !f.person.fall && !f.dead) F.provoke?.(f, 'theft'); }

  // ---------------------------------------------------------------- mine
  owns(k) { const o = this.app.guns?.own; return !!(o && (o instanceof Map ? o.get(k) : o[k])); }
  /** The gun that rounds are for: the one in hand, or else the best I have. */
  feed() { const h = this.app.guns?.held || 0; if (WEAPONS[h]?.mag) return h; for (let k = 7; k > 1; k--) if (this.owns(k)) return k; return 0; }
  give(what, amount) {
    const A = this.app, G = A.guns; if (!G) return; let text = ''; if (what === 'ammo') { const k = this.feed(); if (!k) return; amount ||= Math.ceil(WEAPONS[k].pack / 2); G.give(k, amount); text = `${amount} rounds for the ${LOW(k)}`; } else { G.give(what, amount); text = what === 'cash' ? `$${amount}` : typeof what === 'number' ? WEAPONS[what].name : what === 'aid' ? 'First aid' : 'Body armor'; }
    A.toast(text, 1.8); A.audio?.shot?.('click', 0.4, what === 'cash' ? 1.5 : 1);
  }
  /** Why I have no use for it, or ''. */
  useless(what) { const G = this.app.guns; if (what === 'ammo') return this.feed() ? '' : 'You have no gun for this ammo'; if (what === 'aid') return (G?.hp ?? 100) >= 100 ? 'You are not hurt' : ''; if (what === 'armor') return (G?.armor ?? 0) >= 100 ? 'Your armor is as good as new' : ''; return typeof what === 'number' && WEAPONS[what].melee && this.owns(what) ? `You already have a ${LOW(what)}` : ''; }
  /** What the prompt says about it, and what the use button does. */
  offer(o) {
    const no = this.useless(o.what), k = o.what, gun = typeof k === 'number'; if (no) return { text: no, take: () => this.app.toast(no, 1.6) };
    if (o.sale) { const more = k === 'ammo' ? this.feed() : gun && this.owns(k) ? k : 0, W = WEAPONS[more || k], price = more ? W.ammoPrice : gun ? W.price : COST[k]; return { text: more ? `Buy ${LOW(more)} ammo, $${price}` : gun ? `Buy the ${LOW(k)}, $${price}` : `Buy ${WORD[k]}, $${price}`, take: () => this.buy(more || k, more ? W.pack : gun ? W.start : FULL[k], price) }; }
    return { text: k === 'cash' ? `Take $${o.amount}` : `Take ${gun ? `the ${LOW(k)}` : WORD[k]}`, take: () => (o.drop ? this.pick(o) : this.take(o)) };
  }
  buy(what, amount, price) { const A = this.app; this.look = 0; if (!A.guns?.pay(price)) { A.toast(`You need $${price}`, 2); return; } this.give(what, amount); }
  take(o) {
    const now = performance.now(), N = this.app.net, wait = this.asked.get(o.key), g = this.gone.get(o.key); this.look = 0; if ((wait && now < wait.until) || (g && now < g.until) || (g?.n || 0) !== o.n) return;
    if (N?.on && N.linked && N.room?.arms) { this.asked.set(o.key, { P: o.P, until: now + 1500 }); N.room.arms({ loot: o.key }); return; } this.gone.set(o.key, { n: o.n + 1, until: now + AGAIN }); this.win(o.P, o.key, o.n + 1);
  }
  pick(o) { const i = this.drops.indexOf(o); if (i < 0) return; this.drops.splice(i, 1); this.look = 0; this.give(o.what, o.amount); }
  /** Left behind by somebody who fell. Only on my page. */
  drop(what, amount, x, y, z) {
    if (!(what === 'cash' || what === 'ammo' || what === 'aid' || what === 'armor' || (Number.isInteger(what) && WEAPONS[what])) || ![x, y, z].every(Number.isFinite)) return; const W = this.app.game.world, a = Math.random() * 6.28, d = 0.35 + Math.random() * 0.3, X = x + Math.sin(a) * d, Z = z + Math.cos(a) * d; let h = y; const g = W?.ground?.sample(X, Z, y + 0.5, { y: 0 })?.y, f = W?.interiors?.floor(X, Z, y + 0.3); if (Number.isFinite(g)) h = g; if (Number.isFinite(f)) h = Math.max(f, h); if (Math.abs(h - y) > 3) h = y;
    const P = W?.interiors?.inside(X, Z, h + 0.3) || null; this.drops.push(this.thing({ what, amount: Math.max(0, Math.round(amount) || 0), x: X, y: h + 0.004, z: Z, yaw: Math.random() * 6.28, P, drop: true, t: 0 }, P ? 'item' : 'drop')); if (this.drops.length > MOST) this.drops.shift();
  }

  // ---------------------------------------------------------------- every frame
  update(dt) {
    const A = this.app, W = A.walker, G = A.guns, up = W?.on && !W.change && !W.me?.fall && !G?.dead && A.state === 'drive', D = this.drops;
    for (let i = D.length - 1; i >= 0; i--) { const o = D[i]; if ((o.t += dt) > LIE) { D.splice(i, 1); continue; } if (up && o.what === 'cash' && o.t > 0.5 && Math.abs(W.y - o.y) < 1.2 && Math.hypot(W.x - o.x, W.z - o.z) < 0.9) this.pick(o); }
    if (!up) { this.near = null; this.look = 0; return; } if ((this.look -= dt) > 0) return; this.look = 0.08; const o = this.best(W); this.near = o ? this.offer(o) : null;
  }
  /** The reachable thing nearest to the middle of the view. */
  best(W) {
    const cam = this.app.game.engine.camera, m = cam.matrixWorld.elements, l = Math.hypot(m[8], m[9], m[10]) || 1, now = performance.now(), P = W.place; let best = null, most = 0.15; const look = (o) => { if (Math.hypot(o.x - W.x, o.z - W.z, (o.y - W.y - CHESTY) * 0.6) > REACH || Math.abs(o.y - W.y) > 2.3) return; const x = o.x - m[12], y = o.y - m[13], z = o.z - m[14], c = -(x * m[8] + y * m[9] + z * m[10]) / (l * (Math.hypot(x, y, z) || 1)); if (c > most && !(o.P && this.walled(o.P, W, o))) { most = c; best = o; } };
    if (P?.loot) { const L = this.lot(P); L.sale.forEach(look); for (const q of L.loot) { const o = this.found(P, q, now); if (o && !(this.asked.get(o.key)?.until > now)) look(o); } } for (const o of this.drops) if (o.what !== 'cash') look(o); return best;
  }
  /** Is there a wall of the house between somebody and a thing? */
  walled(P, a, b) { const I = this.app.game.world.interiors, [x0, z0] = I.local(P, a.x, a.z), [x1, z1] = I.local(P, b.x, b.z), dx = x1 - x0, dz = z1 - z0; for (const s of P.solids) { if (s.h < 2.5) continue; let t0 = 0, t1 = 1, ok = true; for (const [p, d, lo, hi] of [[x0, dx, s.x0, s.x1], [z0, dz, s.z0, s.z1]]) { if (Math.abs(d) < 1e-6) { if (p <= lo || p >= hi) ok = false; continue; } const u = (lo - p) / d, v = (hi - p) / d; t0 = Math.max(t0, Math.min(u, v)); t1 = Math.min(t1, Math.max(u, v)); } if (ok && t0 < t1 - 1e-6) return true; } return false; }

  mesh(o) { let m = this.pool[this.used]; if (!m) { m = new THREE.Mesh(o.geo, o.mat); m.matrixAutoUpdate = false; m.matrixWorldAutoUpdate = false; this.pool.push(m); this.group.add(m); } if (m.userData.o !== o) { m.userData.o = o; m.geometry = o.geo; m.material = o.mat; m.matrix.copy(o.m); m.matrixWorld.copy(o.m); } m.visible = true; this.used++; }
  hide(n) { for (let i = n; i < this.pool.length; i++) this.pool[i].visible = false; this.used = 0; }
  /** Show what is near enough. Once a frame, before the picture is made. */
  draw() {
    const eye = this.app.game.engine.camera.matrixWorld.elements, x = eye[12], z = eye[14], now = performance.now(); if (now > this.t) { this.t = now + 400; this.close = this.places.filter((P) => P.loot && P.mesh && Math.hypot(P.x - x, P.z - z) < SIGHT + P.r); } this.used = 0;
    for (const P of this.close) { if (!P.mesh?.visible) continue; const L = this.lot(P); for (const o of L.sale) if (Math.hypot(o.x - x, o.z - z) < SIGHT) this.mesh(o); for (const l of L.loot) { const o = this.found(P, l, now); if (o && Math.hypot(o.x - x, o.z - z) < SIGHT) this.mesh(o); } }
    for (const o of this.drops) if (Math.hypot(o.x - x, o.z - z) < 60) this.mesh(o); this.hide(this.used);
  }
}
