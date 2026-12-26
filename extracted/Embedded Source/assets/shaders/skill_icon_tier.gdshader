shader_type canvas_item;

uniform int color_index : hint_range(0, 4) = 0;
uniform float shine_interval : hint_range(1.0, 4.0) = 2.0;
uniform float shine_duration : hint_range(0.1, 1.0) = 0.4;
uniform float shine_band_width : hint_range(0.05, 0.3) = 0.15;
uniform float shine_intensity : hint_range(0.0, 1.5) = 0.6;

vec3 get_tier_color(int idx) {
	if (idx == 1) return vec3(0.62, 0.62, 0.65);   // Gray
	if (idx == 2) return vec3(1.0, 0.62, 0.85);    // Pink
	if (idx == 3) return vec3(0.95, 0.65, 0.30);   // Bronze
	if (idx == 4) return vec3(0.88, 0.90, 0.95);   // Silver (bright)
	if (idx == 5) return vec3(1.0, 0.82, 0.3);     // Gold
	return vec3(0.3, 0.3, 0.35);                    // Base (dimmed)
}

void fragment() {
	vec4 tex = texture(TEXTURE, UV);

	// Convert to perceptual grayscale
	float gray = dot(tex.rgb, vec3(0.299, 0.587, 0.114));

	// Slight contrast boost to preserve detail
	gray = clamp((gray - 0.5) * 1.15 + 0.5, 0.0, 1.0);

	// Apply tier color
	vec3 tinted = gray * get_tier_color(color_index);

	// Diagonal shine sweep (bronze, silver, gold only) — hard edge for pixel art
	if (color_index >= 3) {
		float cycle_time = mod(TIME, shine_interval);
		float sweep_t = cycle_time / shine_duration;

		if (sweep_t <= 1.0) {
			// Diagonal coordinate: bottom-left (0) to top-right (1)
			float diag = (UV.x + (1.0 - UV.y)) / 2.0;

			// Band position sweeps from before the icon to past it
			float band_pos = mix(-shine_band_width, 1.0 + shine_band_width, sweep_t);

			// Hard edge — pixel art style
			float dist = abs(diag - band_pos);
			float shine = step(dist, shine_band_width);

			// Tinted shine: lighten toward a brighter version of the tier color
			vec3 tier_col = get_tier_color(color_index);
			vec3 shine_col = mix(tier_col, vec3(1.0), 0.4) * (1.0 + shine_intensity);
			tinted = mix(tinted, shine_col, shine * shine_intensity * 0.75);
		}
	}

	COLOR = vec4(tinted, tex.a);
}
