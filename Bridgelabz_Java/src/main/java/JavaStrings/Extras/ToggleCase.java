/*
Toggle Case - Java String Extras
Program to toggle the case of each character in a given String.
Hint => Use charAt() and ASCII arithmetic (+32 for uppercase to lowercase, -32 for lowercase to uppercase).
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterates through each character and shifts ASCII values by 32 for alphabetic characters while leaving other characters unchanged.

*/

import java.util.*;

public class ToggleCase {

    /*
     * Method to toggle the case of every alphabetic character in a String.
     */
    public static String toggleCase(String text) {

        String result = "";

        /*
         * Check each character and convert uppercase to lowercase or
         * lowercase to uppercase using ASCII offsets.
         */
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            /*
             * Convert uppercase letter to lowercase.
             */
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            /*
             * Convert lowercase letter to uppercase.
             */
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
            }

            /*
             * Append the processed character to result.
             */
            result = result + ch;
        }

        return result;
    }

    /*
     * Main method to read a string from the user and display the
     * case-toggled string.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Toggle character cases and print the result.
         */
        String result = toggleCase(text);

        System.out.println("Toggled String: " + result);

        sc.close();
    }
}