// Runtime polymorphism
public class Polymorphism {
    static abstract class Shape {
        abstract double area();
    }

    static class Square extends Shape {
        double area() {
            return 4 * 4;
        }
    }

    static class Circle extends Shape {
        double area() {
            return 3.14 * 2 * 2;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = { new Square(), new Circle() };
        for (Shape s : shapes) {
            System.out.println(s.area());
        }
    }
}
