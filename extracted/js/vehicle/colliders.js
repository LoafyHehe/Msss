// Solid things: barriers, buildings, poles, parked cars and moving traffic.
// Everything is an upright box or cylinder, looked up through a grid.

import { WORLD } from '../world/network.js';

const CELL = 16;

export class Colliders {
  constructor() {
    this.w = Math.ceil((WORLD.x1 - WORLD.x0) / CELL);
    this.h = Math.ceil((WORLD.z1 - WORLD.z0) / CELL);
    this.cells = new Array(this.w * this.h);
    this.list = [];
    this.dynamic = []; // {x,z,hx,hz,c,s,y0,y1,vx,vz,mass,onHit}
    this.stamp = 0;
    this.out = { nx: 0, nz: 0, pen: 0, px: 0, pz: 0 };
    this.carC = new Float64Array(8);
  }
  /** Upright box. `yaw` turns local +z towards +x. */
  addBox(x, z, hx, hz, yaw, y0, y1, opt) {
    this.insert({ type: 0, x, z, hx, hz, c: Math.cos(yaw), s: Math.sin(yaw), y0, y1, r: Math.hypot(hx, hz), stamp: 0, bounce: 0.12, rub: 0.35, ...opt });
  }
  addPole(x, z, r, y0, y1, opt) {
    return this.insert({ type: 1, x, z, r, hx: r, hz: r, c: 1, s: 0, y0, y1, stamp: 0, bounce: 0.15, rub: 0.3, ...opt });
  }
  insert(o) {
    this.list.push(o);
    const a = Math.max(0, Math.floor((o.x - o.r - WORLD.x0) / CELL)), b = Math.min(this.w - 1, Math.floor((o.x + o.r - WORLD.x0) / CELL));
    const c = Math.max(0, Math.floor((o.z - o.r - WORLD.z0) / CELL)), d = Math.min(this.h - 1, Math.floor((o.z + o.r - WORLD.z0) / CELL));
    for (let j = c; j <= d; j++) for (let i = a; i <= b; i++) (this.cells[j * this.w + i] ||= []).push(o);
    return o;
  }
  collide(car) {
    const s = car.spec, hx = s.width / 2, hz = s.length / 2;
    const l = Math.hypot(car.fx, car.fz_) || 1, fx = car.fx / l, fz = car.fz_ / l;
    // Box centre: the model origin, not the centre of mass.
    const cx = car.x - fx * s.com[1], cz = car.z - fz * s.com[1];
    const y0 = car.y - s.com[0] + 0.12, y1 = y0 + s.height - 0.15, R = Math.hypot(hx, hz);
    const i0 = Math.floor((cx - R - WORLD.x0) / CELL), i1 = Math.floor((cx + R - WORLD.x0) / CELL);
    const j0 = Math.floor((cz - R - WORLD.z0) / CELL), j1 = Math.floor((cz + R - WORLD.z0) / CELL);
    const st = ++this.stamp, o = this.out;
    for (let j = j0; j <= j1; j++) for (let i = i0; i <= i1; i++) {
      if (i < 0 || j < 0 || i >= this.w || j >= this.h) continue;
      const cell = this.cells[j * this.w + i];
      if (!cell) continue;
      for (let k = 0; k < cell.length; k++) {
        const b = cell[k];
        if (b.stamp === st) continue;
        b.stamp = st;
        if (b.off || b.y0 > y1 || b.y1 < y0) continue;
        if ((b.x - cx) ** 2 + (b.z - cz) ** 2 > (b.r + R) ** 2) continue;
        const hit = b.type === 1 ? this.poleTest(cx, cz, fx, fz, hx, hz, b) : this.boxTest(cx, cz, fx, fz, hx, hz, b);
        if (!hit) continue;
        if (b.onHit && b.onHit(car, b)) continue;
        car.hit(o.px, o.pz, o.nx, o.nz, o.pen, 0, 0, 0, b.bounce, b.rub, b.type === 1 ? 0.30 : 0.75);
      }
    }
    for (let k = 0; k < this.dynamic.length; k++) {
      const b = this.dynamic[k];
      if (!b.active || b.mine || b.y0 > y1 || b.y1 < y0) continue;
      const rr = Math.hypot(b.hx, b.hz);
      if ((b.x - cx) ** 2 + (b.z - cz) ** 2 > (rr + R) ** 2) continue;
      if (!this.boxTest(cx, cz, fx, fz, hx, hz, b)) continue;
      const qx = o.px - b.x, qz = o.pz - b.z, arm = qz * o.nx - qx * o.nz, w = b.w || 0;
      const j = car.hit(o.px, o.pz, o.nx, o.nz, o.pen * 0.6, b.vx + w * qz, b.vz - w * qx, 1 / b.mass + (arm * arm) / (b.mass * 2.1), 0.15, 0.3, 0.60);
      if (b.onHit) b.onHit(-o.nx * j, -o.nz * j, o.px, o.pz, -o.nx * o.pen * 0.4, -o.nz * o.pen * 0.4);
    }
  }
  /** Fixed things touching another car's box; `fn` gets each contact and its bounce. */
  against(c, o, fn) {
    const hx = c.wide, hz = c.len / 2, fx = Math.sin(c.yaw), fz = Math.cos(c.yaw), R = Math.hypot(hx, hz), y0 = c.y + 0.15, y1 = c.y + c.tall, st = ++this.stamp;
    for (let j = Math.floor((c.z - R - WORLD.z0) / CELL); j <= Math.floor((c.z + R - WORLD.z0) / CELL); j++) for (let i = Math.floor((c.x - R - WORLD.x0) / CELL); i <= Math.floor((c.x + R - WORLD.x0) / CELL); i++) {
      const cell = i < 0 || j < 0 || i >= this.w || j >= this.h ? null : this.cells[j * this.w + i]; if (!cell) continue;
      for (const b of cell) { if (b.stamp === st) continue; b.stamp = st; if (b.off || b.y0 > y1 || b.y1 < y0 || (b.x - c.x) ** 2 + (b.z - c.z) ** 2 > (b.r + R) ** 2) continue; if (b.type === 1 ? this.poleTest(c.x, c.z, fx, fz, hx, hz, b) : this.boxTest(c.x, c.z, fx, fz, hx, hz, b)) { Object.assign(o, this.out); fn(o, b.bounce); } }
    }
  }
  /** Everything within `r` of a point, once each. */
  *about(x, z, r) { const st = ++this.stamp; for (let j = Math.floor((z - r - WORLD.z0) / CELL); j <= Math.floor((z + r - WORLD.z0) / CELL); j++) for (let i = Math.floor((x - r - WORLD.x0) / CELL); i <= Math.floor((x + r - WORLD.x0) / CELL); i++) { const cell = i < 0 || j < 0 || i >= this.w || j >= this.h ? null : this.cells[j * this.w + i]; if (cell) for (const b of cell) if (b.stamp !== st) { b.stamp = st; if (!b.off && !b.walkIn) yield b; } } for (const b of this.dynamic) if (b.active) yield b; }
  /** How high the bodywork of each model is, over its whole length and width: hood, windscreen, roof. */
  learn(k, geo) {
    const X = 9, Z = 49, h = new Float32Array(X * Z), p = geo.attributes.position, I = geo.index, n = I ? I.count : p.count, x0 = -1, z0 = -2.6, dx = 0.25, dz = 5.2 / 48, v = [0, 1, 2].map(() => [0, 0, 0]); for (let t = 0; t < n; t += 3) {
      for (let j = 0; j < 3; j++) { const i = I ? I.getX(t + j) : t + j; v[j][0] = p.getX(i); v[j][1] = p.getY(i); v[j][2] = p.getZ(i); } const [a, b, c] = v, d = (b[0] - a[0]) * (c[2] - a[2]) - (c[0] - a[0]) * (b[2] - a[2]); if (Math.abs(d) < 1e-7) continue; const lo = (q) => Math.min(a[q], b[q], c[q]), hi = (q) => Math.max(a[q], b[q], c[q]);
      for (let i = Math.max(0, Math.ceil((lo(0) - x0) / dx)); i <= Math.min(X - 1, Math.floor((hi(0) - x0) / dx)); i++) for (let k_ = Math.max(0, Math.ceil((lo(2) - z0) / dz)); k_ <= Math.min(Z - 1, Math.floor((hi(2) - z0) / dz)); k_++) { const x = x0 + i * dx - a[0], z = z0 + k_ * dz - a[2], u = (x * (c[2] - a[2]) - (c[0] - a[0]) * z) / d, w = ((b[0] - a[0]) * z - x * (b[2] - a[2])) / d; if (u < -1e-4 || w < -1e-4 || u + w > 1.0001) continue; const y = a[1] + (b[1] - a[1]) * u + (c[1] - a[1]) * w; if (y > h[k_ * X + i]) h[k_ * X + i] = y; }
    }
    const fill = (at, n) => { for (const d of [1, -1]) for (let q = (n >> 1) + d; q >= 0 && q < n; q += d) if (h[at(q)] < 0.6) h[at(q)] = h[at(q - d)]; }; for (let i = 0; i < X; i++) fill((q) => q * X + i, Z); for (let q = 0; q < Z; q++) fill((i) => q * X + i, X); // a nose is no step
    (this.shapes ||= [])[k] = h;
  }
  /** The top of a box at a place in its own space: flat, or a car's bodywork. */
  top(b, lx, lz) { const S = b.shape === undefined ? null : this.shapes?.[b.shape]; if (!S) return b.y1; const x = Math.max(0, Math.min(7.999, (Math.max(-b.hx + 0.14, Math.min(b.hx - 0.14, lx)) + 1) / 0.25)), z = Math.max(0, Math.min(47.999, (Math.max(-b.hz + 0.12, Math.min(b.hz - 0.12, lz * (b.back ? -1 : 1))) + 2.6) / (5.2 / 48))), i = Math.floor(x), k = Math.floor(z), f = x - i, g = z - k, a = S[k * 9 + i], c = S[k * 9 + i + 1], d = S[k * 9 + 9 + i], e = S[k * 9 + 10 + i]; return (b.base ?? b.y0 - 0.1) + (a * (1 - f) + c * f) * (1 - g) + (d * (1 - f) + e * f) * g; }
  /** The first thing a straight line meets within `max`: { t, b } or null. (dx, dy, dz) has length 1. What the line starts inside of does not count, nor does `skip`: a box, or a test for boxes.
   *  Buildings one can walk into count from above their doors only: their walls are in interiors.js. */
  ray(ox, oy, oz, dx, dy, dz, max = 300, skip = null) {
    const st = ++this.stamp, pass = typeof skip === 'function' ? skip : null; let best = max, hit = null; const test = (b) => { if (b === skip || (pass && pass(b))) return; const t = this.rayOne(b, ox, oy, oz, dx, dy, dz, best); if (t >= 0 && t < best) { best = t; hit = b; } };
    let i = Math.floor((ox - WORLD.x0) / CELL), j = Math.floor((oz - WORLD.z0) / CELL), at = 0; const si = dx > 0 ? 1 : -1, sj = dz > 0 ? 1 : -1, di = Math.abs(dx) > 1e-9 ? CELL / Math.abs(dx) : Infinity, dj = Math.abs(dz) > 1e-9 ? CELL / Math.abs(dz) : Infinity; let ti = di === Infinity ? Infinity : (WORLD.x0 + (i + (si > 0 ? 1 : 0)) * CELL - ox) / dx, tj = dj === Infinity ? Infinity : (WORLD.z0 + (j + (sj > 0 ? 1 : 0)) * CELL - oz) / dz;
    while (at < best) { const cell = i < 0 || j < 0 || i >= this.w || j >= this.h ? null : this.cells[j * this.w + i]; if (cell) for (const b of cell) if (b.stamp !== st) { b.stamp = st; if (!b.off) test(b); } if (ti < tj) { at = ti; ti += di; i += si; } else { at = tj; tj += dj; j += sj; } }
    for (const b of this.dynamic) if (b.active) test(b); return hit ? { t: best, b: hit } : null;
  }
  /** How far along the line one box or pole is, or -1. */
  rayOne(b, ox, oy, oz, dx, dy, dz, max) {
    const X = ox - b.x, Z = oz - b.z, car = b.shape !== undefined && !!this.shapes?.[b.shape], y0 = b.walkIn ? b.y0 + 4.2 : b.y0, y1 = car ? Math.max(b.y1, (b.base ?? b.y0 - 0.1) + 2.2) : b.y1; let a = -Infinity, e = max; if (y1 <= y0) return -1;
    if (Math.abs(dy) < 1e-9) { if (oy < y0 || oy > y1) return -1; } else { const p = (y0 - oy) / dy, q = (y1 - oy) / dy; a = Math.min(p, q); e = Math.min(e, Math.max(p, q)); if (a > e || e < 0) return -1; }
    if (b.type === 1) { const A = dx * dx + dz * dz, B = X * dx + Z * dz, C = X * X + Z * Z - b.r * b.r; if (A < 1e-12) { if (C > 0) return -1; } else { const D = B * B - A * C; if (D < 0) return -1; const q = Math.sqrt(D); a = Math.max(a, (-B - q) / A); e = Math.min(e, (-B + q) / A); } return a <= e && a > 0 ? a : -1; }
    const lx = X * b.c - Z * b.s, lz = X * b.s + Z * b.c, ux = dx * b.c - dz * b.s, uz = dx * b.s + dz * b.c;
    if (Math.abs(ux) < 1e-9) { if (Math.abs(lx) > b.hx) return -1; } else { const p = (-b.hx - lx) / ux, q = (b.hx - lx) / ux; a = Math.max(a, Math.min(p, q)); e = Math.min(e, Math.max(p, q)); } if (Math.abs(uz) < 1e-9) { if (Math.abs(lz) > b.hz) return -1; } else { const p = (-b.hz - lz) / uz, q = (b.hz - lz) / uz; a = Math.max(a, Math.min(p, q)); e = Math.min(e, Math.max(p, q)); }
    if (a > e || e < 0) return -1; if (!car) return a > 0 ? a : -1; // a car: down to its hood, not to the top of its box
    const from = Math.max(a, 0), n = Math.max(1, Math.ceil((e - from) / 0.06)), inside = (t) => oy + dy * t <= this.top(b, lx + ux * t, lz + uz * t); for (let k = 0; k <= n; k++) { let t = from + ((e - from) * k) / n; if (!inside(t)) continue; if (k === 0) return a > 0 ? a : -1; let lo = t - (e - from) / n; for (let q = 0; q < 6; q++) { const m = (lo + t) / 2; if (inside(m)) t = m; else lo = m; } return t; } return -1;
  }
  /** Move somebody on foot, p { x, y, z } with radius r, out of whatever is in the way. True when something was. */
  walk(p, r, step = 0.4, tall = 1.8) {
    let hit = false; for (let pass = 0; pass < 2; pass++) { let again = false; for (const b of this.about(p.x, p.z, r)) {
      if (b.y0 > p.y + tall || b.y1 < p.y + step) continue; const dx = p.x - b.x, dz = p.z - b.z; if (b.shape !== undefined && this.top(b, dx * b.c - dz * b.s, dx * b.s + dz * b.c) < p.y + step) continue; if (b.type === 1) { const d = Math.hypot(dx, dz), m = b.r + r; if (d >= m) continue; const k = d > 1e-4 ? m / d : 0; p.x = k ? b.x + dx * k : b.x + m; p.z = k ? b.z + dz * k : b.z; again = true; continue; }
      const lx = dx * b.c - dz * b.s, lz = dx * b.s + dz * b.c, qx = Math.max(-b.hx, Math.min(b.hx, lx)), qz = Math.max(-b.hz, Math.min(b.hz, lz)); let ex = lx - qx, ez = lz - qz; const d = Math.hypot(ex, ez); if (d >= r) continue; let nx = lx, nz = lz; if (d > 1e-5) { nx = qx + (ex / d) * r; nz = qz + (ez / d) * r; } else if (b.hx - Math.abs(lx) < b.hz - Math.abs(lz)) nx = (Math.sign(lx) || 1) * (b.hx + r); else nz = (Math.sign(lz) || 1) * (b.hz + r);
      p.x = b.x + nx * b.c + nz * b.s; p.z = b.z - nx * b.s + nz * b.c; again = true;
    } if (!again) break; hit = true; } return hit;
  }
  /** Is a point, with a little room round it, inside something? */
  blocks(x, y, z, r) { for (const b of this.about(x, z, r)) { if (b.mine || b.y0 > y + r || b.y1 < y - r) continue; const dx = x - b.x, dz = z - b.z; if (b.type === 1) { if (b.r > 0.35 && Math.hypot(dx, dz) < b.r + r) return true; } else if (Math.abs(dx * b.c - dz * b.s) < b.hx + r && Math.abs(dx * b.s + dz * b.c) < b.hz + r) return true; } return false; }
  /** The top of the highest thing under a foot, at most `y` high, or null. */
  topAt(x, z, y, r = 0) { let best = null; this.under = null; for (const b of this.about(x, z, 0.5)) { const dx = x - b.x, dz = z - b.z, y1 = b.shape === undefined ? b.y1 : this.top(b, dx * b.c - dz * b.s, dx * b.s + dz * b.c); if (y1 > y || y1 < y - 6 || (best !== null && y1 <= best)) continue; if (b.type === 1) { if (b.r < 0.25 || Math.hypot(dx, dz) > b.r + r) continue; } else if (Math.abs(dx * b.c - dz * b.s) > b.hx + r || Math.abs(dx * b.s + dz * b.c) > b.hz + r) continue; best = y1; this.under = b; } return best; }
  /** Contact between a car and another car's box, or null. */
  pair(c, box) { return this.boxTest(c.x, c.z, Math.sin(c.yaw), Math.cos(c.yaw), c.wide, c.len / 2, box) ? this.out : null; }
  poleTest(cx, cz, fx, fz, hx, hz, b) {
    const dx = b.x - cx, dz = b.z - cz, lz = dx * fx + dz * fz, lx = dx * fz - dz * fx; // car space
    const qx = Math.max(-hx, Math.min(hx, lx)), qz = Math.max(-hz, Math.min(hz, lz));
    let ex = lx - qx, ez = lz - qz, d = Math.hypot(ex, ez);
    const o = this.out;
    if (d > b.r) return false;
    if (d < 1e-6) { // centre inside the car: leave through the nearest side
      const ax = hx - Math.abs(lx), az = hz - Math.abs(lz);
      if (ax < az) { ex = Math.sign(lx) || 1; ez = 0; o.pen = ax + b.r; } else { ex = 0; ez = Math.sign(lz) || 1; o.pen = az + b.r; }
    } else { ex /= d; ez /= d; o.pen = b.r - d; }
    o.nx = -(ex * fz + ez * fx); o.nz = -(-ex * fx + ez * fz);
    o.px = b.x + o.nx * b.r; o.pz = b.z + o.nz * b.r;
    return true;
  }
  /** Separating axis test between two upright boxes; contact = middle of the overlapping corners. */
  boxTest(cx, cz, fx, fz, hx, hz, b) {
    const o = this.out, dx = cx - b.x, dz = cz - b.z;
    // Axes: car right-ish (fz,-fx) and forward (fx,fz); box x (c,-s) and z (s,c).
    let best = 1e9, bx = 0, bz = 0;
    for (let k = 0; k < 4; k++) {
      let ax, az;
      if (k === 0) { ax = fz; az = -fx; } else if (k === 1) { ax = fx; az = fz; } else if (k === 2) { ax = b.c; az = -b.s; } else { ax = b.s; az = b.c; }
      const ra = hx * Math.abs(ax * fz - az * fx) + hz * Math.abs(ax * fx + az * fz);
      const rb = b.hx * Math.abs(ax * b.c - az * b.s) + b.hz * Math.abs(ax * b.s + az * b.c);
      const d = dx * ax + dz * az, p = ra + rb - Math.abs(d);
      if (p <= 0) return false;
      if (p < best) { best = p; const sg = d < 0 ? -1 : 1; bx = ax * sg; bz = az * sg; }
    }
    let n = 0, px = 0, pz = 0;
    for (let k = 0; k < 4; k++) {
      const sx = k & 1 ? hx : -hx, sz = k & 2 ? hz : -hz;
      const wx = cx + fz * sx + fx * sz, wz = cz - fx * sx + fz * sz;
      const rx = wx - b.x, rz = wz - b.z;
      if (Math.abs(rx * b.c - rz * b.s) <= b.hx + 0.02 && Math.abs(rx * b.s + rz * b.c) <= b.hz + 0.02) { px += wx; pz += wz; n++; }
      const tx = k & 1 ? b.hx : -b.hx, tz = k & 2 ? b.hz : -b.hz;
      const vx = b.x + b.c * tx + b.s * tz, vz = b.z - b.s * tx + b.c * tz;
      const qx = vx - cx, qz = vz - cz;
      if (Math.abs(qx * fz - qz * fx) <= hx + 0.02 && Math.abs(qx * fx + qz * fz) <= hz + 0.02) { px += vx; pz += vz; n++; }
    }
    if (n === 0) { px = (cx + b.x) / 2; pz = (cz + b.z) / 2; n = 1; }
    o.px = px / n; o.pz = pz / n; o.nx = bx; o.nz = bz; o.pen = best;
    return true;
  }
}
