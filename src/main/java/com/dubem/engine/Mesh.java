package com.dubem.engine;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

import org.lwjgl.system.MemoryUtil;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL15.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.opengl.GL30.*;

final class Mesh {
    private final int vaoId;
    private final List<Integer> vboIds = new ArrayList<>();
    private final int indexCount;
    private final Texture texture;

    Mesh(float[] positions, float[] textureCoordinates, int[] indices, Texture texture) {
        if (positions.length % 3 != 0 || textureCoordinates.length % 2 != 0
                || positions.length / 3 != textureCoordinates.length / 2) {
            throw new IllegalArgumentException("Each vertex needs a position and texture coordinate");
        }
        for (int index : indices) {
            if (index < 0 || index >= positions.length / 3) {
                throw new IllegalArgumentException("Index out of range: " + index);
            }
        }
        this.texture = texture;
        indexCount = indices.length;
        vaoId = glGenVertexArrays();
        glBindVertexArray(vaoId);
        storeDataInAttributeList(0, 3, positions);
        storeDataInAttributeList(1, 2, textureCoordinates);
        storeIndices(indices);
        glBindVertexArray(0);
    }

    private void storeDataInAttributeList(int attribute, int size, float[] data) {
        FloatBuffer buffer = null;
        try {
            buffer = MemoryUtil.memAllocFloat(data.length);
            buffer.put(data).flip();
            int vboId = glGenBuffers();
            vboIds.add(vboId);
            glBindBuffer(GL_ARRAY_BUFFER, vboId);
            glBufferData(GL_ARRAY_BUFFER, buffer, GL_STATIC_DRAW);
            glEnableVertexAttribArray(attribute);
            glVertexAttribPointer(attribute, size, GL_FLOAT, false, 0, 0);
            glBindBuffer(GL_ARRAY_BUFFER, 0);
        } finally {
            if (buffer != null) {
                MemoryUtil.memFree(buffer);
            }
        }
    }

    private void storeIndices(int[] indices) {
        IntBuffer buffer = null;
        try {
            buffer = MemoryUtil.memAllocInt(indices.length);
            buffer.put(indices).flip();
            int vboId = glGenBuffers();
            vboIds.add(vboId);
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, vboId);
            glBufferData(GL_ELEMENT_ARRAY_BUFFER, buffer, GL_STATIC_DRAW);
        } finally {
            if (buffer != null) {
                MemoryUtil.memFree(buffer);
            }
        }
    }

    void render() {
        glBindVertexArray(vaoId);
        glEnableVertexAttribArray(0);
        glEnableVertexAttribArray(1);
        texture.bind();
        glDrawElements(GL_TRIANGLES, indexCount, GL_UNSIGNED_INT, 0);
        glBindTexture(GL_TEXTURE_2D, 0);
        glDisableVertexAttribArray(1);
        glDisableVertexAttribArray(0);
        glBindVertexArray(0);
    }

    void cleanup() {
        glBindVertexArray(vaoId);
        glDisableVertexAttribArray(1);
        glDisableVertexAttribArray(0);
        for (int vboId : vboIds) {
            glBindBuffer(GL_ARRAY_BUFFER, 0);
            glDeleteBuffers(vboId);
        }
        glBindVertexArray(0);
        glDeleteVertexArrays(vaoId);
    }

    int getIndexCount() {
        return indexCount;
    }
}
