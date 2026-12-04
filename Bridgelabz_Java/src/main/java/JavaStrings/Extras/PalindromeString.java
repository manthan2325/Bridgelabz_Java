/*
Palindrome String - Java String Extras
Program to check whether a given String is a palindrome.
Hint => Use two pointers from the start and end of the String via charAt() and move inward comparing characters.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses a two-pointer loop comparing characters from both ends inward, returning false on the first mismatch.

*/

import java.util.*;

public class PalindromeString {

    /*
     * Method to check whether the given String is a palindrome.
     */
    public static boolean isPalindrome(String text) {

        int start = 0;
        int end = text.length() - 1;

        /*
         * Compare characters from both ends moving towards the center.
         */
        while (start < end) {

            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    /*
     * Main method to read a string from the user and display whether it
     * is a palindrome.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Check palindrome status and display the result.
         */
        boolean result = isPalindrome(text);

        if (result) {
            System.out.println("The string is a Palindrome.");
        } else {
            System.out.println("The string is not a Palindrome.");
        }

        sc.close();
    }
}