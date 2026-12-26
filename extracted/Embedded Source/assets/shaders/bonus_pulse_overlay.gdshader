shader_type canvas_item;

// Soft glow around the screen edge, clear in the middle. Two layers share it:
// a one-shot pulse (minigame result) and a steady urgency tint (timer running out).
uniform vec4 pulse_color : source_color = vec4(0.95, 0.31, 0.48, 0.0);
uniform vec4 urgency_color : source_color = vec4(1.0, 0.16, 0.27, 0.0);
// Distance from the centre, in screen widths, where the glow starts and where it is full.
uniform float inner_radius = 0.36;
uniform float outer_radius = 1.14;
// Height / width of the rect, so the glow stays round.
uniform float aspect = 1.78;

void fragment() {
	vec2 p = (UV - 0.5) * vec2(1.0, aspect);
	float edge = smoothstep(inner_radius, outer_radius, length(p));
	float total = pulse_color.a + urgency_color.a;
	vec3 rgb = (pulse_color.rgb * pulse_color.a + urgency_color.rgb * urgency_color.a) / max(total, 0.0001);
	COLOR = vec4(rgb, edge * min(total, 1.0));
}
