package com.company.helper;

import com.company.structure.GameState;

public abstract class TestCase {
    public String title;
    public GameState gameState;

    public TestCase(String title, GameState gameState) {
        this.title = title;
        this.gameState = gameState;
    }

    public abstract boolean run() throws Exception;
}

