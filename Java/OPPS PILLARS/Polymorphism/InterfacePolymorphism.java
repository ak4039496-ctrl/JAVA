public class InterfacePolymorphism {
    interface Drawable {
        void draw();
    }

    static class Circle implements Drawable {
        public void draw() {
            System.out.println("Drawing circle");
        }
    }

    static class Rectangle implements Drawable {
        public void draw() {
            System.out.println("Drawing rectangle");
        }
    }

    public static void main(String[] args) {
        Drawable d = new Circle(); // interface reference
        d.draw();
        d = new Rectangle(); // same reference, different object
        d.draw();
    }
}
