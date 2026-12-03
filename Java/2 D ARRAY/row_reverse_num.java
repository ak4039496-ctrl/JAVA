/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Reverse digits of each element row-wise
*/

public class row_reverse_num {
    static int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {12, 34, 56},
            {78, 90, 11},
            {22, 33, 44}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " reversed = ");
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(reverse(arr[i][j]) + " ");
            }
            System.out.println();
        }
    }
}
