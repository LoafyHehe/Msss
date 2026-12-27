// Puts the map together, step by step, reporting progress.

import * as THREE from 'three';
import { Network, WORLD, TOWN } from './network.js';
import { Terrain, Ground } from './terrain.js';
import { RoadSet, roadMaterial, decalMaterial } from './roads.js';
import { ChunkSet, StaticScene } from './static.js';
import { Roadside } from './roadside.js';
import { Town } from './town.js';
import { Interiors } from './interiors.js';
import { Land } from './land.js';
import { Foliage } from './foliage.js';
import { Fine } from './fine.js';
import { Colliders } from '../vehicle/colliders.js';
import { G } from '../render/shaders.js';

/** Paint every street lamp's pool of light into one map of the whole world. */
function bakeLamps(lamps) {
  const w = 2048, h = Math.round((w * (WORLD.z1 - WORLD.z0)) / (WORLD.x1 - WORLD.x0)), m = (WORLD.x1 - WORLD.x0) / w, sum = new Float32Array(w * h * 3), top = new Uint8Array(w * h);
  for (const l of lamps) {
    const H = Math.max(4.6, l.h || 7.5), R = 10 + H * 2.4, i0 = Math.max(0, Math.floor((l.x - R - WORLD.x0) / m)), i1 = Math.min(w - 1, Math.ceil((l.x + R - WORLD.x0) / m)), j0 = Math.max(0, Math.floor((l.z - R - WORLD.z0) / m)), j1 = Math.min(h - 1, Math.ceil((l.z + R - WORLD.z0) / m));
    for (let j = j0; j <= j1; j++) for (let i = i0; i <= i1; i++) {
      const dx = WORLD.x0 + (i + 0.5) * m - l.x, dz = WORLD.z0 + (j + 0.5) * m - l.z, d = Math.hypot(dx, dz); if (d > R) continue; const o = j * w + i, e = l.power * 0.85 * (H * H * H) / Math.pow(d * d + H * H, 1.5) * (1 - (d / R) ** 4);
      sum[o * 3] += e * l.color[0]; sum[o * 3 + 1] += e * l.color[1]; sum[o * 3 + 2] += e * l.color[2]; top[o] = Math.max(top[o], Math.min(255, (l.y / 64) * 255));
    }
  }
  const out = new Uint8Array(w * h * 4); for (let o = 0; o < w * h; o++) { for (let k = 0; k < 3; k++) out[o * 4 + k] = Math.sqrt(Math.min(1, sum[o * 3 + k])) * 255; out[o * 4 + 3] = top[o]; }
  const t = new THREE.DataTexture(out, w, h, THREE.RGBAFormat); t.minFilter = t.magFilter = THREE.LinearFilter; t.needsUpdate = true; return t;
}

export async function buildWorld(renderer, tick, opts) {
  const W = {}; await tick(0, 'Laying out roads'); W.net = new Network(); W.colliders = new Colliders();
  await tick(0.06, 'Shaping the land'); W.terrain = new Terrain(W.net); await W.terrain.generate((p) => tick(0.06 + p * 0.40, 'Shaping the land'));
  W.ground = new Ground(W.net, W.terrain);
  await tick(0.47, 'Paving'); const roads = new RoadSet(W.net).build(), chunks = new ChunkSet(220);
  await tick(0.54, 'Putting up signs and guardrails'); const side = new Roadside(W.net, W.terrain, chunks, W.colliders).build();
  await tick(0.62, 'Building Harrow'); const town = (W.town = new Town(roads, chunks, W.colliders, side).build()); W.ground.lawn = (x, z) => town.isLawn(x, z);
  await tick(0.70, 'Sending it to the graphics card'); W.group = new THREE.Group();
  const rm = roadMaterial(), dm = decalMaterial(); W.roadMeshes = []; for (const [map, mat, order] of [[roads.surf, rm, 15], [roads.dec, dm, 40]]) for (const b of map.values()) { if (b.i.n === 0) continue; const g = b.geometry(), add = (geo, at) => { const m = new THREE.Mesh(geo, mat); m.renderOrder = at; m.matrixAutoUpdate = false; m.updateMatrixWorld(); m.userData.decal = mat === dm; W.group.add(m); W.roadMeshes.push(m); }; add(g, order); const low = b.lower?.(g); if (low) add(low, order - 1); }
  W.static = new StaticScene([chunks]); W.group.add(W.static.group); W.interiors = new Interiors(town.places, W.static.mats.base); W.group.add(W.interiors.group); G.uLampMap.value = bakeLamps(side.lamps);
  await tick(0.78, 'Filling the lake'); W.land = new Land(W.terrain); W.group.add(W.land.group);
  await tick(0.88, 'Planting trees'); W.foliage = new Foliage(renderer, W.terrain, { blocked: side.blocked, town, colliders: W.colliders }, opts); W.group.add(W.foliage.group); W.fine = new Fine(W, W.group, W.foliage);
  await tick(1, 'Planting trees'); return W;
}
export { WORLD, TOWN };
