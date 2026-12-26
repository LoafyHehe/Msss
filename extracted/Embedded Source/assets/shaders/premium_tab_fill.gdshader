// Selected Premium scene tab: gold gradient, diagonal stripes, light border and
// a soft outer glow. Drawn on a ColorRect that sits behind the tab Button and
// is `inset` px larger on every side so the glow has room.
shader_type canvas_item;

uniform vec2 rect_size = vec2(220.0, 64.0);
uniform float inset = 10.0;
uniform float radius = 12.0;
uniform vec4 top_color : source_color = vec4(1.0, 0.9, 0.55, 1.0);
uniform vec4 bottom_color : source_color = vec4(0.96, 0.66, 0.24, 1.0);
uniform vec4 stripe_color : source_color = vec4(1.0, 1.0, 1.0, 0.18);
uniform float stripe_period = 18.0;
uniform float stripe_width = 7.0;
uniform vec4 border_color : source_color = vec4(1.0, 0.95, 0.75, 1.0);
uniform float border_width = 1.5;
uniform vec4 glow_color : source_color = vec4(1.0, 0.82, 0.4, 0.55);

float sd_round_box(vec2 p, vec2 b, float r) {
	vec2 q = abs(p) - b + r;
	return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void fragment() {
	vec2 px = UV * rect_size;
	vec2 half_box = rect_size * 0.5 - vec2(inset);
	float d = sd_round_box(px - rect_size * 0.5, half_box, radius);
	float inside = 1.0 - smoothstep(-1.0, 0.0, d);

	float t = clamp((px.y - inset) / max(rect_size.y - 2.0 * inset, 1.0), 0.0, 1.0);
	vec3 fill = mix(top_color.rgb, bottom_color.rgb, t);
	float stripe = step(mod(px.x + px.y * 0.84, stripe_period), stripe_width);
	fill = mix(fill, stripe_color.rgb, stripe * stripe_color.a);
	float edge = 1.0 - smoothstep(border_width - 0.5, border_width + 0.5, abs(d + border_width * 0.5));
	fill = mix(fill, border_color.rgb, edge * border_color.a);

	float glow = exp(-max(d, 0.0) / max(inset * 0.45, 0.001)) * (1.0 - inside) * glow_color.a;
	float a = inside + glow * (1.0 - inside);
	vec3 rgb = (fill * inside + glow_color.rgb * glow * (1.0 - inside)) / max(a, 0.001);
	COLOR = vec4(rgb, a);
}
