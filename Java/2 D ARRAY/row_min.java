/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Find minimum element in each row
*/

public class row_min {
    public static void main(String[] args) {
        int[][] arr = {
            {3, 7, 2},
            {9, 1, 5},
            {4, 6, 8}
        };

        for (int i = 0; i < arr.length; i++) {
            int minVal = arr[i][0];
            for (int j = 1; j < arr[i].length; j++) {
                if (arr[i][j] < minVal) minVal = arr[i][j];
            }
            System.out.println("Row " + (i+1) + " min = " + minVal);
        }
    }
}
