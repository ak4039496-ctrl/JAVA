public class ArrayOfObjects {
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

    static class Cow extends Animal {
        void sound() {
            System.out.println("Moo");
        }
    }

    public static void main(String[] args) {
        Animal[] zoo = {
                new Dog(),
                new Cat(),
                new Cow()
            }; // one array, many types
            for (Animal a : zoo)
            a.sound();
    }
}
