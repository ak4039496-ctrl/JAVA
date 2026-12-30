// Anonymous class
public class anonymous_hybrid {
    static abstract class A {
        abstract void a();
    }

    interface B {
        void b();
    }

    static abstract class C extends A implements B {
    }

    public static void main(String[] args) {
        C c = new C() {
            void a() {
                System.out.println("a");
            }

            public void b() {
                System.out.println("b");
            }
        };
        c.a();
        c.b();
    }
}
