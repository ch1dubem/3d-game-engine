package com.dubem.engine;

import java.nio.FloatBuffer;

import org.lwjgl.system.MemoryUtil;

import static org.lwjgl.opengl.GL11.GL_TRIANGLES;
import static org.lwjgl.opengl.GL11.GL_FLOAT;
import static org.lwjgl.opengl.GL11.glDrawArrays;
import static org.lwjgl.opengl.GL11.glViewport;
import static org.lwjgl.opengl.GL15.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.opengl.GL30.*;

final class Renderer {
    private ShaderProgram shaderProgram;
    private int vaoId;
    private int vboId;

    void init() throws Exception {
        shaderProgram = new ShaderProgram();
        shaderProgram.createVertexShader(Utils.loadResource("/vertex.vert"));
        shaderProgram.createFragmentShader(Utils.loadResource("/fragment.frag"));
        shaderProgram.link();

        float[] positions = TriangleMeshData.positions();
        FloatBuffer vertices = null;
        try {
            vertices = MemoryUtil.memAllocFloat(positions.length);
            vertices.put(positions).flip();

            vaoId = glGenVertexArrays();
            glBindVertexArray(vaoId);
            vboId = glGenBuffers();
            glBindBuffer(GL_ARRAY_BUFFER, vboId);
            glBufferData(GL_ARRAY_BUFFER, vertices, GL_STATIC_DRAW);
            glEnableVertexAttribArray(0);
            glVertexAttribPointer(0, 3, GL_FLOAT, false, 0, 0);
            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glBindVertexArray(0);
        } finally {
            if (vertices != null) {
                MemoryUtil.memFree(vertices);
            }
        }
    }

    void render(Window window) {
        if (window.isResized()) {
            glViewport(0, 0, window.getWidth(), window.getHeight());
            window.setResized(false);
        }
        window.clear();
        shaderProgram.bind();
        glBindVertexArray(vaoId);
        glDrawArrays(GL_TRIANGLES, 0, TriangleMeshData.vertexCount());
        glBindVertexArray(0);
        shaderProgram.unbind();
    }

    void cleanup() {
        if (shaderProgram != null) {
            shaderProgram.cleanup();
        }
        if (vaoId != 0) {
            glBindVertexArray(vaoId);
            glDisableVertexAttribArray(0);
            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glDeleteBuffers(vboId);
            glBindVertexArray(0);
            glDeleteVertexArrays(vaoId);
        }
    }
}
