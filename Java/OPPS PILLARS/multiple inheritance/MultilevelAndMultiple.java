public class MultilevelAndMultiple {
    interface A {
        default void a() {
            System.out.println("A");
        }
    }

    interface B {
        default void b() {
            System.out.println("B");
        }
    }

    interface C {
        default void c() {
            System.out.println("C");
        }
    }

    static class Base implements A {
    } // level 1

    static class Middle extends Base implements B {
    } // level 2

    static class Last extends Middle implements C {
    } // level 3

    public static void main(String[] args) {
        Last l = new Last();
        l.a();
        l.b();
        l.c(); // gets everything from the whole chain
    }
}
