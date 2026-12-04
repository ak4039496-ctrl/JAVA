/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Swap multiple rows in a matrix 
*/

public class row_swap_adv {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, 11, 12}
        };

        // Swap row 1 with row 4
        int r1 = 0, r2 = 3;
        int[] temp = arr[r1];
        arr[r1] = arr[r2];
        arr[r2] = temp;

        System.out.println("Matrix after advanced row swap:");
        for (int[] row : arr) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}
