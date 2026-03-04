// Rearrange Array Alternately

// Given an array of even length, rearrange the elements such that:
// • Elements from the first half and second half are placed alternately.
// • The first element comes from the first half, the next from the second half, and so on.

// Input: [1, 2, 3, 4, 5, 6]
// Output: [1, 4, 2, 5, 3, 6]

// Input: [10, 20, 30, 40]
// Output: [10, 30, 20, 40]

import java.util.Scanner;

public class _28 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array (even): ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] : ");
            arr[i] = sc.nextInt();
        }

        int mid = n / 2;
        int k = 0;

        for (int i = 0; i < mid; i++) {

            result[k++] = arr[i];       // first half
            result[k++] = arr[mid + i]; // second half

        }

        System.out.println("Rearranged Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}