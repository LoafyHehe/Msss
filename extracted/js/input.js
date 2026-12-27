// Turns keys, gamepad and touch into one set of driving inputs.
// Keys are on or off, so steering and pedals are eased; sticks and triggers pass straight through.

import { ACTIONS } from './settings.js';
import { approach, clamp, lerp, smoothstep } from './util.js';

const DEAD = 0.09;
const curve = (v) => { const a = Math.abs(v); return a < DEAD ? 0 : Math.sign(v) * Math.pow((a - DEAD) / (1 - DEAD), 1.55); };
const PAD = { gearUp: 5, gearDown: 4, camera: 3, horn: 10, lights: 12, reset: 8, pause: 9, use: 2, games: 11, shove: 14, weapon: 13 }; // standard mapping
const EDGE = ['use', 'games', 'shove', 'weapon', 'music', 'gearUp', 'gearDown', 'camera', 'lights', 'reset', 'pause', 'chat'];

export class Input {
  constructor(settings, canvas) {
    this.settings = settings; this.down = new Set(); this.listeners = {}; this.steer = 0; this.throttle = 0; this.brake = 0; this.device = 'keys'; this.enabled = false; this.capture = null; this.padWas = new Uint8Array(20); this.nav = null; this.touch = { steer: 0, throttle: 0, brake: 0, handbrake: 0, on: false }; this.padIndex = -1; this.padBusy = false; /* a panel is using its buttons */ this.xr = null; /* a headset's own controllers */ this.foot = false; this.watching = false; this.onWatch = null; this.walk = { x: 0, y: 0, run: false, jump: false, analog: false }; /* out of the car */ this.armed = this.owns = false; /* a weapon in hand; any at all */ this.arms = { fire: false, aim: false, x: 0, y: 0, pad: false, touch: false }; this.mouse = { fire: false, aim: false, tap: false, on: false, skip: false }; this.canvas = canvas;
    addEventListener('keydown', (e) => this.key(e, true)); addEventListener('keyup', (e) => this.key(e, false)); addEventListener('blur', () => this.release());
    addEventListener('gamepadconnected', (e) => { this.padIndex = e.gamepad.index; }); addEventListener('gamepaddisconnected', () => { this.padIndex = -1; });
    let px = 0, py = 0, id = -1; canvas.addEventListener('pointerdown', (e) => { if (e.pointerType === 'touch' && this.touch.on && this.enabled) { /* a second finger looks around */ } const M = this.mouse; M.on = e.pointerType === 'mouse'; if (this.foot && this.enabled && M.on) { if (document.pointerLockElement) { if (!this.armed) this.onHit?.(e.button === 2 ? 2 : 1); } else { M.skip = !this.noLock; this.lock(); } } px = e.clientX; py = e.clientY; id = M.on && this.armed && !this.foot ? -1 : e.pointerId; /* from the car the left button shoots */ try { canvas.setPointerCapture(e.pointerId); } catch { /* pointer already gone */ } });
    document.addEventListener('pointerlockchange', () => { if (document.pointerLockElement === canvas) { this.locked = true; this.noLock = false; return; } if (this.locked && !this.letting && this.foot && this.enabled) this.fire('pause'); this.locked = this.letting = false; });
    canvas.addEventListener('pointermove', (e) => { if (document.pointerLockElement === canvas) { this.onDrag?.(clamp(e.movementX, -150, 150) * 0.62, clamp(e.movementY, -150, 150) * 0.62); return; } if (e.pointerType === 'mouse') { this.arms.x = e.clientX; this.arms.y = e.clientY; if (this.armed && !this.foot) { this.device = 'keys'; if (e.buttons & 2) this.onDrag?.(e.clientX - px, e.clientY - py); px = e.clientX; py = e.clientY; return; } } if (e.pointerId !== id) return; this.onDrag?.(e.clientX - px, e.clientY - py); px = e.clientX; py = e.clientY; }); const up = (e) => { if (e.pointerId === id) id = -1; }; canvas.addEventListener('pointerup', up); canvas.addEventListener('pointercancel', up);
    // Pointer events do not tell about a second button while the first is held; mouse events do.
    const press = (e) => { const M = this.mouse; if (!M.on) return; if (!e.buttons) M.skip = false; const ok = this.enabled && this.armed && !M.skip; M.fire = ok && (e.buttons & 1) > 0; M.aim = ok && (e.buttons & 2) > 0; if (M.fire || M.aim) this.device = 'keys'; if (M.fire && e.type === 'mousedown' && e.button === 0) M.tap = true; }; canvas.addEventListener('mousedown', press); addEventListener('mouseup', press);
    canvas.addEventListener('wheel', (e) => { e.preventDefault(); if (this.foot && this.owns && this.enabled) { const now = performance.now(); if (Math.abs(e.deltaY) < 4 || now - (this.wheelAt ?? -1e9) < 170) return; this.wheelAt = now; this.onWeapon?.(e.deltaY > 0 ? 1 : -1); return; } this.onZoom?.(e.deltaY); }, { passive: false }); canvas.addEventListener('contextmenu', (e) => e.preventDefault());
  }
  /** On foot the mouse turns the head: click once to take it, Esc to give it back. */
  lock() { if (document.pointerLockElement) return; try { this.canvas.requestPointerLock?.()?.catch?.(() => { this.noLock = true; }); } catch { /* dragging still works */ } }
  unlock() { if (document.pointerLockElement === this.canvas) { this.letting = true; document.exitPointerLock(); } }
  /** What to press for this, in words. */
  name(action) { if (this.xr) return { use: 'A', games: 'A', shove: 'A push of your hand', reset: 'A click of the right stick', weapon: 'The left trigger' }[action] || ''; return this.device === 'touch' ? { use: 'The door button', games: 'The Games button', shove: 'The Shove button', weapon: 'The Weapon button', reset: 'Reset', camera: 'Camera' }[action] || '' : this.device === 'pad' ? { use: 'X', games: 'Right stick press', shove: 'D-pad left', weapon: 'D-pad down', reset: 'Back', camera: 'Y' }[action] || '' : keyName(this.settings.v.keys[action][0]); }
  on(action, fn) { this.listeners[action] = fn; }
  fire(action) { this.listeners[action]?.(); }
  release() { this.down.clear(); this.walk.x = this.walk.y = 0; this.walk.run = this.walk.jump = false; this.touch.walk = 0; this.throttle = this.brake = 0; this.touch.steer = this.touch.throttle = this.touch.brake = this.touch.handbrake = 0; const A = this.arms, M = this.mouse; A.fire = A.aim = A.pad = A.touch = M.fire = M.aim = M.tap = M.skip = false; this.touch.fire = this.touch.aim = this.touch.tap = 0; }
  hitWith(k) { this.onHit?.(k); }
  /** The weapon for this frame: what is held down, and the place on the screen it points at. */
  shoot(P) {
    const A = this.arms, M = this.mouse, T = this.touch, on = this.enabled && this.armed, pad = on && this.foot && !!P && !this.padBusy, f = pad && (P.buttons[7]?.value || 0) > 0.4, a = pad && (P.buttons[6]?.value || 0) > 0.4, t = on && T.on && !!(T.fire || T.tap), ta = on && T.on && !!T.aim; if (f || a) this.device = 'pad'; else if (t) this.device = 'touch';
    A.fire = on && (M.fire || M.tap || f || t); A.aim = on && (M.aim || a || ta); A.pad = f || a; A.touch = t || ta; M.tap = false; T.tap = 0; if (document.pointerLockElement === this.canvas || this.device !== 'keys') { A.x = innerWidth / 2; A.y = innerHeight / 2; }
  }
  /** Wait for the next key and hand it over: used by the key binding menu. */
  listen(fn) { this.capture = fn; }

  key(e, down) {
    if (this.capture) { if (down) { e.preventDefault(); e.stopPropagation(); const fn = this.capture; this.capture = null; fn(e.code === 'Escape' ? null : e.code); } return; }
    if (e.target?.type === 'text' && e.code !== 'Escape') return; const keys = this.settings.v.keys; let hit = null; for (const a in keys) if (keys[a][0] === e.code || keys[a][1] === e.code) { hit = a; break; }
    if (!down) { this.down.delete(e.code); return; } if (e.metaKey || e.altKey) return;
    if (hit === 'pause' || e.code === 'Escape') { if (!e.repeat) { e.preventDefault(); this.fire('pause'); } return; } if (this.enabled && this.foot && !hit && /^Digit[1-9]$/.test(e.code) && !e.repeat) { e.preventDefault(); this.onDigit?.(Number(e.code[5])); return; } if (hit === 'games' && !this.enabled) { if (!e.repeat) { e.preventDefault(); this.fire('games'); } return; } if (!this.enabled || !hit) return;
    e.preventDefault(); this.device = 'keys'; if (e.repeat) return; if (this.watching && !e.repeat && this.onWatch?.(hit)) return; this.down.add(e.code); if (this.foot) { if (hit === 'handbrake') this.walk.jump = true; if (hit === 'gearDown') this.onHit?.(1); if (hit === 'lights') this.onHit?.(2); if (hit === 'gearUp' || hit === 'gearDown' || hit === 'lights') return; } if (EDGE.includes(hit)) this.fire(hit);
  }
  held(action) { const k = this.settings.v.keys[action]; return this.down.has(k[0]) || (k[1] !== '' && this.down.has(k[1])); }

  /** Fill the game's input for this frame. */
  update(dt, game) {
    if (this.foot) { this.onFoot(dt, game); return; } this.shoot(null);
    const out = game.input, v = Math.abs(game.phys.vlong), sens = this.settings.v.play.steering / 100, P = this.gamepad(); let steer = 0, thr = 0, brk = 0, hand = 0;
    if (this.enabled) {
      // Keys: the wheel turns quickly at walking pace and gently at speed, and unwinds faster than it winds on.
      const want = (this.held('right') ? 1 : 0) - (this.held('left') ? 1 : 0), fast = smoothstep(4, 42, v), wind = lerp(3.6, 1.55, fast) * sens, back = lerp(6.5, 4.2, fast); const cross = want !== 0 && this.steer * want < 0; this.steer = approach(this.steer, want, (want === 0 || cross ? back : wind) * dt);
      this.throttle = approach(this.throttle, this.held('throttle') ? 1 : 0, (this.held('throttle') ? 4.5 : 9) * dt); this.brake = approach(this.brake, this.held('brake') ? 1 : 0, (this.held('brake') ? 4.0 : 10) * dt);
      const s = this.steer; steer = Math.sign(s) * Math.pow(Math.abs(s), 1.12); thr = this.throttle; brk = this.brake; hand = this.held('handbrake') ? 1 : 0;
      if (P) { const x = curve(P.axes[0] || 0), t = P.buttons[7]?.value || 0, b = P.buttons[6]?.value || 0; if (Math.abs(x) > 0.02 || t > 0.05 || b > 0.05) this.device = 'pad'; if (this.device === 'pad') { if (Math.abs(x) > Math.abs(steer)) steer = clamp(x * lerp(1, sens, 0.7), -1, 1); thr = Math.max(thr, t); brk = Math.max(brk, b); } if (P.buttons[0]?.pressed && !this.padBusy) hand = 1; const lx = P.axes[2] || 0, ly = P.axes[3] || 0; if (Math.abs(lx) > 0.15 || Math.abs(ly) > 0.15) this.onDrag?.(lx * 620 * dt, ly * 420 * dt); }
      const X = this.xr; if (X) { if (X.steer || X.throttle > 0.05 || X.brake > 0.05) this.device = 'pad'; if (X.wheel) steer = X.steer; else if (Math.abs(X.steer) > Math.abs(steer)) steer = clamp(X.steer * lerp(1, sens, 0.7), -1, 1); thr = Math.max(thr, X.throttle); brk = Math.max(brk, X.brake); hand = Math.max(hand, X.handbrake); }
      const T = this.touch; if (T.on) { if (T.steer) steer = clamp(T.steer * sens, -1, 1); thr = Math.max(thr, T.throttle); brk = Math.max(brk, T.brake); hand = Math.max(hand, T.handbrake); if (T.throttle || T.brake || T.steer) this.device = 'touch'; }
    } else { this.steer = approach(this.steer, 0, 5 * dt); this.throttle = this.brake = 0; }
    out.steer = steer; out.throttle = thr; out.brake = brk; out.handbrake = hand; this.horn = this.enabled && (this.held('horn') || !!P?.buttons[PAD.horn]?.pressed || !!this.touch.horn || !!this.xr?.horn); this.back = this.enabled && (this.held('lookBack') || (!!P?.buttons[1]?.pressed && !this.padBusy));
  }
  onFoot(dt, game) {
    const w = this.walk, out = game.input, P = this.gamepad(), T = this.touch, X = this.xr; out.steer = out.throttle = out.brake = 0; out.handbrake = 1; this.steer = this.throttle = this.brake = 0; this.horn = false; this.back = this.enabled && this.held('lookBack'); w.x = w.y = 0; w.run = w.analog = false; this.shoot(P); if (!this.enabled) { w.jump = false; return; }
    w.x = (this.held('right') ? 1 : 0) - (this.held('left') ? 1 : 0); w.y = (this.held('throttle') ? 1 : 0) - (this.held('brake') ? 1 : 0); w.run = this.held('gearUp'); const stick = (x, y, run) => { if (Math.hypot(x, y) < 0.14) return; w.x = x; w.y = y; w.analog = true; w.run = w.run || run; };
    if (P) { const x = P.axes[0] || 0, y = P.axes[1] || 0, lx = P.axes[2] || 0, ly = P.axes[3] || 0; if (Math.hypot(x, y) > 0.2) this.device = 'pad'; if (this.device === 'pad') stick(x, -y, (!this.armed && (P.buttons[7]?.value || 0) > 0.4) || !!P.buttons[10]?.pressed); if (Math.abs(lx) > 0.12 || Math.abs(ly) > 0.12) this.onDrag?.(lx * 640 * dt, ly * 430 * dt); } if (T.on && T.walk) stick(T.wx, T.wy, T.walk > 0.97); if (X) { stick(X.mx, X.my, X.run); if (X.jump) w.jump = true; X.jump = false; }
  }
  gamepad() {
    if (!navigator.getGamepads) return null; let P = null; try { const l = navigator.getGamepads(); P = this.padIndex >= 0 ? l[this.padIndex] : null; if (!P) for (const g of l) if (g && g.connected) { P = g; this.padIndex = g.index; break; } } catch { return null; /* blocked in this frame */ } if (!P) return null;
    for (let i = 0; i < 17; i++) { const now = P.buttons[i]?.pressed ? 1 : 0; if (now && !this.padWas[i]) this.press(i); this.padWas[i] = now; } const y = P.axes[1] || 0; if (!this.enabled) { const n = y < -0.6 ? -1 : y > 0.6 ? 1 : 0; if (n && !this.stick) this.nav?.(n < 0 ? 'up' : 'down'); this.stick = n; } return P;
  }
  press(i) {
    this.device = 'pad'; if (!this.enabled) { const n = { 12: 'up', 13: 'down', 14: 'left', 15: 'right', 0: 'ok', 1: 'back', 9: 'pause' }[i]; if (n === 'pause') this.fire('pause'); else if (n) this.nav?.(n); return; }
    if (i === 13 && this.foot && this.owns && !this.padBusy && !this.watching) { this.fire('weapon'); return; } if (this.onPad?.(i)) return; if (this.watching && this.onWatch?.({ 4: 'left', 5: 'right', 1: 'use', 14: 'left', 15: 'right' }[i])) return; if (this.foot) { if (i === 0) this.walk.jump = true; if (i === 5) this.onHit?.(1); if (i === 4) this.onHit?.(2); if (i === 4 || i === 5 || i === 10 || i === 12) return; } for (const a of EDGE) if (PAD[a] === i && a !== 'weapon') this.fire(a);
  }
}

const NAMES = { ArrowUp: '↑', ArrowDown: '↓', ArrowLeft: '←', ArrowRight: '→', Space: 'Space', ShiftLeft: 'Left Shift', ShiftRight: 'Right Shift', ControlLeft: 'Left Ctrl', ControlRight: 'Right Ctrl', AltLeft: 'Left Alt', AltRight: 'Right Alt', Escape: 'Esc', Enter: 'Enter', Backspace: 'Backspace', Tab: 'Tab', Comma: ',', Period: '.', Slash: '/', Semicolon: ';', Quote: "'", BracketLeft: '[', BracketRight: ']', Backslash: '\\', Minus: '-', Equal: '=', Backquote: '`', CapsLock: 'Caps Lock' };
export const keyName = (code) => (!code ? '' : NAMES[code] || code.replace(/^Key|^Digit/, '').replace(/^Numpad/, 'Num '));
export { ACTIONS };
