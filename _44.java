import java.util.Scanner;

public class _44 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount (P): ");
        double P = sc.nextDouble();

        System.out.print("Enter annual interest rate (R): ");
        double R = sc.nextDouble();

        System.out.print("Enter loan tenure in months (N): ");
        int N = sc.nextInt();

        double r = R / (12 * 100);   // monthly interest rate

        double emi = (P * r * Math.pow(1 + r, N))
                / (Math.pow(1 + r, N) - 1);

        System.out.printf("The EMI per month is: %.2f", emi);

        sc.close();
    }
}
