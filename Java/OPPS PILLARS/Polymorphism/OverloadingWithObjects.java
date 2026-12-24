public class OverloadingWithObjects {
    static class Circle {
        double r = 2;
    }

    static class Rectangle {
        double w = 3, h = 4;
    }

    // Method chosen by the type of object passed
    static double area(Circle c) {
        return 3.14 * c.r * c.r;
    }

    static double area(Rectangle r) {
        return r.w * r.h;
    }

    public static void main(String[] args) {
        System.out.println(area(new Circle()));
        System.out.println(area(new Rectangle()));
    }
}
