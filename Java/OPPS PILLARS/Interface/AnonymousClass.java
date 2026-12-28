// Anonymous class
public class AnonymousClass {
    interface Greeting {
        void greet();
    }

    public static void main(String[] args) {
        Greeting g = new Greeting() {
            public void greet() { System.out.println("Hello"); }
        };
        g.greet();
    }
}
