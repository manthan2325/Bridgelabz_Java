/*
Character Frequency (Nested Loops) - Java String Level 3
Program to find the frequency of each character in a String using nested loops and display the result.
Hint => Convert the String to a char[] via toCharArray(), count duplicates in nested loops while marking seen duplicates as '0', and return a 1D String array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Converts the input string to a char array, uses nested loops to count duplicates while marking processed duplicates as '0', and builds a 1D String array of character-frequency pairs.

*/

import java.util.*;

public class CharacterFrequency_Q6 {

    /*
     * Computes the frequency of each distinct character in the text
     * using nested loops and returns formatted "char : count" entries.
     */
    public static String[] findFrequency(String text) {

        /* Convert String into a mutable character array */
        char[] characters = text.toCharArray();

        /* Parallel array to store frequency of each character */
        int[] frequency = new int[characters.length];

        /* Count occurrences and mark duplicates as '0' */
        for (int i = 0; i < characters.length; i++) {

            /* Skip characters already marked as duplicates */
            if (characters[i] == '0') {
                continue;
            }

            /* Initialize count for this character */
            frequency[i] = 1;

            /* Scan remaining characters for duplicates */
            for (int j = i + 1; j < characters.length; j++) {

                if (characters[i] == characters[j]) {
                    frequency[i]++;

                    /* Mark duplicate as '0' to avoid recounting */
                    characters[j] = '0';
                }
            }
        }

        /* Count non-duplicate entries to size the result array */
        int uniqueCount = 0;

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '0') {
                uniqueCount++;
            }
        }

        /* 1D String array to store character and frequency pairs */
        String[] result = new String[uniqueCount];

        int index = 0;

        /* Collect each unique character and its frequency */
        for (int i = 0; i < characters.length; i++) {

            if (characters[i] != '0') {
                result[index] = characters[i] + " : " + frequency[i];
                index++;
            }
        }

        return result;
    }

    /*
     * Reads a string from the user, computes character frequencies,
     * and prints each character with its frequency.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Call the method
        String[] result = findFrequency(text);

        // Display the result
        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

        sc.close();
    }
}