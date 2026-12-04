/*
Shortest and Longest Word Finder - Java String Level 2
Program to split text into words using charAt(), store words and lengths in a 2D array, and find the shortest and longest words.
Hint => Split text manually with charAt(), compute word lengths without length(), and return the indexes of the shortest and longest words in a 1D int array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Splits the input string into words via charAt(), builds a 2D word-length table, and scans the lengths to identify the shortest and longest word indexes.

*/

import java.util.*;

public class Splitwords_Q4 {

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
     * Splits the input text into words using charAt() by counting spaces,
     * recording space indexes, and extracting each word.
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
     * Creates a 2D String array storing each word alongside its length
     * converted to a String.
     */
    public static String[][] getWordsAndLength(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {

            result[i][0] = words[i];

            int length = findLength(words[i]);

            // Convert length to String
            result[i][1] = String.valueOf(length);
        }

        return result;
    }

    /*
     * Scans the 2D word-length array to find the indexes of the shortest
     * and longest words, returning both indexes in a 1D int array.
     */
    public static int[] findShortestAndLongest(String[][] wordsAndLength) {

        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < wordsAndLength.length; i++) {

            int currentLength =
                    Integer.parseInt(wordsAndLength[i][1]);

            int shortestLength =
                    Integer.parseInt(wordsAndLength[shortest][1]);

            int longestLength =
                    Integer.parseInt(wordsAndLength[longest][1]);

            if (currentLength < shortestLength) {
                shortest = i;
            }

            if (currentLength > longestLength) {
                longest = i;
            }
        }

        return new int[]{shortest, longest};
    }

    /*
     * Main method to read input text, find word lengths, and print
     * the shortest and longest words with their lengths.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Split text into words
        String[] words = splitWords(text);

        // Get words and their lengths
        String[][] wordsAndLength = getWordsAndLength(words);

        // Find shortest and longest word
        int[] result = findShortestAndLongest(wordsAndLength);

        int shortestIndex = result[0];
        int longestIndex = result[1];

        System.out.println("\nShortest word: "
                + wordsAndLength[shortestIndex][0]);

        System.out.println("Length: "
                + wordsAndLength[shortestIndex][1]);

        System.out.println("\nLongest word: "
                + wordsAndLength[longestIndex][0]);

        System.out.println("Length: "
                + wordsAndLength[longestIndex][1]);

        sc.close();
    }
}