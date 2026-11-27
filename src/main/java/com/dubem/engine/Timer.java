package com.dubem.engine;

final class Timer {
    private double lastTime;
    private double elapsedTime;

    void init() {
        lastTime = getTime();
    }

    void update() {
        double currentTime = getTime();
        elapsedTime = currentTime - lastTime;
        lastTime = currentTime;
    }

    double getElapsedTime() {
        return elapsedTime;
    }

    double getTime() {
        return System.nanoTime() / 1_000_000_000.0;
    }
}
