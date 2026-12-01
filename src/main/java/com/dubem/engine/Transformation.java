package com.dubem.engine;

import org.joml.Matrix4f;
import org.joml.Vector3f;

final class Transformation {
    private final Matrix4f projectionMatrix = new Matrix4f();
    private final Matrix4f worldMatrix = new Matrix4f();

    Matrix4f getProjectionMatrix(float fov, float width, float height, float zNear, float zFar) {
        if (width <= 0.0f || height <= 0.0f) {
            throw new IllegalArgumentException("Viewport dimensions must be positive");
        }
        float aspectRatio = width / height;
        return projectionMatrix.identity().perspective(fov, aspectRatio, zNear, zFar);
    }

    Matrix4f getWorldMatrix(Vector3f position, Vector3f rotation, float scale) {
        return worldMatrix.identity()
                .translate(position)
                .rotateX((float) Math.toRadians(rotation.x))
                .rotateY((float) Math.toRadians(rotation.y))
                .rotateZ((float) Math.toRadians(rotation.z))
                .scale(scale);
    }
}
