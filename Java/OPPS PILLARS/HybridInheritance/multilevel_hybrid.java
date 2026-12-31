// Multilevel + multiple
public class multilevel_hybrid {
    static class A {
        void a() {
            System.out.println("A");
        }
    }

    static class B extends A {
        void b() {
            System.out.println("B");
        }
    }

    interface X {
        default void x() {
            System.out.println("X");
        }
    }

    static class C extends B implements X {
    }

    public static void main(String[] args) {
        C c = new C();
        c.a();
        c.b();
        c.x();
    }
}
