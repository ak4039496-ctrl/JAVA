// Interface extends interface
public class InterfaceExtends {
    interface A {
        void a();
    }

    interface B extends A {
        void b();
    }

    static class C implements B {
        public void a() {
            System.out.println("A");
        }

        public void b() {
            System.out.println("B");
        }
    }

    public static void main(String[] args) {
        B obj = new C();
        obj.a();
        obj.b();
    }
}
