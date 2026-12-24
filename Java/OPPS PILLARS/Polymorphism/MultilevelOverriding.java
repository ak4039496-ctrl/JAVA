public class MultilevelOverriding {
    static class A {
        void show() {
            System.out.println("A show");
        }
    }

    static class B extends A {
        void show() {
            System.out.println("B show");
        }
    }

    static class C extends B {
        void show() {
            System.out.println("C show");
        }
    }

    public static void main(String[] args) {
        A obj = new C(); // lowest child object
        obj.show(); // C show
        A obj2 = new B();
        obj2.show(); // B show
        new A().show(); //A show
    }
}
