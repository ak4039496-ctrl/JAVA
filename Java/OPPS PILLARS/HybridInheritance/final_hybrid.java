// Final method
public class final_hybrid {
    static class A {
        final void id() {
            System.out.println("Fixed");
        }
    }

    static class B extends A {
    }

    interface X {
        void x();
    }

    static class C extends B implements X {
        public void x() {
            System.out.println("x");
        }
    }

    public static void main(String[] args) {
        C c = new C();
        c.id();
        c.x();
    }
}
