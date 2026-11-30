/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if matrix is dense (few zeros)
*/

public class dense_check {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 0, 6},
            {7, 8, 9}
        };

        int zeroCount = 0, total = arr.length * arr[0].length;

        for (int[] row : arr) {
            for (int val : row) {
                if (val == 0) zeroCount++;
            }
        }

        System.out.println("Is dense matrix? " + (zeroCount < total / 2));
    }
}
