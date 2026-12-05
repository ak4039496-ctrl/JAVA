/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Subtract two matrices
*/

public class sub {
    public static void main(String[] args) {
        int[][] a = {
            {5, 6, 7},
            {8, 9, 10}
        };

        int[][] b = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] diff = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                diff[i][j] = a[i][j] - b[i][j];
            }
        }

        System.out.println("Matrix subtraction result:");
        for (int[] row : diff) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}
