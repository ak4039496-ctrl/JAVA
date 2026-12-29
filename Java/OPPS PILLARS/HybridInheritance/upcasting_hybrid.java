// Upcasting
public class upcasting_hybrid {
    static class A {
        void a() {
            System.out.println("a");
        }
    }

    interface B {
        void b();
    }

    static class C extends A implements B {
        public void b() {
            System.out.println("b");
        }
    }

    public static void main(String[] args) {
        A x = new C();
        B y = new C();
        x.a();
        y.b();
    }
}
