// Dominant Number in an Array

// A dominant number is a number whose frequency of occurrence in an array is strictly greater than the

// count of unique elements present in that array.
// You are given an integer array.
// Your task is to identify and return all dominant numbers from the array.

// Input: arr = [1, 2, 3, 1, 1, 4, 5, 1, 1, 1]
// Output: [1]
// Input: arr = {1, 1, 1, 2, 2, 2, 3}
// Output: [1, 2]

public class _1 {

    public static void main(String[] args) {

        int[] arr = {1, 1, 1, 2, 2, 2,3};
        int n = arr.length;

        // Find max value
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Max Number = " + max);

        // Frequency array
        int[] freq = new int[max + 1];
        int m = freq.length;

        // Count frequency (IMPORTANT: loop till n)
        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
        }

        // Find dominant numbers (freq > n/2)
        int[] dominantArray = new int[m];
        int k = 0;

        for (int i = 0; i < m; i++) {
            if (freq[i] > n / 2) {
                dominantArray[k++] = i;
            }
        }

        // Print dominant numbers
        System.out.print("Dominant Number: ");
        for (int i = 0; i < k; i++) {
            System.out.print(dominantArray[i] + " ");
        }
    }
}