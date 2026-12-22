public class DynamicMethodDispatch {
    static class Animal {
        void sound() {
            System.out.println("Some sound");
        }
    }

    static class Dog extends Animal {
        void sound() {
            System.out.println("Bark");
        }
    }

    static class Cat extends Animal {
        void sound() {
            System.out.println("Meow");
        }
    }

    public static void main(String[] args) {
        Animal a; // one reference
        for (int i = 0; i < 4; i++) {
            a = (i % 2 == 0) ? new Dog() : new Cat(); // object decided at runtime
            a.sound(); // method chosen at runtime
        }
    }
}
