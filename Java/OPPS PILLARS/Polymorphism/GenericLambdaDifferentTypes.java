
public class GenericLambdaDifferentTypes {

    interface Operation<T, U, R> {
        R add(T a, U b);
    }

    public static void main(String[] args) {

        Operation<Integer, Double, Double> add =(a, b) -> a + b;
    // one behaviour with different types
        System.out.println(add.add(5, 8.5));
    }
}
