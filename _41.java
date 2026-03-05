// Given the number of rows and columns, print the corresponding swastika pattern using loops.

// Note: The number of rows and columns should be the same and an odd number. This will generate a
// perfect swastika pattern.
import java.util.Scanner;

public class _41 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows (middle line count): ");
        int n = sc.nextInt();

        int mid = n / 2 + 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                if (
                    (i < mid && j == 1) || 
                    (i == mid) || 
                    (i == 1 && j > mid) || 
                    (i == n && j < mid) || 
                    (j == mid) || 
                    (i > mid && j == n)
                ) {
                    System.out.print(" * ");
                } 
                else {
                    System.out.print("   ");
                }

            }
            System.out.println();
        }

        sc.close();
    }
}