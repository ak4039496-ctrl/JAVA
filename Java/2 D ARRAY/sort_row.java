/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Sort each row of a matrix in ascending order
*/

import java.util.Arrays;

public class sort_row {
    public static void main(String[] args) {
        int[][] arr = {
            {9, 2, 7},
            {4, 6, 1},
            {8, 3, 5}
        };

        for (int i = 0; i < arr.length; i++) {
            Arrays.sort(arr[i]);
        }

        System.out.println("Matrix after row sorting:");
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
