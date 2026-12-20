package Ct_2_question.vowelcount_1no;

import java.util.Scanner;

public class VowelWordCounter {

    // Manually count vowels in a single word
    public static int countVowels(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            char ch = Character.toLowerCase(word.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String currentWord = "";
        String highestWord = "";
        String lowestWord = "";

        int maxVowels = -1;
        int minVowels = Integer.MAX_VALUE;

        // Append a space at the end so the last word is processed too
        String padded = sentence + " ";

        for (int i = 0; i < padded.length(); i++) {
            char ch = padded.charAt(i);

            // Split words by whitespace (and strip common punctuation if attached)
            if (ch != ' ' && ch != '\t') {
                if (Character.isLetter(ch)) {
                    currentWord += ch;
                }
            } else {
                if (currentWord.length() > 0) {
                    int vCount = countVowels(currentWord);

                    if (vCount > maxVowels) {
                        maxVowels = vCount;
                        highestWord = currentWord;
                    }

                    if (vCount < minVowels) {
                        minVowels = vCount;
                        lowestWord = currentWord;
                    }

                    currentWord = ""; // Reset for next word
                }
            }
        }

        if (maxVowels == -1) {
            System.out.println("No valid words found in the sentence.");
        } else {
            System.out.println("Word with highest vowels: \"" + highestWord + "\" (Vowels: " + maxVowels + ")");
            System.out.println("Word with lowest vowels:  \"" + lowestWord + "\" (Vowels: " + minVowels + ")");
        }

        sc.close();
    }
}
