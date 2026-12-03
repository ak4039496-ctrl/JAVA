/*
Author: Amit Gupta
Date: 09-Oct-2026
Program: row_odd.java
Purpose: Print odd numbers in each row
*/

public class row_odd {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " odds = ");
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] % 2 != 0) {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
