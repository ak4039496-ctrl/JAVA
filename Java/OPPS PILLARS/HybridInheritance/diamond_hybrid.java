// Diamond using interfaces
public class diamond_hybrid {
    interface A {
        void show();
    }

    interface B extends A {
    }

    interface C extends A {
    }

    static class D implements B, C {
        public void show() {
            System.out.println("One show() only");
        }
    }

    public static void main(String[] args) {
        new D().show();
    }
}
