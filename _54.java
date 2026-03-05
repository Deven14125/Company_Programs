// Given a string that contains both upper and lower case characters in it. The task is to count a number of

// upper and lower case characters in it
// Input: Introduction to Python
// Output: Lower Case characters : 18
// Upper case characters : 2
import java.util.Scanner;

public class _54 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String :");
        String st = sc.nextLine();

        int n = st.length();

        int countUpperCase = 0;
        int countLowerCase = 0;

        for (int i = 0; i < n; i++) {
            char ch = st.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                countLowerCase++;
            } else if (ch >= 'A' && ch <= 'Z') {
                countUpperCase++;
            }
        }
        System.out.println("\n");
        System.out.println("UpperCase Count = " + countUpperCase + " LowerCase Count = " + countLowerCase);
    }
}
