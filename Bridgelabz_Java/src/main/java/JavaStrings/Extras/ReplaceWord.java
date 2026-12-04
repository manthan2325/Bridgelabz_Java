/*
Replace Word - Java String Extras
Program to replace a given word with another word in a sentence.
Hint => Split the sentence into words, substitute matching occurrences of the target word, and reconstruct the sentence.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Splits the sentence by spaces, replaces words matching oldWord with newWord, and joins them back with spaces.

*/

import java.util.*;

public class ReplaceWord {

    /*
     * Method to replace all occurrences of oldWord with newWord in a sentence.
     */
    public static String replaceWord(String sentence, String oldWord,
                                     String newWord) {

        String result = "";

        /*
         * Split the sentence into individual words.
         */
        String[] words = sentence.split(" ");

        /*
         * Replace matching words and reconstruct the sentence with spaces.
         */
        for (int i = 0; i < words.length; i++) {

            if (words[i].equals(oldWord)) {
                result = result + newWord;
            } else {
                result = result + words[i];
            }

            /*
             * Add a space between consecutive words.
             */
            if (i < words.length - 1) {
                result = result + " ";
            }
        }

        return result;
    }

    /*
     * Main method to read a sentence, the target word, and the replacement
     * word, then display the modified sentence.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.print("Enter the word to replace: ");
        String oldWord = sc.next();

        System.out.print("Enter the new word: ");
        String newWord = sc.next();

        /*
         * Perform the word replacement and display the result.
         */
        String result = replaceWord(sentence, oldWord, newWord);

        System.out.println("Modified Sentence: " + result);

        sc.close();
    }
}