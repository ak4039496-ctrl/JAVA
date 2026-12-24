public class MethodParameterPolymorphism {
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

    // One method accepts any kind of Animal
    static void makeSound(Animal a) {
        a.sound();
    }

    public static void main(String[] args) {
        makeSound(new Dog());
        makeSound(new Cat());
    }
}
