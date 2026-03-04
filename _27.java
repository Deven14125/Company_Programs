// Find Two Elements with Given Sum

// Given an array of numbers and a target value, find two numbers in the array whose sum equals the
// target.

// • Return the indices (positions) of these two numbers.
// • Indices start from 0.
// • Assume there is exactly one solution.

// Input: arr = [2, 4, 10, 6, 7] -> target = 6
// Output: [0, 1]

// Input: arr = [3, 5, 1, 7] -> target = 8
// Output: [2, 3]

import java.util.Scanner;

public class _27 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        int[] result = new int[2];

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arr[i] + arr[j] == target) {

                    result[0] = i;
                    result[1] = j;
                    break;

                }

            }

        }

        System.out.print("Indices:");
        System.out.println(result[0] + " , " + result[1]);
    }
}
