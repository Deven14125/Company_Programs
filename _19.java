// Square Root of a Number (Sqrt(x))

// Given a non-negative integer x, write a program to compute and return the square root of x, rounded
// down to the nearest integer.

// Constraints
// • Do not use any built-in square root or exponent functions/operators.
// • The result must be the floor value of √x.
// The solution should run in O(log x) time complexity and O(1) Space Complexity

// Input: x = 4
// Output: 2

// Input: x = 8
// Output: 2
// Explanation: sqrt(8) = 2.828..., round down to 2

public class _19 {

    public static int mySqrt(int x) {

        if (x < 2) return x;

        int left = 1;
        int right = x / 2;
        int ans = 0;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            long square = (long) mid * mid;

            if (square == x) {
                return mid;
            }

            if (square < x) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int x = 8;

        System.out.println(mySqrt(x));
    }
}