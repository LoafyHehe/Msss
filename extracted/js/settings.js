// Every option in the menu: its choices, what it costs, and the four presets.

const KEY = 'kestrel-lake.settings.v1';

const GRAPHICS = {
  scale:       { label: 'Render scale', type: 'range', min: 50, max: 200, step: 5, unit: '%', cost: 'High', note: '100% is about 1920 × 1080. Cost grows with the square: 200% draws four times the pixels.' },
  headset:     { label: 'Headset sharpness', type: 'range', min: 50, max: 120, step: 5, unit: '%', cost: 'High', note: 'For a headset that runs the game itself, such as a Quest. Sharper, but heavier. Counts from the next time you enter VR.' },
  dynamic:     { label: 'Dynamic resolution', type: 'toggle', cost: 'Saves', note: 'Lowers the scale for a moment when a frame would come late.' },
  cap:         { label: 'Frame rate cap', type: 'choice', options: [[30, '30'], [60, '60'], [120, '120'], [0, 'Unlimited']], cost: 'Saves', note: 'A lower cap keeps a fanless laptop cool.' },
  shadows:     { label: 'Shadows', type: 'choice', options: [['off', 'Off'], ['low', 'Low'], ['medium', 'Medium'], ['high', 'High'], ['ultra', 'Ultra']], cost: 'High', note: 'Each step adds sharper maps and more distance.' },
  reflections: { label: 'Reflections', type: 'choice', options: [['off', 'Off'], ['low', 'Sky only'], ['medium', 'Car'], ['high', 'Car and wet road'], ['ultra', 'Full']], cost: 'Medium', note: 'Live reflections on your car, then on wet roads and the lake. Off also blanks the mirrors.' },
  ao:          { label: 'Ambient occlusion', type: 'choice', options: [['off', 'Off'], ['on', 'On'], ['high', 'High']], cost: 'Medium', note: 'Soft shade where surfaces meet.' },
  aa:          { label: 'Anti-aliasing', type: 'choice', options: [['off', 'Off'], ['fxaa', 'FXAA'], ['smaa', 'SMAA'], ['msaa2', 'MSAA 2×'], ['msaa4', 'MSAA 4×']], cost: 'Medium', note: 'MSAA is cleanest on trees and wires. FXAA is nearly free.' },
  textures:    { label: 'Texture quality', type: 'choice', options: [['low', 'Low'], ['medium', 'Medium'], ['high', 'High'], ['ultra', 'Ultra']], cost: 'Memory', note: 'About 45, 110, 110 and 330 MB of graphics memory.' },
  aniso:       { label: 'Anisotropic filtering', type: 'choice', options: [[1, 'Off'], [2, '2×'], [4, '4×'], [8, '8×'], [16, '16×']], cost: 'Low', note: 'Keeps the road sharp into the distance.' },
  distance:    { label: 'Draw distance', type: 'range', min: 50, max: 150, step: 10, unit: '%', cost: 'Medium', note: 'How far full detail reaches for trees and buildings.' },
  detail:      { label: 'Extreme detail', type: 'toggle', cost: 'High', note: 'Real depth in asphalt, gravel, soil and brick. Trees with three times the leaves. Ferns, fallen leaves, stones and twigs, boulders, cattle, café tables, bicycles, flower boxes, birds and fireflies. Built the first time you switch it on.' },
  shafts:      { label: 'Light shafts', type: 'toggle', cost: 'Medium', note: 'Sunlight between the trees and headlight beams in fog.' },
  mud:         { label: 'Mud and debris', type: 'choice', options: [['off', 'Off'], ['dust', 'Dust'], ['full', 'Flying mud']], cost: 'Medium', note: 'Lumps of mud, turf and stones torn up by the wheels. They land, stay, and cover the car. Rain or a repair cleans it.' },
  vegetation:  { label: 'Vegetation density', type: 'range', min: 0, max: 200, step: 10, unit: '%', cost: 'Medium', note: 'Grass near the road and trees in the woods. Above 100% the grass grows thicker.' },
  traffic:     { label: 'Traffic density', type: 'range', min: 0, max: 100, step: 10, unit: '%', cost: 'Low', note: 'Up to 60 cars on the whole map.' },
  bloom:       { label: 'Bloom', type: 'range', min: 0, max: 100, step: 10, unit: '%', cost: 'Low', note: 'Glow around lamps and the sun.' },
  blur:        { label: 'Motion blur', type: 'range', min: 0, max: 100, step: 10, unit: '%', cost: 'Low', note: 'Follows your system setting for reduced motion until you change it.' },
  weatherFx:   { label: 'Weather effects', type: 'choice', options: [['off', 'Off'], ['low', 'Low'], ['high', 'High']], cost: 'Low', note: 'Falling rain, spray and smoke.' },
  fov:         { label: 'Field of view', type: 'range', min: 45, max: 90, step: 1, unit: '°', cost: 'Low', note: 'Wider shows more and draws more.' },
  brightness:  { label: 'Brightness', type: 'range', min: 60, max: 150, step: 5, unit: '%', cost: 'None', note: '' },
  overlay:     { label: 'Performance overlay', type: 'toggle', cost: 'None', note: 'Frame rate, frame time, draw calls and triangles.' },
};
const PLAY = {
  units:   { label: 'Speed units', type: 'choice', options: [['kmh', 'km/h'], ['mph', 'mph']] },
  gearbox: { label: 'Gearbox', type: 'choice', options: [['auto', 'Automatic'], ['manual', 'Manual']] },
  assists: { label: 'Driving assists', type: 'choice', options: [['full', 'Full'], ['sport', 'Sport'], ['off', 'Off']], note: 'Full: ABS, traction and stability control. Sport: ABS only, with less steering help. Off: none of them.' },
  gauges:  { label: 'Gauges inside the car', type: 'choice', options: [['dash', 'Dashboard'], ['screen', 'On screen']], note: 'Dashboard: in the cockpit view, read the speed and the map from the car itself. On screen: keep them in the corners as well.' },
  damage:  { label: 'Crash damage', type: 'toggle', note: 'Dents, scratches, cracked glass and broken lamps, on your car and on others. A badly battered car catches fire, blows up, and is replaced by a fresh one. Off repairs everything.' },
  fuel:    { label: 'Fuel', type: 'toggle', note: 'Your tank empties as you drive, faster when you push hard. Fill up at the gas station in town. Timed runs are always free.' },
  steering:{ label: 'Steering sensitivity', type: 'range', min: 50, max: 150, step: 5, unit: '%' },
  shake:   { label: 'Camera shake', type: 'range', min: 0, max: 100, step: 10, unit: '%', note: 'Off by default when your system asks for reduced motion.' },
  time:    { label: 'Time of day', type: 'time', min: 0, max: 24, step: 0.05 },
  flow:    { label: 'Clock speed', type: 'choice', options: [[0, 'Stopped'], [1, '1 h = 1 h'], [30, '1 h = 2 min'], [120, '1 h = 30 s']] },
  weather: { label: 'Weather', type: 'choice', options: [['clear', 'Clear'], ['overcast', 'Overcast'], ['fog', 'Fog'], ['rain', 'Rain']] },
};
const SOUND = { master: 'Master', engine: 'Engine', effects: 'Effects', ambience: 'Ambience', music: 'Music' };
const AUDIO = Object.fromEntries(Object.entries(SOUND).map(([k, label]) => [k, { label, type: 'range', min: 0, max: 100, step: 5, unit: '%' }]));
const ONLINE = {
  on:    { label: 'See other players', type: 'toggle', note: 'Off: you drive alone and nobody sees your car.' },
  sky:   { label: 'Same time and weather for everyone', type: 'toggle', note: 'Whoever changed them last decides. Off: your own time and weather.' },
  solid: { label: 'Players can hit each other', type: 'toggle', note: 'Bumps, punches and shots. Off: other players drive through you, and nobody can shoot you, nor you them. Always off in Time Trial and Hill Climb.' },
  lean:  { label: 'Lighter graphics in busy lobbies', type: 'toggle', note: 'From 6 players on, shadows, distance, plants and traffic are turned down step by step, to keep it smooth. Your own settings come back when it empties. Off: always as you set them.' },
  chat:  { label: 'Chat', type: 'toggle', note: 'Off: you see no messages and cannot send any. To silence one person, use Mute on the Players screen.' },
};
export const SCHEMA = { graphics: GRAPHICS, play: PLAY, audio: AUDIO, online: ONLINE };

export const PRESETS = {
  low:    { scale: 65, shadows: 'low', reflections: 'low', ao: 'off', aa: 'fxaa', textures: 'low', aniso: 2, distance: 60, vegetation: 30, traffic: 30, bloom: 40, weatherFx: 'low', detail: false, shafts: false, mud: 'off' },
  medium: { scale: 85, shadows: 'medium', reflections: 'medium', ao: 'on', aa: 'fxaa', textures: 'medium', aniso: 4, distance: 80, vegetation: 60, traffic: 40, bloom: 50, weatherFx: 'high', detail: false, shafts: false, mud: 'dust' },
  high:   { scale: 100, shadows: 'high', reflections: 'high', ao: 'on', aa: 'msaa4', textures: 'high', aniso: 8, distance: 100, vegetation: 80, traffic: 50, bloom: 50, weatherFx: 'high', detail: false, shafts: false, mud: 'dust' },
  ultra:  { scale: 135, shadows: 'ultra', reflections: 'ultra', ao: 'high', aa: 'msaa4', textures: 'ultra', aniso: 16, distance: 150, vegetation: 200, traffic: 60, bloom: 50, weatherFx: 'high', detail: true, shafts: true, mud: 'full' },
};
export const ACTIONS = {
  throttle: ['Accelerate', 'KeyW', 'ArrowUp'], brake: ['Brake / reverse', 'KeyS', 'ArrowDown'], left: ['Steer left', 'KeyA', 'ArrowLeft'], right: ['Steer right', 'KeyD', 'ArrowRight'],
  handbrake: ['Handbrake', 'Space', ''], gearUp: ['Gear up', 'ShiftLeft', 'KeyE'], gearDown: ['Gear down', 'ControlLeft', 'KeyQ'], camera: ['Change camera', 'KeyC', ''], lookBack: ['Look back', 'KeyB', ''],
  horn: ['Horn', 'KeyH', ''], lights: ['Headlights', 'KeyL', ''], reset: ['Reset to road', 'KeyR', ''], pause: ['Pause', 'Escape', 'KeyP'], chat: ['Chat', 'KeyT', 'Enter'], music: ['Music on / off', 'KeyM', ''], use: ['Get in / out, talk', 'KeyF', ''], shove: ['Shove somebody out', 'KeyG', ''], games: ['Games, join a round', 'KeyU', ''], weapon: ['Next weapon / put away', 'KeyV', ''],
};
const reduced = typeof matchMedia === 'function' && matchMedia('(prefers-reduced-motion: reduce)').matches;
const defaults = () => ({
  graphics: { preset: 'high', ...PRESETS.high, headset: 90, dynamic: true, cap: 60, blur: reduced ? 0 : 40, fov: 62, brightness: 100, overlay: false },
  play: { units: 'kmh', gearbox: 'auto', assists: 'full', gauges: 'dash', damage: true, fuel: true, steering: 100, shake: reduced ? 0 : 60, time: 15.4, flow: 30, weather: 'clear' },
  audio: { master: 80, engine: 80, effects: 80, ambience: 70, music: 50 },
  keys: Object.fromEntries(Object.entries(ACTIONS).map(([k, v]) => [k, [v[1], v[2]]])),
  online: { on: true, name: '', sky: true, solid: true, lean: true, chat: true },
  car: 'sedan', person: '', colors: {}, detected: false,
});

export class Settings {
  constructor() {
    this.v = defaults(); this.listeners = [];
    try {
      const s = JSON.parse(localStorage.getItem(KEY) || 'null');
      if (s) { for (const k of ['graphics', 'play', 'audio', 'online', 'keys', 'colors']) if (s[k] && typeof s[k] === 'object') for (const n in s[k]) if (k === 'colors' || n in this.v[k]) this.v[k][n] = s[k][n]; if (typeof s.car === 'string') this.v.car = s.car; if (typeof s.person === 'string') this.v.person = s.person; this.v.detected = !!s.detected; for (const a of ['shove', 'games', 'weapon']) if (!s.keys?.[a] && Object.entries(this.v.keys).some(([o, k]) => o !== a && k.includes(this.v.keys[a][0]))) this.v.keys[a] = ['', '']; /* they had put that key to another use */ const p = s.graphics?.preset; if (PRESETS[p]) Object.assign(this.v.graphics, PRESETS[p]); /* a preset may have gained options since the last visit */ this.v.graphics.preset = this.matching(); }
    } catch { /* private window: keep the defaults for this visit */ }
  }
  save() { clearTimeout(this.timer); this.timer = setTimeout(() => { try { localStorage.setItem(KEY, JSON.stringify(this.v)); } catch { /* not allowed here */ } }, 250); }
  on(fn) { this.listeners.push(fn); }
  emit(group, name) { for (const f of this.listeners) f(group, name, this.v); }
  set(group, name, value) {
    if (this.v[group][name] === value) return; this.v[group][name] = value;
    if (group === 'graphics' && name in PRESETS.high) this.v.graphics.preset = this.matching();
    this.emit(group, name); this.save();
  }
  matching() { const g = this.v.graphics; for (const [n, p] of Object.entries(PRESETS)) if (Object.keys(p).every((k) => p[k] === g[k])) return n; return 'custom'; }
  preset(name) { Object.assign(this.v.graphics, PRESETS[name], { preset: name }); this.emit('graphics', 'preset'); this.save(); }
  resetKeys() { this.v.keys = defaults().keys; this.emit('keys', '*'); this.save(); }
}
