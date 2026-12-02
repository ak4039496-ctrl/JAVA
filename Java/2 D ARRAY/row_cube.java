/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print cube numbers in each row
*/

public class row_cube {
    static boolean isCube(int n) {
        int root = (int)Math.round(Math.cbrt(n));
        return root * root * root == n;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {8, 9, 27},
            {64, 20, 125},
            {30, 216, 343}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " cubes => ");
            for (int j = 0; j < arr[i].length; j++) {
                if (isCube(arr[i][j])) System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
