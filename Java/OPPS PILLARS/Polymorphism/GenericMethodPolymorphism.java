public class GenericMethodPolymorphism {
    // One method works for any type
    static <T> void printTwice(T value) {
        System.out.println(value);
        
    }

    public static void main(String[] args) {
        printTwice(10);
        printTwice("Hello");
        printTwice(2.5);
    }
}
