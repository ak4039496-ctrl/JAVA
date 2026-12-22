public class StaticInterfaceMethod {
    interface MathOps {
        static int square(int x) {
            return x * x;
        } // static method
    }

    interface Converter {
        static double cToF(double c) {
            return c * 9 / 5 + 32;
        }
    }
    public static void main(String[] args) {
        System.out.println(MathOps.square(5)); // static methods are called via interface name
        System.out.println(Converter.cToF(100));
    }
}
