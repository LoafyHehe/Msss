shader_type canvas_item;

uniform float blur_amount : hint_range(0.0, 20.0) = 9.0;
uniform float brightness : hint_range(0.0, 2.0) = 0.45;
uniform float scale_amount : hint_range(0.5, 2.0) = 1.08;
uniform float sepia_strength : hint_range(0.0, 1.0) = 0.0;
uniform float saturation : hint_range(0.0, 3.0) = 1.0;
uniform float hue_shift : hint_range(-1.0, 1.0) = 0.0;
uniform float corner_radius : hint_range(0.0, 100.0) = 0.0;
// rect_size must be set from GDScript to portrait.size for correct corner rounding
uniform vec2 rect_size = vec2(300.0, 600.0);

// Diagonal stripes overlay (additive). stripe_strength=0 disables.
uniform vec4 stripe_color : source_color = vec4(1.0, 0.20, 0.30, 1.0);
uniform float stripe_strength : hint_range(0.0, 2.0) = 0.0;
uniform float stripe_angle_rad = 0.7854; // ~45°
uniform float stripe_period_px : hint_range(4.0, 200.0) = 28.0;
uniform float stripe_width_px : hint_range(1.0, 100.0) = 4.0;

// Pass VERTEX (local px position) to fragment via varying
varying vec2 frag_pos;

// Optimised box blur — caps loop iterations to avoid GPU stalls on WebGL.
// The original code used ceil(amount) as the loop bound, giving 19x19 = 361
// texture fetches at blur_amount 9.  We cap the loop to MAX_TAPS per axis
// while keeping the *same per-sample step* (amount * 0.5) so the blur radius
// stays wide.  9x9 = 81 fetches — 4.5x cheaper than the original.
const int MAX_TAPS = 4;

vec4 blur(sampler2D tex, vec2 uv, vec2 pixel_size, float amount) {
	vec4 color = vec4(0.0);
	float total = 0.0;
	int taps = min(int(ceil(amount)), MAX_TAPS);
	// Reduced step for smoother blur (less blocky at high blur_amount)
	float step = amount * 0.25;
	for (int x = -taps; x <= taps; x++) {
		for (int y = -taps; y <= taps; y++) {
			float weight = 1.0 - length(vec2(float(x), float(y))) / (float(taps) * 1.5);
			weight = max(weight, 0.0);
			color += texture(tex, uv + vec2(float(x), float(y)) * pixel_size * step) * weight;
			total += weight;
		}
	}
	return color / total;
}

vec3 rgb_to_hsv(vec3 c) {
	vec4 K = vec4(0.0, -1.0/3.0, 2.0/3.0, -1.0);
	vec4 p = mix(vec4(c.bg, K.wz), vec4(c.gb, K.xy), step(c.b, c.g));
	vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));
	float d = q.x - min(q.w, q.y);
	float e = 1.0e-10;
	return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + e)), d / (q.x + e), q.x);
}

vec3 hsv_to_rgb(vec3 c) {
	vec4 K = vec4(1.0, 2.0/3.0, 1.0/3.0, 3.0);
	vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);
	return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);
}

void vertex() {
	// Capture local-space pixel position so the fragment shader can use it
	frag_pos = VERTEX;
}

void fragment() {
	// Scale UV from center
	vec2 center = vec2(0.5);
	vec2 scaled_uv = (UV - center) / scale_amount + center;

	vec4 col;
	if (blur_amount > 0.5) {
		vec2 pixel_size = TEXTURE_PIXEL_SIZE;
		col = blur(TEXTURE, scaled_uv, pixel_size, blur_amount);
	} else {
		col = texture(TEXTURE, scaled_uv);
	}

	// Brightness
	col.rgb *= brightness;

	// Hue shift
	if (abs(hue_shift) > 0.001) {
		vec3 hsv = rgb_to_hsv(col.rgb);
		hsv.x = fract(hsv.x + hue_shift);
		col.rgb = hsv_to_rgb(hsv);
	}

	// Saturation
	float gray = dot(col.rgb, vec3(0.299, 0.587, 0.114));
	col.rgb = mix(vec3(gray), col.rgb, saturation);

	// Sepia
	if (sepia_strength > 0.001) {
		vec3 sepia = vec3(
			dot(col.rgb, vec3(0.393, 0.769, 0.189)),
			dot(col.rgb, vec3(0.349, 0.686, 0.168)),
			dot(col.rgb, vec3(0.272, 0.534, 0.131))
		);
		col.rgb = mix(col.rgb, sepia, sepia_strength);
	}

	// Diagonal stripes (additive) — drawn before corner rounding so the corners still clip them
	if (stripe_strength > 0.001) {
		float ca = cos(stripe_angle_rad);
		float sa = sin(stripe_angle_rad);
		// project frag_pos onto direction perpendicular to the stripes
		float u = frag_pos.x * sa - frag_pos.y * ca;
		float period = max(stripe_period_px, 1.0);
		float half_w = stripe_width_px * 0.5;
		// centered phase: -period/2 to period/2
		float phase = mod(u + period * 0.5, period) - period * 0.5;
		float d = abs(phase);
		float mask = 1.0 - smoothstep(max(half_w - 1.0, 0.0), half_w + 1.0, d);
		col.rgb += stripe_color.rgb * (stripe_color.a * stripe_strength * mask);
	}

	// Corner rounding — uses VERTEX-based local pixel position (correct for any scale)
	if (corner_radius > 0.0) {
		float r = corner_radius;
		vec2 s = rect_size;
		float corner_alpha = 1.0;

		// Top-left
		if (frag_pos.x < r && frag_pos.y < r) {
			float d = length(frag_pos - vec2(r, r));
			corner_alpha = 1.0 - smoothstep(r - 0.5, r + 0.5, d);
		}
		// Top-right
		if (frag_pos.x > s.x - r && frag_pos.y < r) {
			float d = length(frag_pos - vec2(s.x - r, r));
			corner_alpha = min(corner_alpha, 1.0 - smoothstep(r - 0.5, r + 0.5, d));
		}
		// Bottom-left
		if (frag_pos.x < r && frag_pos.y > s.y - r) {
			float d = length(frag_pos - vec2(r, s.y - r));
			corner_alpha = min(corner_alpha, 1.0 - smoothstep(r - 0.5, r + 0.5, d));
		}
		// Bottom-right
		if (frag_pos.x > s.x - r && frag_pos.y > s.y - r) {
			float d = length(frag_pos - vec2(s.x - r, s.y - r));
			corner_alpha = min(corner_alpha, 1.0 - smoothstep(r - 0.5, r + 0.5, d));
		}

		col.a *= corner_alpha;
	}

	COLOR = col;
}
