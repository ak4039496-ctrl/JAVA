public class ConstructorWithSuper {
    static class Person {
        String name;
        Person(String name) { this.name = name; }
    }
    static class Student extends Person {
        int age;
        Student(String name, int age) { super(name); this.age = age; }            // pass name up
    }
    static class Graduate extends Student {
        String city;
        Graduate(String name, int age, String city) { super(name, age); this.city = city; }
    }

    public static void main(String[] args) {
        Graduate g = new Graduate("Ravi", 22, "Patna");
        System.out.println(g.name + " " + g.age + " " + g.city);
    }
}
