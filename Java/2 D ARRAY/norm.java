/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate Frobenius norm of a matrix
*/

public class norm {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2},
            {3, 4}
        };

        double sumSq = 0;
        for (int[] row : arr) {
            for (int val : row) {
                sumSq += val * val;
            }
        }

        double norm = Math.sqrt(sumSq);
        System.out.println("Frobenius norm => " + norm);
    }
}
