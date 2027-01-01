public class AbstractMultilevel {
    static abstract class A {
        abstract void one();

        abstract void two();
    }

    static abstract class B extends A {
        void one() {
            System.out.println("B implements one");
        } // implements only one method
    }

    static class C extends B {
        void two() {
            System.out.println("C implements two");
        } // finishes the rest
    }

    public static void main(String[] args) {
        C obj = new C();
        obj.one();
        obj.two();
    }
}
