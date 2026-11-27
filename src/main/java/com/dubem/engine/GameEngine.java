package com.dubem.engine;

final class GameEngine implements Runnable {
    private static final double UPDATE_HZ = 30.0;
    private static final double FRAME_HZ = 50.0;
    private final Window window;
    private final IGameLogic gameLogic;
    private final Timer timer;

    GameEngine(String windowTitle, int width, int height, boolean vSync, IGameLogic gameLogic) {
        window = new Window(windowTitle, width, height, vSync);
        this.gameLogic = gameLogic;
        timer = new Timer();
    }

    @Override
    public void run() {
        try {
            init();
            gameLoop();
        } catch (Exception exception) {
            exception.printStackTrace();
        } finally {
            gameLogic.cleanup();
            window.cleanup();
        }
    }

    private void init() throws Exception {
        window.init();
        gameLogic.init();
        timer.init();
    }

    private void gameLoop() {
        double updateSeconds = 1.0 / UPDATE_HZ;
        double frameSeconds = 1.0 / FRAME_HZ;
        FixedStepClock fixedStepClock = new FixedStepClock(updateSeconds);

        while (!window.windowShouldClose()) {
            double loopStartTime = timer.getTime();
            timer.update();
            gameLogic.input(window);
            int updatesDue = fixedStepClock.addElapsed(timer.getElapsedTime());
            for (int step = 0; step < updatesDue; step++) {
                gameLogic.update((float) updateSeconds);
            }
            gameLogic.render(window);
            window.update();
            sync(loopStartTime, frameSeconds);
        }
    }

    private void sync(double loopStartTime, double frameSeconds) {
        double endTime = loopStartTime + frameSeconds;
        while (timer.getTime() < endTime) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
