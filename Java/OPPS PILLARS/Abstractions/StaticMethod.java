// Static method in abstract class
public class StaticMethod {
    static abstract class MathUtil {
        static int square(int n) {
            return n * n;
        }
    }

    public static void main(String[] args) {
        System.out.println(MathUtil.square(5));
    }
}
