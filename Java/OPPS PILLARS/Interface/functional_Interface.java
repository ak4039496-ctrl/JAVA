// Functional interface with lambda
public class functional_Interface {
    @FunctionalInterface
    interface Operation {
        int apply(int a, int b);
    }

    public static void main(String[] args) {
        Operation add = (a, b) -> a + b;
        Operation mul = (a, b) -> a * b;
        System.out.println(add.apply(2, 3));
        System.out.println(mul.apply(2, 3));
    }
}
