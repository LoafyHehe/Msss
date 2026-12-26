shader_type canvas_item;

// Recolors a monochrome icon texture to a flat tint, keeping the alpha.
// Shared replacement for the per-scene inline "icon white" shaders so the
// popup icons can be tinted from the editor instead of duplicated.

uniform vec4 tint : source_color = vec4(1.0, 1.0, 1.0, 1.0);

void fragment() {
	vec4 col = texture(TEXTURE, UV);
	COLOR = vec4(tint.rgb, col.a * tint.a);
}
