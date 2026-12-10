// Program: Employee Encapsulation

public class Employee {

    // Private variable
    private double salary;

    // Setter method
    public void setSalary(double salary) {

        // Assign value
        this.salary = salary;
    }

    // Getter method
    public double getSalary() {

        // Return salary
        return salary;
    }

    // Main method
    public static void main(String[] args) {

        // Create object
        Employee emp = new Employee();

        // Set salary
        emp.setSalary(50000);

        // Print salary
        System.out.println("Salary = " + emp.getSalary());
    }
}