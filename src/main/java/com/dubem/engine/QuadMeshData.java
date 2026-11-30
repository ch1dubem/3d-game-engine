package com.dubem.engine;

/** Position, color, and index data for a two-triangle quad. */
public final class QuadMeshData {
    private static final float[] POSITIONS = {
            -0.5f, 0.5f, 0.0f,
            -0.5f, -0.5f, 0.0f,
            0.5f, -0.5f, 0.0f,
            0.5f, 0.5f, 0.0f
    };
    private static final float[] COLORS = {
            0.5f, 0.0f, 0.0f,
            0.0f, 0.5f, 0.0f,
            0.0f, 0.0f, 0.5f,
            0.0f, 0.5f, 0.5f
    };
    private static final int[] INDICES = {0, 1, 3, 3, 1, 2};

    private QuadMeshData() {
    }

    public static float[] positions() {
        return POSITIONS.clone();
    }

    public static float[] colors() {
        return COLORS.clone();
    }

    public static int[] indices() {
        return INDICES.clone();
    }
}
