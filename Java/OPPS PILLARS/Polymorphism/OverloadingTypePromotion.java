public class OverloadingTypePromotion {
    static void show(int x) {
        System.out.println("int version");
        System.out.println(x);
    }

    static void show(long x) {
        System.out.println("long version");
    }

    public static void main(String[] args) {
        byte b = 5;
        show(b); // byte is promoted to int (closest match)
        show(5L); // exact long match
        show('A'); // char is promoted to int
    }
}
