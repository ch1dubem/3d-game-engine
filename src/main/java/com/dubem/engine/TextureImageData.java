package com.dubem.engine;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

final class TextureImageData {
    private final int width;
    private final int height;
    private final byte[] rgba;

    private TextureImageData(int width, int height, byte[] rgba) {
        this.width = width;
        this.height = height;
        this.rgba = rgba;
    }

    static TextureImageData load(String resourceName) throws IOException {
        BufferedImage image;
        try (InputStream input = TextureImageData.class.getResourceAsStream(resourceName)) {
            if (input == null) {
                throw new IOException("Texture resource not found: " + resourceName);
            }
            image = ImageIO.read(input);
        }
        if (image == null) {
            throw new IOException("Unsupported or invalid texture image: " + resourceName);
        }

        int width = image.getWidth();
        int height = image.getHeight();
        byte[] rgba = new byte[width * height * 4];
        int cursor = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = image.getRGB(x, y);
                rgba[cursor++] = (byte) (argb >>> 16);
                rgba[cursor++] = (byte) (argb >>> 8);
                rgba[cursor++] = (byte) argb;
                rgba[cursor++] = (byte) (argb >>> 24);
            }
        }
        return new TextureImageData(width, height, rgba);
    }

    int width() {
        return width;
    }

    int height() {
        return height;
    }

    byte[] rgba() {
        return rgba.clone();
    }
}
