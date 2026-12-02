package com.dubem.engine;

import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

final class Window {
    private final String title;
    private final boolean vSync;
    private int width;
    private int height;
    private boolean resized;
    private long handle;
    private float red;
    private float green;
    private float blue;
    private float alpha;
    private GLFWErrorCallback errorCallback;
    private GLFWFramebufferSizeCallback resizeCallback;

    Window(String title, int width, int height, boolean vSync) {
        this.title = title;
        this.width = width;
        this.height = height;
        this.vSync = vSync;
    }

    void init() throws Exception {
        errorCallback = GLFWErrorCallback.createPrint(System.err);
        errorCallback.set();
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        if (System.getProperty("os.name").toLowerCase().contains("mac")) {
            glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
            glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
            glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
            glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GL_TRUE);
        }

        handle = glfwCreateWindow(width, height, title, NULL, NULL);
        if (handle == NULL) {
            throw new IllegalStateException("Unable to create GLFW window");
        }
        resizeCallback = GLFWFramebufferSizeCallback.create((window, newWidth, newHeight) -> {
            width = newWidth;
            height = newHeight;
            resized = true;
        });
        glfwSetFramebufferSizeCallback(handle, resizeCallback);

        GLFWVidMode videoMode = glfwGetVideoMode(glfwGetPrimaryMonitor());
        if (videoMode != null) {
            glfwSetWindowPos(handle,
                    (videoMode.width() - width) / 2,
                    (videoMode.height() - height) / 2);
        }

        glfwMakeContextCurrent(handle);
        glfwSwapInterval(vSync ? 1 : 0);
        glfwShowWindow(handle);
        GL.createCapabilities();
        glEnable(GL_DEPTH_TEST);
    }

    void update() {
        glfwSwapBuffers(handle);
        glfwPollEvents();
    }

    boolean isKeyPressed(int keyCode) {
        return glfwGetKey(handle, keyCode) == GLFW_PRESS;
    }

    boolean windowShouldClose() {
        return glfwWindowShouldClose(handle);
    }

    void setClearColor(float red, float green, float blue, float alpha) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    void clear() {
        glClearColor(red, green, blue, alpha);
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    }

    boolean isResized() {
        return resized;
    }

    void setResized(boolean resized) {
        this.resized = resized;
    }

    int getWidth() {
        return width;
    }

    int getHeight() {
        return height;
    }

    void cleanup() {
        if (handle != NULL) {
            glfwFreeCallbacks(handle);
            glfwDestroyWindow(handle);
            handle = NULL;
        }
        glfwTerminate();
        if (errorCallback != null) {
            errorCallback.free();
        }
    }
}
