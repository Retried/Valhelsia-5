#version 150

uniform sampler2D DiffuseSampler;
uniform float Strength;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec3 color = texture(DiffuseSampler, texCoord).rgb;
    float brightness = dot(color, vec3(0.2126, 0.7152, 0.0722));
    float saturation = max(color.r, max(color.g, color.b)) - min(color.r, min(color.g, color.b));

    // Pale colors get the full boost, saturated ones almost none, so strong textures keep their detail.
    float boost = 1.0 + Strength * (1.0 - saturation);
    fragColor = vec4(clamp(mix(vec3(brightness), color, boost), 0.0, 1.0), 1.0);
}
