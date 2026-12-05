/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if matrix is a unit matrix (identity)
*/

public class unit {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
        };

        boolean isUnit = true;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if ((i == j && arr[i][j] != 1) || (i != j && arr[i][j] != 0)) {
                    isUnit = false;
                }
            }
        }

        System.out.println("Is unit matrix? " + isUnit);
    }
}
