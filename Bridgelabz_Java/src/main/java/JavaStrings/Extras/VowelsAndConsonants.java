/*
Vowels and Consonants - Java String Extras
Program to count the number of vowels and consonants in a given String.
Hint => Convert each character to lowercase, verify it is an alphabet ('a'-'z'), and classify as vowel or consonant.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Scans each character, normalizes to lowercase, filters alphabetic characters, and increments vowel or consonant counters.

*/

import java.util.*;

public class VowelsAndConsonants {

    /*
     * Method to count vowels and consonants in a String and return
     * both counts as a two-element integer array.
     */
    public static int[] countVowelsAndConsonants(String text) {

        int vowels = 0;
        int consonants = 0;

        /*
         * Inspect each character in the string.
         */
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            /*
             * Normalize character to lowercase for uniform comparison.
             */
            ch = Character.toLowerCase(ch);

            /*
             * Process only alphabetic characters, ignoring spaces, digits,
             * and special characters.
             */
            if (ch >= 'a' && ch <= 'z') {

                /*
                 * Check if the letter is a vowel; otherwise count as consonant.
                 */
                if (ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        return new int[]{vowels, consonants};
    }

    /*
     * Main method to read a string from the user and display the counts
     * of vowels and consonants.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Compute and display vowel and consonant counts.
         */
        int[] result = countVowelsAndConsonants(text);

        System.out.println("Number of vowels: " + result[0]);
        System.out.println("Number of consonants: " + result[1]);

        sc.close();
    }
}