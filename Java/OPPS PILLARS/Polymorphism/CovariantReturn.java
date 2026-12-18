public class CovariantReturn {
    static class Animal {
        Animal create() {
            System.out.println("Animal created");
            return new Animal();
        }
    }

    static class Dog extends Animal {
        @Override
        Dog create() {
            System.out.println("Dog created");
            return new Dog();
        } // returns Dog, a subtype
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.create();
    }
}
