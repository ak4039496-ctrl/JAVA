// Program: Fish Inheritance

class WaterAnimal {

    void swim() {

        System.out.println("Swimming");
    }
}

public class Fish extends WaterAnimal {

    public static void main(String[] args) {

        Fish f = new Fish();

        f.swim();
    }
}