public class ReturnTypePolymorphism {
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

    // Returns Animal but the real object can be a Dog or a Cat
    static Animal getAnimal(String type) {
        if (type.equals("dog"))
            return new Dog();
        return new Cat();
    }

    public static void main(String[] args) {
        getAnimal("dog").sound();
        getAnimal("cat").sound();
    }
}
