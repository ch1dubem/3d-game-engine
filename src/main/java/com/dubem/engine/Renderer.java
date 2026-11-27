package com.dubem.engine;

import static org.lwjgl.opengl.GL11.glViewport;

final class Renderer {
    void init() {
    }

    void clear(Window window) {
        if (window.isResized()) {
            glViewport(0, 0, window.getWidth(), window.getHeight());
            window.setResized(false);
        }
        window.clear();
    }
}
