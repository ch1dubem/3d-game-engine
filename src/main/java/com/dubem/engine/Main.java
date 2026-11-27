package com.dubem.engine;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        IGameLogic gameLogic = new DummyGame();
        GameEngine gameEngine = new GameEngine("3D Game Engine", 800, 600, true, gameLogic);
        gameEngine.run();
    }
}
