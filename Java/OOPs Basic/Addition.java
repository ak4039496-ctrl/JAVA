// Program: Method with Parameter

public class Addition {

    void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    public static void main(String[] args) {

        Addition obj = new Addition();

        obj.add(10, 20);
    }
}