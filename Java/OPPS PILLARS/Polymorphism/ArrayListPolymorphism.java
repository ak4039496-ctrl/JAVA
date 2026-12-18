import java.util.ArrayList;

public class ArrayListPolymorphism {

    static class Vehicle {
        void start() {
            System.out.println("Vehicle starts");
        }
    }

    static class Car extends Vehicle {
        void start() {
            System.out.println("Car starts");
        }
    }

    static class Bike extends Vehicle {
        void start() {
            System.out.println("Bike starts");
        }
    }

    public static void main(String[] args) {
        ArrayList<Vehicle> list = new ArrayList<>();
        list.add(new Car());
        list.add(new Bike());
        list.add(new Vehicle());
        for (Vehicle v : list)
            v.start(); // each object runs its own start()
    }
}
