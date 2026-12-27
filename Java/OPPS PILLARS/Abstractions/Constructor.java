// Constructor in abstract class
public class Constructor {
    static abstract class Person {
        Person() {
            System.out.println("Person constructor");
        }

        abstract void work();
    }

    static class Teacher extends Person {
        Teacher() {
            System.out.println("Teacher constructor");
        }

        void work() {
            System.out.println("Teaching");
        }
    }

    public static void main(String[] args) {
        new Teacher().work();
    }
}
