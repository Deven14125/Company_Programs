
import java.util.Scanner;

public class _51 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of first array: ");
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter the size of second array: ");
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] merged = new int[n1 + n2];

        int k = 0;

        // copy first array
        for (int i = 0; i < n1; i++) {
            merged[k++] = arr1[i];
        }

        // copy second array
        for (int i = 0; i < n2; i++) {
            merged[k++] = arr2[i];
        }

        // replace duplicates with 0
        for (int i = 0; i < merged.length; i++) {

            for (int j = 0; j < i; j++) {

                if (merged[i] == merged[j]) {
                    merged[i] = 0;
                    break;
                }
            }
        }

        System.out.print("Merged array: ");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i] + " ");
        }
    }
}
