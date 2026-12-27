// The game in a headset: the view from the driver's seat, from my own feet, or from behind whoever I
// watch, once for each eye, with the head free to move. The game runs its own WebXR session, because its picture goes through its own passes
// (render/engine.js); three.js's built-in XR support stays off. Menus stay on the normal screen,
// and a small board in view shows what has to be read inside the headset.

import * as THREE from 'three';
import { clamp, damp, wrapAngle } from './util.js';
import { Hands } from './hands.js';
import { Dash } from './dash.js';
import { buzz } from './hands.js';

const NEAR = 0.06, FAR = 9500;
const STAND = [0, 1.65, 0]; // where the eyes are on foot, whether the player sits or stands: wherever the head was when the view was last centred
const SNAP = Math.PI / 6, HOLD = 700; // one turn of the view; ms to hold Y
export const SMALL = /OculusBrowser|Quest|Pico|Android|Wolvic/i.test(navigator.userAgent); // the headset itself does the drawing
const ALONE = /OculusBrowser|Quest|Pico|Wolvic/i.test(navigator.userAgent);
const lower = (order, a, b) => order[Math.min(order.indexOf(a), order.indexOf(b))];
const pause = () => new Promise((done) => setTimeout(done, 0));

/** Is there a headset? Asked before the drawing context is made, so that it can suit the headset. */
export async function headsetReady() {
  if (!navigator.xr?.isSessionSupported) return false;
  try { return await Promise.race([navigator.xr.isSessionSupported('immersive-vr'), new Promise((done) => setTimeout(() => done(false), 1500))]); } catch { return false; }
}
/** A headset's own browser hands back depth from an earlier picture, and loses half the scene once edges are smoothed with MSAA. So there: nothing that reads depth, and no MSAA, in the headset or on its flat screen. */
export function forDevice(g) { return !ALONE ? g : { ...g, aa: g.aa === 'off' ? 'off' : 'fxaa', ao: 'off', shafts: false, blur: 0, detail: false, reflections: lower(['off', 'low', 'medium', 'high', 'ultra'], g.reflections, 'medium') }; }
/** Two pictures at 72 to 120 a second: a late one shows as black patches when the head turns, so leave out what costs most and shows least. `easy`: the headset still could not keep up. */
export function forHeadset(g, easy) {
  return { ...g, dynamic: true, detail: false, ao: 'off', shafts: false, blur: 0, bloom: 0, aa: ALONE ? 'fxaa' : 'msaa2', shadows: easy || g.shadows === 'off' ? 'off' : 'headset', reflections: lower(['off', 'low', 'medium', 'high', 'ultra'], g.reflections, 'low'), distance: Math.min(g.distance, easy ? 50 : SMALL ? 55 : 75), vegetation: Math.min(g.vegetation, easy ? 10 : SMALL ? 20 : 45), traffic: Math.min(g.traffic, easy ? 20 : SMALL ? 30 : 50), weatherFx: SMALL || easy ? lower(['off', 'low', 'high'], g.weatherFx, 'low') : g.weatherFx, mud: SMALL || easy ? lower(['off', 'dust', 'full'], g.mud, 'dust') : g.mud };
}

export class Vr {
  constructor(app) {
    this.app = app; this.available = false; this.on = false; this.busy = false; this.session = null; this.pose = null; this.fresh = true; this.was = {}; this.last = 0; this.board = new Board(); app.game.engine.uploads.add(this.board.tex); this.hand = new Hands(); this.dash = new Dash(app); app.game.engine.uploads.add(this.dash.tex); this.easy = false; this.slow = 0; this.rows = []; this.told = false;
    this.stand = new THREE.Group(); /* what the headset is fixed to outside the car */ this.stand.add((this.veil = veil())); this.at = null; this.turn = this.fy = this.facing = 0; this.blink = this.dark = 0; this.slideX = this.slideZ = 0; this.head = new THREE.Vector3(); this.gaze = 0; this.keys = {}; this.yAt = 0; this.flick = 0; this.far = 0; this.seen = new THREE.Vector3(); this.aimAt = 0;
    this.origin = new THREE.Matrix4(); this.seat = new THREE.Matrix4(); this.m = new THREE.Matrix4(); this.flip = new THREE.Matrix4().makeRotationY(Math.PI); this.s = new THREE.Vector3(); this.e = new THREE.Euler(); this.q = new THREE.Quaternion(); this.v = new THREE.Vector3();
    this.eyes = [0, 1].map(() => ({ cam: new THREE.PerspectiveCamera(90, 1, NEAR, FAR), x: 0, y: 0, w: 1, h: 1 })); this.look(); navigator.xr?.addEventListener?.('devicechange', () => this.look());
  }
  async look() { const ok = await headsetReady(); if (ok !== this.available) { this.available = ok; const n = this.app.menus?.name; if ((n === 'main' || n === 'pause') && !this.on) this.app.menus.show(n); } }
  toggle() { if (this.on) this.end(); else this.enter(); }

  /** Must be called from a click: browsers insist on it. */
  async enter() {
    if (this.on || this.busy) return; this.busy = true; const A = this.app, G = A.game, E = G.engine; let S = null;
    try {
      S = await navigator.xr.requestSession('immersive-vr'); const gl = E.r.getContext(); await gl.makeXRCompatible?.();
      const layer = new XRWebGLLayer(S, gl, { antialias: false, depth: false, stencil: false, alpha: false, framebufferScaleFactor: SMALL ? clamp(A.settings.v.graphics.headset / 100, 0.5, 1.2) : clamp(A.settings.v.graphics.scale * 0.0085, 0.55, 1) /* headsets ask for up to ten million pixels a picture */ }); S.updateRenderState({ baseLayer: layer, depthNear: NEAR, depthFar: FAR }); try { layer.fixedFoveation = 0; /* the scene is drawn elsewhere, so it would only make the sides blocky */ } catch { /* not every headset has it */ }
      this.space = await S.requestReferenceSpace('local'); this.space.addEventListener?.('reset', () => { this.fresh = true; });
      this.session = S; if (SMALL) this.rate(72); this.on = true; this.fresh = true; this.pose = null; this.was = {}; S.addEventListener('end', () => this.ended()); S.addEventListener('visibilitychange', () => { if (S.visibilityState === 'hidden' && A.state === 'drive') A.pause(); });
      this.mode = G.rig.mode; G.rig.mode = 'cockpit'; G.headset = this; E.startXr(layer); this.first = G.rig.first; this.at = null; if (!E.hideForProbe.includes(this.stand)) E.hideForProbe.push(this.stand); if (A.state === 'pause') A.resume(); else if (A.state !== 'drive') A.drive(); this.settle(); if (A.settings.v.graphics.detail) await G.world.fine.setOn(false, pause); this.slow = 0; G.applyGraphics(); await G.ready(); if (!this.on) { this.busy = false; return; } // everything is built before the first picture, or the headset would go black while it waits
      this.last = this.since = performance.now(); if (!this.told) { this.told = true; A.toast('Reach for the wheel or the gear stick and squeeze the grip buttons to hold it. The red button on the dash opens the admin panel. Hold Y to get out', 9); } S.requestAnimationFrame((t, f) => this.frame(t, f));
    } catch (e) { console.warn('VR did not start', e); A.toast(e?.name === 'NotAllowedError' ? 'The browser did not allow VR. Click the button once more.' : 'The headset did not answer. Is it on and connected?', 5); if (this.on) this.ended(); try { await S?.end(); } catch { /* it had ended already */ } }
    this.busy = false;
  }
  end() { this.session?.end().catch(() => {}); }
  ended() {
    if (!this.on) return; const A = this.app, G = A.game; this.on = false; this.session = null; this.pose = null; G.headset = null; A.input.xr = null; this.board.mesh.removeFromParent(); this.hand.group.removeFromParent(); this.dash.close(); this.dash.group.removeFromParent(); this.stand.removeFromParent(); this.hand.drop(G.car); G.engine.stopXr(); G.rig.mode = this.mode; G.rig.first = this.first; if (A.watch?.on) { A.watch.mode = this.mode; G.rig.mode = 'chase'; } G.rig.snap = true; A.applyGraphics(); A.last = performance.now(); if (A.state === 'drive') A.pause(); else A.menus.refresh();
  }
  /** Where my head and hands are, for my own body and for everybody else: pitch, yaw, then place, turn and grip of the left hand and of the right one, in the car's or the body's own space. */
  body() {
    if (!this.on || !this.pose || (this.at !== 'car' && this.at !== 'foot')) return null; const W = this.app.walker, foot = this.at === 'foot', out = new Array(18).fill(0), r3 = (v) => Math.round(v * 1000) / 1000, yaw = foot ? W.yaw : this.app.game.carState.yaw; out[0] = r3(clamp(this.tip || 0, -1.5, 1.5)); out[1] = r3(wrapAngle(this.facing - yaw));
    const m = (this.bm ||= new THREE.Matrix4()), b = (this.bi ||= new THREE.Matrix4()), p = (this.bp ||= new THREE.Vector3()), q = (this.bq ||= new THREE.Quaternion()), s = (this.bs ||= new THREE.Vector3()); if (foot) b.makeRotationY(W.yaw).setPosition(W.x, W.y, W.z).invert(); for (const r of this.rows) { if (!r.matrix || (!foot && this.hand.of[r.side].held)) continue; m.copy(r.matrix); if (foot) m.premultiply(this.stand.matrixWorld).premultiply(b); m.decompose(p, q, s); if (p.length() > 5) continue; const o = r.side === 'left' ? 2 : 10; out[o] = r3(p.x); out[o + 1] = r3(p.y); out[o + 2] = r3(p.z); out[o + 3] = r3(q.x); out[o + 4] = r3(q.y); out[o + 5] = r3(q.z); out[o + 6] = r3(q.w); out[o + 7] = r3(clamp(r.squeeze, 0, 1)); } return out;
  }
  /** Ask for fewer pictures a second, where the headset offers a choice. */
  rate(hz) { const S = this.session, r = S?.supportedFrameRates; if (r && [...r].includes(hz) && S.frameRate !== hz) S.updateTargetFrameRate?.(hz)?.catch?.(() => {}); }
  recentre() { this.fresh = true; }
  /** The eyes' place in the space the board, the gloves and the panel live in: the car's own, or `stand`. */
  get eye() { return this.at === 'car' ? this.app.game.car.meta.eye : STAND; }
  get root() { return this.at === 'car' ? this.app.game.car.root : this.stand; }
  /** In the car, on foot or watching somebody? After a change everything moves over, behind closed eyes. */
  settle() {
    const A = this.app, G = A.game, R = G.rig, at = (A.watch?.on && A.watch.spot) || A.ride?.on ? 'watch' : A.walker?.on ? 'foot' : 'car'; if (at !== this.at) {
      const was = this.at; this.at = at; if (was) { this.blink = 1; this.hand.drop(G.car); if (this.dash.open) this.dash.close(); } G.engine.scene.add(this.stand); this.slideX = this.slideZ = 0; this.far = 0; this.board.turn = null; R.mode = at === 'watch' ? 'chase' : 'cockpit'; R.snap = true;
      if (at === 'foot') { R.first = true; this.turn = this.fy = R.fy; if (was === 'car' && !this.walked) { this.walked = true; A.toast('Left stick walks, right stick turns. A gets in or talks, X jumps and climbs, hold Y for the panel. Swing your fists to fight. The left trigger changes weapon, the right one fires', 9); } } else if (at === 'watch') this.turn = this.spot.yaw;
    } const r = this.root; if (this.hand.group.parent !== r) r.add(this.board.mesh, this.hand.group, this.dash.group); this.hand.shade(at === 'foot' && !!A.walker.place, G.env.night);
  }
  /** Turn on the spot, round the head and not round the feet. */
  snap(a) { const x = this.head.x, z = this.head.z, c = Math.cos(this.turn), s = Math.sin(this.turn); this.turn = wrapAngle(this.turn + a); const k = Math.cos(this.turn), n = Math.sin(this.turn); this.slideX = clamp(this.slideX + (c - k) * x + (s - n) * z, -0.6, 0.6); this.slideZ = clamp(this.slideZ + (c - k) * z - (s - n) * x, -0.6, 0.6); }
  /** On my own feet. The body goes where the sticks say; the view turns with the head and in steps. */
  onFoot(dt) {
    const W = this.app.walker, R = this.app.game.rig, d = wrapAngle(R.fy - this.fy); if (Math.abs(d) > 1e-4) this.turn = wrapAngle(this.turn + d); /* put somewhere else, or turned with a mouse */ if (W.v > 0.5) { this.slideX = damp(this.slideX, 0, 2, dt); this.slideZ = damp(this.slideZ, 0, 2, dt); } this.stand.position.set(W.x + this.slideX, R.footY ?? W.y, W.z + this.slideZ); this.stand.rotation.y = this.turn;
  }
  /** Behind the one I watch, level, and slow to turn: a view that swings by itself makes people sick. */
  get spot() { return this.app.watch?.on ? this.app.watch.spot : this.app.ride.view.spot; }
  behind(dt) {
    const G = this.app.game, S = this.spot, W = G.world, far = S.foot ? 2.6 : 6.5, up = S.foot ? 2.25 : 2.6; if (Math.hypot(S.x - this.seen.x, S.z - this.seen.z) > 12 || !this.far) { this.turn = S.yaw; this.far = far; this.blink = 1; } this.seen.set(S.x, S.y, S.z); this.turn = wrapAngle(this.turn + wrapAngle(S.yaw - this.turn) * (1 - Math.exp(-1.2 * dt))); const s = Math.sin(this.turn), c = Math.cos(this.turn), q = (this.pt ||= { x: 0, y: 0, z: 0 }), step = far / 14; let d = far;
    for (let u = S.foot ? 0.4 : 2.6; u < far + 0.3; u += step) { q.x = S.x - s * u; q.z = S.z - c * u; const h = S.y + up; q.y = h - 0.6; if ((S.foot && W.interiors?.push(q, 0.16)) || W.colliders.blocks(S.x - s * u, h, S.z - c * u, 0.2)) { d = Math.max(S.foot ? 0.7 : 2.6, u - 0.35); break; } }
    this.far = damp(this.far, d, d < this.far ? 7 : 1.2, dt); const x = S.x - s * this.far, z = S.z - c * this.far, g = W.ground.sample(x, z, S.y + up + 1, (this.g ||= { y: 0 })); this.high = this.blink > 0.9 ? 0 : damp(this.high || 0, Math.max(0, g.y + 1.1 - S.y - up), 4, dt); this.stand.position.set(x, S.y + up + this.high - STAND[1], z); this.stand.rotation.y = this.turn;
  }

  frame(t, f) {
    if (!this.on) return; this.session.requestAnimationFrame((a, b) => this.frame(a, b)); if (this.app.lost) return; const p = f.getViewerPose(this.space); if (p) this.pose = p; this.hands(f); this.board.update(this.app); const now = performance.now(), ms = now - this.last, target = 1000 / (this.session.frameRate || 90); this.app.tick(now, target); this.keepUp(now, ms, target);
  }
  /** Fewer pixels are the first cure (engine.adapt). If that has run out and pictures still come late, drop shadows and far scenery once. */
  keepUp(now, ms, target) {
    const E = this.app.game.engine; if (this.easy || now - this.since < 4000 || ms > 250) return; this.slow = clamp(this.slow + (ms > target * 1.4 ? 1 : -2), 0, 400); if (this.slow > 150) { this.easy = true; this.rate(72); this.app.game.applyGraphics(); E.test = null; E.stuck = 0; E.hold = 90; }
  }
  /** Put the cameras where the eyes are. In the car the seat is part of it; the head moves within. */
  aim(car, camera) {
    const p = this.pose, X = this.app.game.engine.xr; if (!X) return; this.settle(); const now = performance.now(), dt = clamp((now - this.aimAt) / 1000, 0.001, 0.1), eye = this.eye, R = this.root; this.aimAt = now; if (this.at === 'foot') this.onFoot(dt); else if (this.at === 'watch') this.behind(dt); this.stand.updateMatrixWorld(true); this.dark = clamp(this.dark + (this.app.rounds?.blind ? 1 : -1) * dt * 3, 0, 1); this.blink = Math.max(0, this.blink - dt * 3.2); const k = Math.max(this.dark, Math.min(1, this.blink * 1.6)); this.veil.visible = k > 0.004; this.veil.material.uniforms.k.value = k; this.seat.compose(R.position, R.quaternion, this.s.set(1, 1, 1)).multiply(this.m.makeTranslation(eye[0], eye[1], eye[2])).multiply(this.flip); X.views.length = 0; if (!p) return;
    const put = (cam, rigid) => { this.m.fromArray(rigid.matrix).premultiply(this.origin).premultiply(this.seat).decompose(cam.position, cam.quaternion, this.s); cam.updateMatrixWorld(); };
    if (this.fresh) { this.fresh = false; const o = p.transform.position, r = p.transform.orientation; this.e.setFromQuaternion(this.q.set(r.x, r.y, r.z, r.w), 'YXZ'); this.origin.makeRotationY(this.e.y).setPosition(o.x, o.y, o.z).invert(); } // wherever the head is now is the driver's seat, facing the road
    let up = 0.5, side = 0.5; const L = X.layer; p.views.slice(0, 2).forEach((view, i) => {
      const E = this.eyes[i], c = E.cam, vp = L.getViewport(view), k = view.projectionMatrix; if (!vp || !vp.width) return; E.x = vp.x; E.y = vp.y; E.w = vp.width; E.h = vp.height; c.near = NEAR; c.far = FAR; c.projectionMatrix.fromArray(k); c.projectionMatrixInverse.copy(c.projectionMatrix).invert(); put(c, view.transform); up = Math.max(up, (1 + Math.abs(k[9])) / k[5]); side = Math.max(side, (1 + Math.abs(k[8])) / k[0]); X.views.push(E);
    });
    // One wide camera between the eyes decides what is near enough, and in sight, to be drawn at all.
    put(camera, p.transform); this.e.setFromQuaternion(camera.quaternion, 'YXZ'); this.facing = wrapAngle(this.e.y + Math.PI); this.tip = this.e.x; if (this.at === 'foot') { this.app.game.rig.fy = this.fy = this.facing; } up = Math.min(up * 1.08, 4); side = Math.min(side * 1.15, 5); camera.fov = THREE.MathUtils.radToDeg(2 * Math.atan(up)); camera.aspect = side / up; camera.near = NEAR; camera.updateProjectionMatrix();
  }
  /** The headset's own controllers. In the car: triggers are the pedals; the wheel is turned by hand, or with the left stick. On foot: the left stick walks, the right one turns. */
  hands(f) {
    this.settle(); const A = this.app, I = A.input, car = A.game.car, eye = this.eye, inCar = this.at === 'car', onFoot = this.at === 'foot', X = { steer: 0, throttle: 0, brake: 0, handbrake: 0, horn: false, wheel: false, mx: 0, my: 0, run: false, jump: false }; let any = false, k = 0, turn2 = 0; this.rows.length = 0; if (this.pose) { const o = this.pose.transform.position; this.head.set(o.x, o.y, o.z).applyMatrix4(this.origin).applyMatrix4(this.flip); this.gaze = wrapAngle(this.facing - (inCar ? A.game.carState.yaw : this.turn)); } // where the head is, from the eyes' place
    for (const s of this.session.inputSources || []) {
      const g = s.gamepad, h = s.handedness; if (!g || g.mapping !== 'xr-standard' || (h !== 'left' && h !== 'right')) continue; any = true; const b = (i) => g.buttons[i]?.value || 0, x = g.axes[2] ?? g.axes[0] ?? 0, a = Math.abs(x); if (h === 'right') { X.throttle = b(0); X.horn = inCar && !!g.buttons[3]?.pressed; turn2 = x; } else { X.brake = b(0); if (!inCar) { const y = g.axes[3] ?? g.axes[1] ?? 0; X.mx = x; X.my = -y; X.run = !!g.buttons[3]?.pressed; } else if (a > 0.1) X.steer = Math.sign(x) * Math.pow((a - 0.1) / 0.9, 1.5); }
      const at = s.gripSpace && f.getPose(s.gripSpace, this.space), m = ((this.gripM ||= [new THREE.Matrix4(), new THREE.Matrix4()])[k++ % 2]); if (at) m.fromArray(at.transform.matrix).premultiply(this.origin).premultiply(this.flip).premultiply(this.m.makeTranslation(eye[0], eye[1], eye[2])); const to = f.getPose(s.targetRaySpace, this.space), ray = to ? this.dash.of[h].ray.fromArray(to.transform.matrix).premultiply(this.origin).premultiply(this.flip).premultiply(this.m.makeTranslation(eye[0], eye[1], eye[2])) : null; this.rows.push({ side: h, matrix: at ? m : null, ray, squeeze: b(1), trigger: b(0), pad: g });
      for (const [i, act] of h === 'right' ? (inCar ? [[4, 'a'], [5, 'b']] : [[3, 'reset'], [4, 'a'], [5, 'b']]) : inCar ? [[3, 'reset'], [4, 'gearDown'], [5, 'seat']] : [[4, 'jump'], [5, 'seat']]) { const key = h + i, now = !!g.buttons[i]?.pressed; if (act === 'seat') this.holdY(now, g); else if (act === 'jump') X.jump = now && !this.was[key]; else if (now && !this.was[key]) { if (i === 4 && this.hand.of[h].stick && A.state === 'drive') { this.hand.letGo(car.stick); this.gearbox(A.game.phys.auto ? 'manual' : 'auto'); } else this.press(act); } this.was[key] = now; }
    }
    const turn = this.hand.update(car, this.rows, A.state === 'drive' ? this.box : null, clamp((performance.now() - this.last) / 1000, 0.001, 0.1), !inCar); if (turn !== null) { X.steer = turn; X.wheel = true; } this.dash.update(this.rows, this.hand, X, clamp((performance.now() - this.last) / 1000, 0.001, 0.1), this); if (inCar) for (const r of this.rows) { const h = this.hand.of[r.side]; if (h.tight && !h.held && !h.stick && !h.spent && !h.close && r.matrix) X.handbrake = 1; } // squeezed away from the wheel: the handbrake
    if (!inCar) { // a flick of the right stick: one step round, or the next one to watch
      const n = Math.abs(turn2) > 0.6 ? Math.sign(turn2) : Math.abs(turn2) < 0.35 ? 0 : this.flick; if (n && n !== this.flick && A.state === 'drive') { if (onFoot) this.snap(-n * SNAP); else A.watch?.next?.(n); } this.flick = n; const armed = onFoot && !!A.guns?.drawn, pull = onFoot && this.rows.some((r) => r.side === 'left' && r.trigger > (this.pulled ? 0.3 : 0.6)); if (pull && !this.pulled && A.state === 'drive' && !this.dash.open) A.guns?.next?.(1); this.pulled = pull; X.run = X.run || (!armed && (X.throttle > 0.4 || !!(this.hand.of.right.tight && !this.hand.of.right.spent))); if (!X.run) { X.mx *= 0.58; X.my *= 0.58; } X.throttle = X.brake = X.steer = 0; X.handbrake = 1; if (!onFoot) { X.mx = X.my = 0; X.run = X.jump = false; }
    }
    I.xr = any && A.state === 'drive' ? X : null; this.held = any;
  }
  /** What the stick may do to the gearbox. Moving it into a gear means: I shift by hand now. */
  get box() {
    return (this._box ||= {
      select: (g) => { const p = this.app.game.phys; if (p.auto && g === 0) return true; if (!p.select(g)) return false; if (p.auto) { this.gearbox('manual'); p.select(g); } return true; },
      took: () => { if (this.app.game.phys.auto) this.app.toast('Automatic. Move the stick into a gear to shift by hand', 4); },
      no: (g) => { const now = performance.now(); if (now - (this.noAt || 0) > 2500) { this.noAt = now; this.app.toast(g < 0 ? 'Stop before you go into reverse' : `Too fast for gear ${g}`, 1.6); } },
    });
  }
  gearbox(kind) { const A = this.app; A.settings.set('play', 'gearbox', kind); A.game.phys.auto = kind === 'auto'; A.toast(kind === 'auto' ? 'Automatic' : 'Manual. Press A or X while you hold the stick for automatic', 4); }
  /** Y: a tap centres the view, a long press gets out of the car, or shows the panel where there is no red button. */
  holdY(now, pad) {
    const t = performance.now(), A = this.app; if (now && !this.was.left5) this.yAt = t; if (now && this.yAt && t - this.yAt > HOLD && A.state === 'drive') { this.yAt = 0; buzz(pad, 0.7, 50); if (this.at === 'car') { if (A.walker?.getOut()) A.audio.shot('thump', 0.4, 1.05); } else if (A.admin.isOpen) this.dash.close(); else A.admin.open(); } if (!now && this.yAt) { this.yAt = 0; this.recentre(); }
  }
  press(act) {
    const A = this.app, I = A.input; if (A.state !== 'drive') { if (act === 'a') { if (A.state === 'pause') A.resume(); else A.drive(); } else if (act === 'b') this.end(); return; } if (act === 'b' && this.dash.open) this.dash.close(); else if (this.at === 'watch' && A.ride.on) { if (act === 'a') I.fire('use'); else if (act === 'b') I.fire('pause'); } else if (this.at === 'watch' && A.watch.free && act !== 'reset') A.watch.stop(); else if (act === 'b') I.fire('pause'); else if (this.at === 'watch') return; else if (act === 'a') I.fire(A.hud.promptText ? 'use' : A.hud.askText ? 'games' : this.at === 'car' ? 'gearUp' : 'use'); else I.fire(act);
  }
}

/** Black over the whole view: between two places, and for whoever counts while the others hide. */
function veil() { const m = new THREE.Mesh(new THREE.PlaneGeometry(2, 2), new THREE.ShaderMaterial({ transparent: true, depthTest: false, depthWrite: false, uniforms: { k: { value: 0 } }, vertexShader: 'void main() { gl_Position = vec4(position.xy, 0.0, 1.0); }', fragmentShader: 'uniform float k; void main() { gl_FragColor = vec4(0.0, 0.0, 0.0, k); }' })); m.frustumCulled = false; m.renderOrder = 997; m.visible = false; return m; }

/** The newest messages: beside the mirror in the car, ahead of the eyes elsewhere, or in the middle what to do while paused. */
class Board {
  constructor() {
    const c = (this.c = document.createElement('canvas')); c.width = 1024; c.height = 512; this.x = c.getContext('2d'); this.tex = new THREE.CanvasTexture(c); this.tex.generateMipmaps = false; this.tex.minFilter = THREE.LinearFilter; this.gain = { value: 1 }; this.key = ''; this.turn = null; this.go = false;
    this.mesh = new THREE.Mesh(new THREE.PlaneGeometry(1, 0.5), new THREE.ShaderMaterial({ transparent: true, depthTest: false, depthWrite: false, uniforms: { t: { value: this.tex }, k: this.gain }, vertexShader: 'varying vec2 u; void main() { u = uv; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying vec2 u; uniform sampler2D t; uniform float k; void main() { vec4 c = texture2D(t, u); if (c.a < 0.01) discard; gl_FragColor = vec4(c.rgb * k + 0.002, c.a); }' })); this.mesh.rotation.y = Math.PI; this.mesh.renderOrder = 999; this.mesh.frustumCulled = false; this.mesh.visible = false;
  }
  update(app) {
    const G = app.game, V = app.vr, inCar = V.at === 'car', eye = V.eye, m = this.mesh, driving = app.state === 'drive', now = performance.now(), T = app.trial; let title = '', lines = [], round = '', prompt = '';
    if (!driving) { title = app.state === 'result' ? 'Finished' : 'Paused'; lines = app.vr.held ? ['A: go on', 'B: leave VR', 'Squeeze the grips to hold the wheel or the gear stick', 'Y on the left hand: centre the view. Hold it to get out', 'All other menus are on the normal screen'] : ['A on the gamepad, or Esc: drive on', 'Y on the gamepad, or C: sit straight again', 'All other menus are on the normal screen']; }
    else { if (T.state === 'count') title = String(Math.max(1, Math.ceil(T.count - 0.4))); else if (now < app.toastEnd) title = app.toastText; round = app.hud.roundText || ''; const ask = app.hud.promptText || app.hud.askText; if (ask) prompt = `A: ${ask}`; if (app.hud.shoveText && V.at !== 'watch') lines = [`Push with your hand: ${app.hud.shoveText.toLowerCase()}`]; if (V.at === 'watch') prompt = `${app.watch.name ? `Watching ${app.watch.name}. ` : ''}Right stick: next${app.watch.free ? '. A: stop' : ''}`; const f = V.at === 'foot' && app.folk?.near; const C = app.chat; if (C.enabled) lines = [...lines, ...C.lines.slice(-4).filter((l) => now - l.at < 12000).map((l) => (l.id ? `${l.name}: ${l.text}` : l.text))]; if (f && now < f.lineT) lines = [...lines, `${f.name}: ${f.line}`]; if (!inCar && app.guns?.line) lines = [app.guns.line, ...lines]; }
    if (app.perf.on && app.perf.short) lines = [...lines, app.perf.short]; const key = `${driving}|${title}|${round}|${prompt}|${lines.join('|')}`, some = !!(title || round || prompt || lines.length); this.gain.value = clamp(2.6 - 2.3 * G.env.night, 0.3, 2.6); m.visible = some; m.scale.setScalar(driving ? 0.5 : 0.85); if (!inCar || app.rounds?.blind) this.ahead(V, driving); else if (driving) m.position.set(eye[0] - 0.42, eye[1] + (app.vr.dash.open ? 0.36 : 0.10), eye[2] + 1.05); else m.position.set(eye[0], eye[1] + 0.05, eye[2] + 1.15); if (inCar && !app.rounds?.blind) m.rotation.y = Math.PI; if (key === this.key) return; this.key = key;
    const x = this.x, F = '"Barlow Semi Condensed", "Arial Narrow", sans-serif'; x.clearRect(0, 0, 1024, 512); if (!m.visible) { this.tex.needsUpdate = true; return; } x.textBaseline = 'middle'; const rows = []; const wrap = (s, font, h, col) => { x.font = font; let row = ''; for (const w of s.split(' ')) { if (row && x.measureText(`${row} ${w}`).width > 940) { rows.push([row, font, h, col]); row = w; } else row = row ? `${row} ${w}` : w; } rows.push([row, font, h, col]); };
    if (title) wrap(title, `700 78px ${F}`, 92, '#ffffff'); if (round) wrap(round, `700 62px ${F}`, 76, '#ffc936'); if (prompt) wrap(prompt, `700 56px ${F}`, 70, '#ffffff'); for (const l of lines) wrap(l, `600 46px ${F}`, 60, '#e4eaec'); let tall = rows.reduce((a, r) => a + r[2], 0); while (tall > 470) tall -= rows.pop()[2]; let y = 256 - tall / 2; x.fillStyle = 'rgba(10, 14, 17, 0.80)'; x.beginPath(); x.roundRect(8, y - 18, 1008, tall + 36, 26); x.fill(); for (const [t, font, h, col] of rows) { x.font = font; x.fillStyle = col; x.fillText(t, 42, y + h / 2, 940); y += h; } this.tex.needsUpdate = true;
  }
  /** Out of the car: below the middle of the view, and after the eyes only once they have turned well away. */
  ahead(V, driving) {
    const m = this.mesh, h = V.head, e = V.eye, d = this.turn === null ? 9 : wrapAngle(V.gaze - this.turn); if (Math.abs(d) > 2) this.turn = V.gaze; else { if (Math.abs(d) > 0.5) this.go = true; if (this.go) { this.turn = wrapAngle(this.turn + d * 0.1); if (Math.abs(d) < 0.03) this.go = false; } } const a = this.turn, far = driving ? 1.25 : 1.1; m.position.set(e[0] + h.x + Math.sin(a) * far, e[1] + h.y + (!driving ? 0 : V.dash.open ? 0.40 : -0.30), e[2] + h.z + Math.cos(a) * far); m.rotation.y = Math.PI + a; m.scale.setScalar(driving ? 0.74 : 0.95);
  }
}
