// Program: Laptop Inheritance

class Electronics {

    void powerOn() {

        System.out.println("Power ON");
    }
}

public class Laptop extends Electronics {

    public static void main(String[] args) {

        Laptop l = new Laptop();

        l.powerOn();
    }
}