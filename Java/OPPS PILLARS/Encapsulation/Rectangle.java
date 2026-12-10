// Program: Rectangle Area

public class Rectangle {

    // Private variables
    private int length;
    private int width;

    // Set values
    public void setData(int length, int width) {

        this.length = length;
        this.width = width;
    }

    // Calculate area
    public int getArea() {

        return length * width;
    }

    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        r.setData(10, 5);

        System.out.println("Area = " + r.getArea());
    }
}