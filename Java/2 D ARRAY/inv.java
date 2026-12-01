/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Find inverse of a 2x2 matrix
*/

public class inv {
    public static void main(String[] args) {
        double[][] arr = {
            {4, 7},
            {2, 6}
        };

        double det = arr[0][0] * arr[1][1] - arr[0][1] * arr[1][0];

        if (det == 0) {
            System.out.println("Inverse does not exist (determinant = 0)");
            return;
        }

        double[][] inv = {
            {arr[1][1] / det, -arr[0][1] / det},
            {-arr[1][0] / det, arr[0][0] / det}
        };

        System.out.println("Inverse matrix:");
        for (double[] row : inv) {
            for (double val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}
