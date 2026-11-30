/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate determinant of 3x3 matrix
*/

public class det {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int determinant = arr[0][0] * (arr[1][1] * arr[2][2] - arr[1][2] * arr[2][1])
                        - arr[0][1] * (arr[1][0] * arr[2][2] - arr[1][2] * arr[2][0])
                        + arr[0][2] * (arr[1][0] * arr[2][1] - arr[1][1] * arr[2][0]);

        System.out.println("Determinant = " + determinant);
    }
}
