// Bird example
public class bird_hybrid {
    static class Bird {
        void eat() {
            System.out.println("eat");
        }
    }

    interface Flyer {
        default void fly() {
            System.out.println("fly");
        }
    }

    interface Talker {
        default void talk() {
            System.out.println("talk");
        }
    }

    static class Parrot extends Bird implements Flyer, Talker {
    }

    public static void main(String[] args) {
        Parrot obj = new Parrot();
        obj.eat();
        obj.fly();
        obj.talk();
    }
}
