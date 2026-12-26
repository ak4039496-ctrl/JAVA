public class VehicleSpeedExample {
    static class Vehicle {
        int speed() {
            return 0;
        }
    }

    static class Car extends Vehicle {
        int speed() {
            return 120;
        }
    }

    static class Bicycle extends Vehicle {
        int speed() {
            return 20;
        }
    }

    static class Plane extends Vehicle {
        int speed() {
            return 900;
        }
    }

    public static void main(String[] args) {
        Vehicle[] list = { new Car(), new Bicycle(), new Plane() };
        for (Vehicle v : list)
            System.out.println(v.getClass().getSimpleName() + " speed: " + v.speed() + " km/h");
    }
}
