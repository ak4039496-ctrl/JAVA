/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Find GCD of each row
*/

public class row_gcd {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {12, 18, 24},
            {5, 10, 15},
            {7, 14, 21}
        };

        for (int i = 0; i < arr.length; i++) {
            int rowGcd = arr[i][0];
            for (int j = 1; j < arr[i].length; j++) {
                rowGcd = gcd(rowGcd, arr[i][j]);
            }
            System.out.println("Row " + (i+1) + " GCD = " + rowGcd);
        }
    }
}
