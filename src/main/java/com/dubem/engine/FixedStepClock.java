package com.dubem.engine;

/** Accumulates elapsed time and reports how many fixed updates are due. */
public final class FixedStepClock {
    private final double stepSeconds;
    private double accumulatedSeconds;

    public FixedStepClock(double stepSeconds) {
        if (!Double.isFinite(stepSeconds) || stepSeconds <= 0) {
            throw new IllegalArgumentException("stepSeconds must be finite and positive");
        }
        this.stepSeconds = stepSeconds;
    }

    public int addElapsed(double elapsedSeconds) {
        if (!Double.isFinite(elapsedSeconds) || elapsedSeconds < 0) {
            throw new IllegalArgumentException("elapsedSeconds must be finite and non-negative");
        }
        accumulatedSeconds += elapsedSeconds;
        int steps = 0;
        while (accumulatedSeconds >= stepSeconds) {
            accumulatedSeconds -= stepSeconds;
            steps++;
        }
        return steps;
    }

    public double getRemainderSeconds() {
        return accumulatedSeconds;
    }
}
