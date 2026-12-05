/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate sum of upper triangular matrix
*/

public class upper_sum {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
        }

        System.out.println("Upper triangular sum = " + sum);
    }
}
