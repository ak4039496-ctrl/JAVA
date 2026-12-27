// Variables and super()
public class Variables {
    static abstract class Employee {
        String name;

        Employee(String name) {
            this.name = name;
        }

        abstract int salary();
    }

    static class Developer extends Employee {
        Developer(String name) {
            super(name);
        }

        int salary() {
            return 50000;
        }
    }

    public static void main(String[] args) {
        Employee e = new Developer("Aman");
        System.out.println(e.name + " : " + e.salary());
    }
}
