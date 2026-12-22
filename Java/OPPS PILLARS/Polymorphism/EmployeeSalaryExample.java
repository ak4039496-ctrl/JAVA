public class EmployeeSalaryExample {
    static class Employee {
        double salary() {
            return 30000;
        }
    }

    static class Developer extends Employee {
        double salary() {
            return super.salary() + 20000;
        } // base + extra
    }

    static class Manager extends Employee {
        double salary() {
            return super.salary() + 40000;
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee(),
            new Developer(),
            new Manager() };
        for (Employee e : staff)
            System.out.println(e.salary());
    }
}
