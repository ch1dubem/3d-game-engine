package com.dubem.engine;

import static org.lwjgl.opengl.GL11.glViewport;

final class Renderer {
    private ShaderProgram shaderProgram;
    private Mesh mesh;

    void init() throws Exception {
        shaderProgram = new ShaderProgram();
        shaderProgram.createVertexShader(Utils.loadResource("/vertex.vert"));
        shaderProgram.createFragmentShader(Utils.loadResource("/fragment.frag"));
        shaderProgram.link();

        mesh = new Mesh(QuadMeshData.positions(), QuadMeshData.colors(), QuadMeshData.indices());
    }

    void render(Window window) {
        if (window.isResized()) {
            glViewport(0, 0, window.getWidth(), window.getHeight());
            window.setResized(false);
        }
        window.clear();
        shaderProgram.bind();
        mesh.render();
        shaderProgram.unbind();
    }

    void cleanup() {
        if (shaderProgram != null) {
            shaderProgram.cleanup();
        }
        if (mesh != null) {
            mesh.cleanup();
        }
    }
}
