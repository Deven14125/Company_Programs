// Find All Harmonious Substrings
// Objective

// The goal of the program is to generate a collection of all possible substrings from a given input string
// that satisfy the specific "Harmonious" criteria.
// The "Harmonious" Criteria
// For any individual substring to be included in the final list, the frequency of its characters must adhere
// to the following rule:
// The difference between the maximum character frequency and the minimum character frequency
// within that substring must be 0 or 1.
// Selection Logic:
// 1. Break the input string into every possible contiguous substring.
// 2. For each substring, calculate Max_Frequency - Min_Frequency.
// 3. If the result is <=1, add it to the output list.
// Input: String = "ABA"
// Output: [ "A", "B", "A", "AB", "BA", "ABA" ]
// Input: String = "AAAB"
// Output: [ "A", "A", "A", "B", "AA", "AA", "AB", "AAA", "AAB" ]
import java.util.Scanner;

public class _6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = "aabb";
        int n = str.length();

        for (int i = 0; i < n; i++) {

            int[] freq = new int[26]; // frequency array

            for (int j = i; j < n; j++) {

                char ch = str.charAt(j);
                freq[ch - 'a']++;   // update frequency

                int max = 0;
                int min = n + 1;

                for (int k = 0; k < 26; k++) {

                    if (freq[k] > 0) {
                        if (freq[k] > max) {
                            max = freq[k];
                        }
                        if (freq[k] < min) {
                            min = freq[k];
                        }
                    }
                }

                if (max - min <= 1) {
                    System.out.println(str.substring(i, j + 1));
                }
            }
        }
    }
}
