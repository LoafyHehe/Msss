// Small helpers for building the menus.

/** el('button.item', { onclick }, 'text', child, …) */
export function el(spec, props, ...children) {
  const [tag, ...cls] = spec.split('.'), e = document.createElement(tag || 'div'); if (cls.length) e.className = cls.join(' '); if (tag === 'button') e.type = 'button';
  for (const [k, v] of Object.entries(props || {})) { if (v === undefined || v === null) continue; if (k.startsWith('on')) e.addEventListener(k.slice(2), v); else if (k === 'style') e.style.cssText = v; else if (k in e && typeof v !== 'string') e[k] = v; else e.setAttribute(k, v); }
  for (const c of children.flat()) if (c !== null && c !== undefined && c !== false) e.append(c); return e;
}
export const focusables = (root) => [...root.querySelectorAll('button, input')].filter((e) => !e.disabled && e.offsetParent !== null);
/** Move the focus with arrows or a gamepad, by where things are on the screen. */
export function moveFocus(root, dir) {
  const list = focusables(root), now = document.activeElement; if (!list.length) return; if (!list.includes(now)) { list[0].focus(); return; }
  const a = now.getBoundingClientRect(), ax = a.left + a.width / 2, ay = a.top + a.height / 2; let best = null, score = 1e9;
  for (const e of list) { if (e === now) continue; const b = e.getBoundingClientRect(), dx = b.left + b.width / 2 - ax, dy = b.top + b.height / 2 - ay, edge = Math.max(0, Math.max(b.left - a.right, a.left - b.right)); let along, off; if (dir === 'up' || dir === 'down') { along = dir === 'down' ? dy : -dy; off = edge + Math.abs(b.left - a.left) * 0.05; } else { along = dir === 'right' ? dx : -dx; off = Math.abs(dy) * 3; } if (along < 6) continue; const s = along + off * 2; if (s < score) { score = s; best = e; } }
  if (best) { best.focus(); best.scrollIntoView({ block: 'nearest' }); }
}
