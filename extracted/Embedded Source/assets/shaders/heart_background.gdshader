shader_type canvas_item;

// Background Gradient Parameters
uniform vec3 gradient_color_top : source_color = vec3(0.95, 0.65, 0.80);
uniform vec3 gradient_color_bottom : source_color = vec3(0.78, 0.90, 1.0);
uniform float gradient_angle : hint_range(0.0, 6.28318) = 2.35619; // Default: diagonal

// Optional diagonal stripes to match the reference look
uniform float stripe_opacity : hint_range(0.0, 1.0) = 0.08;
uniform float stripe_density : hint_range(20.0, 400.0) = 160.0; // pixels between stripes
uniform float stripe_width : hint_range(0.05, 1.0) = 0.35;      // 0 = hairline, 1 = filled
uniform float stripe_angle : hint_range(-3.14159, 3.14159) = -0.9;

// Heart Texture & Shape
uniform sampler2D heart_texture : source_color, filter_linear_mipmap, repeat_enable;
uniform int heart_shape : hint_range(0, 1) = 0; // 0 = texture, 1 = procedural SDF
uniform float heart_edge_softness : hint_range(0.0, 0.2) = 0.06;
uniform bool heart_texture_alpha_only = true;

// Heart Grid
uniform float grid_spacing : hint_range(20.0, 200.0) = 90.0;
uniform vec2 grid_uv_scale = vec2(1.0, 1.0); // Manual correction for grid density/stretch
uniform float column_offset_amount : hint_range(0.0, 1.0) = 0.0; // Fraction of grid spacing
uniform float column_offset_speed : hint_range(0.0, 2.0) = 0.0;  // 0 = static
uniform float heart_base_scale : hint_range(0.05, 2.0) = 0.38;
uniform float heart_size_jitter : hint_range(0.0, 1.0) = 0.22;
uniform vec2 heart_uv_scale = vec2(1.0, 1.0); // Manual correction for Control/ColorRect scaling
uniform bool use_reference_resolution = true;
uniform vec2 reference_resolution = vec2(720.0, 1280.0);
uniform bool debug_mode = false;

// Animation Parameters
uniform float scroll_speed : hint_range(0.0, 2.0) = 0.12;
uniform vec2 scroll_direction = vec2(0.0, -1.0); // Default: upward
uniform float pulse_frequency : hint_range(0.0, 10.0) = 2.2;
uniform float pulse_amplitude : hint_range(0.0, 1.0) = 0.25;
uniform float pulse_randomness : hint_range(0.0, 2.0) = 1.0;

// Heart Color Parameters
uniform vec3 heart_color_1 : source_color = vec3(1.0, 1.0, 1.0);
uniform vec3 heart_color_2 : source_color = vec3(1.0, 0.72, 0.88);
uniform float heart_alpha : hint_range(0.0, 1.0) = 0.8;
uniform float color_tween_speed : hint_range(0.0, 5.0) = 1.0;
uniform float color_variation : hint_range(0.0, 1.0) = 0.25;

float random(vec2 st) {
    return fract(sin(dot(st, vec2(12.9898, 78.233))) * 43758.5453123);
}

// Procedural heart SDF for the selectable shape option
float heart_sdf(vec2 uv) {
    vec2 p = uv * 2.0 - 1.0;
    p.y -= 0.1;
    float a = p.x * p.x + p.y * p.y - 1.0;
    return a * a * a - p.x * p.x * p.y * p.y * p.y;
}

void fragment() {
    vec2 screen_size = 1.0 / SCREEN_PIXEL_SIZE;
    vec2 effective_size = use_reference_resolution ? reference_resolution : screen_size;
    vec2 pixel_coord = UV * effective_size * grid_uv_scale;

    // ===== BACKGROUND GRADIENT =====
    vec2 grad_dir = vec2(cos(gradient_angle), sin(gradient_angle));
    float gradient_pos = clamp(dot(UV - 0.5, grad_dir) + 0.5, 0.0, 1.0);
    vec3 background = mix(gradient_color_top, gradient_color_bottom, gradient_pos);

    // ===== DIAGONAL STRIPES =====
    if (stripe_opacity > 0.0) {
        vec2 stripe_dir = vec2(cos(stripe_angle), sin(stripe_angle));
        float stripe_wave = abs(sin(dot(pixel_coord, stripe_dir) * (TAU / max(10.0, stripe_density))));
        float stripe_mask = smoothstep(1.0 - stripe_width, 1.0, stripe_wave);
        background = mix(background, background * (1.0 - stripe_opacity), stripe_mask);
    }

    // ===== HEART GRID SYSTEM =====
    vec2 scroll_offset = scroll_direction * TIME * scroll_speed * grid_spacing;
    vec2 base_coord = pixel_coord + scroll_offset;

    vec2 base_grid_coord = floor(base_coord / grid_spacing);
    float column_toggle = step(0.5, mod(base_grid_coord.x, 2.0));
    float column_anim = column_offset_speed > 0.0 ? (sin(TIME * column_offset_speed) * 0.5 + 0.5) : 1.0;
    float column_offset = column_toggle * column_offset_amount * grid_spacing * column_anim;

    vec2 scrolled_coord = base_coord + vec2(0.0, column_offset);

    vec2 grid_coord = floor(scrolled_coord / grid_spacing);
    vec2 cell_uv = fract(scrolled_coord / grid_spacing);
    vec2 centered_cell_uv = cell_uv - 0.5;

    // ===== PER-HEART RANDOMIZATION =====
    float cell_seed = random(grid_coord);
    float seed_b = random(grid_coord + vec2(3.17, 7.71));
    float seed_c = random(grid_coord + vec2(11.3, 2.9));

    float size_jitter = mix(1.0 - heart_size_jitter, 1.0 + heart_size_jitter, seed_b);

    // ===== PULSING ANIMATION =====
    float pulse_phase = TIME * pulse_frequency + cell_seed * pulse_randomness * TAU;
    float pulse_scale = 1.0 + sin(pulse_phase) * pulse_amplitude;
    float total_scale = heart_base_scale * size_jitter * pulse_scale;

    // Maintain square hearts across portrait/landscape by compensating aspect
    float aspect_correction = effective_size.x / max(effective_size.y, 1.0);
    vec2 heart_uv = centered_cell_uv;
    heart_uv.x /= max(aspect_correction, 0.0001);
    heart_uv *= heart_uv_scale;
    heart_uv = heart_uv / total_scale + 0.5;

    // ===== SHAPE MASKING =====
    float heart_mask = 0.0;
    vec3 heart_tex = vec3(1.0);

    if (heart_shape == 0) {
        vec4 sample_tex = texture(heart_texture, heart_uv);
        heart_mask = sample_tex.a;
        heart_tex = heart_texture_alpha_only ? vec3(1.0) : sample_tex.rgb;
    } else {
        float sdf = heart_sdf(heart_uv);
        heart_mask = smoothstep(heart_edge_softness, 0.0, sdf);
    }

    bool in_bounds = heart_uv.x >= 0.0 && heart_uv.x <= 1.0 && heart_uv.y >= 0.0 && heart_uv.y <= 1.0;

    // ===== COLOR TWEENING / VARIATION =====
    float color_blend = sin(TIME * color_tween_speed + seed_c * TAU) * 0.5 + 0.5;
    vec3 base_heart_color = mix(heart_color_1, heart_color_2, color_blend);
    float variation = mix(1.0 - color_variation, 1.0 + color_variation, seed_b);
    vec3 heart_color = clamp(base_heart_color * variation, 0.0, 1.25);

    // ===== COMPOSE FINAL COLOR =====
    vec3 final_color = background;
    float final_alpha = 1.0;

    if (debug_mode) {
        // Show grid cells for quick tuning
        float grid_line = step(0.98, cell_uv.x) + step(0.98, cell_uv.y);
        if (grid_line > 0.0) {
            final_color = vec3(1.0, 0.25, 0.25);
        } else if (in_bounds) {
            final_color = vec3(0.25, 1.0, 0.25);
        } else {
            final_color = vec3(0.5, 0.5, 0.5);
            final_alpha = 0.5;
        }
    } else if (in_bounds && heart_mask > 0.02) {
        vec3 heart_final = heart_color * heart_tex;
        float heart_final_alpha = heart_mask * heart_alpha;
        final_color = mix(background, heart_final, heart_final_alpha);
    }

    COLOR.rgb = final_color;
    COLOR.a = final_alpha;
}
