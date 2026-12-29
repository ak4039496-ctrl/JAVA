// extends + implements together
public class ClassAndInterface {
    static abstract class Bird {
        abstract void eat();
    }

    interface Flyable {
        void fly();
    }

    static class Parrot extends Bird implements Flyable {
        void eat() {
            System.out.println("Eating fruit");
        }

        public void fly() {
            System.out.println("Flying");
        }
    }

    public static void main(String[] args) {
        Parrot p = new Parrot();
        p.eat();
        p.fly();
    }
}
