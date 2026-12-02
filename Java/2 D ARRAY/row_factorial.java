/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print factorial of each element row-wise
*/

public class row_factorial {
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        return fact;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {3, 4, 5},
            {2, 6, 3},
            {1, 7, 2}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " factorials = ");
            for (int j = 0; j < arr.length; j++) {
                System.out.print(factorial(arr[i][j]) + " ");
            }
            System.out.println();
        }
    }
}
