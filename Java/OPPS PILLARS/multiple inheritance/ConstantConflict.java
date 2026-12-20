public class ConstantConflict {
    interface A { int X = 10; }   // constant in A
    interface B { int X = 20; }   // same name in B

    static class Demo implements A, B {
        void show() {
            // System.out.println(X);   // error: ambiguous
            System.out.println(A.X);    // be specific
            System.out.println(B.X);
        }
    }

    public static void main(String[] args) {
        new Demo().show();
    }
}
