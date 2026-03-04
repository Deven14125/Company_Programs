// Sum of Largest and Second Largest Elements in an Array

// A program was written to find the sum of the largest and the second largest elements in a given array
// of integers.
// • The array must be processed without sorting its elements.
// • The solution must run in O(n) time complexity, where n is the number of elements in the array.
// The program scans the array only once to identify the two largest values and then computes
// their sum.
// Input: [4, 1, 9, 3, 7]
// Output: 16
// Input: [10, 5, 8, 20, 15]
// Output: 35
import java.util.Scanner;

public class _38 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest) {
                secondLargest = arr[i];
            }

        }

        int sum = largest + secondLargest;

        System.out.println("Sum of largest and second largest = " + sum);

    }
}
