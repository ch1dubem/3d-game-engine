package com.dubem.engine;

public final class TriangleDataTest {
    private static int checks;

    private TriangleDataTest() {
    }

    public static void main(String[] args) {
        float[] positions = TriangleMeshData.positions();
        equal(3, TriangleMeshData.vertexCount());
        equal(9, positions.length);
        for (float position : positions) {
            checks++;
            if (!Float.isFinite(position) || position < -1.0f || position > 1.0f) {
                throw new AssertionError("Triangle coordinate outside finite clip-space bounds");
            }
        }
        positions[0] = 99.0f;
        checks++;
        if (TriangleMeshData.positions()[0] == 99.0f) {
            throw new AssertionError("Position data must not expose its backing array");
        }
        System.out.println("Triangle data checks passed: " + checks);
    }

    private static void equal(int expected, int actual) {
        checks++;
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
