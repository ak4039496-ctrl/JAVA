// Single + multiple
public class basic_hybrid {
    static class Animal {
        void eat() {
            System.out.println("Eat");
        }
    }

    interface Pet {
        void play();
    }

    static class Dog extends Animal implements Pet {
        public void play() {
            System.out.println("Play");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.play();
    }
}
