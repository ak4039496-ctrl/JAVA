
class EmployeeBase {

    EmployeeBase() {
        System.out.println("Employee record initialized");
    }
}

class FullTimeEmployee extends EmployeeBase {

    FullTimeEmployee() {
        System.out.println("Full-time employee created");
    }
}

class PartTimeEmployee extends EmployeeBase {

    PartTimeEmployee() {
        System.out.println("Part-time employee created");
    }
}

public class ConstructorOrder {

    public static void main(String[] args) {
        FullTimeEmployee fullTime = new FullTimeEmployee();
        System.out.println("---");
        PartTimeEmployee partTime = new PartTimeEmployee();
    }
}
