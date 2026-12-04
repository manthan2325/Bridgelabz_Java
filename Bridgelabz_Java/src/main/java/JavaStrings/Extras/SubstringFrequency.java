/*
Substring Frequency - Java String Extras
Program to count how many times a given substring occurs in a String.
Hint => Slide a window across all valid starting indices and compare characters using charAt().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses nested loops to check every valid starting index in the main string for a full character-by-character match of the substring.

*/

import java.util.*;

public class SubstringFrequency {

    /*
     * Method to count how many times substring occurs in text.
     */
    public static int countSubstring(String text, String substring) {

        int count = 0;

        /*
         * Check every possible starting position where substring can fit.
         */
        for (int i = 0; i <= text.length() - substring.length(); i++) {

            boolean found = true;

            /*
             * Compare each character of substring with the corresponding
             * character in text starting at index i.
             */
            for (int j = 0; j < substring.length(); j++) {

                if (text.charAt(i + j) != substring.charAt(j)) {
                    found = false;
                    break;
                }
            }

            /*
             * Increment count when all characters of substring match.
             */
            if (found) {
                count++;
            }
        }

        return count;
    }

    /*
     * Main method to read a string and a substring, then display the
     * number of occurrences.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter the substring: ");
        String substring = sc.nextLine();

        /*
         * Count substring occurrences and display the result.
         */
        int result = countSubstring(text, substring);

        System.out.println("Number of occurrences: " + result);

        sc.close();
    }
}