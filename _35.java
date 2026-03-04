// Maximum Sum of Contiguous Subarray of Size k

// Program Definition
// Given an array of integers arr[] and an integer k, find the maximum sum of any contiguous subarray of
// size k.
// • A contiguous subarray is a subarray with consecutive elements.
// • The program should return the largest sum possible among all subarrays of length k.

// Input: arr = [2, 1, 5, 1, 3, 2] , k = 3
// Output: Maximum sum = 9

// Explanation
// • Subarray [5, 1, 3] has the highest sum of 9.

// Input: arr = [1, 2, 3, 4, 5, 6] , k = 2
// Output: Maximum sum = 11

// Explanation
// • Subarray [5, 6] has the highest sum of 11.
import java.util.Scanner;

public class _35 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] :");
            arr[i] = sc.nextInt();
        }
        
		System.out.print("Enter val of k for subarray size :");
		int k = sc.nextInt();
		
		
    }
}
