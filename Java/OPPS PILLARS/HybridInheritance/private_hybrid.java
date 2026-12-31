// Private interface method
public class private_hybrid {
    static class A {
    }

    interface Log {
        default void start() {
            print("Start");
        }

        private void print(String m) {
            System.out.println(m);
        }
    }

    static class B extends A implements Log {
    }

    public static void main(String[] args) {
        new B().start();
    }
}
