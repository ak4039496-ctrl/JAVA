// Program: Return Method

public class Square {

    int getSquare(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        Square s = new Square();

        System.out.println(s.getSquare(5));
    }
}