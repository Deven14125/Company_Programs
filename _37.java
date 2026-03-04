
import java.util.Scanner;

public class _37 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        int[] freq = new int[100];
        int duplicateCount = 0;

        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 1) {
                duplicateCount++;
            }
        }
        System.out.println("Number of duplicate elements = " + duplicateCount);
    }
}
