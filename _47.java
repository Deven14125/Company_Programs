// Given a string S and a character ‘c’, the task is to count the occurrence of the given character in the

// string.
// Input: S = “geeksforgeeks” and c = ‘e’
// Output: 4
// Explanation: ‘e’ appears four times in str
import java.util.Scanner;

public class _47 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String :");
        String st = sc.nextLine().toLowerCase();

        System.out.print("Enter a Character You want to find Occurence:");
        char c = sc.nextLine().charAt(0);

        int n = st.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = st.charAt(i);

            if (ch == c) {
                count++;
            }
        }
        System.out.println("Total Occurences of " + c + " is " + count);
    }
}
