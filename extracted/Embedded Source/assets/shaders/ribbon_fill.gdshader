shader_type canvas_item;

// Vertical 3-stop gradient + 2px inner top highlight + 3px inner bottom shadow
// + 1px top/bottom borders. Tuned to match the satin-ribbon look in the
// supporter banner spec — all stops are exposed as uniforms so the colors are
// editor-tweakable from the ribbon ColorRect's material.

uniform vec4 color_top : source_color = vec4(1.0, 0.910, 0.945, 1.0);     // #ffe8f1
uniform vec4 color_mid : source_color = vec4(0.976, 0.725, 0.816, 1.0);   // #f9b9d0
uniform vec4 color_bottom : source_color = vec4(0.784, 0.282, 0.482, 1.0); // #c8487b
uniform float mid_stop : hint_range(0.0, 1.0) = 0.20;

uniform vec4 inner_highlight : source_color = vec4(1.0, 1.0, 1.0, 0.5);
uniform float inner_highlight_px : hint_range(0.0, 16.0) = 2.0;

uniform vec4 inner_shadow : source_color = vec4(0.392, 0.078, 0.196, 0.5);
uniform float inner_shadow_px : hint_range(0.0, 16.0) = 3.0;

uniform vec4 border_top : source_color = vec4(1.0, 1.0, 1.0, 0.6);
uniform vec4 border_bottom : source_color = vec4(0.314, 0.039, 0.137, 0.6);

uniform float ribbon_height_px : hint_range(8.0, 256.0) = 44.0;

void fragment() {
    float y = clamp(UV.y, 0.0, 1.0);
    float py = y * ribbon_height_px;
    float pby = (1.0 - y) * ribbon_height_px;

    // 3-stop gradient (top → mid at mid_stop → bottom)
    vec3 base;
    if (y < mid_stop) {
        base = mix(color_top.rgb, color_mid.rgb, y / max(mid_stop, 0.001));
    } else {
        base = mix(color_mid.rgb, color_bottom.rgb, (y - mid_stop) / max(1.0 - mid_stop, 0.001));
    }

    // Inner top highlight band
    float top_band = 1.0 - smoothstep(0.0, inner_highlight_px, py);
    base = mix(base, inner_highlight.rgb, inner_highlight.a * top_band);

    // Inner bottom shadow band
    float bot_band = 1.0 - smoothstep(0.0, inner_shadow_px, pby);
    base = mix(base, inner_shadow.rgb, inner_shadow.a * bot_band);

    // 1px borders (sharp via step)
    float top_border = step(py, 1.0);
    base = mix(base, border_top.rgb, border_top.a * top_border);
    float bot_border = step(pby, 1.0);
    base = mix(base, border_bottom.rgb, border_bottom.a * bot_border);

    COLOR = vec4(base, 1.0);
}
