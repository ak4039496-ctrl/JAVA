/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Calculate trace of a square matrix
*/

public class trace {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int trace = 0;
        for (int i = 0; i < arr.length; i++) {
            trace += arr[i][i];
        }

        System.out.println("Trace = " + trace);
    }
}
