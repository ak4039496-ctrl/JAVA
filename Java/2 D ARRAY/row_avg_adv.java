/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate average of each row and overall average
*/

public class row_avg_adv {
    public static void main(String[] args) {
        int[][] arr = {
            {2, 4, 6},
            {1, 3, 5},
            {7, 8, 9}
        };

        int total = 0, count = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
                total += arr[i][j];
                count++;
            }
            double avg = (double) sum / arr[i].length;
            System.out.println("Row " + (i+1) + " average => " + avg);
        }
        System.out.println("Overall average = " + (double) total / count);
    }
}
