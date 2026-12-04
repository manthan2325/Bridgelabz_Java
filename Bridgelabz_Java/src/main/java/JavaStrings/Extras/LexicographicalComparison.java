/*
Lexicographical Comparison - Java String Extras
Program to compare two Strings lexicographically without using built-in compare methods.
Hint => Compare characters at each index using charAt(), return their difference on mismatch, or compare lengths if all common characters match.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterates up to the shorter string's length comparing characters by ASCII difference, falling back to length difference.

*/

import java.util.*;

public class LexicographicalComparison {

    /*
     * Method to compare two Strings lexicographically without built-in
     * comparison methods.
     */
    public static int compareStrings(String text1, String text2) {

        int minLength;

        /*
         * Determine the length of the shorter string to bound the loop.
         */
        if (text1.length() < text2.length()) {
            minLength = text1.length();
        } else {
            minLength = text2.length();
        }

        /*
         * Compare characters one by one and return the difference at the
         * first mismatching position.
         */
        for (int i = 0; i < minLength; i++) {

            char ch1 = text1.charAt(i);
            char ch2 = text2.charAt(i);

            if (ch1 != ch2) {
                return ch1 - ch2;
            }
        }

        /*
         * If all common characters match, compare string lengths.
         */
        return text1.length() - text2.length();
    }

    /*
     * Main method to read two strings from the user and display their
     * lexicographical ordering.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String text1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String text2 = sc.nextLine();

        /*
         * Compare the two strings and display the ordering result.
         */
        int result = compareStrings(text1, text2);

        if (result == 0) {
            System.out.println("Both strings are equal.");
        } else if (result < 0) {
            System.out.println("First string comes before the second string.");
        } else {
            System.out.println("First string comes after the second string.");
        }

        sc.close();
    }
}