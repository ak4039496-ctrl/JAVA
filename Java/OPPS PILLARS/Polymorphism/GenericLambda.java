public class GenericLambda {

    interface Operation<T> {
        T add(T a, T b);
    }

    public static void main(String[] args) {

        Operation<Integer> intAdd = (a, b) -> a + b;

        Operation<Double> doubleAdd = (a, b) -> a + b;

        Operation<String> strAdd = (a, b) -> a + b;
        System.out.println(intAdd.add(2, 3));
        System.out.println(doubleAdd.add(2.5, 3.5));
        System.out.println(strAdd.add("Hello ", " Amit"));

    }
}