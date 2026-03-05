
import java.util.Scanner;

public class _50 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array :");
        int n = sc.nextInt();

        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
		
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter nums[" + i + "] :");
            nums[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            currentSum += nums[i];
            maxSum = Math.max(maxSum, currentSum);
            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        System.out.print("Max Subarray Sum = " + maxSum);
    }
}
