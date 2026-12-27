// The gear stick between the seats. It follows the gearbox, and in a headset a hand can take hold of
// it and move it through its gate: 1 3 5 7 away from you, 2 4 6 R towards you.

import * as THREE from 'three';
import { mergeGeometries } from 'three/addons/utils/BufferGeometryUtils.js';
import { makeMaterial } from '../render/shaders.js';
import { clamp, damp } from '../util.js';

const FEET = { sedan: [0.51, 0.135], sports: [0.41, -0.055], suv: [0.73, 0.175] }; // height of the console and how far forward, per car
const X = -0.035, LONG = 0.20;                 // to the right of the middle; from the console up to the knob
const STEP = 0.036, THROW = 0.05;              // between two lanes of the gate; from neutral to a gear
const FREE = 0.018, IN = 0.034;                // nearer to neutral than this the knob can change lanes; further out than this it is in gear
const lane = (i) => (1.5 - i) * STEP;          // the driver sits on the +x side, so first gear is there

export class Stick {
  constructor(gain) {
    const mat = (name, color, roughness, metalness = 0) => makeMaterial({ name, indoor: true, color, roughness, metalness });
    const boot = new THREE.LatheGeometry([[0.050, 0], [0.048, 0.012], [0.038, 0.030], [0.031, 0.050], [0.022, 0.068], [0.013, 0.082], [0.004, 0.084]].map(([r, y]) => new THREE.Vector2(r, y)), 20);
    const rod = new THREE.CylinderGeometry(0.0065, 0.0085, LONG, 10); rod.translate(0, LONG / 2, 0); const cap = new THREE.CylinderGeometry(0.014, 0.010, 0.022, 14); cap.translate(0, LONG - 0.026, 0);
    const knob = new THREE.SphereGeometry(0.026, 18, 14); knob.scale(1, 1.08, 1); knob.translate(0, LONG, 0);
    this.c = document.createElement('canvas'); this.c.width = this.c.height = 256; this.tex = new THREE.CanvasTexture(this.c); this.tex.colorSpace = THREE.SRGBColorSpace; const plate = new THREE.PlaneGeometry(0.17, 0.17); plate.rotateX(-Math.PI / 2); plate.rotateY(Math.PI);
    this.geo = { boot, rod: mergeGeometries([rod, cap]), knob, plate };
    this.mat = { boot: mat('stick-boot', 0x141416, 0.9), rod: mat('stick-rod', 0xb8bbc0, 0.28, 1), knob: mat('stick-knob', 0x1a1b1e, 0.35), plate: new THREE.ShaderMaterial({ uniforms: { t: { value: this.tex }, k: gain }, vertexShader: 'varying vec2 u; void main() { u = uv; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying vec2 u; uniform sampler2D t; uniform float k; void main() { gl_FragColor = vec4(texture2D(t, u).rgb * k * 0.45 + 0.002, 1.0); }' }) };
    this.group = new THREE.Group(); this.lever = new THREE.Group(); const put = (n, to) => { const e = new THREE.Mesh(this.geo[n], this.mat[n]); e.frustumCulled = false; e.renderOrder = 4; to.add(e); return e; }; put('plate', this.group).position.y = 0.003; put('boot', this.group); put('rod', this.lever); put('knob', this.lever); this.group.add(this.lever);
    this.foot = new THREE.Vector3(); this.knob = new THREE.Vector3(); this.x = 0; this.w = 0; this.col = 1; this.ox = this.oz = 0; this.held = false; this.gears = 0; this.at = 0;
  }
  /** Stand it in a car. Gives the cabin back without the small knob that is moulded into it. */
  fit(spec, cab) {
    const [y, z] = FEET[spec.model] || FEET.sedan; this.foot.set(X, y, z); this.group.position.copy(this.foot); this.held = false; if (this.gears !== spec.gears.length) { this.gears = spec.gears.length; this.paint(); }
    if (cab.userData.bare) return cab.userData.bare; const g = new THREE.BufferGeometry(), p = cab.attributes.position, m = cab.attributes.aM, i = cab.index.array, keep = []; for (const n in cab.attributes) g.setAttribute(n, cab.attributes[n]);
    const knob = (v) => m.getX(v) === 17 && Math.abs(p.getX(v) - X) < 0.03 && Math.abs(p.getZ(v) - z) < 0.04 && p.getY(v) > y - 0.04 && p.getY(v) < y + 0.13; for (let k = 0; k < i.length; k += 3) if (!(knob(i[k]) && knob(i[k + 1]) && knob(i[k + 2]))) keep.push(i[k], i[k + 1], i[k + 2]);
    g.setIndex(p.count > 65535 ? new THREE.Uint32BufferAttribute(keep, 1) : new THREE.Uint16BufferAttribute(keep, 1)); g.boundingSphere = cab.boundingSphere; return (cab.userData.bare = g);
  }
  /** The gate, printed round the boot. */
  paint() {
    const c = this.c.getContext('2d'), at = (i) => 128 - (lane(i) / 0.17) * 256; c.fillStyle = '#0c0e10'; c.fillRect(0, 0, 256, 256); c.strokeStyle = '#59626a'; c.lineWidth = 5; c.lineCap = 'round'; c.beginPath(); c.moveTo(at(0), 128); c.lineTo(at(3), 128);
    c.font = '700 50px "Barlow Semi Condensed", "Arial Narrow", sans-serif'; c.textAlign = 'center'; c.textBaseline = 'middle'; for (let i = 0; i < 4; i++) { const a = i * 2 + 1, b = i === 3 ? 'R' : a + 1; c.fillStyle = '#eef2f3'; if (a <= this.gears) { c.moveTo(at(i), 128); c.lineTo(at(i), 62); c.fillText(a, at(i), 32); } c.moveTo(at(i), 128); c.lineTo(at(i), 194); if (b === 'R') c.fillStyle = '#ff6a52'; c.fillText(b, at(i), 228); } c.stroke(); this.tex.needsUpdate = true;
  }
  /** Which gear is where the knob is now: 0 is neutral. */
  get gear() { return Math.abs(this.w) < IN ? 0 : this.w > 0 ? this.col * 2 + 1 : this.col === 3 ? -1 : this.col * 2 + 2; }
  place(gear) { if (gear === 0) return [this.col, 0]; if (gear < 0) return [3, -THROW]; const i = (gear - 1) >> 1; return [i, gear % 2 ? THROW : -THROW]; }
  near(p) { return Math.hypot(p.x - this.foot.x - this.x, (p.y - this.foot.y - LONG) * 0.8, p.z - this.foot.z - this.w); }
  take(p) { this.held = true; this.ox = p.x - this.x; this.oz = p.z - this.w; }
  /** The hand is at `p`. `select(gear)` asks the gearbox, which may refuse; then the stick will not go in. Gives 'in', 'out', 'no', 'lane' or null. */
  move(p, dt, select) {
    const hx = p.x - this.ox, hz = p.z - this.oz; let z = clamp(hz, -THROW, THROW); this.oz += hz - z; const was = this.col; // past the end of its travel the hand slips, so the way back starts at once
    if (Math.abs(this.w) <= FREE || Math.abs(z) <= FREE || z * this.w < 0) { if (Math.abs(hx - lane(this.col)) > STEP * 0.55) this.col = clamp(Math.round(1.5 - hx / STEP), 0, 3); }
    else this.ox += (hx - lane(this.col)) * (1 - Math.exp(-3 * dt)); // in a lane, slow drift sideways means nothing
    const over = clamp(p.x - this.ox, lane(3) - STEP * 0.4, lane(0) + STEP * 0.4); this.ox = p.x - over;
    if (z > FREE && this.col * 2 + 1 > this.gears) z = FREE; this.w = z; let said = null; const want = this.gear; if (want !== this.at) { if (select(want)) { said = want ? 'in' : 'out'; this.at = want; } else { this.w = Math.sign(z) * (IN - 0.004); said = 'no'; } }
    this.x = Math.abs(this.w) <= FREE ? clamp(over, lane(3), lane(0)) : lane(this.col); return said || (this.col !== was ? 'lane' : null);
  }
  /** Every frame: with no hand on it, it goes where the gearbox is. */
  update(dt, phys) {
    if (!this.held) { const g = phys.shiftT > 0 ? phys.nextGear : phys.gear, [c, w] = phys.auto && g >= 0 ? [1, 0] : this.place(g); this.at = phys.auto && g >= 0 ? 0 : g; this.col = c; const mid = phys.auto || g === 0 ? 0 : lane(c); this.x = damp(this.x, g < 0 ? lane(3) : mid, 16, dt); this.w = damp(this.w, w, 16, dt); if (g === 0 && !phys.auto) this.col = 1; }
    this.lever.rotation.set(Math.asin(clamp(this.w / LONG, -0.5, 0.5)), 0, -Math.asin(clamp(this.x / LONG, -0.5, 0.5))); this.knob.set(0, LONG, 0).applyEuler(this.lever.rotation).add(this.foot);
  }
}
