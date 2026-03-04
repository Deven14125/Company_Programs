// Next Greater Element

// Given an array of integers arr[], find the Next Greater Element (NGE) for each element in the array, in
// the order of their appearance.

// The Next Greater Element for an element is defined as:

// • The first element to the right of it that is greater than the current element.
// • If no such element exists, return -1 for that position.

// Input: arr[] = [1, 3, 2, 4]
// Output: [3, 4, 4, -1]

// Explanation
// • Next greater of 1 → 3
// • Next greater of 3 → 4
// • Next greater of 2 → 4
// • No greater element after 4 → -1

// Input: arr[] = [6, 8, 0, 1, 3]
// Output: [8, -1, 1, 3, -1]

// Explanation
// • Next greater of 6 → 8
// • No greater element after 8 → -1
// • Next greater of 0 → 1
// • Next greater of 1 → 3
// • No greater element after 3 → -1

import java.util.Scanner;

public class _22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Size of array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] :");
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
        	boolean isFound = false;
            for (int j = i + 1; j < n; j++) {
                if (arr[i] < arr[j]) {
                    arr[i] = arr[j];
                    isFound = true;
                    break;
                }
            }
            if (!isFound) {
                arr[i] = -1;
            }
            if (i == n - 1) {
                arr[i] = -1;
                break;
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
