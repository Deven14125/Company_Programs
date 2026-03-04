// Find Nth Factor of a Number

// Given a positive integer n and an integer k, write a program to find the kᵗʰ factor of n.
// • Factors of a number are the positive integers that divide the number exactly.
// • Factors are considered in ascending order.
// • If the kᵗʰ factor does not exist, return -1.

// Input: n = 12, k = 1
// Output: 1

// Input: n = 12, k = 5
// Output: 6

// Input: n = 12, k = 3
// Output: 3

import java.util.Scanner;
import javax.sound.midi.Soundbank;

public class _24 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a val of n :");
        int n = sc.nextInt();

        int[] factor = new int[100];

        int j = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                factor[j++] = i;
            }
        }

        for (int i = 0; i < j; i++) {
            System.out.print(factor[i] + " ");
        }

        System.out.println("\n");
        System.out.print("Enter Which Factor you Want : ");
        int k = sc.nextInt();

        if (k <= 0 || k > j) {
            System.out.println("Invalid Value! Enter Correct Value");
        } else {
            System.out.println(k + "th Factor of Number " + n + " is " + factor[k-1]);
        }
    }
}
