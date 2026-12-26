shader_type canvas_item;

// Rounds off the corners of a plain TextureRect so square artwork (the What's
// New banner, the scene-select strip thumbnail) can sit inside a rounded frame
// without poking out at the edges.
// rect_size must match the node's size in pixels; radius is in those same
// pixels, so both stay editable from the inspector.
//
// The mask is built from the local vertex position, not from UV. UV spans the
// drawn texture REGION, so anything that draws a sub-rect -- an AtlasTexture,
// or a KEEP_ASPECT_COVERED stretch -- maps the mask into the wrong space and
// the corners never get cut.

uniform vec2 rect_size = vec2(508.0, 286.0);
uniform float radius : hint_range(0.0, 128.0) = 10.0;

varying vec2 local_pos;

void vertex() {
	local_pos = VERTEX;
}

void fragment() {
	vec2 half_size = rect_size * 0.5;
	vec2 d = abs(local_pos - half_size) - half_size + radius;
	float dist = length(max(d, vec2(0.0))) + min(max(d.x, d.y), 0.0) - radius;
	COLOR.a *= 1.0 - smoothstep(-0.75, 0.75, dist);
}
