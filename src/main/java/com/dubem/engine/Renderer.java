package com.dubem.engine;

import org.joml.Matrix4f;

import static org.lwjgl.opengl.GL11.glViewport;

final class Renderer {
    private static final float FOV = (float) Math.toRadians(60.0f);
    private static final float Z_NEAR = 0.01f;
    private static final float Z_FAR = 1000.0f;

    private final Transformation transformation = new Transformation();
    private ShaderProgram shaderProgram;
    private Mesh mesh;
    private Texture texture;
    private GameItem gameItem;

    void init() throws Exception {
        shaderProgram = new ShaderProgram();
        shaderProgram.createVertexShader(Utils.loadResource("/vertex.vert"));
        shaderProgram.createFragmentShader(Utils.loadResource("/fragment.frag"));
        shaderProgram.link();
        shaderProgram.createUniform("projectionMatrix");
        shaderProgram.createUniform("worldMatrix");
        shaderProgram.createUniform("textureSampler");

        texture = Texture.load("/checkerboard.png");
        mesh = new Mesh(CubeMeshData.positions(), CubeMeshData.textureCoordinates(),
                CubeMeshData.indices(), texture);
        gameItem = new GameItem(mesh);
        gameItem.setPosition(0.0f, 0.0f, -2.5f);
        gameItem.setScale(0.75f);
    }

    GameItem getGameItem() {
        return gameItem;
    }

    void render(Window window) {
        if (window.isResized()) {
            glViewport(0, 0, window.getWidth(), window.getHeight());
            window.setResized(false);
        }
        window.clear();
        if (window.getWidth() <= 0 || window.getHeight() <= 0) {
            return;
        }

        shaderProgram.bind();
        shaderProgram.setUniform("textureSampler", 0);
        Matrix4f projection = transformation.getProjectionMatrix(
                FOV, window.getWidth(), window.getHeight(), Z_NEAR, Z_FAR);
        shaderProgram.setUniform("projectionMatrix", projection);

        Matrix4f world = transformation.getWorldMatrix(
                gameItem.getPosition(), gameItem.getRotation(), gameItem.getScale());
        shaderProgram.setUniform("worldMatrix", world);
        gameItem.getMesh().render();
        shaderProgram.unbind();
    }

    void cleanup() {
        if (mesh != null) {
            mesh.cleanup();
        }
        if (texture != null) {
            texture.cleanup();
        }
        if (shaderProgram != null) {
            shaderProgram.cleanup();
        }
    }
}
