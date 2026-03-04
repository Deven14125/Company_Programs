// Happy Number

// A Happy Number is a positive integer that eventually reaches 1 when repeatedly replaced by the sum
// of the squares of its digits.
// • If the process reaches 1, the number is Happy.
// • If the process enters a loop that does not include 1, the number is not Happy.

// Write a program to determine whether a given number is a Happy Number.

// Input: 19

// Explanation: 19 → 1² + 9² = 82
//  82 → 8² + 2² = 68
//  68 → 6² + 8² = 100
//  100 → 1² + 0² + 0² = 1

// Output: Happy Number

// Input: n = 4

// Explanation: 4 → 4² = 16
//  16 → 1² + 6² = 37
//  37 → 3² + 7² = 58
//  58 → 5² + 8² = 89
//  89 → 8² + 9² = 145
//  145 → 1² + 4² + 5² = 42
//  42 → 4² + 2² = 20
//  20 → 2² + 0² = 4

// Output: Not a Happy Number

import java.util.Scanner;

public class _29 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sq = n;

        System.out.print("Sequence: " + n + " ");

        while (true) {

            int sum = 0;
            int temp = sq;

            while (temp > 0) {

                int mod = temp % 10;
                sum += mod * mod;
                temp /= 10;

            }

            System.out.print(sum + " ");

            if (sum == 1) {

                System.out.println("\n" + n + " is a Happy Number.");
                break;

            }
            else if (sum == 4) {   // unhappy cycle detection

                System.out.println("\n" + n + " is not a Happy Number.");
                break;

            }

            sq = sum;
        }
    }
}
