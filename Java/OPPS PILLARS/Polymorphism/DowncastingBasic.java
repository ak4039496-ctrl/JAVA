public class DowncastingBasic {
    static class Animal {
        void eat() {
            System.out.println("Animal eats");
        }
    }

    static class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    public static void main(String[] args) {
        Animal a = new Dog(); // upcasting
        a.eat();
        // a.bark(); // error: Animal reference cannot see bark()
        Dog d = (Dog) a; // downcasting
        d.bark();
    }
}
