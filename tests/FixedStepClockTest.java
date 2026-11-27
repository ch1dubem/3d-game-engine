package com.dubem.engine;

public final class FixedStepClockTest {
    private static int checks;

    private FixedStepClockTest() {
    }

    public static void main(String[] args) {
        reportsNoUpdateBeforeOneInterval();
        keepsPartialTimeUntilNextInterval();
        reportsSeveralUpdatesAfterLongFrame();
        rejectsInvalidDurations();
        System.out.println("Fixed-step clock checks passed: " + checks);
    }

    private static void reportsNoUpdateBeforeOneInterval() {
        FixedStepClock clock = new FixedStepClock(0.1);
        equal(0, clock.addElapsed(0.05));
        closeTo(0.05, clock.getRemainderSeconds());
    }

    private static void keepsPartialTimeUntilNextInterval() {
        FixedStepClock clock = new FixedStepClock(0.1);
        equal(0, clock.addElapsed(0.05));
        equal(1, clock.addElapsed(0.05));
        closeTo(0.0, clock.getRemainderSeconds());
    }

    private static void reportsSeveralUpdatesAfterLongFrame() {
        FixedStepClock clock = new FixedStepClock(0.1);
        equal(3, clock.addElapsed(0.35));
        closeTo(0.05, clock.getRemainderSeconds());
    }

    private static void rejectsInvalidDurations() {
        throwsIllegalArgument(() -> new FixedStepClock(0.0));
        throwsIllegalArgument(() -> new FixedStepClock(Double.NaN));
        FixedStepClock clock = new FixedStepClock(0.1);
        throwsIllegalArgument(() -> clock.addElapsed(-0.1));
        throwsIllegalArgument(() -> clock.addElapsed(Double.POSITIVE_INFINITY));
    }

    private static void throwsIllegalArgument(Runnable action) {
        checks++;
        try {
            action.run();
            throw new AssertionError("Expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Expected invalid input.
        }
    }

    private static void equal(int expected, int actual) {
        checks++;
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }

    private static void closeTo(double expected, double actual) {
        checks++;
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}
