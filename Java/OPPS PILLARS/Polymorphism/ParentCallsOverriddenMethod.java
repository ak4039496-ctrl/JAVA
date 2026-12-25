public class ParentCallsOverriddenMethod {
    static class Parent {
        void run() {
            step();
        } // calls step()

        void step() {
            System.out.println("Parent step");
        }
    }

    static class Child extends Parent {
        @Override
        void step() {
            System.out.println("Child step");
        }
    }

    public static void main(String[] args) {
        new Child().run(); // Parent's run() ends up calling Child's step()
        new Parent().run();
    }
}
