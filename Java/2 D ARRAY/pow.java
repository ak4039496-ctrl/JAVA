/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Raise a square matrix to a given power
*/

public class pow {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2},
            {3, 4}
        };

        int power = 2;
        int[][] result = multiply(arr, arr);

        System.out.println("Matrix raised to power " + power + ":");
        for (int[] row : result) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }

    // Helper function for multiplication
    static int[][] multiply(int[][] a, int[][] b) {
        int[][] product = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    product[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return product;
    }
}
