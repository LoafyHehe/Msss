shader_type canvas_item;
render_mode unshaded;

uniform vec4 bg_color : source_color = vec4(1.0, 1.0, 1.0, 0.1);
uniform vec4 border_color : source_color = vec4(1.0, 0.87, 0.96, 1.0);
uniform float border_width : hint_range(0.0, 0.2) = 0.04;

void fragment() {
	vec2 uv = UV * 2.0 - 1.0;
	float dist = length(uv);
	float aa = fwidth(dist) * 1.5;

	// Outer circle mask (anti-aliased)
	float outer = 1.0 - smoothstep(1.0 - aa, 1.0, dist);

	// Border ring: transition from bg to border color
	float inner_r = 1.0 - border_width * 2.0;
	float border_mask = smoothstep(inner_r - aa, inner_r, dist);

	vec4 col = mix(bg_color, border_color, border_mask);
	col.a *= outer;

	COLOR = col;
}
