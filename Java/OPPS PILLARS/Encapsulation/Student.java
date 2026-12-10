// Program: Encapsulation Example

public class Student {

    // Private variable (data hiding)
    private String name;

    // Setter method to set name
    public void setName(String name) {

        // Store value in instance variable
        this.name = name;
    }

    // Getter method to get name
    public String getName() {

        // Return name
        return name;
    }

    // Main method
    public static void main(String[] args) {

        // Create object
        Student s = new Student();

        // Set name
        s.setName("Amit");

        // Display name
        System.out.println("Name = " + s.getName());
    }
}