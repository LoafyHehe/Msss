// The three cars you can drive. Numbers are SI unless a name says otherwise.
// Model space: origin on the ground midway between the axles, +z forward, +y up, +x left.

const rpmCurve = (...p) => p;

export const CARS = [
  {
    id: 'sedan', model: 'sedan', name: 'Aldane Marlow', kind: 'Saloon',
    blurb: 'Front-wheel drive. Calm, tidy and hard to upset.',
    mass: 1490, length: 4.74, width: 1.85, height: 1.44,
    inertia: [2450, 2650, 560], // pitch, yaw, roll
    com: [0.54, 0.16], // height, metres ahead of the wheelbase centre
    wheelbase: 2.80, trackF: 1.59, trackR: 1.59, radius: 0.335, wheelWidth: 0.225, wheelInertia: 1.15,
    spring: [27000, 26000], damp: [2900, 2800], rebound: [4000, 3900], arb: [9500, 6500],
    bump: 0.085, droop: 0.095, rollCentre: 0.09,
    grip: 1.08, slipPeak: [0.105, 0.135], slide: 0.80, loadSens: 0.075,
    tires: { road: 1, gravel: 1, grass: 1, dirt: 1 }, // all-season road tires
    drive: 'fwd', lsd: 40,
    engine: {
      idle: 760, redline: 6600, inertia: 0.17, peakTorque: 285, brake: 42, cylinders: 4,
      curve: rpmCurve([0, 0.45], [1000, 0.66], [1700, 0.95], [2300, 1], [4400, 0.99], [5300, 0.90], [6200, 0.76], [6800, 0.6]),
    },
    gears: [3.62, 2.12, 1.45, 1.09, 0.85, 0.68], reverse: 3.3, final: 3.75, shiftTime: 0.24,
    brake: 3300, brakeBias: 0.63, handbrake: 2300,
    drag: 0.29 * 2.2, lift: [0.02, 0.02], steerMax: 0.60, steerRate: 1,
    colors: [['#6f7f8c', 'Slate'], ['#8e1b1f', 'Garnet'], ['#f0f1ee', 'Chalk'], ['#17191c', 'Coal'], ['#23486b', 'Harbor blue'], ['#5b6b4c', 'Sage']],
    stats: { kw: 132, drive: 'Front wheels', accel: 9.5, top: 232 },
  },
  {
    id: 'sports', model: 'sports', name: 'Vireo GT', kind: 'Sports car',
    blurb: 'Rear-wheel drive. Quick, stiff and happy to slide.',
    mass: 1395, length: 4.42, width: 1.92, height: 1.24,
    inertia: [1900, 2050, 470],
    com: [0.44, -0.10],
    wheelbase: 2.58, trackF: 1.64, trackR: 1.65, radius: 0.345, wheelWidth: 0.275, wheelInertia: 1.3,
    spring: [45000, 49000], damp: [4000, 4300], rebound: [5500, 5800], arb: [18000, 11000],
    bump: 0.06, droop: 0.07, rollCentre: 0.07,
    grip: 1.30, slipPeak: [0.10, 0.122], slide: 0.80, loadSens: 0.06,
    tires: { road: 1, gravel: 0.78, grass: 0.72, dirt: 0.75 }, // wide and nearly slick: superb on asphalt, lost off it
    drive: 'rwd', lsd: 420,
    engine: {
      idle: 880, redline: 8200, inertia: 0.13, peakTorque: 475, brake: 58, cylinders: 6,
      curve: rpmCurve([0, 0.4], [1000, 0.5], [2000, 0.72], [3200, 0.87], [4800, 0.97], [6000, 1], [7200, 0.95], [8000, 0.86], [8500, 0.7]),
    },
    gears: [3.35, 2.18, 1.62, 1.28, 1.03, 0.84, 0.68], reverse: 3.1, final: 3.75, shiftTime: 0.09,
    brake: 5200, brakeBias: 0.58, handbrake: 3000,
    drag: 0.32 * 2.0, lift: [-0.16, -0.30], steerMax: 0.62, steerRate: 1.22,
    colors: [['#c4361c', 'Ember'], ['#e8b41a', 'Yolk'], ['#1f4fa3', 'Cobalt'], ['#dfe3e6', 'Frost'], ['#101214', 'Pitch'], ['#2f6b4d', 'Spruce']],
    stats: { kw: 334, drive: 'Rear wheels', accel: 4.4, top: 317 },
  },
  {
    id: 'suv', model: 'suv', name: 'Torrin Basin', kind: 'SUV',
    blurb: 'All-wheel drive. Tall, soft and at home on the grass.',
    mass: 2080, length: 4.82, width: 1.95, height: 1.76,
    inertia: [3650, 3850, 1050],
    com: [0.67, 0.08],
    wheelbase: 2.86, trackF: 1.65, trackR: 1.65, radius: 0.385, wheelWidth: 0.255, wheelInertia: 1.9,
    spring: [34000, 34500], damp: [3700, 3700], rebound: [5000, 5000], arb: [15000, 12000],
    bump: 0.12, droop: 0.13, rollCentre: 0.14,
    grip: 1.0, slipPeak: [0.115, 0.15], slide: 0.82, loadSens: 0.08,
    tires: { road: 1, gravel: 1.22, grass: 1.28, dirt: 1.28 }, // all-terrain tread that digs in
    drive: 'awd', lsd: 160,
    engine: {
      idle: 700, redline: 5600, inertia: 0.24, peakTorque: 480, brake: 62, cylinders: 6,
      curve: rpmCurve([0, 0.5], [1000, 0.78], [1500, 0.96], [2000, 1], [3600, 0.99], [4500, 0.88], [5300, 0.72], [5900, 0.5]),
    },
    gears: [4.2, 2.55, 1.75, 1.32, 1.02, 0.81, 0.66], reverse: 3.8, final: 3.55, shiftTime: 0.28,
    brake: 4500, brakeBias: 0.60, handbrake: 3100,
    drag: 0.35 * 2.75, lift: [0.03, 0.04], steerMax: 0.60, steerRate: 0.9,
    colors: [['#3f4a3c', 'Moss'], ['#e9e7e1', 'Bone'], ['#7b8790', 'Pewter'], ['#6d2a22', 'Brick'], ['#1b2026', 'Midnight'], ['#a08a63', 'Dune']],
    stats: { kw: 202, drive: 'All four wheels', accel: 7.1, top: 229 },
  },
];

export function torqueAt(engine, rpm) {
  const c = engine.curve;
  if (rpm <= c[0][0]) return c[0][1] * engine.peakTorque;
  for (let i = 1; i < c.length; i++) {
    if (rpm < c[i][0]) {
      const t = (rpm - c[i - 1][0]) / (c[i][0] - c[i - 1][0]);
      return (c[i - 1][1] + (c[i][1] - c[i - 1][1]) * t) * engine.peakTorque;
    }
  }
  return 0;
}
