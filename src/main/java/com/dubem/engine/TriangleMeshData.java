package com.dubem.engine;

/** Position data for the first triangle rendered by the engine. */
public final class TriangleMeshData {
    private static final float[] POSITIONS = {
            0.0f, 0.5f, 0.0f,
            -0.5f, -0.5f, 0.0f,
            0.5f, -0.5f, 0.0f
    };

    private TriangleMeshData() {
    }

    public static float[] positions() {
        return POSITIONS.clone();
    }

    public static int vertexCount() {
        return POSITIONS.length / 3;
    }
}
