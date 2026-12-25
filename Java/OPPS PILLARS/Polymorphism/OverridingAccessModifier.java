public class OverridingAccessModifier {
    static class Parent {
        protected void show() {
            System.out.println("Parent show");
        }
    }

    static class Child extends Parent {
        @Override
        public void show() {
            System.out.println("Child show");
        } // access can be widened, not reduced
    }

    public static void main(String[] args) {
        Parent p = new Child();
        p.show();
    }
}
