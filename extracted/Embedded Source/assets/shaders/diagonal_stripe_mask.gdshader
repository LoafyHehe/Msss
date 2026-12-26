shader_type canvas_item;

uniform float swipe_progress : hint_range(0.0, 1.0) = 0.0;
uniform float edge_smoothness : hint_range(0.0, 0.2) = 0.02;
// 0.0 = normal (progress 0→1 wipes opaque→transparent)
// 1.0 = inverted (progress 0→1 wipes transparent→opaque)
// Float rather than bool because bool uniforms are unreliable on GL Compatibility / Mesa.
uniform float invert : hint_range(0.0, 1.0) = 0.0;

void fragment() {
    // Calculate diagonal distance from top-left (0,0) to bottom-right (1,1)
    // Top-left corner: UV.x + UV.y = 0
    // Bottom-right corner: UV.x + UV.y = 2
    float diagonal_dist = (UV.x + UV.y) / 2.0;

    // Map swipe_progress to reveal from top-left to bottom-right.
    // Clamp edge_smoothness to a tiny minimum to avoid smoothstep(a, a, x),
    // which is undefined in the GLSL spec — Mesa drivers (Steam Deck / native
    // Linux / Wine) resolve it inverted from Windows/macOS and flip the wipe.
    float effective_smoothness = max(edge_smoothness, 0.001);
    float reveal = smoothstep(swipe_progress - effective_smoothness, swipe_progress + effective_smoothness, diagonal_dist);

    // Blend between normal and inverted reveal based on the invert parameter
    // (for showing loading screen vs showing next scene)
    reveal = mix(reveal, 1.0 - reveal, invert);

    // Apply alpha: 0 = fully transparent (hidden), 1 = fully visible (revealed)
    COLOR.a *= reveal;
}