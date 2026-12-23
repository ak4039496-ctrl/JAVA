public class HierarchicalOverriding {
    static class Person {
        void work() {
            System.out.println("Person works");
        }
    }

    static class Student extends Person {
        void work() {
            System.out.println("Student studies");
        }
    }

    static class Teacher extends Person {
        void work() {
            System.out.println("Teacher teaches");
        }
    }

    static class Doctor extends Person {
        void work() {
            System.out.println("Doctor treats patients");
        }
    }

    public static void main(String[] args) {
        Person[] people = { new Student(), new Teacher(), new Doctor() };
        for (Person p : people)
            p.work();
    }
}
