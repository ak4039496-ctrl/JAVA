// Anonymous class
public class AnonymousClass {
    static abstract class Greeting {
        abstract void greet();
    }

    public static void main(String[] args) {
        Greeting g = new Greeting() {
            void greet() {
                System.out.println("Namaste");
            }
        };
        g.greet();
    }
}
