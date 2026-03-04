
import java.util.Scanner;

// Print a Pyramid Star Pattern
// Write a program to print a pyramid pattern of stars (*) using a for loop.
// Input: 5
// Output:
//     	   *
//       *	  *
//     *   *    *
//   *   *   *    *
// *   *   *    *   *
import java.util.Scanner;

public class _34 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter val of n : ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
