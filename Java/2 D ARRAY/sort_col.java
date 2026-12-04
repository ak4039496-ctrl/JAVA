/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Sort each column of a matrix in ascending order
*/

import java.util.Arrays;

public class sort_col {
    public static void main(String[] args) {
        int[][] arr = {
            {9, 2, 7},
            {4, 6, 1},
            {8, 3, 5}
        };

        int rows = arr.length;
        int cols = arr[0].length;

        for (int j = 0; j < cols; j++) {
            int[] col = new int[rows];
            for (int i = 0; i < rows; i++) {
                col[i] = arr[i][j];
            }
            Arrays.sort(col);
            for (int i = 0; i < rows; i++) {
                arr[i][j] = col[i];
            }
        }

        System.out.println("Matrix after column sorting:");
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
