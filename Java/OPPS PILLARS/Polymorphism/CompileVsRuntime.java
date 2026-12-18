public class CompileVsRuntime {
    static class Animal {
        void sound() {
            System.out.println("Animal sound");
        }
    }

    static class Dog extends Animal {
        void sound() {
            System.out.println("Dog sound");
        }
    }

    static class Printer {
        void print(Animal a) {
            System.out.println("print(Animal)");
        }

        void print(Dog d) {
            System.out.println("print(Dog)");
        }
    }

    public static void main(String[] args) {
        Animal a = new Dog();
        Printer p = new Printer();
        p.print(a); // overloading: decided by reference type -> print(Animal)
        p.print(new Dog()); // print(Dog)
        a.sound(); // overriding: decided by real object -> Dog sound
    }
}
