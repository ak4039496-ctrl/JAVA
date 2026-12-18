public class AbstractClassPolymorphism {
    static abstract class Shape {
        abstract double area(); // no body, children must implement
    }

    static class Circle extends Shape {
        double area() {
            return 3.14 * 2 * 2;
        }
    }

    static class Square extends Shape {
        double area() {
            return 4 * 4;
        }
    }

    public static void main(String[] args) {
        Shape s1 = new Circle();
        Shape s2 = new Square();
        System.out.println(s1.area());
        System.out.println(s2.area());
    }
}
