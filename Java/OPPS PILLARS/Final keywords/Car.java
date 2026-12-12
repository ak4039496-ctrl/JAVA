// Program: Final Method Example

class Vehicle {

    final void run() {

        System.out.println("Vehicle Running");
    }
}

public class Car extends Vehicle {

    public static void main(String[] args) {

        Car c = new Car();

        c.run();
    }
}