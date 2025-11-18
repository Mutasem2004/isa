package com.company.move;

import com.company.helper.TestCase;
import com.company.structure.*;

public class CanMoveMain {
    public static void main(String[] args) throws  Exception {
        System.out.println("Testing canMove function...\n");
        
        TestCase[] testCases = {
            // Test Case 1: Point is a hole -> should return false
            new CanMoveTestCase(
                "Test Case 1: Point is a hole",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0)}
                ),
                new Point(0, 0),
                Direction.Right,
                false
            ),
            
            // Test Case 2: Point has Mushroom -> should return false
            new CanMoveTestCase(
                "Test Case 2: Point has Mushroom",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Mushroom, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                false
            ),
            
            // Test Case 3: Move out of range -> should return false
            new CanMoveTestCase(
                "Test Case 3: Move out of range",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null},
                        {null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Up,
                false
            ),
            
            // Test Case 4: Fox can move to empty space -> should return true
            new CanMoveTestCase(
                "Test Case 4: Fox can move to empty space",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Fox, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                true
            ),
            
            // Test Case 5: Fox cannot move to occupied space -> should return false
            new CanMoveTestCase(
                "Test Case 5: Fox cannot move to occupied space",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Fox, BoardItem.Rabbit, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                false
            ),
            
            // Test Case 6: Rabbit can move (one step occupied, two steps empty) -> should return true
            new CanMoveTestCase(
                "Test Case 6: Rabbit can move (one step occupied, two steps empty)",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, BoardItem.Fox, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                true
            ),
            
            // Test Case 7: Rabbit cannot move (one step empty) -> should return false
            new CanMoveTestCase(
                "Test Case 7: Rabbit cannot move (one step empty)",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                false
            ),
            
            // Test Case 8: Rabbit cannot move (two steps out of range) -> should return false
            new CanMoveTestCase(
                "Test Case 8: Rabbit cannot move (two steps out of range)",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, BoardItem.Fox},
                        {null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                false
            ),
            
            // Test Case 9: Rabbit cannot move (two steps occupied) -> should return false
            new CanMoveTestCase(
                "Test Case 9: Rabbit cannot move (two steps occupied)",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, BoardItem.Fox, BoardItem.Mushroom},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[0]
                ),
                new Point(0, 0),
                Direction.Right,
                false
            )
        };
        
        int passed = 0;
        for (TestCase testCase : testCases) {
            if (testCase.run()) {
                passed++;
            }
        }
        
        System.out.println("Summary: " + passed + "/" + testCases.length + " tests passed");
    }
}
