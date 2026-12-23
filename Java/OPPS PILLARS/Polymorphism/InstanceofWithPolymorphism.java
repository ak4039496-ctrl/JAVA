public class InstanceofWithPolymorphism {
    static class Animal {
    }

    static class Dog extends Animal {
        void fetch() {
            System.out.println("Dog fetches ball");
        }
    }

    static class Cat extends Animal {
        void climb() {
            System.out.println("Cat climbs tree");
        }
    }

    public static void main(String[] args) {
        Animal[] animals = { new Dog(), new Cat() };
        for (Animal a : animals) {
            if (a instanceof Dog d)
                d.fetch(); // check type, then use child method
            else if (a instanceof Cat c)
                c.climb();
        }
    }
}
