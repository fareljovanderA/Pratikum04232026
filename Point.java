package Pratikum_04232026;

public class Point {
    private int x = 0;
    private int y = 0;

    // Constructor kosong
    public Point() {
    }

    // Constructor isi
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getter & Setter
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    // toString
    @Override
    public String toString() {
        return "(" + this.x + "," + this.y + ")";
    }

    // getXY
    public int[] getXY() {
        int[] result = new int[2];
        result[0] = this.x;
        result[1] = this.y;
        return result;
    }

    // setXY
    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // distance ke (x,y)
    public double distance(int x, int y) {
        int dx = this.x - x;
        int dy = this.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // distance ke object point lain
    public double distance(Point another) {
        int dx = this.x - another.x;
        int dy = this.y - another.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // distance ke (0,0)
    public double distance() {
        return Math.sqrt(x * x + y * y);
    }
}