shader_type canvas_item;

// A smooth-edged ring on one quad, with up to two wider, fainter rings over it
// as a glow (Hold Gauge circle and target band). One draw call, where a
// smooth-edged arc costs three. All sizes are in pixels; the quad is
// `half_size` pixels from centre to edge.
uniform float half_size = 100.0;
uniform vec4 ring_color : source_color = vec4(1.0, 0.31, 0.47, 0.9);
uniform float radius = 80.0;
uniform float width = 7.0;
// Glow layers: width in pixels and opacity relative to the ring. 0 opacity = off.
uniform float mid_width = 14.0;
uniform float mid_alpha = 0.0;
uniform float outer_width = 24.0;
uniform float outer_alpha = 0.0;

float band(float dist, float ring_width) {
	return 1.0 - smoothstep(ring_width * 0.5 - 1.0, ring_width * 0.5 + 1.0, abs(dist - radius));
}

void fragment() {
	// The node's (and its parents') modulate arrives in COLOR.
	vec4 tint = COLOR;
	float dist = length((UV - 0.5) * 2.0 * half_size);
	float body = ring_color.a * band(dist, width);
	float mid = ring_color.a * mid_alpha * band(dist, mid_width);
	float outer = ring_color.a * outer_alpha * band(dist, outer_width);
	// Same result as painting the three translucent rings over each other.
	float alpha = 1.0 - (1.0 - body) * (1.0 - mid) * (1.0 - outer);
	COLOR = vec4(ring_color.rgb * tint.rgb, alpha * tint.a);
}
