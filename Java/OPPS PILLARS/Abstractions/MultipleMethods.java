// Multiple abstract methods
public class MultipleMethods {
    static abstract class Shape {
        abstract double area();

        abstract double perimeter();
    }

    static class Rectangle extends Shape {
        double area() {
            return 5 * 4;
        }

        double perimeter() {
            return 2 * (5 + 4);
        }
    }

    public static void main(String[] args) {
        Shape s = new Rectangle();
        System.out.println("Area: " + s.area());
        System.out.println("Perimeter: " + s.perimeter());
    }
}
