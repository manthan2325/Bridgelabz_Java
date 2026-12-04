/*
Anagram Check - Java String Extras
Program to check whether two Strings are anagrams of each other.
Hint => Compare lengths first, count character frequencies using charAt(), and verify both frequency arrays match.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses two 256-element ASCII frequency arrays to count character occurrences in both strings and compares them.

*/

import java.util.*;

public class AnagramCheck_ {

    /*
     * Method to check whether two Strings are anagrams by comparing
     * their lengths and character frequency distributions.
     */
    public static boolean checkAnagram(String text1, String text2) {

        /*
         * If lengths are different, the strings cannot be anagrams.
         */
        if (text1.length() != text2.length()) {
            return false;
        }

        /*
         * Create frequency arrays for all 256 ASCII characters.
         */
        int[] frequency1 = new int[256];
        int[] frequency2 = new int[256];

        /*
         * Count frequency of each character in the first string.
         */
        for (int i = 0; i < text1.length(); i++) {
            char ch = text1.charAt(i);
            frequency1[ch]++;
        }

        /*
         * Count frequency of each character in the second string.
         */
        for (int i = 0; i < text2.length(); i++) {
            char ch = text2.charAt(i);
            frequency2[ch]++;
        }

        /*
         * Compare character frequencies across both arrays.
         */
        for (int i = 0; i < 256; i++) {

            if (frequency1[i] != frequency2[i]) {
                return false;
            }
        }

        return true;
    }

    /*
     * Main method to read two strings from the user and display
     * whether they are anagrams.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String text1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String text2 = sc.nextLine();

        /*
         * Invoke checkAnagram and print the result.
         */
        boolean result = checkAnagram(text1, text2);

        if (result) {
            System.out.println("The two strings are Anagrams.");
        } else {
            System.out.println("The two strings are not Anagrams.");
        }

        sc.close();
    }
}