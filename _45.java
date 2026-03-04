
import java.util.Scanner;

public class _45 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        int a = 0, b = 1, c;

        int[] arr = new int[n];

        // store fibonacci numbers
        for (int i = 0; i < n; i++) {

            arr[i] = a;

            c = a + b;
            a = b;
            b = c;

        }

        // print in reverse
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
