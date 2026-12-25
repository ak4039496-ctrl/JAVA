public class StaticMethodHiding {
    static class Parent {
        static void hello() {
            System.out.println("Parent hello");
        }
    }

    static class Child extends Parent {
        static void hello() {
            System.out.println("Child hello");
        }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.hello(); // static methods are hidden, not overridden: Parent hello
        Child.hello(); // Child hello
    }
}
