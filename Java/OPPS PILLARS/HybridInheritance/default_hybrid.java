// Default method conflict
public class default_hybrid {
    interface A {
        default void hi() {
            System.out.println("Hi A");
        }
    }

    interface B {
        default void hi() {
            System.out.println("Hi B");
        }
    }

    static class Base {
    }

    static class C extends Base implements A, B {
        public void hi() {
            A.super.hi();
            B.super.hi();
        }
    }

    public static void main(String[] args) {
        new C().hi();
    }
}
