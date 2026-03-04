// Pivot Index

// Given an array of integers, write a program to find the pivot index.

// A pivot index is an index i in the array such that:
// 1. The sum of all elements to the left of i is equal to the sum of all elements to the right of i.
// 2. The element at the pivot index itself is not included in either sum.
// • If such an index exists, return the first pivot index found.
// • If no pivot index exists, print a message indicating that it was not found.

// Input: arr = [1, 7, 3, 6, 5, 6]
// Output: 3

// Explanation
// • Pivot index = 3
// • Left sum = 1 + 7 + 3 = 11
// • Right sum = 5 + 6 = 11
// • Both sums are equal, and pivot element 6 is excluded.

// Input: arr = [1, 2, 3]
// Output: Pivot index not found

// Explanation
// • No index satisfies the left and right sum condition.

public class _32 {

    public static int pivotIndex(int[] nums) {

        int n = nums.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        int cuSum = 0;

        for (int i = 0; i < n; i++) {

            int leftSum = cuSum;
            int rightSum = totalSum - cuSum - nums[i];

            if (leftSum == rightSum) {
                return i;
            }

            cuSum += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 7, 3, 6, 5, 6};

        System.out.println(pivotIndex(nums));
    }
}
