// Static methods
public class static_hybrid {
    static class A {
        static void a() {
            System.out.println("Class static");
        }
    }

    interface B {
        static void b() {
            System.out.println("Interface static");
        }
    }

    static class C extends A implements B {
    }

    public static void main(String[] args) {
        C.a();
        B.b();
    }
}
