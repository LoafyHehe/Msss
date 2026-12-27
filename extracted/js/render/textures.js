// Loads the texture sheets and packs the tiling surfaces into two texture arrays:
// colour + height, and normal + roughness + cavity.

import * as THREE from 'three';
import { G } from './shaders.js';

// name, relief strength, roughness at the bottom, roughness at the top
const SURFACES = [
  ['grass', 2.2, 0.95, 0.80], ['meadow', 2.2, 0.95, 0.82], ['dirt', 1.8, 0.95, 0.88], ['plough', 2.6, 0.97, 0.90],
  ['wheat', 2.4, 0.92, 0.78], ['crop', 2.4, 0.95, 0.80], ['forest', 2.2, 0.95, 0.80], ['rock', 3.2, 0.95, 0.78],
  ['shore', 1.8, 0.92, 0.75], ['gravel', 2.6, 0.97, 0.82], ['concrete', 1.0, 0.92, 0.80], ['cement', 1.2, 0.93, 0.80],
  ['brick', 2.2, 0.95, 0.82], ['brick_buff', 2.2, 0.95, 0.82], ['stone', 2.4, 0.95, 0.80], ['stucco', 0.9, 0.93, 0.86],
  ['siding', 1.6, 0.75, 0.55], ['shingle', 2.0, 0.97, 0.88], ['seam', 1.4, 0.45, 0.32], ['metal', 0.5, 0.55, 0.38],
  ['plain', 0.5, 0.60, 0.50], ['planks', 1.6, 0.95, 0.80], ['bark', 3.4, 0.98, 0.88], ['hedge', 3.0, 0.90, 0.62], ['pavers', 1.6, 0.93, 0.78],
];
const ROADS = [['asphalt', 1.5, 0.92, 0.74], ['asphalt_old', 1.8, 0.95, 0.80], ['gravel', 2.6, 0.97, 0.82]];
export const LAYER = Object.fromEntries(SURFACES.map((s, i) => [s[0], i]));

const canvas = document.createElement('canvas');
const ctx = canvas.getContext('2d', { willReadFrequently: true });

export async function loadImage(url) {
  const r = await fetch(url);
  if (!r.ok) throw new Error(`Could not load ${url} (${r.status})`);
  return createImageBitmap(await r.blob(), { colorSpaceConversion: 'none', premultiplyAlpha: 'none' });
}
function pixels(img, size) {
  canvas.width = canvas.height = size;
  ctx.imageSmoothingQuality = 'high';
  ctx.drawImage(img, 0, 0, size, size);
  return ctx.getImageData(0, 0, size, size).data;
}
function packLayer(size, colour, height, [, strength, r0, r1], outC, outN, layer) {
  const n = size * size, off = layer * n * 4, m = size - 1, k = (strength * size) / 512 / 255 * 2.4;
  for (let y = 0; y < size; y++) {
    const up = ((y - 1) & m) * size, dn = ((y + 1) & m) * size, row = y * size, u4 = ((y - 5) & m) * size, d4 = ((y + 5) & m) * size;
    for (let x = 0; x < size; x++) {
      const i = row + x, o = off + i * 4, xl = (x - 1) & m, xr = (x + 1) & m, h = height[i * 4];
      outC[o] = colour[i * 4]; outC[o + 1] = colour[i * 4 + 1]; outC[o + 2] = colour[i * 4 + 2]; outC[o + 3] = h;
      const dx = (height[(row + xl) * 4] - height[(row + xr) * 4]) * k, dy = (height[(up + x) * 4] - height[(dn + x) * 4]) * k;
      const l = 1 / Math.sqrt(dx * dx + dy * dy + 1);
      const around = (height[(u4 + x) * 4] + height[(d4 + x) * 4] + height[(row + ((x - 5) & m)) * 4] + height[(row + ((x + 5) & m)) * 4]) / 4;
      outN[o] = (dx * l * 0.5 + 0.5) * 255; outN[o + 1] = (dy * l * 0.5 + 0.5) * 255;
      outN[o + 2] = (r0 + (r1 - r0) * (h / 255)) * 255;
      outN[o + 3] = Math.max(0, Math.min(255, 255 - Math.max(0, around - h) * 1.6));
    }
  }
}
function arrayTexture(data, size, layers, srgb, aniso) {
  const t = new THREE.DataArrayTexture(data, size, size, layers);
  t.format = THREE.RGBAFormat; t.type = THREE.UnsignedByteType;
  t.colorSpace = srgb ? THREE.SRGBColorSpace : THREE.NoColorSpace;
  t.wrapS = t.wrapT = THREE.RepeatWrapping;
  t.minFilter = THREE.LinearMipmapLinearFilter; t.magFilter = THREE.LinearFilter;
  t.generateMipmaps = true; t.anisotropy = aniso; t.needsUpdate = true;
  t.onUpdate = () => { t.source.data.data = null; t.onUpdate = null; }; // the GPU has it now
  return t;
}
function sheet(img, { srgb = true, repeat = false, aniso = 8, flipY = false, size = 0 } = {}) {
  let src = img;
  if (size && size < img.width) {
    src = document.createElement('canvas'); src.width = src.height = size;
    const c = src.getContext('2d'); c.imageSmoothingQuality = 'high'; c.drawImage(img, 0, 0, size, size);
  }
  const t = new THREE.Texture(src);
  t.colorSpace = srgb ? THREE.SRGBColorSpace : THREE.NoColorSpace;
  t.wrapS = t.wrapT = repeat ? THREE.RepeatWrapping : THREE.ClampToEdgeWrapping;
  t.generateMipmaps = true; t.minFilter = THREE.LinearMipmapLinearFilter; t.flipY = flipY; t.anisotropy = aniso;
  t.needsUpdate = true;
  return t;
}

/** The sheet was drawn when the seventh shop still sold leather: paint its new name over the old one. Without a canvas the old one stays. */
function repaint(img) {
  try {
    const c = document.createElement('canvas'), x = c.getContext('2d'), k = img.width / 2048, X = 1536 * k, Y = 736 * k, W = 512 * k, H = 96 * k; c.width = img.width; c.height = img.height; x.drawImage(img, 0, 0); x.fillStyle = '#2b2f1e'; x.fillRect(X, Y, W, H);
    x.fillStyle = '#ecdcb4'; x.textAlign = 'center'; x.textBaseline = 'alphabetic'; let s = 66 * k; const font = () => { x.font = `700 ${s}px Rockwell, "Roboto Slab", "Bitter", Georgia, serif`; }; font(); const wide = x.measureText('HARROW ARMS').width; if (wide > W * 0.9) { s *= (W * 0.9) / wide; font(); } x.fillText('HARROW ARMS', X + W / 2, Y + H / 2 + s * 0.35); return c;
  } catch { return img; }
}

export const TEX_SIZE = { low: [256, 512, 1024], medium: [512, 1024, 2048], high: [512, 1024, 2048], ultra: [1024, 1024, 2048] };

export class TextureLibrary {
  constructor(base) { this.base = base; this.images = new Map(); }
  async load(tick) {
    const names = [...new Set([...SURFACES, ...ROADS].map((s) => s[0]))];
    const files = [...names.flatMap((n) => [`tex/${n}_c.webp`, `tex/${n}_h.webp`]), 'decals.webp', 'signs.webp', 'foliage.webp', 'noise.png', 'ripples.webp', 'cloudnoise.png'];
    let done = 0;
    await Promise.all(files.map(async (f) => { this.images.set(f, await loadImage(this.base + f)); tick(++done / files.length); }));
    this.images.set('signs.webp', repaint(this.images.get('signs.webp')));
  }
  /** Pack for a quality level. Can run again when the setting changes. */
  async build(level, aniso, tick = async () => {}) {
    const [size, roadSize, sheetSize] = TEX_SIZE[level];
    const pack = async (list, sz) => {
      const c = new Uint8Array(sz * sz * 4 * list.length), n = new Uint8Array(sz * sz * 4 * list.length);
      for (let i = 0; i < list.length; i++) {
        const name = list[i][0], a = new Uint8ClampedArray(pixels(this.images.get(`tex/${name}_c.webp`), sz)), b = pixels(this.images.get(`tex/${name}_h.webp`), sz);
        packLayer(sz, a, b, list[i], c, n, i);
        await tick();
      }
      return [arrayTexture(c, sz, list.length, true, aniso), arrayTexture(n, sz, list.length, false, aniso)];
    };
    const old = [G.uTexC, G.uTexN, G.uRoadC, G.uRoadN, G.uDecals, G.uSigns, G.uFoliage].map((u) => u.value);
    [G.uTexC.value, G.uTexN.value] = await pack(SURFACES, size);
    [G.uRoadC.value, G.uRoadN.value] = await pack(ROADS, roadSize);
    G.uDecals.value = sheet(this.images.get('decals.webp'), { aniso });
    G.uSigns.value = sheet(this.images.get('signs.webp'), { aniso, size: sheetSize });
    G.uFoliage.value = sheet(this.images.get('foliage.webp'), { aniso: Math.min(aniso, 4), size: sheetSize });
    if (!G.uNoise.value) {
      G.uNoise.value = sheet(this.images.get('noise.png'), { srgb: false, repeat: true, aniso: 4 });
      G.uRipples.value = sheet(this.images.get('ripples.webp'), { srgb: false, repeat: true, aniso: 4 });
    }
    for (const t of old) if (t) t.dispose();
    this.level = level;
  }
  setAnisotropy(a) {
    for (const u of [G.uTexC, G.uTexN, G.uRoadC, G.uRoadN, G.uDecals, G.uSigns]) if (u.value) { u.value.anisotropy = a; }
  }
  /** Raw noise values, for physics that must agree with the shaders. */
  noisePixels() { const i = this.images.get('noise.png'), size = i.width; return { size, data: pixels(i, size) }; }
  /** 64 slices on one sheet -> a volume texture for the clouds. */
  cloudVolume() {
    const d = pixels(this.images.get('cloudnoise.png'), 512), n = 64, out = new Uint8Array(n * n * n * 4);
    for (let z = 0; z < n; z++) {
      const ox = (z % 8) * n, oy = Math.floor(z / 8) * n;
      for (let y = 0; y < n; y++) for (let x = 0; x < n; x++) {
        const s = ((oy + y) * 512 + ox + x) * 4, t = (z * n * n + y * n + x) * 4;
        out[t] = d[s]; out[t + 1] = d[s + 1]; out[t + 2] = d[s + 2]; out[t + 3] = 255;
      }
    }
    const v = new THREE.Data3DTexture(out, n, n, n);
    v.format = THREE.RGBAFormat; v.type = THREE.UnsignedByteType; v.wrapS = v.wrapT = v.wrapR = THREE.RepeatWrapping;
    v.minFilter = v.magFilter = THREE.LinearFilter; v.needsUpdate = true;
    return v;
  }
}
