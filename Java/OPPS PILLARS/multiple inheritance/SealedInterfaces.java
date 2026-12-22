public class SealedInterfaces {
    sealed interface Shape permits Circle, Square {
    } // only these can implement

    sealed interface Drawable permits Circle, Square {
    }

    static final class Circle implements Shape, Drawable {
    }

    static final class Square implements Shape, Drawable {
    }

    public static void main(String[] args) {
        Shape s = new Circle();
        String name = switch (s) { // compiler knows all cases
            case Circle c -> "Circle";
            case Square q -> "Square";
        };
        System.out.println(name);
    }
}
