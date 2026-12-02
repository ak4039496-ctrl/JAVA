/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate average of each row
*/

public class row_avg {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
            double avg = (double) sum / arr[i].length;
            System.out.println("Row " + (i+1) + " average => " + avg);
        }
    }
}
