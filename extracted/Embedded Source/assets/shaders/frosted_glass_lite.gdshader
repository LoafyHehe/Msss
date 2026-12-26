shader_type canvas_item;
render_mode blend_mix;

// Lightweight fallback for frosted_glass.gdshader, used when the player has
// "Reduce Background Blur" enabled. Keeps the brightness + tint pass so panels
// retain their styled appearance, but drops the screen-texture sampler (no
// BackBufferCopy) and the 81-tap box blur loop. ~70x cheaper per pixel.
//
// Uniform names match frosted_glass.gdshader so PerformanceManager can swap
// shader references on existing ShaderMaterials without losing per-instance
// parameters (brightness, tint_color, tint_strength).

uniform float brightness : hint_range(0.0, 2.0) = 1.0;
uniform float tint_strength : hint_range(0.0, 1.0) = 0.22;
uniform vec4 tint_color : source_color = vec4(1.0, 0.95, 0.97, 1.0);

void fragment() {
	vec4 base = COLOR;
	vec3 adjusted = base.rgb * brightness;
	vec3 tinted = mix(adjusted, tint_color.rgb, tint_strength);
	COLOR = vec4(tinted, base.a);
}
