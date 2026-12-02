package com.dubem.engine;

public final class ShaderResourceTest {
    private static int checks;

    private ShaderResourceTest() {
    }

    public static void main(String[] args) throws Exception {
        String vertex = Utils.loadResource("/vertex.vert");
        String fragment = Utils.loadResource("/fragment.frag");
        contains(vertex, "#version 330");
        contains(vertex, "layout (location = 0) in vec3 position");
        contains(vertex, "layout (location = 1) in vec2 texCoord");
        contains(vertex, "out vec2 outTexCoord");
        contains(vertex, "uniform mat4 projectionMatrix");
        contains(vertex, "uniform mat4 worldMatrix");
        contains(vertex, "gl_Position = projectionMatrix * worldMatrix * vec4(position, 1.0)");
        contains(vertex, "outTexCoord = texCoord");
        contains(fragment, "#version 330");
        contains(fragment, "in vec2 outTexCoord");
        contains(fragment, "uniform sampler2D textureSampler");
        contains(fragment, "out vec4 fragColor");
        contains(fragment, "fragColor = texture(textureSampler, outTexCoord)");
        System.out.println("Shader resource checks passed: " + checks);
    }

    private static void contains(String source, String expected) {
        checks++;
        if (!source.contains(expected)) {
            throw new AssertionError("Shader source is missing: " + expected);
        }
    }
}
