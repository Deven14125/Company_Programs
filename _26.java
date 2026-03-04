// Simple Calculator

// This program acts like a basic calculator, similar to the one on a mobile phone.
// It is designed in such a way that anyone—even a person who does not know coding—can understand
// how it works.

// The calculator:
// • Takes two numbers from the user
// • Asks the user what calculation to perform
// • Performs the calculation
// • Shows the final answer

// Input: First number: 8 , Second number: 4 , Operation: *
// Output: 32

import java.util.Scanner;

public class _26 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter Second Number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter Operation (+, -, *, /): ");
        char op = sc.next().charAt(0);

        double result = 0;

        switch(op) {

            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if(num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Division by zero not allowed");
                    return;
                }
                break;

            default:
                System.out.println("Invalid Operation");
                return;
        }

        System.out.println("Result = " + result);
    }
}