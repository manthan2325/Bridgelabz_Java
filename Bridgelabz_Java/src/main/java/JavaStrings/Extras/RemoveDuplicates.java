/*
Remove Duplicates - Java String Extras
Program to remove all duplicate characters from a given String and return the modified String.
Hint => Use charAt() and nested loops to check if a character already exists in the result before appending.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterates through each character and uses an inner loop over the accumulated result to append only first occurrences.

*/

import java.util.*;

public class RemoveDuplicates {

    /*
     * Method to remove duplicate characters from a String while
     * preserving the order of first appearance.
     */
    public static String removeDuplicates(String text) {

        String result = "";

        /*
         * Check each character in the input string.
         */
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);
            boolean duplicate = false;

            /*
             * Scan the result string to see if ch has already been added.
             */
            for (int j = 0; j < result.length(); j++) {

                if (ch == result.charAt(j)) {
                    duplicate = true;
                    break;
                }
            }

            /*
             * Append the character only if it is not a duplicate.
             */
            if (!duplicate) {
                result = result + ch;
            }
        }

        return result;
    }

    /*
     * Main method to read a string from the user and display it after
     * removing duplicate characters.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Remove duplicates and print the resulting string.
         */
        String result = removeDuplicates(text);

        System.out.println("String after removing duplicates: " + result);

        sc.close();
    }
}