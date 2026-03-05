// Given two sorted arrays of sizes m and n respectively, the task is to find the element that would be at the

// k-th position in the final sorted array formed by merging these two arrays.
// Input: a[] = [2, 3, 6, 7, 9], b[] = [1, 4, 8, 10], k = 5
// Output: 6
// Explanation: The final sorted array is [1, 2, 3, 4, 6, 7, 8, 9, 10] The 5th element is 6
import java.util.Scanner;

public class _40 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array1 : ");
        int m = sc.nextInt();

        System.out.print("Enter size of array2 : ");
        int n = sc.nextInt();

        int[] arr1 = new int[m];
        int[] arr2 = new int[n];

        for (int i = 0; i < m; i++) {
            System.out.print("Enter arr1[" + i + "] : ");
            arr1[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr2[" + i + "] : ");
            arr2[i] = sc.nextInt();
        }

        int i = 0;
        int j = 0;
        int k = 0;

        int[] result = new int[m + n];

        while (i < m && j < n) {
            if (arr1[i] < arr2[j]) {
                result[k] = arr1[i];
                i++;
            } else {
                result[k] = arr2[j];
                j++;
            }
            k++;
        }

        while (i < m) {
            result[k] = arr1[i];
            i++;
            k++;
        }

        while (j < n) {
            result[k] = arr2[j];
            j++;
            k++;
        }

        System.out.print("Enter position k : ");
        int pos = sc.nextInt();

        System.out.println("Kth element is : " + result[pos - 1]);
    }
}
