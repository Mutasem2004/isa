package com.company.structure;

public class StartEnd {
    public Point start, end;

    public StartEnd(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public boolean equals(Object obj) {
        // check if null or different type
        if (this == null||obj.getClass() !=this.getClass()) return false;
        // cast obj to your class
        StartEnd ObjAsStartEnd = (StartEnd) obj;
        // check the values equality
        if (ObjAsStartEnd.start.equals(this.start) && ObjAsStartEnd.end.equals(this.end)) return true;
        return super.equals(obj);

    }

    @Override
    public String toString() {
        return "StartEnd{start=" + start + ", end=" + end + "}";
    }

}
