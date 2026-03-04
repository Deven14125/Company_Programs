
import java.util.Scanner;

public class _21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int n = sc.nextInt();

        int fact = 1;

        int countZero = 0;

        for (int i = n; i >= 1; i--) {
            fact = fact * i;
        }
        System.out.println("Factorial of " + n + " is = " + fact);

        int temp = fact;

        while (temp != 0) {
            int rem = temp % 10;
            if (rem == 0) {
                countZero++;
            } else {
                break;
            }
            temp /= 10;
        }

        System.out.println("Number of Zeroes in Factorial of " + n + " is " + countZero);
    }
}
