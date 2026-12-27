// The connection to the multiplayer server (src/index.js). Everyone's state goes through it; players
// never connect to each other. It reconnects by itself for as long as the page is open.

const PING = 20000, ALONE = 1000; // ms between pings; ms between reports while nobody is there to see them

export class Room {
  constructor() {
    this.tab = crypto.randomUUID?.() ?? `${Math.random()}${Math.random()}`.replace(/\D/g, ''); // lets the server replace this page's old connection after a dropout
    this.lobby = Number(new URLSearchParams(location.search).get('lobby')) || 0; this.max = 50; /* 0: the first with room */ this.me = null; this.others = new Map(); this.ws = null; this.up = false; this.tries = 0; this.mine = null; this.dirty = false; this.sentAt = -1e9; this.waiting = false; this.clock = null; this.cars = null; this.round = null; this.onUp = this.onList = this.onSweep = this.onSay = this.onRound = this.onCar = this.onArms = this.onLobby = () => {};
    setInterval(() => this.ping(), PING); addEventListener('online', () => this.retryNow()); document.addEventListener('visibilitychange', () => { if (!document.hidden) this.retryNow(); });
  }
  onConnection(fn) { this.onUp = fn; }
  /** fn gets { peers, joined, updated, left }. Opens the connection, so call it last. */
  onPeers(fn) { this.onList = fn; this.open(); }
  peers() { const all = [...this.others].map(([id, p]) => this.peer(id, p)); if (this.me) all.push({ peer: this.me, isMe: true, sameTab: true, kind: 'viewer', presence: this.mine }); return all; }
  peer(id, p, cars) { return { peer: id, isMe: false, sameTab: false, kind: 'viewer', presence: p, cars }; }
  /** Seconds on the server's clock, the same for everyone; null before the first connection. */
  get time() { return this.clock === null ? null : (performance.now() + this.clock) / 1000; }
  tell({ joined = [], updated = [], left = [] }) { this.onList({ peers: this.peers(), joined, updated, left }); }

  /** Replace what everyone knows about me. `cars` is the traffic I look after, sent along once. */
  async presence(p, cars = null) { this.mine = p; this.cars = cars || this.cars; this.dirty = true; this.flush(); }
  /** Send a chat message. It comes back through onSay, so everyone sees the same order. Returns false when offline. */
  say(text) { if (!this.up) return false; this.ws.send(JSON.stringify({ say: text })); return true; }
  /** Tag and hide and seek: start, join, leave, touch. */
  game(o) { if (this.up) this.ws.send(JSON.stringify(o)); }
  /** Seats and cars: sit, up, shove, take, npc. The answer comes back through onCar. */
  car(o) { if (!this.up) return false; this.ws.send(JSON.stringify(o)); return true; }
  /** Weapons: loot, hurt, down, died. The answers come back through onArms. */
  arms(o) { if (!this.up) return false; this.ws.send(JSON.stringify(o)); return true; }
  /** Everybody here, me included. */
  get size() { return this.up ? this.others.size + 1 : 0; }
  /** How full each lobby is: { max, players: [] }. */
  async lobbies() { const r = await fetch('/lobbies'); if (!r.ok) throw new Error('no list'); return r.json(); }
  go(n) { if (n === this.lobby && this.up) return; this.wish = this.lobby = n; this.down(); this.tries = 0; this.open(); }
  /** The address of this page leads friends to the same lobby. */
  settled(n) { this.lobby = n; const u = new URL(location.href); if (n > 1) u.searchParams.set('lobby', n); else u.searchParams.delete('lobby'); if (u.href !== location.href) history.replaceState(history.state, '', u); }
  /** Ask every other page to clear the road as well. */
  sweep() { this.cars = null; if (this.up) this.ws.send('{"sweep":1}'); }
  flush() {
    if (!this.dirty || !this.up || this.ws.bufferedAmount > 16384) return; // a slow line: skip this one, the next replaces it
    const now = performance.now(), wait = this.others.size ? 0 : this.sentAt + ALONE - now;
    if (wait > 0) { this.later ||= setTimeout(() => { this.later = 0; this.flush(); }, wait); return; }
    this.sentAt = now; this.dirty = false; this.ws.send(JSON.stringify(this.cars && this.others.size ? { ...this.mine, x: this.cars } : this.mine)); this.cars = null;
  }

  open() {
    clearTimeout(this.retry); this.retry = 0; const ws = (this.ws = new WebSocket(`${location.protocol === 'https:' ? 'wss' : 'ws'}://${location.host}/room?tab=${this.tab}${this.lobby ? `&lobby=${this.lobby}` : ''}`)); this.waiting = false;
    ws.onmessage = (e) => { if (e.data === 'pong') { this.waiting = false; return; } let m; try { m = JSON.parse(e.data); } catch { return; } this.hear(m); };
    ws.onclose = () => this.down();
  }
  hear(m) {
    if (m.t === 'ups') { const joined = [], updated = []; for (const [id, p, x] of m.u) { (this.others.has(id) || joined.some((q) => q.peer === id) ? updated : joined).push(this.peer(id, p, x)); } for (const [id, p] of m.u) this.others.set(id, p); this.onList({ peers: null, joined, updated, left: [] }); if (joined.length) this.flush(); } else if (m.t === 'hi') { const from = this.lobby; this.max = m.max || 50; this.settled(m.lobby || 1); this.onLobby(this.lobby, from); this.me = m.me; this.clock = m.now - performance.now(); this.others = new Map(m.peers); this.up = true; this.tries = 0; this.sentAt = -1e9; this.dirty = !!this.mine; this.onUp(true); this.tell({ joined: m.peers.map(([id, p]) => this.peer(id, p)) }); this.flush(); this.onRound((this.round = m.game || null)); this.onArms({ t: 'arms', taken: m.taken, downs: m.downs }); if (Array.isArray(m.said)) for (const s of m.said) if (!(s.at <= this.heard)) { this.heard = s.at; this.onSay(s, true); } } else if (m.t === 'say') { this.heard = m.at; this.onSay(m, false); } else if (m.t === 'sweep') { this.cars = null; this.onSweep(m.id); } else if (m.t === 'slow') this.onSay(null); else if (m.t === 'car') this.onCar(m); else if (m.t === 'loot' || m.t === 'hurt' || m.t === 'down' || m.t === 'died') this.onArms(m); else if (m.t === 'game') this.onRound((this.round = m.g), m.why); else if (m.t === 'up') { const known = this.others.has(m.id); this.others.set(m.id, m.p); this.tell({ [known ? 'updated' : 'joined']: [this.peer(m.id, m.p, m.x)] }); if (!known) this.flush(); } else if (m.t === 'out' && this.others.has(m.id)) { const p = this.others.get(m.id); this.others.delete(m.id); this.tell({ left: [this.peer(m.id, p)] }); }
  }
  down() {
    const ws = this.ws; if (ws) { ws.onmessage = ws.onclose = null; ws.close(); } this.ws = null; const was = this.up, gone = [...this.others].map(([id, p]) => this.peer(id, p)); this.up = false; this.me = null; this.others.clear(); if (was) { this.tell({ left: gone }); this.onUp(false); this.onRound((this.round = null)); }
    clearTimeout(this.retry); this.retry = setTimeout(() => this.open(), Math.min(30000, 1000 * 2 ** this.tries++) * (0.7 + Math.random() * 0.6));
  }
  retryNow() { if (this.retry && !this.ws) this.open(); }
  ping() { if (!this.up) return; if (this.waiting) { this.down(); return; } this.waiting = true; this.ws.send('ping'); }
}
