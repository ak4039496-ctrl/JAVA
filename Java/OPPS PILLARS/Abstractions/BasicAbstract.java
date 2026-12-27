// Basic abstract class
public class BasicAbstract {
    static abstract class Animal {
        abstract void sound();
    }

    static class Dog extends Animal {
        void sound() {
            System.out.println("Bark");
        }
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
