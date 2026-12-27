// Front doors that open. The cars come as closed skins, so the first time a model is needed its front doors
// are cut out along the gap that is modelled round them. Every door vertex then carries its side and its
// hinge, and the vertex shader swings it. Shut, nothing has moved and nothing shows.

import * as THREE from 'three';

/** The left door seen from the side, as [z, y] all the way round, from the foot of the rear edge. `hinge`: x, z. `belt`: where the window begins. `mirror`: further out than this above the belt is the door mirror. */
export const DOORS = {
  sedan: { hinge: [0.865, 0.900], rear: -0.34, belt: 0.965, top: 1.338, foot: 0.235, floor: 0.22, mirror: 0.785, line: [[-0.330, 0.235], [-0.3328, 0.337], [-0.3363, 0.472], [-0.3388, 0.607], [-0.340, 0.742], [-0.340, 0.922], [-0.340, 1.3385], [-0.22, 1.3357], [-0.1, 1.3322], [-0.04, 1.3301], [0.02, 1.3265], [0.08, 1.3156], [0.14, 1.2961], [0.2, 1.2709], [0.32, 1.2118], [0.44, 1.1493], [0.56, 1.0835], [0.68, 1.0159], [0.746, 0.974], [0.866, 0.935], [0.8783, 0.887], [0.8955, 0.807], [0.9083, 0.727], [0.9181, 0.647], [0.9225, 0.567], [0.9225, 0.527], [0.9174, 0.447], [0.9069, 0.367], [0.8995, 0.327], [0.8882, 0.287], [0.867, 0.247], [0.860, 0.235]] },
  sports: { hinge: [0.835, 0.715], rear: -0.51, belt: 0.822, top: 1.125, foot: 0.200, floor: 0.17, mirror: 0.757, line: [[-0.480, 0.200], [-0.4937, 0.257], [-0.5148, 0.347], [-0.5317, 0.437], [-0.541, 0.527], [-0.5427, 0.572], [-0.5396, 0.662], [-0.5234, 0.752], [-0.5099, 0.797], [-0.505, 0.818], [-0.505, 1.1015], [-0.3899, 1.1118], [-0.2699, 1.1209], [-0.1499, 1.1258], [-0.0899, 1.1254], [-0.0299, 1.1178], [0.0301, 1.0994], [0.0901, 1.0727], [0.2101, 1.0089], [0.3301, 0.9425], [0.4501, 0.8735], [0.531, 0.826], [0.676, 0.792], [0.6929, 0.732], [0.705, 0.692], [0.7218, 0.612], [0.7307, 0.532], [0.7322, 0.452], [0.7231, 0.372], [0.7051, 0.292], [0.6834, 0.212], [0.680, 0.200]] },
  suv: { hinge: [0.905, 0.925], rear: -0.36, belt: 1.120, top: 1.662, foot: 0.4095, floor: 0.42, mirror: 0.826, line: [[-0.352, 0.4095], [-0.3545, 0.506], [-0.3577, 0.641], [-0.3597, 0.821], [-0.360, 0.956], [-0.360, 1.6628], [-0.24, 1.6621], [-0.12, 1.6613], [-0.06, 1.6599], [0, 1.6561], [0.06, 1.6411], [0.12, 1.6082], [0.24, 1.5184], [0.36, 1.4239], [0.48, 1.3268], [0.6, 1.2271], [0.66, 1.1777], [0.716, 1.124], [0.930, 1.018], [0.9381, 0.976], [0.9457, 0.896], [0.9491, 0.816], [0.950, 0.736], [0.9493, 0.690], [0.9455, 0.600], [0.937, 0.500], [0.922, 0.4095]] },
};
export const WIDE = 1.0; // how far a door opens, radians

/** GLSL for the vertex shader: aD is side (1 left, 2 right, 0 not a door), hinge x, hinge z. */
export const DOOR = /* glsl */ `attribute vec3 aD;
void kDoor(inout vec3 p, inout vec3 n, vec2 open) { if (aD.x > 0.5) { float s = aD.x > 1.5 ? -1.0 : 1.0, a = -s * (s > 0.0 ? open.x : open.y), c = cos(a), k = sin(a); p.xz -= aD.yz; p.xz = vec2(p.x * c + p.z * k, p.z * c - p.x * k) + aD.yz; n.xz = vec2(n.x * c + n.z * k, n.z * c - n.x * k); } }`;

const inside = (L, z, y) => { let on = false; for (let i = 0, j = L.length - 1; i < L.length; j = i++) { const a = L[i], b = L[j]; if (a[1] > y !== b[1] > y && z < ((b[0] - a[0]) * (y - a[1])) / (b[1] - a[1]) + a[0]) on = !on; } return on; };
/** Do the segment and the triangle (both flat, z and y) touch? */
function meets(a, b, t) {
  const side = (p, q, r) => (q[0] - p[0]) * (r[1] - p[1]) - (q[1] - p[1]) * (r[0] - p[0]); const s = t.map((v) => side(a, b, v)); if (s.every((v) => v > -1e-9) || s.every((v) => v < 1e-9)) return false;
  const dz = b[0] - a[0], dy = b[1] - a[1], l = dz * dz + dy * dy; let lo = 1e9, hi = -1e9; for (let i = 0; i < 3; i++) { const j = (i + 1) % 3; if (s[i] * s[j] > 0) continue; if (s[i] === s[j]) continue; const k = s[i] / (s[i] - s[j]), z = t[i][0] + (t[j][0] - t[i][0]) * k, y = t[i][1] + (t[j][1] - t[i][1]) * k, u = ((z - a[0]) * dz + (y - a[1]) * dy) / l; lo = Math.min(lo, u); hi = Math.max(hi, u); } return hi > 1e-4 && lo < 1 - 1e-4;
}
/** Pieces that hang together, for the triangles in `list`. Returns the box round each one's piece. */
function pieces(P, I, list) {
  const at = new Map(), up = [], top = (i) => { while (up[i] !== i) i = up[i] = up[up[i]]; return i; }, node = (v) => { const k = `${Math.round(P[v * 3] * 5e3)},${Math.round(P[v * 3 + 1] * 5e3)},${Math.round(P[v * 3 + 2] * 5e3)}`; let n = at.get(k); if (n === undefined) { at.set(k, (n = up.length)); up.push(n); } return n; };
  const own = list.map((t) => { const a = top(node(I[t])), b = top(node(I[t + 1])); up[b] = a; const c = top(node(I[t + 2])); up[c] = top(a); return a; }); const box = new Map(); list.forEach((t, i) => { const r = top(own[i]); let b = box.get(r); if (!b) box.set(r, (b = { lo: [9, 9, 9], hi: [-9, -9, -9] })); for (let q = 0; q < 3; q++) for (let j = 0; j < 3; j++) { const v = P[I[t + q] * 3 + j]; if (v < b.lo[j]) b.lo[j] = v; if (v > b.hi[j]) b.hi[j] = v; } }); return own.map((o) => box.get(top(o)));
}

/** Cut both front doors out of one part of a car. `part`: paint, trim, cab, glass or mid. */
export function cut(geo, model, part) {
  const D = DOORS[model]; if (!D) return geo; const P0 = geo.attributes.position.array, N0 = geo.attributes.normal.array, M0 = geo.attributes.aM.array, I0 = geo.index.array, n0 = P0.length / 3, P = Array.from(P0), N = Array.from(N0), M = Array.from(M0), H = new Float32Array(n0).fill(0), side = Array.from(H), L = D.line, z0 = Math.min(...L.map((q) => q[0])), z1 = Math.max(...L.map((q) => q[0])), y0 = Math.min(...L.map((q) => q[1])), y1 = Math.max(...L.map((q) => q[1])), out = [], X = part === 'cab' ? 0.4 : 0.55;
  const maybe = [], rest = []; for (let t = 0; t < I0.length; t += 3) { const a = I0[t], b = I0[t + 1], c = I0[t + 2], x = Math.min(Math.abs(P[a * 3]), Math.abs(P[b * 3]), Math.abs(P[c * 3])), s = P[a * 3] > 0; if (x > X && P[b * 3] > 0 === s && P[c * 3] > 0 === s && Math.max(P[a * 3 + 2], P[b * 3 + 2], P[c * 3 + 2]) > z0 && Math.min(P[a * 3 + 2], P[b * 3 + 2], P[c * 3 + 2]) < z1 && Math.max(P[a * 3 + 1], P[b * 3 + 1], P[c * 3 + 1]) > y0 && Math.min(P[a * 3 + 1], P[b * 3 + 1], P[c * 3 + 1]) < y1 + 0.1) maybe.push(t); else rest.push(t); }
  const box = part === 'cab' ? pieces(P, I0, maybe) : null, twin = new Map(), keep = (v, s) => { if (!s) return v; const k = v * 2 + (s === 2 ? 1 : 0); let w = twin.get(k); if (w === undefined) { w = P.length / 3; for (let j = 0; j < 3; j++) P.push(P[v * 3 + j]); for (let j = 0; j < 4; j++) { N.push(N[v * 4 + j]); M.push(M[v * 4 + j]); } side.push(s); twin.set(k, w); } return w; };
  const mid = (a, b, k) => { const w = P.length / 3; for (let j = 0; j < 3; j++) P.push(P[a * 3 + j] + (P[b * 3 + j] - P[a * 3 + j]) * k); for (let j = 0; j < 4; j++) { N.push(Math.round(N[a * 4 + j] + (N[b * 4 + j] - N[a * 4 + j]) * k)); M.push(j === 0 || j === 2 ? M[a * 4 + j] : Math.round(M[a * 4 + j] + (M[b * 4 + j] - M[a * 4 + j]) * k)); } side.push(0); return w; };
  const at = (v) => [P[v * 3 + 2], P[v * 3 + 1]], put = (T, s) => out.push(keep(T[0], s), keep(T[1], s), keep(T[2], s));
  const split = (T, from, s) => { // along every stretch of the outline that runs through the triangle
    for (let e = from; e < L.length; e++) { const a = L[e], b = L[(e + 1) % L.length], t = T.map(at); if (!meets(a, b, t)) continue; const d = t.map((q) => (b[0] - a[0]) * (q[1] - a[1]) - (b[1] - a[1]) * (q[0] - a[0])), pos = [], neg = []; for (let i = 0; i < 3; i++) { const j = (i + 1) % 3; if (d[i] >= 0) pos.push(T[i]); if (d[i] <= 0) neg.push(T[i]); if (d[i] * d[j] < 0) { const m = mid(T[i], T[j], d[i] / (d[i] - d[j])); pos.push(m); neg.push(m); } } for (const g of [pos, neg]) for (let i = 1; i + 1 < g.length; i++) split([g[0], g[i], g[i + 1]], e + 1, s); return; }
    const c = T.map(at), z = (c[0][0] + c[1][0] + c[2][0]) / 3, y = (c[0][1] + c[1][1] + c[2][1]) / 3; put(T, inside(L, z, y) ? s : 0);
  };
  maybe.forEach((t, i) => {
    const T = [I0[t], I0[t + 1], I0[t + 2]], m = M[T[0] * 4], s = P[T[0] * 3] > 0 ? 1 : 2, x = Math.abs(P[T[0] * 3] + P[T[1] * 3] + P[T[2] * 3]) / 3, y = (P[T[0] * 3 + 1] + P[T[1] * 3 + 1] + P[T[2] * 3 + 1]) / 3, z = (P[T[0] * 3 + 2] + P[T[1] * 3 + 2] + P[T[2] * 3 + 2]) / 3;
    if (part === 'cab') { const b = box[i], near = Math.min(Math.abs(b.lo[0]), Math.abs(b.hi[0])), far = Math.max(Math.abs(b.lo[0]), Math.abs(b.hi[0])); if (m !== 16 && (near < 0.6 || (far < 0.745 && b.lo[2] > 0.2))) { put(T, 0); return; } } else { if (m === 19) { put(T, 0); return; } if (y > D.belt && x > D.mirror && z > D.belt - 0.65 && z < 0.85) { put(T, s); return; } }
    split(T, 0, s);
  });
  if (part === 'paint' || part === 'mid') edges(D, P, N, M, side, out, P0, I0, M0);
  const idx = new (P.length / 3 > 65535 ? Uint32Array : Uint16Array)(rest.length * 3 + out.length); let k = 0; for (const t of rest) { idx[k++] = I0[t]; idx[k++] = I0[t + 1]; idx[k++] = I0[t + 2]; } idx.set(out, k); return pack(P, N, M, side, D, idx, geo.boundingSphere);
}
function pack(P, N, M, side, D, idx, ball) {
  const g = new THREE.BufferGeometry(), h = new Float32Array(side.length * 3); side.forEach((s, i) => { if (s) { h[i * 3] = s; h[i * 3 + 1] = s === 1 ? D.hinge[0] : -D.hinge[0]; h[i * 3 + 2] = D.hinge[1]; } }); g.setAttribute('position', new THREE.BufferAttribute(new Float32Array(P), 3)); g.setAttribute('normal', new THREE.BufferAttribute(new Int8Array(N), 4, true)); g.setAttribute('aM', new THREE.BufferAttribute(new Uint8Array(M), 4)); g.setAttribute('aD', new THREE.BufferAttribute(h, 3)); g.setIndex(new THREE.BufferAttribute(idx, 1)); g.boundingSphere = ball; if (!ball) g.computeBoundingSphere(); return g;
}
/** The thickness of the door, and the frame it shuts into: one band round each, facing away from and into the gap. */
function edges(D, P, N, M, side, out, P0, I0, M0) {
  const L = [], src = D.line; for (let i = 0; i < src.length; i++) { const a = src[i], b = src[(i + 1) % src.length], n = Math.max(1, Math.ceil(Math.hypot(b[0] - a[0], b[1] - a[1]) / 0.07)); for (let k = 0; k < n; k++) L.push([a[0] + ((b[0] - a[0]) * k) / n, a[1] + ((b[1] - a[1]) * k) / n]); }
  const skin = L.map(([z, y]) => { let best = 1e9, x = 0.8; for (let v = 0; v < P0.length; v += 3) { const px = P0[v]; if (px < 0.55 || M0[(v / 3) * 4] !== 0 || (px > D.mirror && P0[v + 1] > D.belt)) continue; const d = (P0[v + 2] - z) ** 2 + (P0[v + 1] - y) ** 2; if (d < best) { best = d; x = px; } } return x; }), n = L.length; void I0;
  const smooth = skin.map((x, i) => Math.min(x, (skin[(i + n - 1) % n] + x * 2 + skin[(i + 1) % n]) / 4)), area = L.reduce((s, a, i) => { const b = L[(i + 1) % n]; return s + a[0] * b[1] - b[0] * a[1]; }, 0), way = area > 0 ? 1 : -1; // which side of the line is in
  for (const s of [1, 2]) for (const door of [true, false]) {
    const f = s === 1 ? 1 : -1, first = P.length / 3; for (let i = 0; i <= n; i++) for (const q of [0, 1]) { const c = i % n, a = L[(c + n - 1) % n], b = L[(c + 1) % n], l = Math.hypot(b[0] - a[0], b[1] - a[1]) || 1, nz = (-(b[1] - a[1]) / l) * way, ny = ((b[0] - a[0]) / l) * way, k = door ? 0.004 : -0.004, low = Math.min(1, Math.max(0, (D.belt + 0.03 - L[c][1]) / 0.22)), deep = (door ? 0.04 : 0.055) + low * (door ? 0.085 : 0.115), x = smooth[c] - (q ? deep : 0.006); P.push(x * f, L[c][1] + ny * k, L[c][0] + nz * k); const w = door ? -1 : 1; N.push(0, Math.round(ny * w * 127), Math.round(nz * w * 127), 0); M.push(0, q ? 95 : 190, 0, 0); side.push(door ? s : 0); }
    for (let i = 0; i < n; i++) { const a = first + i * 2, b = a + 1, c = a + 2, d = a + 3; if ((door ? 1 : -1) * f * way > 0) out.push(a, c, b, b, c, d); else out.push(a, b, c, b, d, c); }
  }
}
/** What can be seen through an open door of a car whose cabin is not drawn otherwise: seats, dashboard, wheel, floor. */
export function cabin(cab, steer, meta, model) {
  const D = DOORS[model], c = cab.attributes, P = Array.from(c.position.array), N = Array.from(c.normal.array), M = Array.from(c.aM.array), side = []; for (let i = 0; i < c.position.count; i++) side.push(c.aD ? c.aD.array[i * 3] : 0); const idx = Array.from(cab.index.array), w = meta.wheel, m = new THREE.Matrix4().makeRotationFromEuler(new THREE.Euler(w[3], Math.PI, 0, 'YXZ')).setPosition(w[0], w[1], w[2]), v = new THREE.Vector3(), s = steer.attributes, base = P.length / 3;
  for (let i = 0; i < s.position.count; i++) { v.fromBufferAttribute(s.position, i).applyMatrix4(m); P.push(v.x, v.y, v.z); v.fromBufferAttribute(s.normal, i).transformDirection(m); N.push(Math.round(v.x * 127), Math.round(v.y * 127), Math.round(v.z * 127), 0); for (let j = 0; j < 4; j++) M.push(s.aM.array[i * 4 + j]); side.push(0); } for (const i of steer.index.array) idx.push(base + i);
  const quad = (a, b, c2, d, n) => { const o = P.length / 3; for (const q of [a, b, c2, d]) { P.push(...q); N.push(n[0] * 127, n[1] * 127, n[2] * 127, 0); M.push(14, 70, 0, 0); side.push(0); } idx.push(o, o + 1, o + 2, o, o + 2, o + 3); }, y = D.floor, h = D.belt, X = 0.79;
  quad([-X, y, 1.02], [X, y, 1.02], [X, y, -1.2], [-X, y, -1.2], [0, 1, 0]); quad([-X, y, 1.02], [-X, y, -1.2], [-X, y + 0.3, -1.2], [-X, y + 0.3, 1.02], [1, 0, 0]); quad([X, y, -1.2], [X, y + 0.3, -1.2], [X, y + 0.3, 1.02], [X, y, 1.02], [-1, 0, 0]); quad([-X, y, 1.02], [-X, h - 0.1, 1.02], [X, h - 0.1, 1.02], [X, y, 1.02], [0, 0, -1]); quad([-X, y, -1.2], [X, y, -1.2], [X, h, -1.2], [-X, h, -1.2], [0, 0, 1]);
  return pack(P, N, M, side, D, new (P.length / 3 > 65535 ? Uint32Array : Uint16Array)(idx), cab.boundingSphere);
}
/** Only the doors, for the shadow they throw while open. */
export function leaf(geo, s) { const D = geo.attributes.aD.array, I = geo.index.array, keep = []; for (let t = 0; t < I.length; t += 3) if (D[I[t] * 3] === s) keep.push(I[t], I[t + 1], I[t + 2]); const g = new THREE.BufferGeometry(); g.setAttribute('position', geo.attributes.position); g.setIndex(keep); g.boundingSphere = geo.boundingSphere; return g; }
