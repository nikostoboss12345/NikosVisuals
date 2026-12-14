#version 150

uniform sampler2D InSampler;

layout(std140) uniform SaturationConfig {
    float Saturation;
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 c = texture(InSampler, texCoord);
    float l = dot(c.rgb, vec3(0.299, 0.587, 0.114));
    fragColor = vec4(mix(vec3(l), c.rgb, Saturation), 1.0);
}
