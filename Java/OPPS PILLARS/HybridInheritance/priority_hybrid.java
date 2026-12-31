// Class method wins over default
public class priority_hybrid {
    static class A {
        public void show() {
            System.out.println("Class wins");
        }
    }

    interface X {
        default void show() {
            System.out.println("Interface");
        }
    }

    static class B extends A implements X {
    }

    public static void main(String[] args) {
        new B().show();
    }
}
