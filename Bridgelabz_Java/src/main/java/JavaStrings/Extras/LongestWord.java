/*
Longest Word - Java String Extras
Program to find the longest word in a given sentence.
Hint => Split the sentence into words by spaces and track the word with the maximum length.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Splits the sentence on spaces into an array of words and linearly scans to find the word with maximum length.

*/

import java.util.*;

public class LongestWord {

    /*
     * Method to find and return the longest word in a sentence.
     */
    public static String findLongestWord(String sentence) {

        /*
         * Split the sentence into words using space as delimiter and
         * initialize longestWord with the first word.
         */
        String[] words = sentence.split(" ");

        String longestWord = words[0];

        /*
         * Compare each subsequent word's length against longestWord.
         */
        for (int i = 1; i < words.length; i++) {

            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        return longestWord;
    }

    /*
     * Main method to read a sentence from the user and print the longest word.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        /*
         * Find and display the longest word.
         */
        String result = findLongestWord(sentence);

        System.out.println("Longest word: " + result);

        sc.close();
    }
}