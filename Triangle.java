public class Triangle {
    private Point a;
    private Point b;
    private Point c;

    public Triangle(Point a, Point b, Point c) {
        // store copies so the triangle isn't affected if the caller changes their points later
        this.a = new Point(a);
        this.b = new Point(b);
        this.c = new Point(c);
    }

    // Copy constructor
    public Triangle(Triangle other) {
        this.a = new Point(other.a);
        this.b = new Point(other.b);
        this.c = new Point(other.c);
    }

    public double perimeter() {
        double ab = a.distance(b);
        double bc = b.distance(c);
        double ca = c.distance(a);
        return ab + bc + ca;
    }

    // Area using the shoelace formula
    public double area() {
        double x1 = a.getX(), y1 = a.getY();
        double x2 = b.getX(), y2 = b.getY();
        double x3 = c.getX(), y3 = c.getY();
        return Math.abs((x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)) / 2.0);
    }

    @Override
    public String toString() {
        return "Triangle[" + a + ", " + b + ", " + c + "]";
    }

    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(4, 0);
        Point p3 = new Point(0, 3);

        Triangle t1 = new Triangle(p1, p2, p3);
        System.out.println("t1 = " + t1);
        System.out.println("Perimeter = " + t1.perimeter());
        System.out.println("Area = " + t1.area());

        Triangle t2 = new Triangle(t1); // copy constructor
        System.out.println("t2 (copy of t1) = " + t2);
    }
}
