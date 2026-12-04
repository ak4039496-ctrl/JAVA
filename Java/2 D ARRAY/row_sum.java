
// Purpose: Print sum of each row in a 2D array

public class row_sum {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < arr.length; i++) {
            int rowTotal = 0;
            for (int j = 0; j < arr[i].length; j++) {
                rowTotal += arr[i][j];
            }
            System.out.println("Row " + (i+1) + " sum = " + rowTotal);
        }
    }
}
