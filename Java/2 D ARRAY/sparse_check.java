/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if matrix is sparse (advanced logic)
*/

public class sparse_check {
    public static void main(String[] args) {
        int[][] arr = {
            {0, 0, 3},
            {0, 0, 0},
            {4, 0, 0}
        };

        int zeroCount = 0, total = arr.length * arr[0].length;

        for (int[] row : arr) {
            for (int val : row) {
                if (val == 0) zeroCount++;
            }
        }

        System.out.println("Is sparse matrix? " + (zeroCount > total / 2));
    }
}
