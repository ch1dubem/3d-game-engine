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
        contains(vertex, "gl_Position = vec4(position, 1.0)");
        contains(fragment, "#version 330");
        contains(fragment, "out vec4 fragColor");
        contains(fragment, "fragColor = vec4(0.0, 0.5, 0.5, 1.0)");
        System.out.println("Shader resource checks passed: " + checks);
    }

    private static void contains(String source, String expected) {
        checks++;
        if (!source.contains(expected)) {
            throw new AssertionError("Shader source is missing: " + expected);
        }
    }
}
