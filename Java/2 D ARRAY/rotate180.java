/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Rotate matrix by 180 degrees
*/

public class rotate180 {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = arr.length;
        int[][] rotated = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[n - 1 - i][n - 1 - j] = arr[i][j];
            }
        }

        System.out.println("Matrix rotated 180°:");
        for (int[] row : rotated) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
