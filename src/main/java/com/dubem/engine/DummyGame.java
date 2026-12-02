package com.dubem.engine;

import static org.lwjgl.glfw.GLFW.GLFW_KEY_DOWN;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_UP;

final class DummyGame implements IGameLogic {
    private static final float ROTATION_SPEED = 30.0f;

    private final Renderer renderer = new Renderer();
    private GameItem gameItem;
    private int horizontalDirection;
    private int verticalDirection;
    private float color;

    @Override
    public void init() throws Exception {
        renderer.init();
        gameItem = renderer.getGameItem();
    }

    @Override
    public void input(Window window) {
        horizontalDirection = 0;
        verticalDirection = 0;
        if (window.isKeyPressed(GLFW_KEY_LEFT)) {
            horizontalDirection = -1;
        } else if (window.isKeyPressed(GLFW_KEY_RIGHT)) {
            horizontalDirection = 1;
        }
        if (window.isKeyPressed(GLFW_KEY_UP)) {
            verticalDirection = 1;
        } else if (window.isKeyPressed(GLFW_KEY_DOWN)) {
            verticalDirection = -1;
        }
    }

    @Override
    public void update(float interval) {
        float angle = (gameItem.getRotation().x + ROTATION_SPEED * interval) % 360.0f;
        gameItem.setRotation(angle, angle, angle);
        gameItem.getPosition().x += horizontalDirection * interval;
        gameItem.getPosition().y += verticalDirection * interval;
        color += verticalDirection * 0.01f;
        if (color > 1.0f) {
            color = 1.0f;
        } else if (color < 0.0f) {
            color = 0.0f;
        }
    }

    @Override
    public void render(Window window) {
        window.setClearColor(color, color, color, 1.0f);
        renderer.render(window);
    }

    @Override
    public void cleanup() {
        renderer.cleanup();
    }
}
