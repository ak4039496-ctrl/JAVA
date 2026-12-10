// Program: Single Inheritance

// Parent class
class Animal {

    // Parent method
    void sound() {

        // Print message
        System.out.println("Animal makes sound");
    }
}

// Child class
public class Dog extends Animal {

    // Main method
    public static void main(String[] args) {

        // Create child object
        Dog d = new Dog();

        // Access parent method
        d.sound();
    }
}