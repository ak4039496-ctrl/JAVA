// Abstract class + interface
public class abstract_hybrid {
    static abstract class Shape {
        abstract double area();
    }

    interface Drawable {
        void draw();
    }

    static class Square extends Shape implements Drawable {
        double area() {
            return 25;
        }

        public void draw() {
            System.out.println("Drawing");
        }
    }

    public static void main(String[] args) {
        Square s = new Square();
        s.draw();
        System.out.println(s.area());
    }
}
