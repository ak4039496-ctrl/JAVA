/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Rotate matrix by 270 degrees clockwise
*/

public class rotate270 {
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
                rotated[n - 1 - j][i] = arr[i][j];
            }
        }

        System.out.println("Matrix rotated 270°:");
        for (int[] row : rotated) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
