// Cascaded sun shadows in one depth atlas. Shadow casters live in their own scene with
// cheap depth-only materials, so the shadow pass never touches the visible materials.
// The near cascade is redrawn every frame, the far ones take turns.

import * as THREE from 'three';
import { G } from './shaders.js';

export const CABIN = 5; // layer of casters that shade the player's own cabin
export const shadowScene = new THREE.Scene();
shadowScene.matrixWorldAutoUpdate = false;

/** Give a visible mesh a twin in the shadow scene. `cascades` is a bit mask (1 near .. 8 far). */
export function castShadow(mesh, material, { cascades = 15, geometry = mesh.geometry } = {}) {
  const t = new THREE.Mesh(geometry, material);
  t.matrixAutoUpdate = false; t.matrixWorldAutoUpdate = false;
  t.matrixWorld = mesh.matrixWorld; // shared, so it follows the visible one for free
  t.frustumCulled = mesh.frustumCulled;
  t.layers.mask = cascades;
  shadowScene.add(t);
  return t;
}

export const SHADOW_LEVELS = {
  off: { n: 0, tile: 0, far: 0 },
  headset: { n: 3, tile: 1024, far: 130, q: 1, cabin: true }, // the fourth tile holds the car alone, for its own cabin
  low: { n: 2, tile: 1024, far: 90, q: 1 },
  medium: { n: 3, tile: 1024, far: 160, q: 1 },
  high: { n: 3, tile: 1536, far: 240, q: 2 },
  ultra: { n: 4, tile: 2048, far: 420, q: 2 },
};

export class Shadows {
  constructor(renderer) {
    this.r = renderer; this.rt = null; this.level = null;
    this.cams = [0, 1, 2, 3].map((i) => { const c = new THREE.OrthographicCamera(-1, 1, 1, -1, 0, 1); c.layers.mask = 1 << i; c.matrixAutoUpdate = false; c.matrixWorldAutoUpdate = false; return c; });
    this.radius = [0, 0, 0, 0]; this.frame = 0;
    this.bias = new THREE.Matrix4().set(0.5, 0, 0, 0.5, 0, 0.5, 0, 0.5, 0, 0, 0.5, 0.5, 0, 0, 0, 1);
    this._c = new THREE.Vector3(); this._f = new THREE.Vector3(); this._x = new THREE.Vector3(); this._y = new THREE.Vector3(); this._e = new THREE.Vector3();
    this.setLevel('off');
  }
  setLevel(name) {
    if (name === this.level) return;
    this.level = name; const L = (this.L = SHADOW_LEVELS[name]);
    if (this.rt) { this.rt.depthTexture.dispose(); this.rt.dispose(); this.rt = null; }
    const size = L.n ? L.tile * 2 : 4;
    const d = new THREE.DepthTexture(size, size, THREE.UnsignedIntType);
    d.compareFunction = THREE.LessEqualCompare; d.minFilter = d.magFilter = THREE.LinearFilter;
    this.rt = new THREE.WebGLRenderTarget(size, size, { depthTexture: d, format: THREE.RedFormat, type: THREE.UnsignedByteType, generateMipmaps: false });
    this.rt.scissorTest = true;
    G.uShadowMap.value = d;
    G.uShadowInfo.value.set(L.n, 1 / size, L.n ? 1 : 0, 0.5);
    this.splits = L.n === 2 ? [0.3, 1] : L.n === 3 ? [0.085, 0.30, 1] : [0.05, 0.16, 0.45, 1];
    this.cams[3].layers.mask = L.cabin ? 1 << CABIN : 1 << 3; G.uCabin.value.x = L.cabin ? 1 : 0;
    this.frame = 0;
    this.r.setRenderTarget(this.rt); this.r.clear(); this.r.setRenderTarget(null);
  }
  /** Fit cascade i round its slice of the view, snapped to whole texels so edges do not crawl. */
  fit(i, camera, sun, car) {
    const L = this.L, own = L.cabin && i === 3, near = i === 0 ? 0.1 : L.far * this.splits[i - 1] * 0.9, far = L.far * (this.splits[i] ?? 1);
    const th = Math.tan(THREE.MathUtils.degToRad(camera.fov / 2)), k2 = th * th * (1 + camera.aspect * camera.aspect);
    let mid = 0.5 * (near + far) * (1 + k2), rad;
    if (mid > far) { mid = far; rad = far * Math.sqrt(k2); } else rad = Math.sqrt((mid - near) ** 2 + near * near * k2);
    rad = Math.ceil(rad * 1.06 * 4) / 4 + i * 1.5; // slack for the frames in which this cascade rests
    camera.getWorldDirection(this._f); this._c.copy(camera.position).addScaledVector(this._f, mid);
    if (own) { rad = 3.5; this._c.copy(car.position); this._c.y += 0.7; } // sharp, and fixed to the car: a grid fixed to the ground would slide through the cabin and flicker
    const c = this.cams[i];
    this._x.set(0, 1, 0).cross(sun); if (this._x.lengthSq() < 1e-4) this._x.set(1, 0, 0); this._x.normalize(); this._y.crossVectors(sun, this._x);
    const texel = (rad * 2) / L.tile, a = own ? this._c.dot(this._x) : Math.round(this._c.dot(this._x) / texel) * texel, b = own ? this._c.dot(this._y) : Math.round(this._c.dot(this._y) / texel) * texel, d = this._c.dot(sun);
    const back = rad + 260;
    this._e.set(0, 0, 0).addScaledVector(this._x, a).addScaledVector(this._y, b).addScaledVector(sun, d + back);
    c.matrixWorld.makeBasis(this._x, this._y, sun).setPosition(this._e); c.matrixWorldInverse.copy(c.matrixWorld).invert();
    c.left = -rad; c.right = rad; c.top = rad; c.bottom = -rad; c.near = 0; c.far = back + rad + 120; c.updateProjectionMatrix();
    G.uShadowMat.value[i].copy(this.bias).multiply(c.projectionMatrix).multiply(c.matrixWorldInverse);
    const slope = 1.2 + 2.2 * (1 - Math.min(1, sun.y * 1.4));
    G.uShadowBias.value.setComponent(i, texel * slope);
    this.radius[i] = rad;
  }
  render(camera, sun, force, car) {
    const L = this.L; if (!L.n) return;
    const r = this.r, f = this.frame++, rt = this.rt;
    for (let i = 0; i < 4; i++) {
      if (i >= L.n && !(i === 3 && L.cabin && car)) continue;
      if (!force && f > 2 && !(i === 0 || (i === 1 && f % 2 === 0) || (i === 2 && f % 4 === 1) || (i === 3 && (L.cabin || f % 8 === 3)))) continue;
      this.fit(i, camera, sun, car);
      rt.viewport.set((i & 1) * L.tile, (i >> 1) * L.tile, L.tile, L.tile); rt.scissor.copy(rt.viewport);
      r.setRenderTarget(rt); r.render(shadowScene, this.cams[i]);
    }
  }
}
