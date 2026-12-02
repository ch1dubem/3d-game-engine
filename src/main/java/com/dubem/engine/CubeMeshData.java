package com.dubem.engine;

final class CubeMeshData {
    private static final float[] SOURCE_POSITIONS = {
            -0.5f,  0.5f,  0.5f,
            -0.5f, -0.5f,  0.5f,
             0.5f, -0.5f,  0.5f,
             0.5f,  0.5f,  0.5f,
            -0.5f,  0.5f, -0.5f,
             0.5f,  0.5f, -0.5f,
            -0.5f, -0.5f, -0.5f,
             0.5f, -0.5f, -0.5f
    };
    private static final int[][] FACE_VERTICES = {
            {0, 1, 2, 3},
            {4, 0, 3, 5},
            {3, 2, 7, 5},
            {6, 1, 0, 4},
            {2, 1, 6, 7},
            {7, 6, 4, 5}
    };
    private static final int[][] FACE_INDICES = {
            {0, 1, 3, 3, 1, 2},
            {0, 1, 2, 3, 0, 2},
            {0, 1, 2, 3, 0, 2},
            {0, 1, 2, 0, 2, 3},
            {0, 1, 2, 0, 2, 3},
            {0, 1, 2, 0, 2, 3}
    };
    private static final float[] POSITIONS = buildPositions();
    private static final float[] TEXTURE_COORDINATES = buildTextureCoordinates();
    private static final int[] INDICES = buildIndices();

    private CubeMeshData() {
    }

    static float[] positions() {
        return POSITIONS.clone();
    }

    static float[] textureCoordinates() {
        return TEXTURE_COORDINATES.clone();
    }

    static int[] indices() {
        return INDICES.clone();
    }

    private static float[] buildPositions() {
        float[] values = new float[FACE_VERTICES.length * 4 * 3];
        int cursor = 0;
        for (int[] face : FACE_VERTICES) {
            for (int vertex : face) {
                System.arraycopy(SOURCE_POSITIONS, vertex * 3, values, cursor, 3);
                cursor += 3;
            }
        }
        return values;
    }

    private static float[] buildTextureCoordinates() {
        float[] oneFace = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
        float[] values = new float[FACE_VERTICES.length * oneFace.length];
        for (int face = 0; face < FACE_VERTICES.length; face++) {
            System.arraycopy(oneFace, 0, values, face * oneFace.length, oneFace.length);
        }
        return values;
    }

    private static int[] buildIndices() {
        int[] values = new int[FACE_VERTICES.length * 6];
        int cursor = 0;
        for (int face = 0; face < FACE_VERTICES.length; face++) {
            int base = face * 4;
            for (int index : FACE_INDICES[face]) {
                values[cursor++] = base + index;
            }
        }
        return values;
    }
}
