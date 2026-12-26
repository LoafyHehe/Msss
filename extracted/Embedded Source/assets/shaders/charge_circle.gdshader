shader_type canvas_item;
render_mode blend_add;

// The minigame charge indicator in one quad: the closing circle with its soft
// glow, the heartbeat rings inside it, and the dashed target circle. Drawing
// them here keeps every edge smooth for a single draw call.
// All sizes are in pixels; the quad is `half_size` pixels from centre to edge.
uniform float half_size = 250.0;
uniform vec4 circle_color : source_color = vec4(1.0, 0.36, 0.54, 1.0);
uniform float radius = 200.0;
uniform float width = 8.0;
// Opacity of the glow around the circle, relative to the circle itself.
uniform float glow_alpha = 0.15;
// Heartbeat rings: x = radius, y = width, z = opacity (0 = unused slot).
uniform vec3 rings[4];
uniform vec4 target_color : source_color = vec4(1.0, 0.84, 0.91, 0.45);
uniform float target_radius = 80.0;
uniform float target_dashes = 28.0;

// 1 on a ring of the given radius and width, with a one-pixel soft edge.
float band(float dist, float ring_radius, float ring_width) {
	return 1.0 - smoothstep(ring_width * 0.5 - 1.0, ring_width * 0.5 + 1.0, abs(dist - ring_radius));
}

void fragment() {
	// The node's (and its parents') modulate arrives in COLOR; keep its alpha as the fade.
	float fade = COLOR.a;
	vec2 p = (UV - 0.5) * 2.0 * half_size;
	float dist = length(p);

	float circle = band(dist, radius, width);
	circle += (1.0 - smoothstep(0.0, width * 1.3, abs(dist - radius))) * glow_alpha;
	for (int i = 0; i < 4; i++) {
		circle += band(dist, rings[i].x, rings[i].y) * rings[i].z;
	}
	vec3 rgb = circle_color.rgb * circle_color.a * circle;

	float around = atan(p.y, p.x) / TAU + 0.5;
	float dash = step(fract(around * target_dashes), 0.35);
	rgb += target_color.rgb * target_color.a * band(dist, target_radius, 2.5) * dash;

	COLOR = vec4(rgb, fade);
}
