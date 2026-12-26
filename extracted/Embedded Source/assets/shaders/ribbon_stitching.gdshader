shader_type canvas_item;

// Procedural dashed line for the ribbon's stitching. Uses pixel-space dashes
// derived from node width so dash size stays constant regardless of stretch.

uniform vec4 dash_color : source_color = vec4(1.0, 1.0, 1.0, 0.8);
uniform float dash_px : hint_range(1.0, 32.0) = 5.0;
uniform float gap_px : hint_range(1.0, 32.0) = 5.0;
uniform float total_width_px = 540.0;

void fragment() {
    float x = UV.x * total_width_px;
    float cycle = max(dash_px + gap_px, 0.001);
    float pos = mod(x, cycle);
    float on = step(pos, dash_px);
    COLOR = vec4(dash_color.rgb, dash_color.a * on);
}
