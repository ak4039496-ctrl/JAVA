public class OverloadingByDataType {
    static void show(int x) {
        System.out.println("int: " + x);
    }

    static void show(String x) {
        System.out.println("String: " + x);
    }

    static void show(double x) {
        System.out.println("double: " + x);
    }

    static void show(char x) {
        System.out.println("char: " + x);
    }

    public static void main(String[] args) {
        show(10);
        show("Java");
        show(3.14);
        show('A');
    }
}
