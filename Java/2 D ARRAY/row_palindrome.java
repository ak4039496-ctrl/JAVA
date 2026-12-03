/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print palindrome numbers in each row
*/

public class row_palindrome {
    static boolean isPalindrome(int n) {
        int rev = 0, temp = n;
        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        return rev == n;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {121, 34, 44},
            {123, 454, 22},
            {11, 78, 99}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " palindromes = ");
            for (int j = 0; j < arr[i].length; j++) {
                if (isPalindrome(arr[i][j])) {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
