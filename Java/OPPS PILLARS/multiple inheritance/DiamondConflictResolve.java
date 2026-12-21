public class DiamondConflictResolve {
    interface Camera {
        default void start() { System.out.println("Camera started"); }
    }
    interface Phone {
        default void start() { System.out.println("Phone started"); }  // same name as Camera
    }

    static class SmartPhone implements Camera, Phone {
        @Override
        public void start() {          // conflict, so we must override
            Camera.super.start();      // call Camera's version
            Phone.super.start();       // call Phone's version
            System.out.println("SmartPhone ready");
        }
    }

    public static void main(String[] args) {
        new SmartPhone().start();  // runs the resolved method
    }
}
