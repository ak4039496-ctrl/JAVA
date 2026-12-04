/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if a matrix is sparse (more zeros than non-zeros)
*/

public class sparse {
    public static void main(String[] args) {
        int[][] arr = {
            {0, 0, 3},
            {0, 0, 0},
            {4, 0, 0}
        };

        int zeroCount = 0, nonZeroCount = 0;

        for (int[] row : arr) {
            for (int val : row) {
                if (val == 0) zeroCount++;
                else nonZeroCount++;
            }
        }

        System.out.println("Is sparse matrix? " + (zeroCount > nonZeroCount));
    }
}
