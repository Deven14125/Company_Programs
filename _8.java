// Find the Second Largest Number (Without Sorting)

// Write a program that takes an array of integers as input and finds the second largest number in the
// array.

// 1. Sorting (built-in or manual) is not allowed.
// 2. Solve using scanning and comparisons only.

// Input: [5, 3, 8, 1, 2]
// Output: Second largest number is: 5

// Input: [7, 3, 8, 1, 5]
// Output: Second largest number is: 7



import java.util.Scanner;

public class _8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter val of n :");
		int n = sc.nextInt();
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		int[] arr = new int[n];
		
		for (int i = 0; i < n; i++) {
			System.out.print("Enter arr["+i+"] :");
			arr[i] = sc.nextInt();
		}
		
		for(int num:arr){
			if(num > largest){
				secondLargest = largest;
				largest = num;
			}
			else if(num > secondLargest && num != largest){
				secondLargest = num;
			}
		}
		
		System.out.println("Second Largest = "+secondLargest);
	}
}
