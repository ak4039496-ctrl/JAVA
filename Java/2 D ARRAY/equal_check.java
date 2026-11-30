/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if two matrices are equal
*/

public class equal_check {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] b = {
            {1, 2, 3},
            {4, 5, 6}
        };

        boolean isEqual = true;
        if (a.length != b.length || a[0].length != b[0].length) {
            isEqual = false;
        } else {
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    if (a[i][j] != b[i][j]) {
                        isEqual = false;
                        break;
                    }
                }
            }
        }

        System.out.println("Matrices equal? " + isEqual);
    }
}
