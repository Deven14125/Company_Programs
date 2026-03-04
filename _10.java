// Check for Balanced Brackets

// Write a program to check whether a given expression containing brackets is balanced or not.
// Allowed Brackets
// ( ) { } [ ]

// Balancing Rules
// • Every opening bracket must have a corresponding closing bracket
// • Brackets must be closed in the correct order
// • Mixed types of brackets are allowed

// The program should return whether the expression is Balanced or Not Balanced.

// Input: Expression = "{[()]}"
// Output: Balanced

// Input: Expression = "{[(])}"
// Output: Not Balanced



import java.util.Scanner;

public class _10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter val of n :");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        char[] stack = new char[n];
        int top = -1;

        System.out.print("Enter String Containt Bracket :");
        String str = sc.nextLine();

        boolean isBalanced = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Push opening brackets
            if (ch == '{' || ch == '[' || ch == '(') {
                top++;
                stack[top] = ch;
            } else if (ch == '}' || ch == ']' || ch == ')') {
                if ((ch == '}' && stack[top] == '{')
                        || (ch == ']' && stack[top] == '[')
                        || (ch == ')' && stack[top] == '(')) {

                    top--;
                } else {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (isBalanced && top == -1) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}
