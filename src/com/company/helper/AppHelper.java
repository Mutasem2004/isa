package com.company.helper;

import com.company.structure.BoardItem;
import com.company.structure.Direction;
import com.company.structure.GameState;
import com.company.structure.Point;
import com.company.structure.StartEnd;

public interface AppHelper {

    static Point getNewPoint(Point point, Direction direction, int step) {
        int newX = point.x;
        int newY = point.y;

        switch (direction) {
            case Up:
                newY += step;
                break;
            case Down:
                newY -= step;
                break;
            case Left:
                newX -= step;
                break;
            case Right:
                newX += step;
                break;
        }

        return new Point(newX, newY);
    }

    static boolean isInRange(BoardItem[][] board, Point point) {
        if (board == null || point == null || board.length == 0) {
            return false;
        }
        
        if (point.y < 0 || point.y >= board.length ||
                point.x < 0 || point.x >= board[0].length) {
            return false;
        }
        
        return true;
    }

    static BoardItem getValue(BoardItem[][] board, Point point) {
        // Check bounds
        if (board == null || point == null) {
            return null;
        }
        
        if (point.y < 0 || point.y >= board.length) {
            return null;
        }
        
        if (point.x < 0 || point.x >= board[point.y].length) {
            return null;
        }
        
        return board[point.y][point.x];
    }

    static boolean setValue(BoardItem[][] board, Point point, BoardItem value) {
        // Check bounds
        if (board == null || point == null) {
            return false;
        }
        
        if (point.y < 0 || point.y >= board.length) {
            return false;
        }
        
        if (point.x < 0 || point.x >= board[point.y].length) {
            return false;
        }
        
        board[point.y][point.x] = value;
        return true;
    }

    static GameState deepCopy(GameState original) {
        if (original == null) {
            return null;
        }

        // copy the board
        BoardItem[][] boardCopy = null;
        if (original.board != null) {
            boardCopy = new BoardItem[original.board.length][];
            for (int i = 0; i < original.board.length; i++) {
                if (original.board[i] != null) {
                    boardCopy[i] = new BoardItem[original.board[i].length];
                    System.arraycopy(original.board[i], 0, boardCopy[i], 0, original.board[i].length);
                }
            }
        }

        // copy the startEnds
        StartEnd[] startEndsCopy = null;
        if (original.startEnds != null) {
            startEndsCopy = new StartEnd[original.startEnds.length];
            for (int i = 0; i < original.startEnds.length; i++) {
                if (original.startEnds[i] != null) {
                    Point startCopy = new Point(original.startEnds[i].start.x, original.startEnds[i].start.y);
                    Point endCopy = new Point(original.startEnds[i].end.x, original.startEnds[i].end.y);
                    startEndsCopy[i] = new StartEnd(startCopy, endCopy);
                }
            }
        }

        // copy the holes
        Point[] holesCopy = null;
        if (original.holes != null) {
            holesCopy = new Point[original.holes.length];
            for (int i = 0; i < original.holes.length; i++) {
                if (original.holes[i] != null) {
                    holesCopy[i] = new Point(original.holes[i].x, original.holes[i].y);
                }
            }
        }

        return new GameState(boardCopy, startEndsCopy, holesCopy);
    }
}
