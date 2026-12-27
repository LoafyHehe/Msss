// Growable vertex buffers with the shapes the world is made of.
// One vertex format for all static scenery: position, normal, uv in metres, tint + shade, layer.

import * as THREE from 'three';

export class Grow {
  constructor(size, Type = Float32Array) { this.size = size; this.a = new Type(size * 256); this.n = 0; }
  need(k) {
    const want = (this.n + k) * this.size;
    if (want > this.a.length) { const b = new this.a.constructor(Math.max(want, this.a.length * 2)); b.set(this.a); this.a = b; }
  }
  done() { return this.a.slice(0, this.n * this.size); }
}

const _c = new THREE.Color();
export const linear = (hex) => { _c.set(hex); return [_c.r, _c.g, _c.b]; };

export class Builder {
  constructor() {
    this.p = new Grow(3); this.nr = new Grow(3); this.uv = new Grow(2); this.c = new Grow(4); this.l = new Grow(1); this.i = new Grow(1, Uint32Array);
    this.ox = this.oy = this.oz = 0; this.cs = 1; this.sn = 0; this.tint = [1, 1, 1]; this.shade = 1;
  }
  /** Local frame: +x along the front, +z out of the front, turned by yaw. */
  at(x, y, z, yaw = 0) { this.ox = x; this.oy = y; this.oz = z; this.cs = Math.cos(yaw); this.sn = Math.sin(yaw); return this; }
  paint(rgb, shade = 1) { this.tint = typeof rgb === 'string' ? linear(rgb) : rgb; this.shade = shade; return this; }
  vert(x, y, z, nx, ny, nz, u, v, layer, shade = this.shade) {
    for (const g of [this.p, this.nr, this.uv, this.c, this.l]) g.need(1);
    const { cs, sn } = this, k = this.p.n;
    this.p.a.set([this.ox + x * cs + z * sn, this.oy + y, this.oz - x * sn + z * cs], k * 3);
    this.nr.a.set([nx * cs + nz * sn, ny, -nx * sn + nz * cs], k * 3);
    this.uv.a[k * 2] = u; this.uv.a[k * 2 + 1] = v;
    this.c.a.set([this.tint[0], this.tint[1], this.tint[2], shade], k * 4);
    this.l.a[k] = layer;
    this.p.n = this.nr.n = this.uv.n = this.c.n = this.l.n = k + 1;
    return k;
  }
  tri(a, b, c) { this.i.need(3); this.i.a[this.i.n++] = a; this.i.a[this.i.n++] = b; this.i.a[this.i.n++] = c; }
  /** Flat quad a,b,c,d counter-clockwise seen from outside; uv given or taken from size. */
  quad(a, b, c, d, layer, uv, scale = 1, shades) {
    const ux = b[0] - a[0], uy = b[1] - a[1], uz = b[2] - a[2], vx = d[0] - a[0], vy = d[1] - a[1], vz = d[2] - a[2];
    let nx = uy * vz - uz * vy, ny = uz * vx - ux * vz, nz = ux * vy - uy * vx;
    const l = Math.hypot(nx, ny, nz) || 1; nx /= l; ny /= l; nz /= l;
    const U = Math.hypot(ux, uy, uz) * scale, W = Math.hypot(vx, vy, vz) * scale;
    const q = uv || [0, 0, U, 0, U, W, 0, W];
    const k = [a, b, c, d].map((p, i) => this.vert(p[0], p[1], p[2], nx, ny, nz, q[i * 2], q[i * 2 + 1], layer, shades ? shades[i] * this.shade : this.shade));
    this.tri(k[0], k[1], k[2]); this.tri(k[0], k[2], k[3]);
  }
  /** Quad showing a picture from a sheet: r = [u0, v0, u1, v1], v from the top. */
  picture(a, b, c, d, r, layer = 100) { this.quad(a, b, c, d, layer, [r[0], r[3], r[2], r[3], r[2], r[1], r[0], r[1]]); }
  /** Box between two corners. `skip` lists faces to leave out: x X y Y z Z (lower case = min side). */
  box(x0, y0, z0, x1, y1, z1, layer, skip = '', scale = 1, topLayer = layer) {
    const q = (a, b, c, d, lay, o) => this.quad(a, b, c, d, lay, o && [a[o[0]] * scale, a[o[1]] * scale, b[o[0]] * scale, b[o[1]] * scale, c[o[0]] * scale, c[o[1]] * scale, d[o[0]] * scale, d[o[1]] * scale], scale);
    if (!skip.includes('Z')) q([x0, y0, z1], [x1, y0, z1], [x1, y1, z1], [x0, y1, z1], layer, [0, 1]);
    if (!skip.includes('z')) q([x1, y0, z0], [x0, y0, z0], [x0, y1, z0], [x1, y1, z0], layer, [0, 1]);
    if (!skip.includes('X')) q([x1, y0, z1], [x1, y0, z0], [x1, y1, z0], [x1, y1, z1], layer, [2, 1]);
    if (!skip.includes('x')) q([x0, y0, z0], [x0, y0, z1], [x0, y1, z1], [x0, y1, z0], layer, [2, 1]);
    if (!skip.includes('Y')) q([x0, y1, z1], [x1, y1, z1], [x1, y1, z0], [x0, y1, z0], topLayer, [0, 2]);
    if (!skip.includes('y')) q([x0, y0, z0], [x1, y0, z0], [x1, y0, z1], [x0, y0, z1], layer, [0, 2]);
  }
  /** Upright round post, or a cone. */
  post(x, z, y0, y1, r0, r1, layer, seg = 8, cap = false, scale = 1) {
    const base = [], top = [];
    for (let i = 0; i <= seg; i++) {
      const a = (i / seg) * Math.PI * 2, c = Math.cos(a), s = Math.sin(a), k = (r0 - r1) / Math.max(0.01, y1 - y0), n = Math.hypot(1, k);
      base.push(this.vert(x + c * r0, y0, z + s * r0, c / n, k / n, s / n, a * r0 * scale, y0 * scale, layer)); top.push(this.vert(x + c * r1, y1, z + s * r1, c / n, k / n, s / n, a * r0 * scale, y1 * scale, layer));
    }
    for (let i = 0; i < seg; i++) { this.tri(base[i], top[i], base[i + 1]); this.tri(base[i + 1], top[i], top[i + 1]); }
    if (cap) { const m = this.vert(x, y1, z, 0, 1, 0, 0, 0, layer); const ring = []; for (let i = 0; i <= seg; i++) { const a = (i / seg) * Math.PI * 2; ring.push(this.vert(x + Math.cos(a) * r1, y1, z + Math.sin(a) * r1, 0, 1, 0, Math.cos(a) * r1, Math.sin(a) * r1, layer)); } for (let i = 0; i < seg; i++) this.tri(m, ring[i + 1], ring[i]); }
  }
  /** Tube through points, `r` constant or per point. */
  tube(pts, r, layer, seg = 6) {
    let prev = null;
    for (let i = 0; i < pts.length; i++) {
      const a = pts[Math.max(0, i - 1)], b = pts[Math.min(pts.length - 1, i + 1)];
      let tx = b[0] - a[0], ty = b[1] - a[1], tz = b[2] - a[2]; const l = Math.hypot(tx, ty, tz) || 1; tx /= l; ty /= l; tz /= l;
      let sx = -tz, sy = 0, sz = tx; let m = Math.hypot(sx, sz); if (m < 0.01) { sx = 1; sz = 0; m = 1; } sx /= m; sz /= m;
      const ux = ty * sz - tz * sy, uy = tz * sx - tx * sz, uz = tx * sy - ty * sx, R = Array.isArray(r) ? r[i] : r, ring = [];
      for (let k = 0; k <= seg; k++) { const q = (k / seg) * Math.PI * 2, c = Math.cos(q), s = Math.sin(q), nx = sx * c + ux * s, ny = sy * c + uy * s, nz = sz * c + uz * s; ring.push(this.vert(pts[i][0] + nx * R, pts[i][1] + ny * R, pts[i][2] + nz * R, nx, ny, nz, q * R, i, layer)); }
      if (prev) for (let k = 0; k < seg; k++) { this.tri(prev[k], ring[k], prev[k + 1]); this.tri(prev[k + 1], ring[k], ring[k + 1]); }
      prev = ring;
    }
  }
  get empty() { return this.i.n === 0; }
  geometry() {
    const g = new THREE.BufferGeometry(), n = this.p.n;
    g.setAttribute('position', new THREE.BufferAttribute(this.p.done(), 3));
    const nr = new Int8Array(n * 4); for (let i = 0; i < n; i++) for (let k = 0; k < 3; k++) nr[i * 4 + k] = Math.round(this.nr.a[i * 3 + k] * 127);
    g.setAttribute('normal', new THREE.BufferAttribute(nr, 4, true));
    g.setAttribute('uv', new THREE.BufferAttribute(this.uv.done(), 2));
    const c = new Uint8Array(n * 4); for (let i = 0; i < n * 4; i++) c[i] = Math.round(Math.min(1, Math.sqrt(Math.max(0, this.c.a[i]))) * 255);
    g.setAttribute('aTint', new THREE.BufferAttribute(c, 4, true));
    g.setAttribute('aLayer', new THREE.BufferAttribute(this.l.done(), 1));
    const idx = this.i.a.subarray(0, this.i.n);
    g.setIndex(new THREE.BufferAttribute(n < 65536 ? new Uint16Array(idx) : new Uint32Array(idx), 1));
    g.computeBoundingSphere();
    return g;
  }
}

/** Static scenery sorted into square chunks, each with a full mesh and a near-only detail mesh. */
export class ChunkSet {
  constructor(size) { this.size = size; this.map = new Map(); }
  cell(x, z) {
    const k = `${Math.floor(x / this.size)},${Math.floor(z / this.size)}`;
    let c = this.map.get(k);
    if (!c) this.map.set(k, (c = { base: new Builder(), detail: new Builder(), x: (Math.floor(x / this.size) + 0.5) * this.size, z: (Math.floor(z / this.size) + 0.5) * this.size }));
    return c;
  }
  base(x, z) { return this.cell(x, z).base; }
  detail(x, z) { return this.cell(x, z).detail; }
}
