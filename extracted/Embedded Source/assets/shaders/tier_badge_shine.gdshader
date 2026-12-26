// Diagonal shine sweep for tier badges — applied to an overlay ColorRect that
// sits on top of a PanelContainer. Transparent except during the sweep window,
// producing an additive highlight that brightens the badge.
//
// Self-contained — does NOT share the skill_icon_tier.gdshader math, so any
// tuning here will not affect skill icons.

shader_type canvas_item;
render_mode blend_add;  // shine brightens the badge instead of alpha-covering it

uniform bool enabled = true;
uniform vec4 shine_color : source_color = vec4(1.0, 1.0, 1.0, 1.0);
uniform float shine_interval : hint_range(1.0, 4.0) = 2.5;
uniform float shine_duration : hint_range(0.1, 1.0) = 0.45;
uniform float shine_band_width : hint_range(0.05, 0.3) = 0.14;
uniform float shine_intensity : hint_range(0.0, 1.5) = 0.6;

// Pixel dimensions of the overlay — set from script on resize. Used both to
// hold the sweep at a true 45° angle regardless of aspect and to mask the
// shine to the rounded-rect shape of the badge (so it doesn't bleed into
// the transparent square corners).
uniform vec2 size = vec2(100.0, 20.0);
// Should match the badge StyleBoxFlat's corner_radius so the shine clips to
// the same rounded shape the background is drawn in.
uniform float corner_radius_px : hint_range(0.0, 40.0) = 6.0;

// Signed-distance function for a rounded rectangle centered at origin.
// Negative inside, positive outside, zero at the edge.
float sdf_rounded_rect(vec2 p, vec2 half_size, float r) {
	vec2 q = abs(p) - half_size + vec2(r);
	return min(max(q.x, q.y), 0.0) + length(max(q, vec2(0.0))) - r;
}

void fragment() {
	// Rounded-rect mask: 1 inside, 0 outside, 1-pixel AA at the edge.
	vec2 px = UV * size;
	vec2 p = px - size * 0.5;
	float d = sdf_rounded_rect(p, size * 0.5, corner_radius_px);
	float mask = 1.0 - smoothstep(-0.5, 0.5, d);

	float shine = 0.0;

	if (enabled && mask > 0.0) {
		float cycle_time = mod(TIME, shine_interval);
		float sweep_t = cycle_time / shine_duration;

		if (sweep_t <= 1.0) {
			// True 45° diagonal sweep in pixel space via aspect correction.
			float aspect = size.x / max(size.y, 0.001);
			float diag = (aspect * UV.x + (1.0 - UV.y)) / (aspect + 1.0);
			float band_pos = mix(-shine_band_width, 1.0 + shine_band_width, sweep_t);
			float dist = abs(diag - band_pos);
			shine = step(dist, shine_band_width);
		}
	}

	// Clip the shine to the rounded shape so corner pixels never flash.
	shine *= mask;

	// With render_mode blend_add: final = src_rgb * src_a + dst_rgb.
	// Alpha carries the intensity; shine=0 → alpha=0 → nothing added.
	COLOR = vec4(shine_color.rgb, shine * shine_intensity * shine_color.a);
}
