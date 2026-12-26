public class SuperKeywordInOverride {
    static class Parent {
        void show() {
            System.out.println("Parent show");
        }
    }

    static class Child extends Parent {
        @Override
        void show() {
            super.show(); // run parent's code first
            System.out.println("Child show"); // then add own code
        }
    }

    public static void main(String[] args) {
        new Child().show();
    }
}  
