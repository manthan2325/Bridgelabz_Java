/*
Problem 9 - Java Methods Extras
Write a program to check whether a given string is a palindrome using separate methods for input, palindrome verification, and displaying the result.
Hint => 
1. Create a method takeInput(Scanner sc) to read a string from the user.
2. Create a method checkPalindrome(String text) using two pointers from the start and end of the string.
3. Return false on any character mismatch; otherwise return true.
4. Create a method displayResult(String text, boolean result) to print the outcome.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses a two-pointer character comparison from both ends of the string toward the center, with input, validation, and output separated into static methods.

*/

import java.util.*;

public class PalindromeChecker {

    /*
     * Prompts the user to enter a string and returns the full line.
     */
    public static String takeInput(Scanner sc) {

        System.out.print("Enter a string: ");
        return sc.nextLine();
    }

    /*
     * Checks whether the given string reads the same forward
     * and backward using two-pointer comparison.
     */
    public static boolean checkPalindrome(String text) {

        int start = 0;
        int end = text.length() - 1;

        /*
         * Compare characters from both ends moving inward;
         * return false immediately if any pair differs.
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
     * Prints whether the input string is a palindrome based on
     * the boolean result.
     */
    public static void displayResult(String text, boolean result) {

        if (result) {
            System.out.println(text + " is a Palindrome.");
        } else {
            System.out.println(text + " is not a Palindrome.");
        }
    }

    /*
     * Entry point: reads a string, checks if it is a palindrome,
     * and displays the result.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read input string from the user.
         */
        String text = takeInput(sc);

        /*
         * Determine if the string is a palindrome.
         */
        boolean result = checkPalindrome(text);

        /*
         * Display the result and close the Scanner.
         */
        displayResult(text, result);

        sc.close();
    }
}