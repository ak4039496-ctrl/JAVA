// Abstract + normal method
public class ConcreteMethod {
    static abstract class Vehicle {
        abstract void start();

        void stop() {
            System.out.println("Vehicle stopped");
        }
    }

    static class Car extends Vehicle {
        void start() {
            System.out.println("Car started");
        }
    }

    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.stop();
    }
}
