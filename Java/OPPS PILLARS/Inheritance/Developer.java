// Program: Developer Inheritance

class Employee {

    void login() {

        System.out.println("Employee Login");
    }
}

public class Developer extends Employee {

    public static void main(String[] args) {

        Developer d = new Developer();

        d.login();
    }
}