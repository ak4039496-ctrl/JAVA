/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Find maximum element in a matrix
*/

public class max {
    public static void main(String[] args) {
        int[][] arr = {
            {12, 45, 67},
            {89, 23, 56},
            {34, 78, 90}
        };

        int maxVal = arr[0][0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > maxVal) {
                    maxVal = arr[i][j];
                }
            }
        }

        System.out.println("Maximum element = " + maxVal);
    }
}
