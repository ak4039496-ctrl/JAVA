// Same default method in two interfaces
public class DiamondProblem {
    interface A {
        default void show() {
            System.out.println("A");
        }
    }

    interface B {
        default void show() {
            System.out.println("B");
        }
    }

    static class C implements A, B {
        public void show() {
            A.super.show();
            B.super.show();
        }
    }

    public static void main(String[] args) {
        new C().show();
    }
}
