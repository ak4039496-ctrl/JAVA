public class UpcastingBasic {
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

    public static void main(String[] args) {
        Animal a = new Dog(); // parent reference, child object
        a.sound(); // Dog's version runs
    }
}
