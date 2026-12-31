// Only interfaces
public class interface_hybrid {
    interface A {
        void a();
    }

    interface B extends A {
    }

    interface C extends A {
        void c();
    }

    static class D implements B, C {
        public void a() {
            System.out.println("a");
        }

        public void c() {
            System.out.println("c");
        }
    }

    public static void main(String[] args) {
        D d = new D();
        d.a();
        d.c();
    }
}
