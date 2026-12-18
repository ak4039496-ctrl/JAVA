public class DefaultMethodOverride {
    interface Greeter {
        default void hello() {
            System.out.println("Hello");
        }
    }

    static class English implements Greeter {
    } // uses default

    static class Hindi implements Greeter {
        public void hello() {
            System.out.println("Namaste");
        } // overrides default
    }

    public static void main(String[] args) {
        new English().hello();
        new Hindi().hello();
    }
}
