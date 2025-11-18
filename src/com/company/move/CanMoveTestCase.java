package com.company.move;

import com.company.helper.TestCase;
import com.company.structure.Direction;
import com.company.structure.GameState;
import com.company.structure.Point;

public class CanMoveTestCase extends TestCase {
    Point point;
    Direction direction;
    boolean expected;

    public CanMoveTestCase(String title, GameState gameState, Point point, Direction direction, boolean expected) {
        super(title, gameState);
        this.point = point;
        this.direction = direction;
        this.expected = expected;
    }

    @Override
    public boolean run() throws Exception {
        boolean result = gameState.canMove(point, direction);
        boolean passed = result == expected;
        
        System.out.println(title);
        System.out.println(gameState);
        System.out.println("  Point: " + point + ", Direction: " + direction);
        System.out.println("  Result: " + result + ", Expected: " + expected + ", " + (passed ? "✓ PASS" : "✗ FAIL"));
        System.out.println();

        if (result) {
            GameState newState = gameState.move(point, direction);
            System.out.println("Lets move:");
            System.out.println("New State = :");
            System.out.println(newState);
        }
        
        return passed;
    }
}

