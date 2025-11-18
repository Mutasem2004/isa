package com.company;

import com.company.structure.BoardItem;
import com.company.structure.GameState;
import com.company.structure.Point;
import com.company.structure.StartEnd;

import java.util.HashSet;

public class Main {

    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);
        StartEnd startEnd = new StartEnd(p1, p2);
        StartEnd startEnd2 = new StartEnd(p1, p2);
        System.out.println(startEnd.equals(startEnd2));

        StartEnd[] startEnds = new StartEnd[] {startEnd, startEnd2};
        Point[] holes = new Point[] {new Point(0, 0)};

        BoardItem[][] b1 = new BoardItem[3][3];
        b1[0][0] = BoardItem.Fox;

        GameState s1 = new GameState(b1, startEnds, holes);

        BoardItem[][] b2 = new BoardItem[3][3];
        b2[0][0] = BoardItem.Fox;

        GameState s2 = new GameState(b2, startEnds, holes);

        HashSet<GameState> visitedStates = new HashSet<>();
        visitedStates.add(s1);
        visitedStates.add(s2);

        System.out.println(visitedStates);



    }
//        int i1 = 1;
//        int i2 = 1;
//
//        System.out.println(i1 == i2);
//
//
//        Point p1 = new Point(1, 2);
//        Point p2 = new Point(1, 2);
//
//        Object o = new Object();
//        o.equals(o);
//
//
//
//        System.out.println(p1.hashCode());
//        System.out.println(p2.hashCode());
//        System.out.println(p1.equals(p2));
//
//
//        try {
//            throw new Exception("mere");
//
//        }catch (Exception e) {
//            System.out.println(e);
//
//        }
//    }
}
