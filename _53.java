// Given a string and write a C program to count the number of vowels and consonants in this string.

// Input: str = "geeks for geeks"
// Output:
// Vowels: 5
// Consonants: 8
import java.util.Scanner;

public class _53 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String :");
        String st = sc.nextLine().toLowerCase();

        int n = st.length();

        int Vowel = 0;
        int Consonant = 0;

        for (int i = 0; i < n; i++) {
            char ch = st.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    Vowel++;
                } else {
                    Consonant++;
                }
            }
        }

        System.out.println("Vowels = " + Vowel);
        System.out.println("Consonants = " + Consonant);
    }
}
