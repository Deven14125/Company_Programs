// Jump Game – Reach the Last Index
// You are given an integer array nums where each element represents the maximum jump length from
// that position.

// • You start at the first index (index 0).
// • From any index, you can jump forward up to the number of steps given by the value at that
// index.
// • Determine whether it is possible to reach the last index of the array.
// The program should return:
// • True if the last index can be reached
// • False otherwise

// Input: nums = [2, 3, 1, 1, 4]
// Explanation
// • Jump from index 0, Value (2) → index 2, Value(1)
// • Jump from index 2, Value (1) → index 3, Value(1)
// • Jump from index 3, Value (1) → index 4, (Last Index)
// Output: True

// Input: nums = [3, 2, 1, 0, 4]
// Explanation
// • You reach index 3, but the value is 0
// • No further jump is possible
// Output: False
import java.util.Scanner;

public class _13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a size of array :");
        int n = sc.nextInt();

		int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
        }
		
		int i = 0;
		
		while(i < n){
			int val = arr[i];
			
			i+=val;
		}
		if(i == n-1){
			System.out.println("Reached Last Index Successfully");
		}
		else{
			System.out.println("Not Reached Last Index");
		}
    }
}
