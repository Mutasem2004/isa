package com.company.structure;

import com.company.helper.AppHelper;

import java.util.Arrays;

public class GameState {
    public BoardItem[][] board;
    public StartEnd[] startEnds;
    public Point[] holes;


    public GameState(BoardItem[][] board, StartEnd[] startEnds, Point[] holes) {
        this.board = board;
        this.startEnds = startEnds;
        this.holes = holes;
    }

    public boolean canMove(Point point, Direction direction) {

        // point is hole -> return false
        for (Point hole : holes) {
            if (hole.equals(point)) {
                return false;
            }
        }

        // board[point] == Mushroom -> return false
        if (AppHelper.getValue(board, point) == BoardItem.Mushroom) {
            return false;
        }


        Point oneStepPoint = AppHelper.getNewPoint(point, direction, 1);

        // oneStepsPont is out of rang -> return false
        if (!AppHelper.isInRange(board, oneStepPoint)) return false;

        // If board[point] is Fox: if board[newPoint] is null return true else return false
        if (AppHelper.getValue(board, point) == BoardItem.Fox) {
            return AppHelper.getValue(board, oneStepPoint) == null;
        }

        // it's a rabbit bro:
        Point twoStepsPoint = AppHelper.getNewPoint(point, direction, 2);

        // twoStepsPoint is out of range -> return false
        if (!AppHelper.isInRange(board, twoStepsPoint)) return false;

        // oneStepPoint is empty
        if (AppHelper.getValue(board, oneStepPoint) == null) return false;


        // twoStepsPoint is not empty -> return false
        if (AppHelper.getValue(board, twoStepsPoint) != null) return false;

        return true;
    }

    public GameState move(Point point, Direction direction) throws Exception {
        if (!canMove(point, direction))
            throw new Exception("Can not move the Point: " + point + " to " + direction.toString() + ".");



        GameState result = AppHelper.deepCopy(this);

        BoardItem currentPointValue = AppHelper.getValue(board, point);

        if (currentPointValue == BoardItem.Fox) {
            Point oneStepPoint = AppHelper.getNewPoint(point, direction, 1);
            AppHelper.setValue(result.board, oneStepPoint, BoardItem.Fox);
        } else if (currentPointValue == BoardItem.Rabbit) {
            // it's a rabbit bro:
            Point twoStepsPoint = AppHelper.getNewPoint(point, direction, 2);
            AppHelper.setValue(result.board, twoStepsPoint, BoardItem.Rabbit);
        }

        // remove the old value
        AppHelper.setValue(result.board, point, null);

        return result;
    }


    // if any rabbit is not in a hole, return false, else return true
    public boolean isFinal() {
        if (board == null || holes == null) {
            return false;
        }
        
        for (int i = 0; i < board.length; i++) {
            if (board[i] == null) continue;
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == BoardItem.Rabbit) {
                    Point rabbitPoint = new Point(j, i);
                    boolean isInHole = false;
                    for (Point hole : holes) {
                        if (hole != null && hole.equals(rabbitPoint)) {
                            isInHole = true;
                            break;
                        }
                    }
                    if (!isInHole) {
                        return false;
                    }
                }
            }
        }
        
        return true;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GameState other = (GameState) obj;

        return Arrays.deepEquals(board, other.board) &&
                Arrays.deepEquals(startEnds, other.startEnds) && Arrays.deepEquals(holes, other.holes);
    }

    @Override
    public int hashCode() {
        int result = Arrays.deepHashCode(board);
        result = result + Arrays.deepHashCode(startEnds);
        result = result + Arrays.deepHashCode(holes);
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("GameState {\n");

        // Board
        sb.append("  board:\n");
        for (int i = 0; i < board.length; i++) {
            sb.append("    [ ");
            for (int j = 0; j < board[i].length; j++) {
                String item = board[i][j] == null ? "." : board[i][j].toString();
                sb.append(String.format("%-8s", item));
            }
            sb.append(" ]\n");
        }

        // StartEnd pairs
        sb.append("  startEnds:\n");
        for (int i = 0; i < startEnds.length; i++) {
            sb.append("    ").append(i).append(": ").append(startEnds[i]).append("\n");
        }

        // Hole pairs
        sb.append("  holes:\n");
        for (int i = 0; i < holes.length; i++) {
            sb.append("    ").append(i).append(": ").append(holes[i]).append("\n");
        }

        sb.append("}");
        return sb.toString();
    }

}