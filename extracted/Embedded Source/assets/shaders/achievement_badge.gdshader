shader_type canvas_item;

// One achievement badge in one quad: the domed disc, the rank ring and the mark
// glyph on top. The node's TEXTURE is the mark - a flat white silhouette - so six
// glyphs and four materials (one per rank) cover every badge in the game, and a
// new achievement costs a row of data instead of a new sprite.
//
// `progress` alone switches the three states, which means the ring doubles as
// the progress arc:
//   0.0        locked      empty channel, dimmed disc, faint mark
//   0.0 - 1.0  part way    metal filled clockwise from the top
//   1.0        earned      full metal ring
//
// EVERY NUMBER BELOW IS FITTED TO THE PAINTED REFERENCE PLATE, not chosen by
// eye. The painted plate is a greyscale disc and ring mapped onto the rank colour,
// and this shader reproduces that same pipeline rather than imitating its look:
//
//   - The ring is worked out as a GREY value from 0 to 1 first, then mapped with
//     `rank_color * (metal_lift + metal_gain * grey)` and clipped per channel.
//     A gain above 1.0 is the whole trick. The brightest metal overshoots the
//     rank colour, and since each channel clips on its own the overshoot runs
//     towards a pale, hot version of the same hue (gold to cream, pink to
//     blush) instead of washing out to grey-white. That is what makes the
//     painted ring read bright and saturated where a lit torus reads dull.
//   - The ring is a FLAT band with a narrow bevel on each edge, not a rounded
//     tube. Measured, the painted band holds one shade straight across at any
//     given angle; only its two edges turn - the inner edge faces the middle,
//     so it is dark at the top of the badge and bright at the bottom, and the
//     outer edge faces out, so the reverse.
//   - The disc runs out past the ring to `disc_radius` and lights the same way
//     there, which is what draws the dark border under and beside the ring:
//     the painted plate has that border instead of a glow or a cast shadow.
//
// The light is straight overhead. The painted plate measures the same left and
// right and only varies top to bottom; a light from one side tips the whole
// badge and a centred mark then reads as hung off-centre.
//
// Every size is a fraction of the quad's half-size and every edge is softened
// from its own screen derivative, so one material is correct at 48 px in a list
// and at 200 px on a reward popup with no per-size tuning. The proportions are
// the painted plate's own (ring 0.589 - 0.792 and border 0.826 of its canvas),
// scaled up together so the border sits just inside the quad's edge.

// REQUIRED ON THE NODE: set `texture_filter` to "Linear Mipmap"
// (TEXTURE_FILTER_LINEAR_WITH_MIPMAPS). The glyphs are 256 px and a badge in a
// list is 64, and the canvas default filter is plain Linear with no mipmaps, so
// without this the glyph minifies to a jagged, nearly binary edge while the
// procedural ring beside it stays smooth. Importing the PNGs with mipmaps is
// not enough on its own - the node has to ask for them.

uniform vec4 rank_color : source_color = vec4(0.949, 0.780, 0.420, 1.0);
uniform vec4 disc_color : source_color = vec4(0.330, 0.200, 0.440, 1.0);
uniform vec4 mark_color : source_color = vec4(1.0, 1.0, 1.0, 1.0);
uniform float progress : hint_range(0.0, 1.0) = 1.0;

// Geometry, as a fraction of half-size (1.0 = the quad's edge). The disc runs
// under the ring and out past it; what shows beyond the ring is the border.
uniform float disc_radius : hint_range(0.1, 1.0) = 0.96;
uniform float ring_radius : hint_range(0.1, 1.0) = 0.80;
uniform float ring_width : hint_range(0.02, 0.5) = 0.235;
// Fraction of the quad the glyph's texture box spans. 0.56 is the painted
// plate's own mark size, 0.48 of a plate whose border sits at 0.826.
uniform float mark_scale : hint_range(0.2, 1.0) = 0.56;
// Width of every antialiased edge, in pixels. Under 1.0 is crisper.
uniform float edge_aa : hint_range(0.3, 2.0) = 0.75;

// The light, in quad space. y is DOWN, so a negative y lights from above, and
// z is out of the screen towards the viewer.
uniform vec2 light_dir = vec2(0.0, -1.0);
uniform float light_height : hint_range(0.05, 2.0) = 0.44;

// The ring's grey value, 0 to 1, is the sum of the terms below, and is then
// mapped onto the rank colour by `metal_lift` + `metal_gain` (see the header).
// Lower the gain on a pale rank colour if its top half blows out to white.
uniform float metal_lift : hint_range(0.0, 1.0) = 0.18;
uniform float metal_gain : hint_range(0.5, 2.5) = 1.5;
// The band's shade at its sides, where the overhead light grazes it.
uniform float metal_base : hint_range(0.0, 1.0) = 0.59;
// Added across the top of the badge, and taken away across the bottom.
uniform float metal_top : hint_range(0.0, 1.0) = 0.19;
uniform float metal_under : hint_range(0.0, 1.0) = 0.17;
// The painted band is brighter along its inner half at the top and bottom of
// the badge, and level at the sides.
uniform float inner_ramp : hint_range(0.0, 1.0) = 0.15;
// The two edges. The inner bevel faces the middle of the badge and the outer one
// faces out, so each goes bright where it turns up towards the light and dark
// where it turns down.
uniform float inner_bevel : hint_range(0.0, 1.0) = 0.45;
uniform float outer_bevel : hint_range(0.0, 1.0) = 0.25;
// A polish line just inside the inner bevel, on the lit half only.
uniform float crest : hint_range(0.0, 1.0) = 0.15;
// The light the disc throws back up: a bright line near the band's outer edge
// at the very bottom of the badge.
uniform float bounce : hint_range(0.0, 1.0) = 0.40;

// The disc: a dome lit by the same light. `disc_dome` above 1.0 is steeper than
// a hemisphere, which is what puts the painted disc's brightest point a third of
// the way up instead of at the middle; `disc_wrap` keeps its lower half on a
// gradient rather than dropping it into flat ambient.
uniform float disc_dome : hint_range(0.0, 4.0) = 2.23;
uniform float disc_wrap : hint_range(0.0, 1.0) = 0.815;
uniform float disc_ambient : hint_range(0.0, 1.5) = 0.545;
uniform float disc_diffuse : hint_range(0.0, 2.0) = 0.685;
uniform float disc_vignette : hint_range(0.0, 1.0) = 0.172;

// The recessed channel the metal fills, which is all that shows of the ring on a
// locked badge and on the unfilled part of the arc.
uniform float channel_tone : hint_range(0.0, 1.0) = 0.32;
uniform float channel_lip : hint_range(0.0, 1.0) = 0.40;

// Per-state alphas, so a badge can be made louder or quieter without new art.
// Locked dims by colour rather than by alpha: going translucent washes the
// badge out against the panel behind it instead of reading as unearned.
uniform float locked_disc_alpha : hint_range(0.0, 1.0) = 0.92;
uniform float locked_dim : hint_range(0.0, 1.0) = 0.70;
uniform float locked_mark_alpha : hint_range(0.0, 1.0) = 0.30;
uniform float part_disc_alpha : hint_range(0.0, 1.0) = 0.88;
uniform float part_mark_alpha : hint_range(0.0, 1.0) = 0.65;

// Diagonal shine sweep. Off by default; the rare rank turns it on.
uniform float shine_strength : hint_range(0.0, 1.0) = 0.0;
uniform float shine_interval : hint_range(0.5, 8.0) = 3.0;
uniform float shine_duration : hint_range(0.1, 1.5) = 0.45;
uniform float shine_band : hint_range(0.02, 0.4) = 0.13;

// In fragment(), COLOR arrives already multiplied by the sampled TEXTURE, which
// would clip the whole badge to the glyph's alpha. In vertex() it is still the
// node's own modulate, so carry that across instead.
varying vec4 v_modulate;

void vertex() {
	v_modulate = COLOR;
}

// 1 inside a circle of this radius, with a soft edge `edge_aa` pixels wide.
float inside(float dist, float radius) {
	float e = fwidth(dist) * edge_aa;
	return 1.0 - smoothstep(radius - e, radius + e, dist);
}

// 1 on a ring of this radius and half-width, same edge.
float ring(float dist, float radius, float half_width) {
	float e = fwidth(dist) * edge_aa;
	return 1.0 - smoothstep(half_width - e, half_width + e, abs(dist - radius));
}

// 1 at `centre`, falling to 0 at `half_width` either side.
float bump(float x, float centre, float half_width) {
	return 1.0 - smoothstep(0.0, half_width, abs(x - centre));
}

// Paint src over dst, both straight-alpha.
vec4 over(vec4 dst, vec4 src) {
	float a = src.a + dst.a * (1.0 - src.a);
	if (a <= 0.0) {
		return vec4(0.0);
	}
	vec3 rgb = (src.rgb * src.a + dst.rgb * dst.a * (1.0 - src.a)) / a;
	return vec4(rgb, a);
}

// The glyph's alpha at a point in mark space, zero outside its box. TEXTURE is
// only in scope inside fragment(), so the sampler is passed in.
float mark_at(sampler2D tex, vec2 muv) {
	float in_bounds = step(0.0, muv.x) * step(muv.x, 1.0) * step(0.0, muv.y) * step(muv.y, 1.0);
	return texture(tex, clamp(muv, 0.0, 1.0)).a * in_bounds;
}

void fragment() {
	vec2 p = (UV - 0.5) * 2.0;
	float dist = length(p);
	// Outward direction. Pick any direction at the exact centre, where it is
	// undefined and nothing uses it.
	vec2 rdir = dist > 0.0001 ? p / dist : vec2(0.0, -1.0);
	vec3 light = normalize(vec3(light_dir, light_height));
	// How squarely this point of the ring faces the light: 1.0 at the top of the
	// badge, 0.0 at the sides, -1.0 at the bottom.
	float facing = dot(rdir, normalize(light_dir));

	// Which of the three states this badge is in.
	float earned = step(0.999, progress);
	float started = step(0.001, progress);

	// Angle from the top, clockwise, 0 - 1. The arc edge is softened by a fixed
	// amount rather than a derivative, which blows up on the seam.
	float ang = atan(p.x, -p.y) / TAU;
	ang = ang < 0.0 ? ang + 1.0 : ang;
	float arc = 1.0 - smoothstep(progress, progress + 0.006 / max(dist, 0.25), ang);

	vec4 col = vec4(0.0);

	// The disc: a steep dome, lit. It runs under the ring and out past it.
	vec2 q = p / max(disc_radius, 0.001);
	float qd = min(length(q), 1.0);
	vec3 disc_n = normalize(vec3(q * disc_dome, sqrt(max(1.0 - qd * qd, 0.0001))));
	float disc_dot = dot(disc_n, light);
	float disc_lit = mix(max(disc_dot, 0.0), disc_dot * 0.5 + 0.5, disc_wrap);
	float disc_shade = (disc_ambient + disc_diffuse * disc_lit) * (1.0 - disc_vignette * qd * qd);
	vec3 disc_rgb = disc_color.rgb * disc_shade * mix(locked_dim, 1.0, started);
	float disc_a = mix(locked_disc_alpha, mix(part_disc_alpha, 1.0, earned), started);
	col = over(col, vec4(disc_rgb, disc_color.a * disc_a * inside(dist, disc_radius)));

	// The ring. One cross-section coordinate: -1 at the inner edge, +1 at the
	// outer edge.
	float half_w = ring_width * 0.5;
	float band = ring(dist, ring_radius, half_w);
	float u = clamp((dist - ring_radius) / max(half_w, 0.001), -1.0, 1.0);

	// Recessed channel. The wall that faces the light is lit and its lip
	// catches the rank colour; the far wall is in shade.
	float wall = -facing * u;
	vec3 chan_rgb = disc_color.rgb * channel_tone * (0.75 + 0.5 * wall);
	chan_rgb = mix(chan_rgb, rank_color.rgb, channel_lip * max(wall, 0.0) * max(wall, 0.0) * mix(0.3, 1.0, started));
	// Opaque: the channel is a hole in the badge, not a translucent layer.
	col = over(col, vec4(chan_rgb, band));

	// The metal, as a grey value. The shapes across the band (where each bevel
	// starts, where the crest and the bounce line sit) are the painted plate's
	// and are fixed; their strengths are the uniforms.
	float inner_edge = 1.0 - smoothstep(-0.75, -0.45, u);
	float outer_edge = smoothstep(0.45, 0.80, u);
	float grey = metal_base
			+ metal_top * smoothstep(0.35, 1.0, facing)
			- metal_under * smoothstep(0.0, 0.4, -facing)
			+ inner_ramp * abs(facing) * (1.0 - u) * 0.5
			+ inner_bevel * inner_edge * -facing
			+ outer_bevel * outer_edge * facing
			+ crest * bump(u, -0.45, 0.25) * max(facing, 0.0)
			+ bounce * bump(u, 0.65, 0.22) * smoothstep(0.8, 1.0, -facing);
	grey = clamp(grey, 0.0, 1.0);
	vec3 metal_rgb = clamp(rank_color.rgb * (metal_lift + metal_gain * grey), 0.0, 1.0);
	float metal_a = rank_color.a * band * arc * started;
	col = over(col, vec4(metal_rgb, metal_a));

	// The mark glyph, flat, the way the painted plate carries it.
	vec2 muv = (UV - 0.5) / max(mark_scale, 0.001) + 0.5;
	float mark = mark_at(TEXTURE, muv);
	float mark_a = mix(locked_mark_alpha, mix(part_mark_alpha, 1.0, earned), started);
	vec3 mark_rgb = mix(rank_color.rgb, mark_color.rgb, mark_color.a);
	col = over(col, vec4(mark_rgb, mark * mark_a));

	// Shine sweep across the whole badge, earned only.
	if (shine_strength > 0.0 && earned > 0.5) {
		float t = mod(TIME, shine_interval) / shine_duration;
		if (t <= 1.0) {
			float diag = (p.x + (1.0 - p.y)) * 0.25 + 0.25;
			float pos = mix(-shine_band, 1.0 + shine_band, t);
			float sweep = 1.0 - smoothstep(0.0, shine_band, abs(diag - pos));
			col.rgb = mix(col.rgb, vec3(1.0), sweep * sweep * shine_strength * col.a);
		}
	}

	COLOR = col * v_modulate;
}
