package com.company.isfinal;

import com.company.helper.TestCase;
import com.company.structure.BoardItem;
import com.company.structure.GameState;
import com.company.structure.Point;
import com.company.structure.StartEnd;

public class IsFinalTestCase extends TestCase {
    boolean expected;

    public IsFinalTestCase(String title, GameState gameState, boolean expected) {
        super(title, gameState);
        this.expected = expected;
    }

    @Override
    public boolean run() throws Exception {
        boolean result = gameState.isFinal();
        boolean passed = result == expected;
        
        System.out.println(title);
        System.out.println(gameState);
        System.out.println("  Result: " + result + ", Expected: " + expected + ", " + (passed ? "✓ PASS" : "✗ FAIL"));
        System.out.println();
        
        return passed;
    }
}

