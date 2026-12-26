shader_type canvas_item;

// Customizable vignette parameters
uniform float opacity : hint_range(0.0, 1.0) = 0.0;
uniform vec3 vignette_color : source_color = vec3(0.0, 0.0, 0.0);
uniform float vignette_radius : hint_range(0.0, 1.0) = 0.5;
uniform float vignette_softness : hint_range(0.0, 1.0) = 0.5;

void fragment() {
	// Calculate distance from center
	vec2 uv_offset = UV - vec2(0.5, 0.5);
	float dist = length(uv_offset);
	
	// Apply vignette with smoothstep for smooth falloff
	float vignette_factor = smoothstep(
		vignette_radius - vignette_softness, 
		vignette_radius + vignette_softness, 
		dist
	);
	
	// Mix vignette color with transparency based on opacity
	vec4 vignette = vec4(vignette_color, vignette_factor * opacity);
	
	// Output final color
	COLOR = vignette;
}