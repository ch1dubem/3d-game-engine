package com.dubem.engine;

public final class TextureImageDataTest {
    private static int checks;

    private TextureImageDataTest() {
    }

    public static void main(String[] args) throws Exception {
        TextureImageData image = TextureImageData.load("/checkerboard.png");
        equal(16, image.width());
        equal(16, image.height());
        byte[] pixels = image.rgba();
        equal(16 * 16 * 4, pixels.length);
        color(pixels, 0, 46, 160, 160, 255);
        color(pixels, 4, 245, 222, 179, 255);
        pixels[0] = 0;
        checks++;
        if (image.rgba()[0] == 0) {
            throw new AssertionError("Texture image data must return a copy");
        }
        System.out.println("Texture image checks passed: " + checks);
    }

    private static void color(byte[] pixels, int x, int red, int green, int blue, int alpha) {
        int offset = x * 4;
        equal(red, pixels[offset] & 0xff);
        equal(green, pixels[offset + 1] & 0xff);
        equal(blue, pixels[offset + 2] & 0xff);
        equal(alpha, pixels[offset + 3] & 0xff);
    }

    private static void equal(int expected, int actual) {
        checks++;
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
