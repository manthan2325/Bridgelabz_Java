/*
Split Words with Lengths (2D Array) - Java String Level 2
Program to split text into words using charAt() without length() or split(), and return each word along with its length in a 2D String array.
Hint => Find string length via charAt(), split words using space indexes, and store each word and its String-converted length in a 2D array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Splits the input string manually by tracking space indexes, computes each word's length without length(), and stores word-length pairs in a 2D String array.

*/

import java.util.*;

public class Splitwords_Q3 {

    /*
     * Finds the length of a String without using the built-in length() method
     * by catching StringIndexOutOfBoundsException.
     */
    public static int findLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of String reached
        }

        return count;
    }

    /*
     * Splits the input text into words using charAt() by locating space positions
     * and building each word character by character.
     */
    public static String[] splitWords(String text) {

        int length = findLength(text);

        // Count the number of words
        int wordCount = 1;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        // Store the positions of spaces
        int[] spaceIndexes = new int[wordCount - 1];
        int index = 0;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index] = i;
                index++;
            }
        }

        // Store the words
        String[] words = new String[wordCount];

        int start = 0;

        for (int i = 0; i < wordCount; i++) {

            int end;

            if (i < spaceIndexes.length) {
                end = spaceIndexes[i];
            } else {
                end = length;
            }

            String word = "";

            for (int j = start; j < end; j++) {
                word = word + text.charAt(j);
            }

            words[i] = word;

            start = end + 1;
        }

        return words;
    }

    /*
     * Builds a 2D String array where each row holds a word and its length
     * converted to a String.
     */
    public static String[][] getWordsAndLength(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {

            result[i][0] = words[i];

            int length = findLength(words[i]);

            // Convert length into String
            result[i][1] = String.valueOf(length);
        }

        return result;
    }

    /*
     * Main method to read input text, split into words, compute word lengths,
     * and print the results in a table.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Split text into words
        String[] words = splitWords(text);

        // Get words and their lengths
        String[][] result = getWordsAndLength(words);

        // Display the result
        System.out.println("\nWord\tLength");
        System.out.println("----------------");

        for (int i = 0; i < result.length; i++) {

            // Convert String length back to Integer
            int length = Integer.parseInt(result[i][1]);

            System.out.println(result[i][0] + "\t" + length);
        }

        sc.close();
    }
}