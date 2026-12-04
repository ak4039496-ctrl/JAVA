/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate sum of each row and overall sum
*/

public class row_sum_adv {
    public static void main(String[] args) {
        int[][] arr = {
            {2, 4, 6},
            {1, 3, 5},
            {7, 8, 9}
        };

        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                rowSum += arr[i][j];
                total += arr[i][j];
            }
            System.out.println("Row " + (i+1) + " sum = " + rowSum);
        }
        System.out.println("Total sum = " + total);
    }
}
