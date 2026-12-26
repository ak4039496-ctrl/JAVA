// Program: Abstract Class Example

// Abstract class
abstract class Shape {

    // Abstract method
    abstract void draw();
}

// Child class
class Circle extends Shape {

    // Override abstract method
    void draw() {

        System.out.println("Drawing Circle");
    }
}

// Main class
public class ShapeDemo {

    public static void main(String[] args) {

        // Parent reference
        Shape s = new Circle();

        // Call method
        s.draw();
    }
}
