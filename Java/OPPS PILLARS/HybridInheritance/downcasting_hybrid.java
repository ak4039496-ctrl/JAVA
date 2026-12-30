// Downcasting
public class downcasting_hybrid {
    static class A {
    }

    interface B {
    }

    static class C extends A implements B {
        void hello() {
            System.out.println("Hello");
        }
    }

    public static void main(String[] args) {
        A a = new C();
        if (a instanceof C)
            ((C) a).hello();
    }
}
