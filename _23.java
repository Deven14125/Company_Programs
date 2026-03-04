// Display Fibonacci Sequence

// Write a C program to display the Fibonacci sequence up to n terms.
// The Fibonacci sequence is defined as a series of numbers where:

// • The first two terms are 0 and 1
// • Each subsequent term is the sum of the previous two terms

// Input: n = 5
// Output: 0 1 1 2 3
import java.util.Scanner;

public class _23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a val of n :");
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
