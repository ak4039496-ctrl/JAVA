/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Check if matrix is a magic square
*/

public class magic {
    public static void main(String[] args) {
        int[][] arr = {
            {2, 7, 6},
            {9, 5, 1},
            {4, 3, 8}
        };

        int n = arr.length;
        int sumDiag1 = 0, sumDiag2 = 0;

        for (int i = 0; i < n; i++) {
            sumDiag1 += arr[i][i];
            sumDiag2 += arr[i][n - 1 - i];
        }

        boolean isMagic = (sumDiag1 == sumDiag2);
        for (int i = 0; i < n && isMagic; i++) {
            int rowSum = 0, colSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += arr[i][j];
                colSum += arr[j][i];
            }
            if (rowSum != sumDiag1 || colSum != sumDiag1) {
                isMagic = false;
            }
        }

        System.out.println("Is magic square? " + isMagic);
    }
}
