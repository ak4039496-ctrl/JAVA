public class ConstructorOverloading {
    static class Student {
        String name;
        int age;

        Student() {
            name = "Unknown";
            age = 0;
        } // no argument

        Student(String name) {
            this.name = name;
            age = 18;
        } // one argument

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        } // two arguments

        void show() {
            System.out.println(name + " " + age);
        }
    }

    public static void main(String[] args) {
        new Student().show();
        new Student("Ravi").show();
        new Student("Amit", 21).show();
    }
}
