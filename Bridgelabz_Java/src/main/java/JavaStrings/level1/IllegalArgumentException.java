/*
Problem 9 - Java String Level 1
Program to demonstrate IllegalArgumentException using substring() with start index greater than end index.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Call substring(5, 2) to trigger IllegalArgumentException and handle it in a try-catch block with specific and fallback RuntimeException catches.

*/

import java.util.*;

public class IllegalArgumentException {

    /*
     * Generates an exception by calling substring() with a start index (5)
     * greater than the end index (2).
     */
    // Method to generate the exception
    public static void generateException(String text) {

        // Start index is greater than end index
        System.out.println(text.substring(5, 2));
    }

    /*
     * Calls substring(5, 2) inside a try-catch block to catch
     * IllegalArgumentException and fallback RuntimeException.
     */
    // Method to handle the exception
    public static void handleException(String text) {

        try {
            // Start index is greater than end index
            System.out.println(text.substring(5, 2));
        } catch (java.lang.IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    /*
     * Main method: prompts for a string input and calls handleException()
     * to demonstrate safe exception handling.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take String input
        System.out.print("Enter a string: ");
        String text = sc.next();

        // First call the method that generates the exception
        // generateException(text);

        // Then call the method that handles the exception
        handleException(text);

        sc.close();
    }
}