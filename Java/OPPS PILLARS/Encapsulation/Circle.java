// Program: Circle Area

public class Circle {

    // Private radius
    private double radius;

    // Set radius
    public void setRadius(double radius) {

        this.radius = radius;
    }

    // Get area
    public double getArea() {

        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Circle c = new Circle();

        c.setRadius(5);

        System.out.println("Area = " + c.getArea());
    }
}