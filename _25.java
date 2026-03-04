// Arrange Array Elements in Ascending and Descending Order
// Given an array of integers, write a program to sort the array elements in:
// • Ascending order (smallest to largest)
// • Descending order (largest to smallest)
// The program should display the sorted array in both orders.
// Input: Array = [4, 2, 7, 1]
// Output: Ascending Order: [1, 2, 4, 7]

// Descending Order: [7, 4, 2, 1]
// Input: Array = [10, 5, 3, 8, 2]
// Output: Ascending Order: [2, 3, 5, 8, 10]
//  Descending Order: [10, 8, 5, 3, 2]
import java.util.Scanner;

public class _25 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a val of n : ");
        int n = sc.nextInt();

        int[] arr = new int[100];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] : ");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {

                if (arr[i] > arr[j]) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }

            }
        }

        // Ascending Order
        System.out.print("Ascending Order: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        // Descending Order
        System.out.print("Descending Order: ");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

    }
}
