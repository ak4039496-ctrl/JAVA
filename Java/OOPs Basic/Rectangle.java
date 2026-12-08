// Rectangle Area

public class Rectangle {

    int area(int l, int b) {
        return l * b;
    }

    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        System.out.println(r.area(10, 5));
    }
}