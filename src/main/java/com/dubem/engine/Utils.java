package com.dubem.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

final class Utils {
    private Utils() {
    }

    static String loadResource(String resourceName) throws IOException {
        try (InputStream input = Utils.class.getResourceAsStream(resourceName)) {
            if (input == null) {
                throw new IOException("Resource not found: " + resourceName);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
