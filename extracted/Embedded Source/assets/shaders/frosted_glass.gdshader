shader_type canvas_item;
render_mode blend_mix;

uniform sampler2D screen_texture : hint_screen_texture, filter_linear;
uniform sampler2D distortion_texture : source_color, repeat_enable;

uniform int lod_level : hint_range(0, 10) = 3;
uniform float brightness : hint_range(0.0, 2.0) = 1.0;
uniform float distortion_intensity : hint_range(0.0, 0.1) = 0.008;
uniform float distortion_texture_strength : hint_range(0.0, 1.0) = 0.0;
uniform float tint_strength : hint_range(0.0, 1.0) = 0.22;
uniform vec4 tint_color : source_color = vec4(1.0, 0.95, 0.97, 1.0);
uniform float noise_strength : hint_range(0.0, 0.05) = 0.0015;

float _rand(vec2 co) {
	return fract(sin(dot(co, vec2(12.9898, 78.233))) * 43758.5453);
}

// WebGL-compatible box blur — caps loop iterations to avoid GPU stalls.
// MAX_TAPS = 4 gives 9x9 = 81 fetches (same as thumb_blur.gdshader).
const int MAX_TAPS = 4;

vec4 box_blur(sampler2D tex, vec2 uv, vec2 pixel_size, float amount) {
	vec4 color = vec4(0.0);
	float total = 0.0;
	int taps = min(int(ceil(amount)), MAX_TAPS);
	float step_size = amount * 0.25;
	for (int x = -taps; x <= taps; x++) {
		for (int y = -taps; y <= taps; y++) {
			float weight = 1.0 - length(vec2(float(x), float(y))) / (float(taps) * 1.5);
			weight = max(weight, 0.0);
			color += texture(tex, uv + vec2(float(x), float(y)) * pixel_size * step_size) * weight;
			total += weight;
		}
	}
	return color / total;
}

void fragment() {
	vec2 screen_uv = SCREEN_UV;

	vec2 procedural = vec2(
		_rand(UV * vec2(431.0, 387.0)),
		_rand(UV * vec2(269.0, 197.0) + vec2(3.1, 7.7))
	) - 0.5;

	vec2 tex_distortion = texture(distortion_texture, UV).rg - 0.5;
	vec2 distortion = mix(procedural, tex_distortion, distortion_texture_strength);
	vec2 distorted_uv = screen_uv + distortion * distortion_intensity;

	float blur_amount = float(lod_level) * 3.0;
	vec4 blurred_color;
	if (blur_amount > 0.5) {
		blurred_color = box_blur(screen_texture, distorted_uv, SCREEN_PIXEL_SIZE, blur_amount);
	} else {
		blurred_color = texture(screen_texture, distorted_uv);
	}

	vec3 adjusted_color = blurred_color.rgb * brightness;
	vec3 tinted = mix(adjusted_color, tint_color.rgb, tint_strength);

	float n = (_rand(screen_uv * vec2(700.0, 900.0)) - 0.5) * noise_strength;
	COLOR = vec4(tinted + n, COLOR.a);
}
