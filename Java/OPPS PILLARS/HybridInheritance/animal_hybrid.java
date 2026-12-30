// Animal example
public class animal_hybrid {
    static class Animal {
        void eat() {
            System.out.println("eat");
        }
    }

    interface Swimmer {
        default void swim() {
            System.out.println("swim");
        }
    }

    interface Walker {
        default void walk() {
            System.out.println("walk");
        }
    }

    static class Duck extends Animal implements Swimmer, Walker {
    }

    public static void main(String[] args) {
        Duck obj = new Duck();
        obj.eat();
        obj.swim();
        obj.walk();
    }
}
