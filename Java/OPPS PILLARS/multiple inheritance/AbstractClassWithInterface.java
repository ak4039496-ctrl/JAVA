
public class AbstractClassWithInterface {

    static abstract class Vehicle {

        abstract void move();                       // must be implemented by child
    }

    interface Electric {

        void charge();
    }

    // extends one class + implements an interface
    static class Tesla extends Vehicle implements Electric {

        void move() {
            System.out.println("Tesla moves");
        }

        public void charge() {
            System.out.println("Tesla charging");
        }
    }

    public static void main(String[] args) {
        Tesla t = new Tesla();
        t.move();
        t.charge();
    }
}
