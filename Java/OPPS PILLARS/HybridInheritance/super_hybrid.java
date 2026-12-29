// super keyword
public class super_hybrid {
    static class A {
        void show() {
            System.out.println("Class A");
        }
    }

    static class B extends A {
    }

    interface X {
        default void print() {
            System.out.println("Interface X");
        }
    }

    static class C extends B implements X {
        public void print() {
            super.show();
            X.super.print();
        }
    }

    public static void main(String[] args) {
        new C().print();
    }
}
