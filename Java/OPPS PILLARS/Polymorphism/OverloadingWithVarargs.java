public class OverloadingWithVarargs {
    // Accepts any number of integers
    static int sum(int... nums) {
        int total = 0;
        for (int n : nums) total += n;      // add each value
        return total;
    }

    public static void main(String[] args) {
        System.out.println(sum());              // 0
        System.out.println(sum(1, 2));          // 3
        System.out.println(sum(1, 2, 3, 4));    // 10
    }
}
