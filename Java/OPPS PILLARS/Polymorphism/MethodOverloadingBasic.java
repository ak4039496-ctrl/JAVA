public class MethodOverloadingBasic {
    // Same method name, different parameter types
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3)); // int version
        System.out.println(add(2.5, 3.5)); // double version
    }
}
