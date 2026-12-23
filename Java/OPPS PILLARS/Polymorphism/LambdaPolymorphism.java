public class LambdaPolymorphism {
    interface Operation {
        int apply(int a, int b);
    }

    public static void main(String[] args) {
        Operation add = (a, b) -> a + b; // one behaviour
        Operation mul = (a, b) -> a * b; // another behaviour
        System.out.println(add.apply(4, 5));
        System.out.println(mul.apply(4, 5));
    }
}
