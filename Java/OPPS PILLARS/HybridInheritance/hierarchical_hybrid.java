// Hierarchical + multiple
public class hierarchical_hybrid {
    static class Person {
        void talk() {
            System.out.println("Talk");
        }
    }

    interface Coder {
        default void code() {
            System.out.println("Code");
        }
    }

    static class Student extends Person implements Coder {
    }

    static class Teacher extends Person {
    }

    public static void main(String[] args) {
        new Student().talk();
        new Student().code();
        new Teacher().talk();
    }
}
