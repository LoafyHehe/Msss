shader_type canvas_item;
render_mode blend_mix;

// Rounded-rect vertical gradient used as the fill of every restyled popup
// panel. StyleBoxFlat cannot do gradients, so the panel is layered:
//   Panel (frosted glass + shadow) > Fill (this shader) > Border > InnerRim.
//
// The node's pixel size is recovered from the UV derivatives, so one material
// works on any popup without a per-scene size parameter.

uniform vec4 top_color : source_color = vec4(0.4, 0.278431, 0.54902, 0.9);
uniform vec4 bottom_color : source_color = vec4(0.278431, 0.082353, 0.380392, 0.9);
uniform float top_stop : hint_range(0.0, 1.0) = 0.1536;
uniform float corner_radius : hint_range(0.0, 128.0) = 36.0;
// Ramp left-to-right instead of top-to-bottom (used by the supporter tier cards).
uniform bool horizontal = false;

float _rounded_box(vec2 p, vec2 half_size, float radius) {
	vec2 d = abs(p) - half_size + vec2(radius);
	return length(max(d, vec2(0.0))) + min(max(d.x, d.y), 0.0) - radius;
}

void fragment() {
	vec2 size = 1.0 / fwidth(UV);
	vec2 half_size = size * 0.5;
	float radius = min(corner_radius, min(half_size.x, half_size.y));
	float dist = _rounded_box(UV * size - half_size, half_size, radius);
	float mask = 1.0 - smoothstep(-0.75, 0.75, dist);

	float axis = horizontal ? UV.x : UV.y;
	float t = clamp((axis - top_stop) / max(1.0 - top_stop, 0.0001), 0.0, 1.0);
	vec4 col = mix(top_color, bottom_color, t);

	COLOR = vec4(col.rgb, col.a * mask);
}
