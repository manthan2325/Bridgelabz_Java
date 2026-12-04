/*
Anagram Check - Java String Level 3
Program to check whether two input texts are anagrams of each other.
Hint => Compare text lengths first, then count character frequencies in 256-size ASCII arrays and verify all counts match.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Checks length equality first, counts ASCII character frequencies for both strings using two 256-element arrays, and compares them element by element.

*/

import java.util.*;

public class AnagramCheck {

    /*
     * Checks whether two strings are anagrams by comparing their
     * lengths and ASCII character frequency distributions.
     */
    public static boolean checkAnagram(String text1, String text2) {

        /* Return false immediately if lengths differ */
        if (text1.length() != text2.length()) {
            return false;
        }

        /* Frequency arrays for all 256 ASCII characters */
        int[] frequency1 = new int[256];
        int[] frequency2 = new int[256];

        /* Count character frequencies in the first text */
        for (int i = 0; i < text1.length(); i++) {
            char ch = text1.charAt(i);
            frequency1[ch]++;
        }

        /* Count character frequencies in the second text */
        for (int i = 0; i < text2.length(); i++) {
            char ch = text2.charAt(i);
            frequency2[ch]++;
        }

        /* Compare frequencies across all 256 ASCII slots */
        for (int i = 0; i < 256; i++) {

            if (frequency1[i] != frequency2[i]) {
                return false;
            }
        }

        return true;
    }

    /*
     * Reads two strings from the user, invokes checkAnagram(),
     * and prints whether the two texts are anagrams.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String text1 = sc.nextLine();

        System.out.print("Enter second text: ");
        String text2 = sc.nextLine();

        // Call the method
        boolean result = checkAnagram(text1, text2);

        // Display result
        if (result) {
            System.out.println("The two texts are Anagrams.");
        } else {
            System.out.println("The two texts are not Anagrams.");
        }

        sc.close();
    }
}