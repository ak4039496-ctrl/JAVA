// Method overriding
public class override_hybrid {
    static class Animal {
        void sound() {
            System.out.println("...");
        }
    }

    interface Pet {
        void name();
    }

    static class Cat extends Animal implements Pet {
        @Override
        void sound() {
            System.out.println("Meow");
        }

        public void name() {
            System.out.println("Kitty");
        }
    }

    public static void main(String[] args) {
        Cat c = new Cat();
        c.name();
        c.sound();
    }
}
