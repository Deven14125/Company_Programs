// Given an array arr[], the task is to reverse the array. Reversing an array means rearranging the elements

// such that the first element becomes the last, the second element becomes second last and so on.
// Input: arr[] = {1, 4, 3, 2, 6, 5}
// Output: {5, 6, 2, 3, 4, 1}
import java.util.Scanner;

public class _46 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size :");
        int n = sc.nextInt();

        int i = 0;
        int j = n - 1;

        int[] arr = new int[n];

        for (int k = 0; k < n; k++) {
            System.out.print("Enter arr[" + k + "] :");
			arr[k] = sc.nextInt();
        }

        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        for (int k = 0; k < n; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}
