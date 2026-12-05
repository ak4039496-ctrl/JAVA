/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if matrix equals its transpose 
*/

public class transpose_check {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {2, 5, 6},
            {3, 6, 9}
        };

        boolean isTransposeEqual = true;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] != arr[j][i]) {
                    isTransposeEqual = false;
                    break;
                }
            }
        }

        System.out.println("Matrix equals its transpose? " + isTransposeEqual);
    }
}
