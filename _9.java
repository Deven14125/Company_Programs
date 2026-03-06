
import java.util.Scanner;

public class _9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Amount Value :");
        int amount = sc.nextInt();

        int[] coins = {7,2,1};

        int count = 0;

        System.out.print("Breakdown: ");

        for (int i = 0; i < coins.length; i++) {

            while (amount >= coins[i]) {
                amount = amount - coins[i];
                count++;
                System.out.print(coins[i] + " ");
            }
        }

        System.out.println();
        System.out.println("Minimum coins needed: " + count);
    }
}
