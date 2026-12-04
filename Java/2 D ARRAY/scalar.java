/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Multiply matrix by a scalar
*/

public class scalar {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2},
            {3, 4}
        };

        System.out.println("Matrix after scalar multiplication:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] * 5 + " ");
            }
            System.out.println();
        }
    }
}
