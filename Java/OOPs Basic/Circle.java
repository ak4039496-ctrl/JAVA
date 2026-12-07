// Area of Circle

public class Circle {

    double area(double r) {
        return 3.14 * r * r;
    }

    public static void main(String[] args) {

        Circle c = new Circle();

        System.out.println(c.area(5));
    }
}