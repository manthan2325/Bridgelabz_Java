/*
Unique Character Frequency - Java String Level 3
Program to find the frequency of each unique character in a String and display the result.
Hint => Find unique characters using charAt() and nested loops, count ASCII frequencies in a 256-element array, and pair them in a 2D String array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Extracts unique characters via nested loops, counts all ASCII character frequencies in a 256-size array, and maps unique characters to their counts in a 2D String array.

*/

import java.util.*;

public class Characterfreq {

    /*
     * Finds all unique characters in the input string in order of first
     * appearance using charAt() and nested loops.
     */
    public static char[] uniqueCharacters(String text) {

        int uniqueCount = 0;

        /* First pass: count how many unique characters exist */
        for (int i = 0; i < text.length(); i++) {

            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                uniqueCount++;
            }
        }

        /* Allocate array sized to the exact number of unique characters */
        char[] unique = new char[uniqueCount];

        int index = 0;

        /* Second pass: populate the unique characters array */
        for (int i = 0; i < text.length(); i++) {

            boolean isUnique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique[index] = text.charAt(i);
                index++;
            }
        }

        return unique;
    }

    /*
     * Counts ASCII character frequencies and returns a 2D String array
     * pairing each unique character with its occurrence count.
     */
    public static String[][] findFrequency(String text) {

        /* Array to store frequency of all 256 ASCII characters */
        int[] frequency = new int[256];

        /* Count occurrences of each character in the string */
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            frequency[ch]++;
        }

        /* Retrieve unique characters in order of appearance */
        char[] unique = uniqueCharacters(text);

        /* 2D array holding [character, frequency] pairs */
        String[][] result = new String[unique.length][2];

        /* Populate 2D array with each unique character and its frequency */
        for (int i = 0; i < unique.length; i++) {
            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(frequency[unique[i]]);
        }

        return result;
    }

    /*
     * Reads a string from the user, computes unique character
     * frequencies, and prints the tabular output.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Call the method to find frequency
        String[][] result = findFrequency(text);

        // Display the result
        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t" + result[i][1]);
        }

        sc.close();
    }
}