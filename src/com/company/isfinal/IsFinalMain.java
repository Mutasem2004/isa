package com.company.isfinal;

import com.company.structure.BoardItem;
import com.company.structure.GameState;
import com.company.structure.Point;
import com.company.structure.StartEnd;

public class IsFinalMain {
    public static void main(String[] args) {
        System.out.println("Testing isFinal function...\n");
        
        IsFinalTestCase[] testCases = {
            // Test Case 1: All rabbits in holes -> should return true
            new IsFinalTestCase(
                "Test Case 1: All rabbits in holes",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0)}
                ),
                true
            ),
            
            // Test Case 2: Rabbit not in hole -> should return false
            new IsFinalTestCase(
                "Test Case 2: Rabbit not in hole",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(2, 2)}
                ),
                false
            ),
            
            // Test Case 3: Multiple rabbits, all in holes -> should return true
            new IsFinalTestCase(
                "Test Case 3: Multiple rabbits, all in holes",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, BoardItem.Rabbit},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0), new Point(2, 0)}
                ),
                true
            ),
            
            // Test Case 4: Multiple rabbits, one not in hole -> should return false
            new IsFinalTestCase(
                "Test Case 4: Multiple rabbits, one not in hole",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, BoardItem.Rabbit},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0)}
                ),
                false
            ),
            
            // Test Case 5: No rabbits -> should return true
            new IsFinalTestCase(
                "Test Case 5: No rabbits",
                new GameState(
                    new BoardItem[][]{
                        {null, null, null},
                        {null, BoardItem.Fox, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0)}
                ),
                true
            ),
            
            // Test Case 6: Rabbit and Fox, rabbit in hole -> should return true
            new IsFinalTestCase(
                "Test Case 6: Rabbit and Fox, rabbit in hole",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, BoardItem.Fox, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(0, 0)}
                ),
                true
            ),
            
            // Test Case 7: Rabbit in wrong hole -> should return false
            new IsFinalTestCase(
                "Test Case 7: Rabbit in wrong hole",
                new GameState(
                    new BoardItem[][]{
                        {BoardItem.Rabbit, null, null},
                        {null, null, null},
                        {null, null, null}
                    },
                    new StartEnd[0],
                    new Point[]{new Point(1, 1)}
                ),
                false
            )
        };
        
        int passed = 0;
        for (IsFinalTestCase testCase : testCases) {
            try {
                if (testCase.run()) {
                    passed++;
                }
            } catch (Exception e) {
                System.out.println("  Exception: " + e.getMessage());
                System.out.println();
            }
        }
        
        System.out.println("Summary: " + passed + "/" + testCases.length + " tests passed");
    }
}

