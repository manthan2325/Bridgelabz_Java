/*
Split Words Without Built-in split() - Java String Level 2
Program to split text into words using charAt() without built-in length() or split(), and compare the result with String.split().
Hint => Find string length via StringIndexOutOfBoundsException, locate space indexes using charAt(), extract words, and compare both arrays.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Determines string length without length(), records space positions to slice words manually via charAt(), and verifies equality against built-in split(" ").

*/

import java.util.*;

public class SplitWords {

    /*
     * Finds the length of a String without using the built-in length() method
     * by incrementing an index until StringIndexOutOfBoundsException is thrown.
     */
    public static int findLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // End of string reached
        }

        return count;
    }

    /*
     * Splits the input text into an array of words using charAt() by counting spaces,
     * recording space indexes, and extracting characters between boundaries.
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

        // Array to store the positions of spaces
        int[] spaceIndexes = new int[wordCount - 1];

        int index = 0;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                spaceIndexes[index] = i;
                index++;
            }
        }

        // Array to store the words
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
     * Compares two String arrays element-by-element to verify
     * whether they have identical length and matching words.
     */
    public static boolean compareArrays(String[] arr1, String[] arr2) {

        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {

            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    /*
     * Main method to read input text, split it using both custom and built-in
     * methods, and display whether both results match.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        // Split using user-defined method
        String[] userDefinedWords = splitWords(text);

        // Split using built-in split() method
        String[] builtInWords = text.split(" ");

        // Compare both arrays
        boolean result = compareArrays(
                userDefinedWords,
                builtInWords
        );

        System.out.println("\nWords using user-defined method:");

        for (int i = 0; i < userDefinedWords.length; i++) {
            System.out.println(userDefinedWords[i]);
        }

        System.out.println("\nWords using split():");

        for (int i = 0; i < builtInWords.length; i++) {
            System.out.println(builtInWords[i]);
        }

        if (result) {
            System.out.println("\nBoth results are equal.");
        } else {
            System.out.println("\nBoth results are not equal.");
        }

        sc.close();
    }
}