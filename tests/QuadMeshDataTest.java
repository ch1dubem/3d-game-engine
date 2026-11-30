package com.dubem.engine;

public final class QuadMeshDataTest {
    private static int checks;

    private QuadMeshDataTest() {
    }

    public static void main(String[] args) {
        float[] positions = QuadMeshData.positions();
        float[] colors = QuadMeshData.colors();
        int[] indices = QuadMeshData.indices();
        equal(12, positions.length);
        equal(12, colors.length);
        equal(6, indices.length);
        for (int index : indices) {
            checks++;
            if (index < 0 || index >= positions.length / 3) {
                throw new AssertionError("Quad index is outside the vertex array");
            }
        }
        for (float color : colors) {
            checks++;
            if (!Float.isFinite(color) || color < 0.0f || color > 1.0f) {
                throw new AssertionError("Color component is outside the range 0 to 1");
            }
        }
        positions[0] = 99.0f;
        colors[0] = 99.0f;
        indices[0] = 99;
        checks += 3;
        if (QuadMeshData.positions()[0] == 99.0f
                || QuadMeshData.colors()[0] == 99.0f
                || QuadMeshData.indices()[0] == 99) {
            throw new AssertionError("Mesh data must not expose its backing arrays");
        }
        System.out.println("Quad mesh checks passed: " + checks);
    }

    private static void equal(int expected, int actual) {
        checks++;
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
