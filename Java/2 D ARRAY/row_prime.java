/*
Author: Amit Gupta
Date: 09-Oct-2026
Purpose: Print prime numbers in each row
*/

public class row_prime {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {2, 4, 5},
            {6, 7, 8},
            {9, 10, 11}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Row " + (i+1) + " primes = ");
            for (int j = 0; j < arr[i].length; j++) {
                if (isPrime(arr[i][j])) {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
