// Electricity Bill Calculator

// Write a program to calculate the electricity bill based on the number of units consumed, using the

// following slab rates:
// 1. First 30 units: ₹2.70 per unit
// 2. Next 70 units (31–100): ₹4.00 per unit
// 3. Next 100 units (101–200): ₹5.40 per unit
// 4. Above 200 units: ₹6.40 per unit

// Additional Rule:
// • If the total calculated bill is less than ₹125, set the bill to a minimum charge of ₹125.
// The program should:
// • Take the number of units consumed as input.
// • Calculate the total bill according to the slab rates.
// • Apply the minimum bill rule.
// • Print the final amount to be paid.

// Input: Units consumed = 50
// Output: Bill amount = ₹161.0

// Input: Units consumed = 20
// Output: Bill amount = ₹125.0

import java.util.Scanner;

public class _33 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 30) {
            bill = units * 2.70;
        } else if (units <= 100) {
            bill = (30 * 2.70) + ((units - 30) * 4.00);
        } else if (units <= 200) {
            bill = (30 * 2.70) + (70 * 4.00) + ((units - 100) * 5.40);
        } else {
            bill = (30 * 2.70) + (70 * 4.00) + (100 * 5.40) + ((units - 200) * 6.40);
        }

        // Minimum bill rule
        if (bill < 125) {
            bill = 125;
        }

        System.out.println("Total Electricity Bill = ₹" + bill);

    }
}
