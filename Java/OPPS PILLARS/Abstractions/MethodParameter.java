// Abstract class as parameter and return type
public class MethodParameter {
    static abstract class Animal {
        abstract void eat();
    }

    static class Cow extends Animal {
        void eat() {
            System.out.println("Cow eats grass");
        }
    }

    static Animal create() {
        return new Cow();
    }

    static void feed(Animal a) {
        a.eat();
    }

    public static void main(String[] args) {
        feed(create());
    }
}
