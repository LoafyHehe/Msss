shader_type canvas_item;

// A sprite with a soft glow around it, from two texture samples: the sprite
// and a glow map baked by tools/bake_sprite_glow.py. Same look as the old
// sprite_glow shader, which searched for the sprite's edge live at 96 samples
// per pixel; the glow's reach and softness are now fixed by the bake.
//
// The sprite needs room around it for the glow: draw it with region_rect grown
// by the bake's padding on every side.
uniform sampler2D glow_map : filter_linear, repeat_disable;
// Maps the sprite's UV to the glow map (which also covers the padding):
// uv * scale + offset. The bake script prints both.
uniform vec2 glow_uv_scale = vec2(0.895105, 0.895105);
uniform vec2 glow_uv_offset = vec2(0.052448, 0.052448);
uniform vec4 glow_color : source_color = vec4(1.0, 0.5, 0.8, 0.6);
uniform float glow_intensity : hint_range(0.0, 5.0) = 1.5;
uniform float pulse_speed : hint_range(0.0, 5.0) = 1.5;
uniform float pulse_amount : hint_range(0.0, 1.0) = 0.3;
uniform float sprite_opacity : hint_range(0.0, 1.0) = 0.5;

void fragment() {
	// Outside 0-1 is the padding around the sprite: glow only.
	bool in_padding = UV.x < 0.0 || UV.x > 1.0 || UV.y < 0.0 || UV.y > 1.0;
	vec4 tex = in_padding ? vec4(0.0) : texture(TEXTURE, UV);
	float glow_value = texture(glow_map, UV * glow_uv_scale + glow_uv_offset).r;

	float pulse = 1.0 + sin(TIME * pulse_speed) * pulse_amount;
	float glow_alpha = clamp(glow_value * glow_intensity * pulse * glow_color.a, 0.0, 1.0);

	// Composite: sprite over glow using alpha blending
	vec4 sprite_color = vec4(tex.rgb, tex.a * sprite_opacity);
	float src_a = sprite_color.a;
	float dst_a = glow_alpha * (1.0 - src_a);
	float out_a = src_a + dst_a;

	if (out_a > 0.001) {
		vec3 out_rgb = (sprite_color.rgb * src_a + glow_color.rgb * dst_a) / out_a;
		COLOR = vec4(out_rgb, out_a);
	} else {
		COLOR = vec4(0.0);
	}
}
