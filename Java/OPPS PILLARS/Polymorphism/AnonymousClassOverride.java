public class AnonymousClassOverride {
    static class Animal {
        void sound() {
            System.out.println("Some sound");
        }
    }

    public static void main(String[] args) {
        // Override a method without creating a named class
        Animal cow = new Animal() {
            @Override
            void sound() {
                System.out.println("Moo");
            }
        };
        cow.sound();
    }
}
