/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Find LCM of each row
*/

public class row_lcm {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

    public static void main(String[] args) {
        int[][] arr = {
            {4, 6, 8},
            {5, 10, 15},
            {7, 14, 21}
        };

        for (int i = 0; i < arr.length; i++) {
            int rowLcm = arr[i][0];
            for (int j = 1; j < arr[i].length; j++) {
                rowLcm = lcm(rowLcm, arr[i][j]);
            }
            System.out.println("Row " + (i+1) + " LCM = " + rowLcm);
        }
    }
}
