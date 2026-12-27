// The renderer: owns the scene, the passes and their order, and turns graphics settings
// into what they mean for each part.

import * as THREE from 'three';
import { G, quality, refreshMaterials } from './shaders.js';
import { Shadows, SHADOW_LEVELS } from './shadows.js';
import { Post } from './post.js';
import { clamp, damp, lerp } from '../util.js';

const BASE_PIXELS = 1920 * 1080;
const CUBE_ONLY = 3; // layer for stand-ins that only reflections see

export class Engine {
  /** `xr`: a headset is there, so ask for a context on the graphics chip it hangs on. */
  constructor(canvas, xr) {
    const context = xr ? canvas.getContext('webgl2', { alpha: false, antialias: false, depth: false, stencil: false, premultipliedAlpha: true, preserveDrawingBuffer: false, powerPreference: 'high-performance', xrCompatible: true }) || undefined : undefined; this.xr = null;
    const r = (this.r = new THREE.WebGLRenderer({ canvas, context, antialias: false, alpha: false, depth: false, stencil: false, powerPreference: 'high-performance', preserveDrawingBuffer: false }));
    r.outputColorSpace = THREE.LinearSRGBColorSpace; r.toneMapping = THREE.NoToneMapping; r.info.autoReset = false; r.sortObjects = true; r.setPixelRatio(1); r.shadowMap.enabled = false; r.debug.checkShaderErrors = true;
    const gl = r.getContext(); gl.getExtension('EXT_color_buffer_float'); gl.getExtension('EXT_float_blend'); const dbg = gl.getExtension('WEBGL_debug_renderer_info'); this.gpu = dbg ? gl.getParameter(dbg.UNMASKED_RENDERER_WEBGL) : 'unknown'; this.maxAniso = r.capabilities.getMaxAnisotropy();
    this.scene = new THREE.Scene(); this.camera = new THREE.PerspectiveCamera(62, 16 / 9, 0.2, 9500); this.camera.matrixAutoUpdate = true; this.shadows = new Shadows(r); this.post = new Post(r); this.exposure = 0.5; this.brightness = 1; this.scale = 1; this.dyn = 1; this.dynamic = true; this.frame = 0; this.stats = { calls: 0, tris: 0 };
    this.cube = new THREE.WebGLCubeRenderTarget(128, { type: THREE.HalfFloatType, generateMipmaps: true, minFilter: THREE.LinearMipmapLinearFilter, magFilter: THREE.LinearFilter }); G.uCarCube.value = this.cube.texture; this.cubeCams = [[1, 0, 0, 0, 1, 0], [-1, 0, 0, 0, 1, 0], [0, 1, 0, 0, 0, -1], [0, -1, 0, 0, 0, 1], [0, 0, 1, 0, 1, 0], [0, 0, -1, 0, 1, 0]].map(([x, y, z, a, b, c]) => { const k = new THREE.PerspectiveCamera(-90, 1, 0.4, 900); k.up.set(a, b, c); k.lookAt(x, y, z); k.updateMatrixWorld(); k.userData.q = k.quaternion.clone(); k.layers.enable(CUBE_ONLY); return k; }); this.cubeFace = 0; this.cubeFill = 6;
    this.mirrorRT = null; this.mirrorCam = new THREE.PerspectiveCamera(24, 108 / 26, 0.5, 600); this.mirrorCam.layers.enable(CUBE_ONLY); this.hideForProbe = []; this.timer = gl.getExtension('EXT_disjoint_timer_query_webgl2'); this.busy = []; this.idle = []; this.timing = null; this.gpuMs = 0; this.wait = 150;
    this._v = new THREE.Vector3(); this._q = new THREE.Quaternion();
    this.uploads = new Set(); // pictures drawn on a canvas while driving
  }
  /** Things that reflections should skip, because a cheaper stand-in on their own layer replaces them. */
  setProbeHidden(list) { this.hideForProbe = list; }

  apply(g, world, textures) {
    this.settings = g; this.world = world; this.dynamic = g.dynamic; this.brightness = g.brightness / 100; const ref = g.reflections; this.cubeOn = ref !== 'off' && ref !== 'low'; this.mirrorOn = ref !== 'off'; G.uCarCubeOn.value = this.cubeOn ? 1 : 0; this.ssr = ref === 'ultra' ? 34 : ref === 'high' ? 20 : 0; this.cubeFill = 6;
    this.shadows.setLevel(g.shadows); this.post.ao = g.ao === 'off' ? 'off' : g.ao === 'high' ? 'high' : 'half'; this.post.aa = g.aa === 'off' ? 'off' : g.aa === 'smaa' ? 'smaa' : 'fxaa'; this.post.bloom = (g.bloom / 100) * 0.10; this.post.blur = (g.blur / 100) * 0.9; this.samples = g.aa === 'msaa4' ? 4 : g.aa === 'msaa2' ? 2 : 0;
    const q = SHADOW_LEVELS[g.shadows].q || 1, d = g.detail ? 2 : g.textures === 'low' ? 0 : 1, big = g.detail ? 256 : 128; this.post.rays = g.shafts && g.shadows !== 'off'; if (this.cube.width !== big) { this.cube.setSize(big, big); this.cubeFill = 6; } if (q !== quality.shadowQ || (this.ssr > 0) !== quality.ssr || d !== quality.detail || (this.samples > 0) !== quality.msaa) { quality.msaa = this.samples > 0; world?.foliage.setSamples(this.samples); quality.shadowQ = q; quality.ssr = this.ssr > 0; quality.detail = d; refreshMaterials(); }
    if (world) { const D = g.distance / 100; world.foliage.far = D; world.foliage.setDensity(g.vegetation / 100); world.foliage.last.x = 1e9; world.static.setFar(1700 * D, 220 * D); world.land.detail = lerp(0.7, 1.25, (g.distance - 50) / 100); world.foliage.setHero(g.detail ? 26 : 0); }
    this.resize(true);
  }
  /** From here on every frame goes to the headset, once per eye. `views` is filled in by js/vr.js. */
  startXr(layer) { const rt = new THREE.WebGLRenderTarget(layer.framebufferWidth, layer.framebufferHeight, { depthBuffer: false }); this.r.setRenderTargetFramebuffer(rt, layer.framebuffer); this.xr = { layer, rt, views: [] }; this.dyn = 0.8; this.avg = 0; this.gpuMs = 0; this.test = null; this.stuck = 0; this.hold = 60; }
  stopXr() { this.xr = null; this.post.main.resolveDepthBuffer = true; this.post.show(null); this.r.setRenderTarget(null); this.dyn = 1; this.avg = 0; }
  resize(force) {
    if (this.xr) { if (force) { const L = this.xr.layer, w = Math.max(2, Math.floor(L.framebufferWidth / 4) * 2), h = Math.max(2, Math.floor(L.framebufferHeight / 2) * 2); this.post.resize(w, h, w, h, this.samples ?? 0); this.rw = w; this.rh = h; } return; }
    const w = Math.max(320, window.innerWidth), h = Math.max(200, window.innerHeight), dpr = window.devicePixelRatio || 1; if (!force && w === this.cssW && h === this.cssH && dpr === this.dpr) return; this.cssW = w; this.cssH = h; this.dpr = dpr; const g = this.settings || { scale: 100 };
    const fit = Math.sqrt(BASE_PIXELS / (w * h)), k = fit * (g.scale / 100), max = this.r.capabilities.maxTextureSize, rw = Math.min(max, Math.round((w * k) / 2) * 2), rh = Math.min(max, Math.round((h * k) / 2) * 2); const native = Math.max(1, dpr), out = Math.min(native, Math.max(k, Math.min(1, native))); const ow = Math.round(w * out), oh = Math.round(h * out);
    let s = this.samples ?? 0; if (rw * rh > BASE_PIXELS * 2.2 && s > 2) s = 2; this.r.setSize(ow, oh, false); this.post.resize(rw, rh, ow, oh, s); this.rw = rw; this.rh = rh; this.camera.aspect = w / h; this.camera.updateProjectionMatrix();
  }
  /** Wait until the graphics card has really finished: used only while measuring. */
  finish() { const gl = this.r.getContext(); this.r.setRenderTarget(null); gl.readPixels(0, 0, 1, 1, gl.RGBA, gl.UNSIGNED_BYTE, (this._px ||= new Uint8Array(4))); }
  beginTimer() { const T = this.timer; if (!T || this.xr) return; /* headsets do not all like being timed, and gpuMs would be stale */ const gl = this.r.getContext(); if (this.busy.length && gl.getQueryParameter(this.busy[0], gl.QUERY_RESULT_AVAILABLE)) { const q = this.busy.shift(); if (!gl.getParameter(T.GPU_DISJOINT_EXT)) { const ms = gl.getQueryParameter(q, gl.QUERY_RESULT) / 1e6; if (ms > 0.05 && ms < 500) this.gpuMs = this.gpuMs ? this.gpuMs * 0.9 + ms * 0.1 : ms; } this.idle.push(q); } if (this.busy.length > 3) return; const q = this.idle.pop() || gl.createQuery(); gl.beginQuery(T.TIME_ELAPSED_EXT, q); this.timing = q; }
  endTimer() { if (!this.timing) return; const gl = this.r.getContext(); gl.endQuery(this.timer.TIME_ELAPSED_EXT); this.busy.push(this.timing); this.timing = null; }
  /** Raise or lower the resolution in use so the frame time stays on target. */
  adapt(frameMs, targetMs, cpuMs = 0) {
    if (!this.dynamic) { this.dyn = 1; return; } this.avg = this.avg ? lerp(this.avg, Math.min(frameMs, 80), 0.08) : targetMs; this.hold = (this.hold || 0) - 1; if (this.hold > 0) return; const late = this.avg > targetMs * 1.10, script = cpuMs > targetMs * 0.92 && !(this.gpuMs > targetMs * 0.8); // fewer pixels cannot help a slow script
    if (this.xr) { this.adaptXr(late, targetMs); return; }
    const least = 0.5; if (late && !script && this.dyn > least) { if (this.raised) this.wait = Math.min(1800, this.wait * 2); this.raised = false; this.dyn = Math.max(least, this.dyn - (this.avg > targetMs * 1.4 ? 0.10 : 0.05)); this.hold = 24; this.calm = 0; }
    else if (!late && this.dyn < 1 && !(this.gpuMs > targetMs * 0.86)) { this.calm = (this.calm || 0) + 1; if (this.calm > this.wait) { this.dyn = Math.min(1, this.dyn + 0.05); this.raised = true; this.hold = 40; this.calm = 0; } } else this.calm = 0;
  }
  /** A headset does not tell what makes a frame late. So lower the resolution as a test, and if two steps gain nothing, it is not the pixels: give them back. */
  adaptXr(late, targetMs) {
    const least = 0.55; if (this.stuck > 0) { this.stuck--; if (!late) this.stuck = 0; return; }
    if (late) { this.calm = 0; const T = this.test; if (T && (T.from - this.dyn > 0.19 || this.dyn <= least)) { this.test = null; if (this.avg > T.avg * 0.93) { this.dyn = T.from; this.stuck = 3600; return; } } if (this.dyn <= least) { this.hold = 60; return; } this.test ||= { from: this.dyn, avg: this.avg }; if (this.raised) this.wait = Math.min(1800, this.wait * 2); this.raised = false; this.dyn = Math.max(least, this.dyn - 0.1); this.hold = 40; return; }
    this.test = null; if (this.dyn < 1 && this.avg < targetMs * 1.04) { this.calm = (this.calm || 0) + 1; if (this.calm > this.wait) { this.dyn = Math.min(1, this.dyn + 0.05); this.raised = true; this.hold = 40; this.calm = 0; } } else this.calm = 0;
  }
  probe(on) { for (const o of this.hideForProbe) { if (on) { o.userData.was = o.visible; o.visible = false; } else o.visible = o.userData.was; } }
  renderCube(car) {
    if (!this.cubeOn) return; const p = car.position, n = this.cubeFill > 0 ? 6 : this.settings.detail ? 2 : 1, ssr = G.uSSR.value; G.uSSR.value = 0; this.probe(true); const mips = this.cube.texture; for (let i = 0; i < n; i++) { const f = this.cubeFace, c = this.cubeCams[f]; c.position.set(p.x, p.y + 0.95, p.z); c.quaternion.copy(c.userData.q); c.updateMatrixWorld(); mips.generateMipmaps = f === 5 || (n === 1); this.r.setRenderTarget(this.cube, f); this.r.render(this.scene, c); this.cubeFace = (f + 1) % 6; } mips.generateMipmaps = true; this.probe(false); this.cubeFill = 0; G.uSSR.value = ssr; this.r.setRenderTarget(null);
  }
  renderMirror(car, meta, material) {
    if (!this.mirrorOn) return; if (!this.mirrorRT) { this.mirrorRT = new THREE.WebGLRenderTarget(624, 150, { type: THREE.HalfFloatType }); this.mirrorRT.texture.wrapS = THREE.RepeatWrapping; this.mirrorRT.texture.repeat.x = -1; material.map = this.mirrorRT.texture; material.color.set(0xcccccc); material.needsUpdate = true; }
    if (this.frame % (this.xr ? 3 : 2)) return; const c = this.mirrorCam, ssr = G.uSSR.value; G.uSSR.value = 0; this._v.set(0, meta.mirror[1] - 0.05, -1.1).applyQuaternion(car.quaternion).add(car.position); c.position.copy(this._v); this._v.set(0, meta.mirror[1] - 0.6, -12).applyQuaternion(car.quaternion).add(car.position); c.up.set(0, 1, 0); c.lookAt(this._v); c.updateMatrixWorld(); this.probe(true); this.r.setRenderTarget(this.mirrorRT); this.r.clear(); this.r.render(this.scene, c); this.probe(false); G.uSSR.value = ssr; this.r.setRenderTarget(null);
  }
  render(opts) {
    const { car, phys, inside, dt, light } = opts, r = this.r, cam = this.camera; r.info.reset(); this.beginTimer(); this.frame++; for (const t of this.uploads) r.initTexture(t); /* never in the middle of the scene: phone and headset chips then lose what is drawn after it */ const W = this.world; if (W) { W.land.update(cam); W.foliage.update(cam); W.static.update(cam.position, this.shadows.L.far + 60); const far = W.static.baseFar; for (const m of W.roadMeshes) { const s = m.geometry.boundingSphere, d = Math.hypot(s.center.x - cam.position.x, s.center.z - cam.position.z) - s.radius; m.visible = d < (m.userData.decal ? 420 : far * 1.3); } }
    G.uSunDir.value.copy(light.dir); G.uSunCol.value.copy(light.sun); G.uNight.value = light.night; G.uLampOn.value = 3.0 * Math.min(1, Math.max(0, light.night * 1.6 - 0.15)); this.exposure = damp(this.exposure, light.exposure, opts.instant ? 1e3 : 2.5, dt); G.uSSR.value = this.ssr;
    if (this.xr && car && W) { const p = car.root.position; if (this.frame % 6 === 0 || opts.instant) this.sunny = W.foliage.sunAt(p.x, p.y + 1, p.z, light.dir); G.uCabin.value.y = opts.instant ? this.sunny : damp(G.uCabin.value.y, this.sunny ?? 1, 1.6, dt); } this.shadows.render(cam, light.dir, opts.instant, car?.root); if (car) { this.renderCube(car.root); if (inside) this.renderMirror(car.root, car.meta, car.mirrorMat); }
    this.post.air = 0.00045 + 0.0011 * light.haze; this.post.scale = this.dyn; if (this.xr) { this.renderEyes(cam, opts); return; } const target = this.post.region(); this.post.begin(cam); for (const m of opts.screenSized || []) m.value.set(this.post.vw, this.post.vh); r.setRenderTarget(target); r.clear(true, true, false); r.render(this.scene, cam);
    this.post.render(cam, { exposure: this.exposure * this.brightness, car: car ? opts.carBox : null, carHalf: car ? car.half : null, dt }); this.done();
  }
  done() { const r = this.r; r.setRenderTarget(null); this.stats.calls = r.info.render.calls; this.stats.tris = r.info.render.triangles; this.endTimer(); }
  /** The scene and its finishing passes for each eye, side by side in the headset's own picture. */
  renderEyes(cam, opts) {
    const r = this.r, P = this.post, X = this.xr, S = this.scene; if (P.aa !== 'fxaa') P.aa = 'off'; P.main.resolveDepthBuffer = P.ao !== 'off' || P.rays || P.blur > 0 || G.uSSR.value > 0; for (const e of X.views) {
      const target = P.region(); P.begin(e.cam); for (const m of opts.screenSized || []) m.value.set(P.vw, P.vh); r.setRenderTarget(target); r.clear(true, true, false); r.render(S, e.cam); S.matrixWorldAutoUpdate = false; // nothing moves between the eyes
      X.rt.viewport.set(e.x, e.y, e.w, e.h); P.show(X.rt); P.render(e.cam, { exposure: this.exposure * this.brightness, car: null, carHalf: null, dt: opts.dt });
    } S.matrixWorldAutoUpdate = true; this.done();
  }
}
