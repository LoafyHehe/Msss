// For the headset: a red button on the dash, and the admin panel (ui/admin.js) as a board in the car.
// Out of the car there is no button; there the board opens a metre ahead. The board is a picture of the real panel's buttons, and a click on it presses the real one, so
// whatever is added over there shows up here too.

import * as THREE from 'three';
import { clamp, damp } from './util.js';
import { buzz } from './hands.js';

const W = 1536, H = 1024, WIDE = 0.60, TALL = (WIDE * H) / W; // the picture, and its size in metres
const DOWN = 0.160, SIDE = 0.03;   // where the button sits: below the car's screen, a little towards the driver
const TOUCH = 0.076, AWAY = 0.115;  // from the middle of a fist to the dash: pressed, and let go again
const F = '"Barlow Semi Condensed", "Arial Narrow", sans-serif';

const lit = (color, k) => new THREE.ShaderMaterial({ uniforms: { c: { value: new THREE.Color(color) }, k }, vertexShader: 'varying float l; void main() { vec3 n = normalize(normal); l = 0.42 + 0.58 * max(dot(n, vec3(0.20, 0.72, -0.66)), 0.0) + 0.9 * pow(max(dot(n, vec3(0.12, 0.45, -0.885)), 0.0), 40.0); gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying float l; uniform vec3 c; uniform float k; void main() { gl_FragColor = vec4(c * l * k + 0.002, 1.0); }' });
const turned = (points) => { const g = new THREE.LatheGeometry(points.map(([r, y]) => new THREE.Vector2(r, y)), 32); g.rotateX(-Math.PI / 2); return g; }; // out of the dash, towards the seats

export class Dash {
  constructor(app) {
    this.app = app; this.gain = { value: 1 }; this.group = new THREE.Group(); this.key = ''; this.next = 0; this.spots = []; this.of = {};
    const add = (geo, mat, to, order) => { const m = new THREE.Mesh(geo, mat); m.frustumCulled = false; m.renderOrder = order; to.add(m); return m; };
    this.knob = new THREE.Group(); add(turned([[0.060, -0.006], [0.060, 0.007], [0.056, 0.011], [0.049, 0.011], [0.048, 0.004]]), lit(0x3a3d40, this.gain), this.knob, 4); this.cap = add(turned([[0.046, -0.004], [0.046, 0.016], [0.043, 0.023], [0.034, 0.029], [0.019, 0.0325], [0.0001, 0.034]]), lit(0xd00808, this.gain), this.knob, 4); this.group.add(this.knob); this.down = 0;
    const c = document.createElement('canvas'); c.width = W; c.height = H; this.x = c.getContext('2d'); this.tex = new THREE.CanvasTexture(c); this.tex.generateMipmaps = false; this.tex.minFilter = THREE.LinearFilter; this.hot = { value: new THREE.Vector4(-1, -1, -1, -1) };
    this.board = add(new THREE.PlaneGeometry(WIDE, TALL), new THREE.ShaderMaterial({ transparent: true, depthWrite: false, uniforms: { t: { value: this.tex }, k: this.gain, hot: this.hot }, vertexShader: 'varying vec2 u; void main() { u = uv; gl_Position = projectionMatrix * modelViewMatrix * vec4(position, 1.0); }', fragmentShader: 'varying vec2 u; uniform sampler2D t; uniform float k; uniform vec4 hot; void main() { vec4 c = texture2D(t, u); if (c.a < 0.01) discard; if (u.x > hot.x && u.y > hot.y && u.x < hot.z && u.y < hot.w) c.rgb = mix(c.rgb, vec3(1.0, 0.30, 0.22), 0.45); gl_FragColor = vec4(c.rgb * k + 0.002, c.a); }' }), this.group, 998); this.board.visible = false;
    const beam = new THREE.BoxGeometry(0.0025, 0.0025, 1); beam.translate(0, 0, -0.5); const dot = new THREE.CircleGeometry(0.006, 20); for (const side of ['left', 'right']) { const o = (this.of[side] = { ray: new THREE.Matrix4(), aimed: false, pull: false, mine: false, clicked: false, tight: false, touch: true, beam: add(beam, lit(0xff5a48, this.gain), this.group, 1000), dot: add(dot, new THREE.MeshBasicMaterial({ color: 0xffffff, depthTest: false }), this.board, 1001) }); o.beam.matrixAutoUpdate = false; o.beam.visible = o.dot.visible = false; o.dot.position.z = 0.002; }
    this.o = new THREE.Vector3(); this.d = new THREE.Vector3(); this.p = new THREE.Vector3(); this.i = new THREE.Matrix4(); this.s = new THREE.Matrix4();
  }
  get open() { return this.board.visible; }
  close() { this.app.admin.close(); this.board.visible = false; for (const o of Object.values(this.of)) { o.beam.visible = o.dot.visible = false; o.touch = true; } }

  /** `rows` as in hands.js, each with `ray`: where the controller points, in the car's own space. `X`: the pedals, which a trigger pulled on the board does not press. */
  update(rows, hands, X, dt, V) {
    const A = this.app, G = A.game, M = G.car.meta, eye = V.eye, inCar = V.at === 'car', driving = A.state === 'drive'; this.gain.value = clamp(1.5 - 1.2 * G.env.night, 0.3, 1.5); this.knob.position.set(SIDE, M.screen[1] - DOWN, M.screen[2] + 0.004);
    this.knob.visible = inCar; let push = 0; if (inCar) for (const r of rows) {
      const h = hands.of[r.side], o = this.of[r.side]; if (!r.matrix || h.held || h.stick) { o.touch = true; continue; } // a hand has to come to the button on purpose
      this.p.setFromMatrixPosition(r.matrix).sub(this.knob.position); const off = Math.hypot(this.p.x, this.p.y), out = -this.p.z; if (off > 0.10 || out > AWAY) { o.touch = false; continue; } if (off > 0.075 || out < -0.12) continue; push = Math.max(push, clamp((AWAY - out) / (AWAY - TOUCH), 0, 1));
      if (out < TOUCH && !o.touch) { o.touch = true; if (driving) { buzz(r.pad, 1, 60); if (A.admin.isOpen) A.admin.close(); else A.admin.open(); } }
    }
    this.down = damp(this.down, push, 30, dt); this.cap.position.z = 0.015 * this.down;
    const on = driving && A.admin.isOpen; if (on !== this.board.visible) { this.board.visible = on; this.next = 0; if (on && !inCar) { const h = V.head, g = V.gaze; this.at = [eye[0] + h.x, eye[1] + h.y, eye[2] + h.z, Math.sin(g), Math.cos(g)]; } } if (!on) { for (const o of Object.values(this.of)) o.beam.visible = o.dot.visible = false; for (const r of rows) this.pedal(r, false, X); return; }
    const B = this.board, size = inCar ? 1 : 1.8, q = this.at; B.scale.setScalar(size); if (inCar || !q) { B.position.set(eye[0] - 0.36, eye[1] - 0.09, eye[2] + 0.50); this.p.set(eye[0], eye[1], eye[2]); } else { B.position.set(q[0] + q[3], q[1] - 0.10, q[2] + q[4]); this.p.set(q[0], q[1], q[2]); } B.lookAt(this.p.applyMatrix4(V.root.matrixWorld)); /* a metre ahead of where I looked when it opened */ B.updateMatrix(); this.i.copy(B.matrix).invert(); const now = performance.now(); if (now >= this.next) { this.next = now + 150; this.paint(); }
    let hot = this.spots.find((s) => s.e === document.activeElement) || null; for (const o of Object.values(this.of)) o.beam.visible = o.dot.visible = false;
    for (const r of rows) {
      const h = hands.of[r.side], o = this.of[r.side]; if (!r.ray || h.held || h.stick) { this.pedal(r, false, X); o.tight = h.tight; continue; }
      this.o.setFromMatrixPosition(r.ray).applyMatrix4(this.i); this.d.set(0, 0, -1).transformDirection(this.s.multiplyMatrices(this.i, r.ray)); const t = this.d.z < -0.05 ? -this.o.z / this.d.z : -1, x = this.o.x + this.d.x * t, y = this.o.y + this.d.y * t, hit = t > 0 && Math.abs(x) < WIDE / 2 && Math.abs(y) < TALL / 2; let spot = null;
      if (hit) { const px = (x / WIDE + 0.5) * W, py = (0.5 - y / TALL) * H; spot = this.spots.find((s) => px >= s.x && px <= s.x + s.w && py >= s.y && py <= s.y + s.h) || null; o.dot.visible = true; o.dot.position.x = x; o.dot.position.y = y; o.beam.visible = true; o.beam.matrix.copy(r.ray).multiply(this.s.makeScale(1, 1, t * size)); if (spot) hot = spot; }
      let click = this.pedal(r, hit, X); if (hit && h.tight) { if (!o.tight && !h.spent) click = true; h.spent = true; } o.tight = h.tight;
      if (spot && spot !== o.over) buzz(r.pad, 0.15, 10); o.over = spot; if (click && spot) { buzz(r.pad, 0.7, 30); spot.e.click(); this.next = 0; if (!A.admin.isOpen) { this.close(); return; } }
    }
    if (hot) this.hot.value.set(hot.x / W, 1 - (hot.y + hot.h) / H, (hot.x + hot.w) / W, 1 - hot.y / H); else this.hot.value.set(-1, -1, -1, -1);
  }
  /** A pull that began on the board belongs to the board until the finger lets go; one that began on the road stays a pedal. True when it clicks. */
  pedal(r, hit, X) {
    const o = this.of[r.side], v = r.trigger; if (v < 0.04) { o.pull = o.mine = o.clicked = false; return false; } if (!o.pull) { o.pull = true; o.mine = hit; } if (!o.mine) return false; if (r.side === 'right') X.throttle = 0; else X.brake = 0; if (v > 0.5 && !o.clicked) { o.clicked = true; return hit; } return false;
  }

  /** Draw the panel's groups in two columns, as large as they fit, and note where each button is. */
  paint() {
    const root = this.app.admin.root, groups = [...root.querySelectorAll('section')].map((s) => [s.querySelector('h3').textContent, [...s.querySelectorAll('.row')].map((r) => [...r.querySelectorAll('button')])]), key = groups.map(([t, rows]) => t + rows.map((r) => r.map((e) => e.textContent + e.getAttribute('aria-pressed')).join()).join(';')).join('|'); if (key === this.key) return; this.key = key;
    const x = this.x, pad = 44, col = (W - pad * 3) / 2, last = groups.filter((g) => g[0] === 'Go to'), rest = groups.filter((g) => g[0] !== 'Go to'); this.spots = [];
    const tall = (list, k) => { let y = 0; for (const [, rows] of list) { y += 48 * k; for (const row of rows) { if (!row.length) continue; x.font = `600 ${48 * k}px ${F}`; let bx = 0; for (const e of row) { const w = clamp(x.measureText(e.textContent).width + 36 * k, 84 * k, col); if (bx + w > col + 1) { bx = 0; y += 86 * k; } bx += w + 10 * k; } y += 86 * k; } y += 8 * k; } return y; };
    let z = 1, left = [], right = rest; for (; z > 0.5; z -= 0.05) { let best = 1e9; for (let n = 0; n <= rest.length; n++) { const a = [...rest.slice(0, n), ...last], b = rest.slice(n), h = Math.max(tall(a, z), tall(b, z)); if (h < best) { best = h; left = a; right = b; } } if (best < H - 126) break; } // 'Go to' stays last on the left: it grows with every player
    x.clearRect(0, 0, W, H); x.fillStyle = 'rgb(12, 16, 19)'; x.beginPath(); x.roundRect(4, 4, W - 8, H - 8, 34); x.fill(); x.textBaseline = 'middle'; x.textAlign = 'left'; x.fillStyle = '#ffffff'; x.font = `700 58px ${F}`; x.fillText('Admin', pad, 62);
    const button = (e, bx, by, w, h) => { const on = e.getAttribute('aria-pressed') === 'true'; x.fillStyle = on ? '#e9eef0' : 'rgba(233, 238, 240, 0.15)'; x.beginPath(); x.roundRect(bx, by, w, h, 14); x.fill(); x.fillStyle = on ? '#101416' : '#ffffff'; x.textAlign = 'center'; x.fillText(e.textContent, bx + w / 2, by + h / 2 + 2, w - 20); x.textAlign = 'left'; this.spots.push({ e, x: bx, y: by, w, h }); };
    x.font = `600 48px ${F}`; const shut = root.querySelector('header button'); if (shut) button(shut, W - pad - 170, 26, 170, 72);
    [left, right].forEach((list, k) => { const x0 = pad + k * (col + pad); let y = 112; for (const [title, rows] of list) { x.font = `600 ${Math.max(30, 38 * z)}px ${F}`; x.fillStyle = '#9fabb1'; x.fillText(title, x0, y + 20 * z); y += 48 * z; x.font = `600 ${48 * z}px ${F}`; for (const row of rows) { if (!row.length) continue; let bx = x0; for (const e of row) { const w = clamp(x.measureText(e.textContent).width + 36 * z, 84 * z, col); if (bx + w > x0 + col + 1) { bx = x0; y += 86 * z; } if (y + 77 * z > H - 8) return; button(e, bx, y, w, 77 * z); bx += w + 10 * z; } y += 86 * z; } y += 8 * z; } }); this.tex.needsUpdate = true;
  }
}
