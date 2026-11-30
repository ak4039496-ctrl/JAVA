/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Count occurrences of a given number in a matrix
*/

public class count {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {2, 3, 2},
            {4, 2, 5}
        };

        int target = 2;
        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    cnt++;
                }
            }
        }

        System.out.println("Occurrences of " + target + " = " + cnt);
    }
}
