// Given a 2D square matrix, find the sum of elements in Principal and Secondary diagonals. For example,
// consider the following 4 X 4 input matrix.

// Input: 4
// 1 2 3 4
// 4 3 2 1
// 7 8 9 6
// 6 5 4 3
// Output:
// Principal Diagonal: 16
// Secondary Diagonal: 20
import java.util.Scanner;

public class _52 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = {
            {1, 2, 3, 4},
            {4, 3, 2, 1},
            {7, 8, 9, 6},
            {6, 5, 4, 3}
        };

        int n = arr.length;
        int Principal_Diagonal = 0;
        int Secondary_Diagonal = 0;

        for (int i = 0; i < n; i++) {
            Principal_Diagonal += arr[i][i];
			Secondary_Diagonal += arr[i][n - i -1];
        }

        System.out.println("Principal Diagonal = " + Principal_Diagonal);
        System.out.println("Principal Diagonal = " + Secondary_Diagonal);
    }
}
