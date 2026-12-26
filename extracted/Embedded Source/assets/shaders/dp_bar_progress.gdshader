shader_type canvas_item;

// Uniform parameters controlled by script
uniform float progress : hint_range(0.0, 1.0) = 0.0;
uniform bool is_animating = false;
uniform float time = 0.0;
uniform float stripe_width : hint_range(0.01, 0.5) = 0.05;
uniform float scroll_speed : hint_range(0.01, 1.0) = 0.1;
uniform float pulse_intensity : hint_range(0.0, 2.0) = 1.0;
uniform float diagonal_angle : hint_range(0.0, 2.0) = 1.0; // 1.0 = 45 degrees
uniform float highlight_width : hint_range(0.01, 0.2) = 0.03;
uniform float highlight_intensity : hint_range(0.0, 3.0) = 1.5;
uniform bool is_full_sequence = false;
uniform float full_time = 0.0;
uniform vec3 full_color = vec3(1.0, 0.88, 0.45);
uniform float full_glow_strength : hint_range(0.0, 1.0) = 0.35;
uniform float full_shimmer_width : hint_range(0.01, 0.5) = 0.18;
uniform float full_shimmer_speed : hint_range(0.01, 2.0) = 0.35;
uniform float full_shimmer_intensity : hint_range(0.0, 1.0) = 0.45;
uniform vec2 node_size = vec2(666.0, 20.0);

// Use vertex position to compute a linear 0-1 coordinate unaffected by nine-patch UV remapping
varying float linear_x;

void vertex() {
    linear_x = VERTEX.x / node_size.x;
}

void fragment() {
    // Get base texture color
    vec4 tex_color = texture(TEXTURE, UV);

    // Combine with base texture
    vec3 final_color = tex_color.rgb;

    // Use linear_x instead of UV.x for progress masking (nine-patch safe)
    float lx = clamp(linear_x, 0.0, 1.0);

    // Mask based on progress (only show effects in filled area)
    float progress_mask = step(lx, progress);

    // Only apply effects when animating
    if (is_animating && !is_full_sequence) {

        // Create exact 45-degree diagonal stripe pattern
        vec2 stripe_uv = vec2(lx, UV.y);
        // Scroll left-to-right with much slower speed
        stripe_uv.x -= time * scroll_speed * 0.07;

        // Configurable diagonal angle (1.0 = 45 degrees)
        float diagonal_coord = stripe_uv.x + stripe_uv.y * diagonal_angle;
        float stripe_pattern = fract(diagonal_coord / stripe_width);
        stripe_pattern = step(0.5, stripe_pattern);

        // Create white fade-in/fade-out pulse effect during loop phase
        float white_pulse = sin(time * 3.0) * 0.5 + 0.5;

        // Add white overlay with pulse effect
        final_color += vec3(white_pulse * 0.3) * progress_mask;

        // Apply stripe pattern as subtle dark overlay (only during animation)
        float stripe_mask = stripe_pattern;
        final_color -= vec3(stripe_mask * 0.2) * progress_mask;

        // Add highlight at the tip of the progress bar
        float tip_distance = abs(lx - progress);
        float highlight_mask = 1.0 - smoothstep(0.0, highlight_width, tip_distance);

        // Create pulsing glow effect for the highlight
        float highlight_pulse = sin(time * 4.0) * 0.3 + 0.7;

        // Apply highlight with increased intensity at the tip
        vec3 highlight_color = vec3(1.0, 1.0, 0.8) * highlight_intensity * highlight_pulse;
        final_color += highlight_color * highlight_mask * progress_mask;
    }

    if (is_full_sequence) {
        // Warm golden lock-in overlay across the filled area
        final_color = mix(final_color, full_color, full_glow_strength * progress_mask);

        // Moving shimmer band from left to right
        float shimmer_center = fract(full_time * full_shimmer_speed);
        float shimmer_distance = abs(lx - shimmer_center);
        float shimmer_mask = 1.0 - smoothstep(0.0, full_shimmer_width, shimmer_distance);
        final_color += full_color * shimmer_mask * full_shimmer_intensity * progress_mask;
    }

    // Apply original alpha
    COLOR = vec4(final_color, tex_color.a);
}
