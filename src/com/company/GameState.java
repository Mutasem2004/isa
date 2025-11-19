package com.company;

import java.util.Arrays;

public class GameState {
    BoardItem[][] board;
    StartEnd[] startEnds;

    public GameState(BoardItem[][] board, StartEnd[] startEnds) {
        this.board = board;
        this.startEnds = startEnds;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GameState other = (GameState) obj;

        return Arrays.deepEquals(board, other.board) &&
                Arrays.deepEquals(startEnds, other.startEnds);
    }

    @Override
    public int hashCode() {
        int result = Arrays.deepHashCode(board);
        System.out.println("HashCode, result = " + result);
        result = result + Arrays.deepHashCode(startEnds);
        System.out.println("HashCode, result = " + result);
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
                sb.append(board[i][j] == null ? "." : board[i][j]);
                if (j < board[i].length - 1) sb.append(" ");
            }
            sb.append(" ]\n");
        }

        // StartEnd pairs
        sb.append("  startEnds:\n");
        for (int i = 0; i < startEnds.length; i++) {
            sb.append("    ").append(i).append(": ").append(startEnds[i]).append("\n");
        }

        sb.append("}");
        return sb.toString();
    }

}