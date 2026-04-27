package Pratikum_04232026;

public class Line {
    private Point begin;
    private Point end;

    // Constructor 1
    public Line(int x1, int y1, int x2, int y2) {
        this.begin = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Constructor 2
    public Line(Point begin, Point end) {
        this.begin = begin;
        this.end = end;
    }

    // Getter & Setter
    public Point getBegin() {
        return begin;
    }

    public void setBegin(Point begin) {
        this.begin = begin;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    // Begin (x,y)
    public int getBeginX() {
        return begin.getX();
    }

    public void setBeginX(int x) {
        begin.setX(x);
    }

    public int getBeginY() {
        return begin.getY();
    }

    public void setBeginY(int y) {
        begin.setY(y);
    }

    public int[] getBeginXY() {
        return begin.getXY();
    }

    public void setBeginXY(int x, int y) {
        begin.setXY(x, y);
    }

    // End (x,y)
    public int getEndX() {
        return end.getX();
    }

    public void setEndX(int x) {
        end.setX(x);
    }

    public int getEndY() {
        return end.getY();
    }

    public void setEndY(int y) {
        end.setY(y);
    }

    public int[] getEndXY() {
        return end.getXY();
    }

    public void setEndXY(int x, int y) {
        end.setXY(x, y);
    }

    // Panjang garis (pakai method distance dari Point)
    public double getLength() {
        return begin.distance(end);
    }

    // toString
    @Override
    public String toString() {
        return "Line[begin=" + begin.toString() +
               ", end=" + end.toString() + "]";
    }
}