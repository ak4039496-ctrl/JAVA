// Lambda with inheritance
public class lambda_hybrid {
    interface A {
        int calc(int x);
    }

    interface B extends A {
    }

    public static void main(String[] args) {
        A square = x -> x * x;
        System.out.println(square.calc(6));
    }
}
