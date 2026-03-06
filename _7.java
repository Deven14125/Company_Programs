// Simqual String Problem

// Two strings are called Simqual strings if they satisfy the following conditions:
// 1. Both strings must have the same length
// 2. Both strings must contain the same characters
// 3. The frequency of each character must be equal in both strings
// 4. Order of characters does not matter
// The program should check whether the given two strings are Simqual or Not Simqual.
// Input: String 1 = "listen"
//  String 2 = "silent"
// Output: Strings are Simqual
// Input: String 1 = "hello"
//  String 2 = "world"
public class _7 {

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        if (isSimqual(s1, s2)) {
            System.out.println("Strings are Simqual");
        } else {
            System.out.println("Strings are Not Simqual");
        }
    }

    public static boolean isSimqual(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            freq[s1.charAt(i) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }
}