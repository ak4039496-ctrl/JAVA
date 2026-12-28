// Static method in interface
public class StaticMethod {
    interface Calculator {
        static int add(int a, int b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        System.out.println(Calculator.add(3, 4));
    }
}
