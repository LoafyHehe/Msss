shader_type canvas_item;

// Uniform parameters for configuration
uniform vec3 base_color : source_color = vec3(0.90588236, 0.5137255, 0.70980394);
uniform float time = 0.0;
uniform float stripe_width : hint_range(0.01, 0.5) = 0.05;
uniform float scroll_speed : hint_range(0.01, 1.0) = 0.1;
uniform float pulse_intensity : hint_range(0.0, 2.0) = 1.0;
uniform float diagonal_angle : hint_range(0.0, 2.0) = 1.0; // 1.0 = 45 degrees

void fragment() {
    // Start with the base color
    vec3 final_color = base_color;
    
    // Create diagonal stripe pattern
    vec2 stripe_uv = UV;
    // Scroll left-to-right
    stripe_uv.x -= time * scroll_speed * 0.07; // 0.07 factor makes it visually ~0.1 speed
    
    // Configurable diagonal angle (1.0 = 45 degrees)
    float diagonal_coord = stripe_uv.x + stripe_uv.y * diagonal_angle;
    float stripe_pattern = fract(diagonal_coord / stripe_width);
    stripe_pattern = step(0.5, stripe_pattern); // Creates alternating stripes
    
    // Create white fade-in/fade-out pulse effect
    float white_pulse = sin(time * 3.0) * 0.5 + 0.5; // Oscillates between 0 and 1
    
    // Add white overlay with pulse effect
    final_color += vec3(white_pulse * 0.3 * pulse_intensity);
    
    // Apply stripe pattern as subtle dark overlay
    float stripe_mask = stripe_pattern;
    final_color -= vec3(stripe_mask * 0.1);
    
    // Apply final color with full opacity
    COLOR = vec4(final_color, 1.0);
}