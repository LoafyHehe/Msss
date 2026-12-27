// One big triangle, used for every full-screen effect.
import * as THREE from 'three';

const geometry = new THREE.BufferGeometry();
geometry.setAttribute('position', new THREE.BufferAttribute(new Float32Array([-1, -1, 0, 3, -1, 0, -1, 3, 0]), 3));
const camera = new THREE.Camera();
const mesh = new THREE.Mesh(geometry);
mesh.frustumCulled = false;
const scene = new THREE.Scene();
scene.add(mesh);
scene.matrixWorldAutoUpdate = false;

export const VERT = 'varying vec2 vUv; void main() { vUv = position.xy * 0.5 + 0.5; gl_Position = vec4(position.xy, 0.0, 1.0); }';

export function passMaterial(fragmentShader, uniforms, extra = {}) {
  return new THREE.ShaderMaterial({ vertexShader: VERT, fragmentShader, uniforms, depthTest: false, depthWrite: false, toneMapped: false, ...extra });
}
/** Draw `material` into `target` (null = canvas). Clears nothing: every pixel is written. */
export function draw(renderer, material, target, face = 0) {
  mesh.material = material;
  const clear = renderer.autoClear;
  renderer.autoClear = false;
  renderer.setRenderTarget(target, face);
  renderer.render(scene, camera);
  renderer.autoClear = clear;
}
export function target(w, h, opts = {}) {
  return new THREE.WebGLRenderTarget(w, h, {
    type: THREE.HalfFloatType, format: THREE.RGBAFormat, minFilter: THREE.LinearFilter, magFilter: THREE.LinearFilter,
    depthBuffer: false, stencilBuffer: false, generateMipmaps: false, ...opts,
  });
}
