public class GenericClassBox {
    static class Box<T> {
        T item;

        Box(T item) {
            this.item = item;
        }

        T get() {
            return item;
        }
    }

    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(100); // box of Integer
        Box<String> b2 = new Box<>("Java"); // box of String
        Box<Double> b3 = new Box<>(25.5); // box of Double
        System.out.println(b1.get());
        System.out.println(b2.get());
        System.out.println(b3.get());
    }
}
