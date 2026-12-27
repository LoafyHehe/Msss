// Weapons in people's hands: draws one for everybody the crowd has drawn with one, and mine in front of my own eyes,
// where my body is only a shadow. In a headset mine is in the real right hand.

import * as THREE from 'three';
import { HOLD, gunGeometry, gunMesh } from './armory.js';
import { Hands, glove } from '../hands.js';
import { makeMaterial } from '../render/shaders.js';
import { mergeGeometries } from 'three/addons/utils/BufferGeometryUtils.js';
import { clamp, damp, lerp, smoothstep } from '../util.js';

const MOST = 32, NEAR = 0.5; // weapons at once; my own are drawn at half size and half as far off, so that they do not reach into walls
const HIP = { 1: [0.24, -0.27, -0.42], 2: [0.15, -0.17, -0.44], 7: [0.20, -0.13, -0.30] }, LONG = [0.15, -0.18, -0.30]; // right, up and back from the eyes
const v = (x, y, z) => new THREE.Vector3(x, y, z);
/** How a glove lies in the weapon's own space: where, which way the back of the hand and the wrist are. */
const lay = (x, y, z, back, wrist, left) => { const m = new THREE.Matrix4(), w = wrist.normalize(), b = back.multiplyScalar(left ? -1 : 1).normalize(), t = b.clone().cross(w).normalize(); m.makeBasis(w.clone().cross(t), w, t).setPosition(x, y, z); if (left) m.multiply(new THREE.Matrix4().makeScale(-1, 1, 1)); return m; };

/** A glove with a sleeve that goes down and out of the picture. */
function arm() { const g = new THREE.CylinderGeometry(0.047, 0.033, 0.42, 12, 1), d = v(0.10, 1, 0.30).normalize(); g.translate(0, 0.21, 0); g.applyQuaternion(new THREE.Quaternion().setFromUnitVectors(v(0, 1, 0), d)); g.translate(0.035, 0.085, 0.003); return mergeGeometries([glove(), g]); }

export class Holding {
  constructor(app) {
    this.app = app; this.game = app.game; this.group = new THREE.Group(); this.group.matrixAutoUpdate = false; this.game.engine.scene.add(this.group); this.pool = {}; this.n = 0; this.warm = 3; this.eye = new THREE.Matrix4(); this.m = new THREE.Matrix4(); this.a = new THREE.Matrix4(); this.e = new THREE.Euler(); this.q = new THREE.Quaternion(); this.x = v(0, 0, 0); this.y = v(0, 0, 0); this.z = v(0, 0, 0); this.s = v(1, 1, 1);
    this.dip = this.show = 0; this.kind = 0; this.gl = { mat: makeMaterial({ name: 'glove', color: 0x4a4e54, roughness: 0.85, side: THREE.DoubleSide, surface: 'totalEmissiveRadiance *= 0.45 + 0.85 * pow(0.5 + 0.5 * normalize(vWN).y, 1.5);' }), dim: false }; const geo = arm(); this.arms = [0, 1].map(() => { const h = new THREE.Mesh(geo, this.gl.mat); h.matrixAutoUpdate = false; h.frustumCulled = false; h.visible = false; this.group.add(h); return h; });
    this.right = lay(0, 0, 0, v(-1, 0, 0), v(0, 0, -1)); this.rightBat = lay(0, 0, 0.05, v(0, -1, 0), v(-1, 0, 0)); this.leftBat = lay(0, 0, -0.05, v(0, -1, 0), v(1, 0, 0), true); this.leftBy = lay(0.022, -0.018, 0.02, v(1, 0, 0.3), v(0.3, 0, -1), true); this.leftOn = {};
  }
  begin() { this.n = 0; for (const k in this.pool) this.pool[k].n = 0; }
  /** The next free mesh of a kind. */
  mesh(kind, where) { if (this.n >= MOST || !HOLD[kind]) return null; const p = (this.pool[`${kind}${where}`] ||= { n: 0, all: [] }); let m = p.all[p.n]; if (!m) { m = gunMesh(kind, where); p.all.push(m); this.group.add(m); } p.n++; this.n++; m.visible = true; return m; }
  put(kind, where, matrix) { const m = this.mesh(kind, where); if (m) { m.matrix.copy(matrix); m.matrixWorldNeedsUpdate = true; } }
  add(P) { const g = P.gun; if (g?.m && g.at === this.game.crowd.time) this.put(g.k, P.indoor > 0.5 ? 'room' : 'out', g.m); }
  end() { for (const k in this.pool) { const p = this.pool[k]; for (let i = p.n; i < p.all.length; i++) p.all[i].visible = false; } }
  /** Once a frame, after the crowd. */
  draw() {
    const A = this.app, G = this.game, C = G.crowd, L = G.engine.hideForProbe; if (L && !L.includes(this.group)) L.push(this.group); this.begin(); for (const h of this.arms) h.visible = false; this.mine(A, G); for (const P of C.armed) this.add(P); C.armed.length = 0;
    if (this.warm > 0) { this.warm--; this.m.makeScale(0, 0, 0).setPosition(G.engine.camera.position); for (const w of ['out', 'room']) this.put(2, w, this.m); this.arms[0].visible = true; this.arms[0].matrix.copy(this.m); this.arms[0].matrixWorldNeedsUpdate = true; } // its shaders are made now, not in the first fight
    this.end();
  }
  /** Mine, when I look through my own eyes. */
  mine(A, G) {
    const W = A.walker, P = W?.me, V = A.vr, now = performance.now(), dt = clamp((now - (this.was || now)) / 1000, 0, 0.1); this.was = now; const kind = P?.gun?.k || 0; if (!kind || !HOLD[kind] || !W.on || W.change || W.up || P.fall || G.showroom || A.watch?.on || A.ride?.on || G.rig.scope || (!G.rig.first && !V?.on)) { this.show = 0; return; } const where = W.place ? 'room' : 'out';
    if (V?.on) { this.real(V, kind, where, P.gun); return; } if (kind !== this.kind) { this.kind = kind; this.show = 0; } this.show = Math.min(1, this.show + dt / 0.25); this.dip = damp(this.dip, A.guns?.reloading ? 1 : 0, 9, dt);
    const cam = G.engine.camera, aim = W.aimK || 0, S = P.strike?.k === 3 && kind === 1 ? P.strike : null, H = HOLD[kind], hip = HIP[kind] || LONG, walk = Math.min(1, W.v / 2) * (1 - 0.85 * aim), f = P.phase * Math.PI * 4, kick = clamp(P.gun.kick || 0, 0, 1), down = 1 - smoothstep(0, 1, this.show) + this.dip * 0.75, sight = kind === 7 || kind === 1 ? hip : [0, -gunGeometry(kind).boundingBox.max.y - 0.012, kind === 2 ? -0.46 : -0.27];
    const x = lerp(hip[0], sight[0], aim) + Math.sin(f / 2) * 0.012 * walk, y = lerp(hip[1], sight[1], aim) - Math.abs(Math.sin(f / 2)) * 0.012 * walk - down * 0.20, z = lerp(hip[2], sight[2], aim) + kick * 0.045; let up = kick * 0.09 * (1 - aim * 0.6) - down * 0.55, turn = 0.035 * (1 - aim), roll = this.dip * 0.35, X = x, Y = y, Z = z; // turn: to the left
    if (kind === 1) { up += 0.95; turn = 0.25; if (S) { const u = clamp(S.t / S.last, 0, 1), k = smoothstep(0.15, 0.56, u), w = smoothstep(0, 0.15, u) * (1 - smoothstep(0.72, 1, u)); turn = lerp(turn, lerp(-1.5, 1.5, k), w); up = lerp(up, 0.12, w); X = lerp(x, lerp(0.30, -0.22, k), w); Y = lerp(y, -0.16, w); Z = lerp(z, -0.52, w); } }
    this.e.set(-up, Math.PI + turn, roll, 'YXZ'); this.q.setFromEuler(this.e); this.m.compose(this.x.set(X, Y, Z), this.q, this.s.set(1, 1, 1)); const r = Math.tan((cam.fov * Math.PI) / 360) / Math.tan((clamp(G.rig.fov, 40, 90) * Math.PI) / 360); this.a.makeScale(NEAR * r, NEAR * r, NEAR); this.eye.copy(cam.matrixWorld).multiply(this.a).multiply(this.m); /* the same size on the screen however far the view is zoomed */ this.put(kind, where, this.eye);
    Hands.prototype.shade.call(this.gl, where === 'room', G.env.night); const hand = (i, m) => { const h = this.arms[i]; h.visible = true; h.matrix.multiplyMatrices(this.eye, m); h.matrixWorldNeedsUpdate = true; }; if (kind === 1) { hand(0, this.rightBat); hand(1, this.leftBat); } else { hand(0, this.right); hand(1, H.fore ? (this.leftOn[kind] ||= lay(0, H.fore[0], H.fore[1], v(0, -1, 0), v(1, 0, -0.75), true)) : this.leftBy); }
  }
  /** In a headset: in the glove, along the ray of that controller. */
  real(V, kind, where, gun) {
    const r = V.rows.find((q) => q.side === 'right'); if (V.at !== 'foot' || !r?.matrix) return; const X = this.x, Y = this.y, Z = this.z, kick = clamp(gun.kick || 0, 0, 1); if (kind === 1 || !r.ray) Z.setFromMatrixColumn(r.matrix, 2).negate(); else Z.setFromMatrixColumn(r.ray, 2).negate(); Z.normalize();
    if (kind === 1 || !r.ray) Y.setFromMatrixColumn(r.matrix, 1); else Y.setFromMatrixColumn(r.ray, 1); X.crossVectors(Y, Z).normalize(); Y.crossVectors(Z, X); this.m.makeBasis(X, Y, Z).setPosition(this.s.setFromMatrixPosition(r.matrix)); if (kick) this.m.multiply(this.a.makeRotationX(-kick * 0.07)); this.m.premultiply(V.stand.matrixWorld); this.put(kind, where, this.m);
  }
}
