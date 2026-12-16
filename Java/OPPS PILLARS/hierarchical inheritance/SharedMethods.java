
class ShapeBase {

    void category() {
        System.out.println("This is a two-dimensional shape.");
    }
}
class CircleChild extends ShapeBase {

    void drawCircle() {
        System.out.println("Drawing a circle.");
    }
}

class SquareChild extends ShapeBase {

    void drawSquare() {
        System.out.println("Drawing a square.");
    }
}

public class SharedMethods {

    public static void main(String[] args) {
        CircleChild circle = new CircleChild();
        SquareChild square = new SquareChild();
        circle.category();
        circle.drawCircle();
        square.category();
        square.drawSquare();
    }
}
