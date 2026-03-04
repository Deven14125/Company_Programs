// Sentence Similarity Ranking Based on a Secret Word You are given a secret code word and a list of sentences.

// Your task is to analyse each sentence and calculate how closely it matches the secret word based on the

// following conditions: Matching Conditions

// For each word in a sentence, compare it with the secret word:
// 1. Length must be the same as the secret word
// 2. Characters must match
// 3. Positions of matching characters must be the same
// 4. Comparison is case-insensitive
// Each matching character at the correct position increases the similarity score by 1.

// Overall Task
// • Calculate the total similarity score for each sentence
// • Store all similarity scores in an array
// • Sort the sentences in descending order of similarity
// • Return the final decoded string by joining sentences according to their similarity rank

// Input:
// Secret Word = "cat"

// Sentences = [ "I love my pet",
//  "A car ran fast",
//  "He bought a hat",
//  "The cat sat on the mat"]

// Word Compared with "cat" Matching Score

// The No match 0 -> Cat All letters & positions match 3
// Sat 'a' and 't' match in position 2
// On Length mismatch 0
// The No match 0
// Mat 'a' and 't' match in position 2

// Total Similarity = 7
// Similarly, similarity scores for all sentences: [7, 3, 2, 1]

// Output:
// Final Decoded String = "The cat sat on the mat A car ran fast He bought a hat I love my pet"
import java.util.Scanner;

public class _5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Secret Word :");
        String secretWord = sc.nextLine();

        System.out.print("Enter Size of String Array: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] sentence = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Sentence[" + i + "] : ");
            sentence[i] = sc.nextLine();
        }

        for (int i = 0; i < n; i++) {
            System.out.println(sentence[i]);
        }

        int[] score = new int[n];

        for (int i = 0; i < n; i++) {

            String[] words = sentence[i].split(" ");
            int totalScore = 0;

            for (String word : words) {

                if (word.length() == secretWord.length()) {

                    for (int j = 0; j < secretWord.length(); j++) {

                        if (Character.toLowerCase(word.charAt(j))
                                == Character.toLowerCase(secretWord.charAt(j))) {
                            totalScore++;
                        }
                    }
                }
            }

            score[i] = totalScore;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (score[j] < score[j + 1]) {

                    // swap score
                    int tempScore = score[j];
                    score[j] = score[j + 1];
                    score[j + 1] = tempScore;

                    // swap sentence
                    String tempSentence = sentence[j];
                    sentence[j] = sentence[j + 1];
                    sentence[j + 1] = tempSentence;
                }
            }
        }

        String decoded = "";

        for (int i = 0; i < n; i++) {
            decoded += sentence[i] + " ";
        }

        System.out.println("Final Decoded String:");
        System.out.println(decoded.trim());
    }
}
