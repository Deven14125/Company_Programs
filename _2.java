// Find Maximum, Second Maximum, Minimum, and Second Minimum from an Array

// This program takes an array of integers as input and identifies:
// • the Maximum element,
// • the Second Maximum element,
// • the Minimum element, and
// • the Second Minimum element.

// The array must contain at least four distinct elements to determine all four values correctly.

// Input: Array = [10, 5, 20, 8, 15]
// Output: Maximum = 20
//  Second Maximum = 15
//  Minimum = 5
//  Second Minimum = 8

// Input: Array = [3, 7, 1, 9, 4]
// Output: Maximum = 9
//  Second Maximum = 7
//  Minimum = 1
//  Second Minimum = 3

import java.util.Scanner;

public class _2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        if (n < 4) {
            System.out.println("Array must contain at least 4 elements.");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int num : arr) {

            // For Maximum & Second Maximum
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }

            // For Minimum & Second Minimum
            if (num < min) {
                secondMin = min;
                min = num;
            } else if (num < secondMin && num != min) {
                secondMin = num;
            }
        }

        if (secondMax == Integer.MIN_VALUE || secondMin == Integer.MAX_VALUE) {
            System.out.println("Array must contain at least four DISTINCT elements.");
        } else {
            System.out.println("Maximum: " + max);
            System.out.println("Second Maximum: " + secondMax);
            System.out.println("Minimum: " + min);
            System.out.println("Second Minimum: " + secondMin);
        }

        sc.close();
    }
}