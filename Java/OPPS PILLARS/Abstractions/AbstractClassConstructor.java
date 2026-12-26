abstract class Vehicle {
    private final String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    String getBrand() {
        return brand;
    }

    abstract void start();
}

class Car extends Vehicle {
    Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(getBrand() + " starts");
    }

    public static void main(String[] args) {
        Vehicle car = new Car("Nova");
        car.start();
    }
}
