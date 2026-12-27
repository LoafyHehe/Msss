// The car radio: calm synth songs played note by note as you drive. Nothing is recorded, so there is
// nothing to download, and a song never repeats exactly. Notes are placed a little ahead of time.

import { makeRng } from '../util.js';

const hz = (n) => 440 * 2 ** ((n - 69) / 12);
// Chords are semitones above `root`; four bars each time round. `arp` picks chord notes, one per sixteenth, '.' rests.
const SONGS = [
  { name: 'Shoreline', bpm: 84, root: 45, chords: [[0, 7, 12, 15, 19], [-4, 3, 8, 12, 15], [3, 10, 15, 19, 22], [-2, 5, 10, 14, 17]], arp: '0.2.3.2.4.3.2.3.', bass: 'x.....x...x.....', kick: 'x.......x.x.....', snare: '....x.......x...', hat: 'x.x.x.x.x.x.x.xx', lead: 'triangle', bright: 1500 },
  { name: 'Night Shift', bpm: 104, root: 41, chords: [[0, 7, 12, 15, 22], [5, 12, 17, 20, 24], [-4, 3, 8, 12, 19], [-2, 5, 10, 14, 17]], arp: '0123432101234321', bass: 'x.xxx.xxx.xxx.xx', kick: 'x...x...x...x...', snare: '....x.......x...', hat: '..x...x...x...x.', lead: 'sawtooth', bright: 1900 },
  { name: 'Pine Road', bpm: 72, root: 48, chords: [[0, 7, 12, 16, 19], [-3, 4, 9, 12, 16], [5, 9, 12, 17, 21], [-5, 2, 7, 11, 14]], arp: '0...2...3...4.2.', bass: 'x.........x.....', kick: 'x.........x.....', snare: '........x.......', hat: '....x.......x...', lead: 'sine', bright: 1100 },
];

export class Music {
  constructor(ctx, out) {
    this.c = ctx; this.out = ctx.createGain(); this.out.gain.value = 0; this.out.connect(out); this.rng = makeRng((Date.now() & 0xffff) + 1); this.level = 0; this.song = Math.floor(this.rng() * SONGS.length); this.step = 0; this.next = 0; this.bars = 0;
    this.tone = ctx.createBiquadFilter(); this.tone.type = 'lowpass'; this.tone.frequency.value = 1500; this.tone.Q.value = 0.5; this.tone.connect(this.out); const d = ctx.createDelay(1), f = ctx.createGain(), w = ctx.createGain(); f.gain.value = 0.36; w.gain.value = 0.30; this.send = ctx.createGain(); this.send.connect(d); d.connect(f); f.connect(d); d.connect(w); w.connect(this.out); this.delay = d; this.dry = ctx.createGain(); this.dry.connect(this.out);
    const n = ctx.createBuffer(1, ctx.sampleRate * 0.3, ctx.sampleRate), a = n.getChannelData(0); for (let i = 0; i < a.length; i++) a[i] = this.rng() * 2 - 1; this.noise = n;
  }
  get name() { return SONGS[this.song].name; }
  volume(v) { this.level = v; this.out.gain.setTargetAtTime(v * 1.2, this.c.currentTime, 0.15); }
  /** Call every frame: places the notes of the next moment. */
  update() {
    if (this.level < 0.0005) return; const c = this.c, now = c.currentTime; if (this.next < now) this.next = now + 0.06; let guard = 0;
    while (this.next < now + 0.35 && guard++ < 16) { this.play(this.next); this.next += 15 / SONGS[this.song].bpm; if (++this.step === 16) { this.step = 0; if (++this.bars >= 48) { this.bars = 0; this.song = (this.song + 1) % SONGS.length; this.next += 2.5; } } }
  }
  play(t) {
    const S = SONGS[this.song], k = this.step, b = this.bars, bar = 240 / S.bpm, ch = S.chords[b % 4], full = b >= 8 && b < 44, r = this.rng; // the first bars and the last ones go without drums
    if (k === 0) { this.tone.frequency.setTargetAtTime(S.bright * (0.7 + 0.5 * Math.sin((b / 48) * Math.PI)), t, 1.2); this.delay.delayTime.setTargetAtTime(45 / S.bpm, t, 0.05); for (const n of ch.slice(1)) for (const cents of [-6, 6]) this.note('sawtooth', hz(S.root + 12 + n), t, bar * 1.02, 0.026, this.tone, 0.35, 0.5, cents); }
    if (b >= 4 && S.bass[k] === 'x') this.note('triangle', hz(S.root - 12 + ch[0] + (k > 11 && r() < 0.15 ? 12 : 0)), t, 0.32, 0.20, this.dry, 0.006, 0.12);
    const p = S.arp[k]; if (b >= 2 && p !== '.' && r() > 0.12) this.note(S.lead, hz(S.root + 24 + ch[+p]), t + r() * 0.008, 0.22, S.lead === 'sawtooth' ? 0.030 : 0.062, S.lead === 'sawtooth' ? this.tone : this.dry, 0.006, 0.18, 0, true);
    if (!full) return; if (S.kick[k] === 'x') { const o = c0(this.c, 'sine', 120, t), g = this.env(t, 0.42, 0.003, 0.2); o.frequency.exponentialRampToValueAtTime(44, t + 0.11); o.connect(g); g.connect(this.dry); o.start(t); o.stop(t + 0.3); } if (S.snare[k] === 'x') this.hit(t, 1700, 0.10, 0.15); if (S.hat[k] === 'x') this.hit(t, 7500, 0.030 + r() * 0.012, 0.04);
  }
  env(t, v, a, d) { const g = this.c.createGain(); g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(v, t + a); g.gain.setTargetAtTime(0, t + a, d / 3); return g; }
  note(type, f, t, len, v, to, a, d, cents = 0, echo = false) { const o = c0(this.c, type, f, t), g = this.c.createGain(); o.detune.value = cents; g.gain.setValueAtTime(0, t); g.gain.linearRampToValueAtTime(v, t + a); g.gain.setTargetAtTime(0, t + Math.max(a, len - d), d / 3); o.connect(g); g.connect(to); if (echo) g.connect(this.send); o.start(t); o.stop(t + len + d * 1.5); }
  hit(t, f, v, d) { const s = this.c.createBufferSource(), b = this.c.createBiquadFilter(), g = this.env(t, v, 0.001, d); s.buffer = this.noise; b.type = 'highpass'; b.frequency.value = f; s.connect(b); b.connect(g); g.connect(this.dry); s.start(t); s.stop(t + 0.28); }
}
function c0(c, type, f, t) { const o = c.createOscillator(); o.type = type; o.frequency.setValueAtTime(f, t); return o; }
