package com.company.structure;

public class Point {
    public int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        // check if null or different type
        if (this == null || obj.getClass() != this.getClass()) return false;

        // cast obj to your class
        Point objAsPoint = (Point) obj;

        // check the values equality
        if (objAsPoint.x == this.x && objAsPoint.y == this.y) return true;

        return super.equals(obj);
    }


}

