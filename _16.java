
import java.util.Scanner;

public class _16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter val of n :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter arr[" + i + "] :");
            arr[i] = sc.nextInt();
        }

        int[] freq = new int[n + 1];
        int Repeated = 0;

        for (int i = 0; i < n; i++) {
            freq[arr[i]]++;
            if (freq[arr[i]] > 1) {
                System.out.println("Repeated Number = " + arr[i]);
                return;
            }
        }

        // System.out.println("");
        // for (int i = 0; i < n + 1; i++) {
        //     if (freq[i] > 1) {
        //         Repeated = i;
        //         break;
        //     }
        // }
        // System.out.println("Repeated Number = " + Repeated);
    }
}
