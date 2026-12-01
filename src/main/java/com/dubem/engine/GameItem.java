package com.dubem.engine;

import org.joml.Vector3f;

final class GameItem {
    private final Mesh mesh;
    private final Vector3f position = new Vector3f();
    private final Vector3f rotation = new Vector3f();
    private float scale = 1.0f;

    GameItem(Mesh mesh) {
        this.mesh = mesh;
    }

    Mesh getMesh() {
        return mesh;
    }

    Vector3f getPosition() {
        return position;
    }

    void setPosition(float x, float y, float z) {
        position.set(x, y, z);
    }

    Vector3f getRotation() {
        return rotation;
    }

    void setRotation(float x, float y, float z) {
        rotation.set(x, y, z);
    }

    float getScale() {
        return scale;
    }

    void setScale(float scale) {
        if (!Float.isFinite(scale) || scale <= 0.0f) {
            throw new IllegalArgumentException("Scale must be a positive finite value");
        }
        this.scale = scale;
    }
}
