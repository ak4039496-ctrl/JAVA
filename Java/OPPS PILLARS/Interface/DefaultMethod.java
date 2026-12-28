// Default method (Java 8)
public class DefaultMethod {
    interface Vehicle {
        default void horn() {
            System.out.println("Beep");
        }
    }

    static class Bike implements Vehicle {
    }

    public static void main(String[] args) {
        new Bike().horn();
    }
}
