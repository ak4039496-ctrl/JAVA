// Vehicle example
public class vehicle_hybrid {
    static class Vehicle {
        void start() {
            System.out.println("start");
        }
    }

    interface Electric {
        default void charge() {
            System.out.println("charge");
        }
    }

    interface Smart {
        default void navigate() {
            System.out.println("navigate");
        }
    }

    static class EvCar extends Vehicle implements Electric, Smart {
    }

    public static void main(String[] args) {
        EvCar obj = new EvCar();
        obj.start();
        obj.charge();
        obj.navigate();
    }
}
