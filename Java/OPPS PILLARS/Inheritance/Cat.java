// Program: Cat Inheritance

class Animal {

    void eat() {

        System.out.println("Animal Eating");
    }
}

public class Cat extends Animal {

    public static void main(String[] args) {

        Cat c = new Cat();

        c.eat();
    }
}