public class Point {
    private double x;
    private double y;

    // Default constructor
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // Parameterized constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy constructor
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Add this point to another, return a NEW point (does not modify either)
    public Point add(Point other) {
        return new Point(this.x + other.x, this.y + other.y);
    }

    // Subtract another point from this one, return a NEW point
    public Point subtract(Point other) {
        return new Point(this.x - other.x, this.y - other.y);
    }

    // Distance between this point and another (used later by Triangle)
    public double distance(Point other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // Simple test driver for Point alone
    public static void main(String[] args) {
        Point p1 = new Point(2, 3);
        Point p2 = new Point(4, 1);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);

        Point sum = p1.add(p2);
        System.out.println("p1 + p2 = " + sum);

        Point diff = p1.subtract(p2);
        System.out.println("p1 - p2 = " + diff);

        Point copy = new Point(p1);   // copy constructor
        System.out.println("copy of p1 = " + copy);

        // Prove the copy is independent (changing copy shouldn't change p1)
        copy.setX(100);
        System.out.println("after changing copy.x -> p1 = " + p1 + ", copy = " + copy);
    }
}
