/*
Trim Leading and Trailing Spaces - Java String Level 2
Program to trim leading and trailing spaces from a String using charAt() without using trim(), and compare the result with built-in String.trim().
Hint => Locate the first and last non-space indexes using charAt(), build the substring manually, and compare character-by-character with trim().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Scans inward from both ends of the string using charAt() to find non-space bounds, constructs the trimmed substring manually, and verifies equality against built-in trim().

*/

import java.util.*;

public class TrimString {

    /*
     * Finds the start and end indexes of the string after skipping
     * leading and trailing space characters.
     */
    public static int[] findTrimIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;

        // Find the first character which is not a space
        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }

        // Find the last character which is not a space
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    /*
     * Constructs a substring from start to end (inclusive) using charAt().
     */
    public static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result = result + text.charAt(i);
        }

        return result;
    }

    /*
     * Compares two Strings character-by-character using charAt()
     * and returns true if they are identical.
     */
    public static boolean compareStrings(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    /*
     * Main method to read input text, trim spaces using both custom and built-in
     * methods, and verify that both outputs match.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Find start and end indexes
        int[] indexes = findTrimIndexes(text);

        String userDefinedResult;

        // Handle the case where the String contains only spaces
        if (indexes[0] > indexes[1]) {
            userDefinedResult = "";
        } else {
            userDefinedResult = createSubstring(
                    text, indexes[0], indexes[1]
            );
        }

        // Use the built-in trim() method
        String builtInResult = text.trim();

        // Compare both results
        boolean result = compareStrings(
                userDefinedResult, builtInResult
        );

        System.out.println("\nUsing user-defined method: ["
                + userDefinedResult + "]");

        System.out.println("Using trim(): ["
                + builtInResult + "]");

        if (result) {
            System.out.println("Both results are equal.");
        } else {
            System.out.println("Both results are not equal.");
        }

        sc.close();
    }
}