/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print perfect numbers in each row
*/

public class row_perfect {
    static boolean isPerfect(int n) {
        int sum = 1;
        for (int i = 2; i <= n/2; i++) {
            if (n % i == 0) sum += i;
        }
        return sum == n && n != 1;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {6, 28, 12},
            {496, 18, 20},
            {8128, 22, 24}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " perfects = ");
            for (int j = 0; j < arr[i].length; j++) {
                if (isPerfect(arr[i][j])) System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
