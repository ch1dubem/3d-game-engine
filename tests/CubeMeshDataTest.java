package com.dubem.engine;

public final class CubeMeshDataTest {
    private static int checks;

    private CubeMeshDataTest() {
    }

    public static void main(String[] args) {
        float[] positions = CubeMeshData.positions();
        float[] coordinates = CubeMeshData.textureCoordinates();
        int[] indices = CubeMeshData.indices();
        equal(72, positions.length);
        equal(48, coordinates.length);
        equal(36, indices.length);
        for (int index : indices) {
            checks++;
            if (index < 0 || index >= positions.length / 3) {
                throw new AssertionError("Cube index is outside the vertex array");
            }
        }
        for (int triangle = 0; triangle < indices.length; triangle += 3) {
            checkOutwardWinding(positions, indices, triangle);
        }
        for (float coordinate : coordinates) {
            checks++;
            if (!Float.isFinite(coordinate) || coordinate < 0.0f || coordinate > 1.0f) {
                throw new AssertionError("Texture coordinate is outside the range 0 to 1");
            }
        }
        positions[0] = 99.0f;
        coordinates[0] = 99.0f;
        indices[0] = 99;
        checks += 3;
        if (CubeMeshData.positions()[0] == 99.0f
                || CubeMeshData.textureCoordinates()[0] == 99.0f
                || CubeMeshData.indices()[0] == 99) {
            throw new AssertionError("Cube data must not expose its backing arrays");
        }
        System.out.println("Cube mesh checks passed: " + checks);
    }

    private static void checkOutwardWinding(float[] positions, int[] indices, int triangle) {
        float[] a = point(positions, indices[triangle]);
        float[] b = point(positions, indices[triangle + 1]);
        float[] c = point(positions, indices[triangle + 2]);
        float ux = b[0] - a[0];
        float uy = b[1] - a[1];
        float uz = b[2] - a[2];
        float vx = c[0] - a[0];
        float vy = c[1] - a[1];
        float vz = c[2] - a[2];
        float nx = uy * vz - uz * vy;
        float ny = uz * vx - ux * vz;
        float nz = ux * vy - uy * vx;
        float centerX = (a[0] + b[0] + c[0]) / 3.0f;
        float centerY = (a[1] + b[1] + c[1]) / 3.0f;
        float centerZ = (a[2] + b[2] + c[2]) / 3.0f;
        checks++;
        if (nx * centerX + ny * centerY + nz * centerZ <= 0.0f) {
            throw new AssertionError("Cube triangle does not face outward");
        }
    }

    private static float[] point(float[] positions, int index) {
        int offset = index * 3;
        return new float[] {positions[offset], positions[offset + 1], positions[offset + 2]};
    }

    private static void equal(int expected, int actual) {
        checks++;
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
