// Check Perfect Number

// A perfect number is a positive integer that is equal to the sum of its positive divisors, excluding the
// number itself.

// Given an integer num, determine whether it is a perfect number.
// • Return true if num is a perfect number
// • Return false otherwise

// The solution should run in O(√n) time complexity and O(1) Space Complexity

// Input: num = 28
// Output: true

// Input: num = 7
// Output: false

import java.util.Scanner;

public class _18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 1;

        System.out.print("Enter val of n: ");
        int n = sc.nextInt();

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;

                if (i != n / i) {
                    sum += n / i;
                }
            }
        }
        System.out.println("Sum = " + sum);
    }
}
