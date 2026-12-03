/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print square numbers in each row
*/

public class row_square {
    static boolean isSquare(int n) {
        int root = (int)Math.sqrt(n);
        return root * root == n;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {4, 7, 9},
            {16, 20, 25},
            {30, 36, 49}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " squares = ");
            for (int j = 0; j < arr[i].length; j++) {
                if (isSquare(arr[i][j])) System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
