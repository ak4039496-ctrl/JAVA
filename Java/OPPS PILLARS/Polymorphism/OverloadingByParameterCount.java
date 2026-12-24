public class OverloadingByParameterCount {
    static void greet() {
        System.out.println("Hello");
    }

    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    static void greet(String name, String city) {
        System.out.println("Hello " + name + " from " + city);
    }

    public static void main(String[] args) {
        greet(); // no parameter
        greet("Amit"); // one parameter
        greet("Amit", "Delhi"); // two parameters
    }
}
