
abstract class Shape {

    abstract double area();

    void describe() {
        System.out.println("Area = " + area());
    }
}

abstract class Rectangle extends Shape {

    protected double width;
    protected double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
}

class ColoredRectangle extends Rectangle {

    ColoredRectangle(double width, double height) {
        super(width, height);
    }

    @Override
    double area() {
        return width * height;
    }
}

public class AbstractClassChain {

    public static void main(String[] args) {
        ColoredRectangle shape = new ColoredRectangle(4.0, 3.0);
        shape.describe();
    }
}
