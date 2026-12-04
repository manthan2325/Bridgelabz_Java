/*
Reverse String - Java String Extras
Program to reverse a given String without using any built-in reverse functions.
Hint => Loop backwards from text.length() - 1 down to 0 and append each character using charAt().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterates backwards from the last index to index 0 and concatenates each character to build the reversed string.

*/

import java.util.*;

public class ReverseString {

    /*
     * Method to reverse a String without using built-in reverse functions.
     */
    public static String reverseString(String text) {

        String reverse = "";

        /*
         * Traverse the string from the last index down to 0 and append
         * each character to reverse.
         */
        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }

        return reverse;
    }

    /*
     * Main method to read a string from the user and display both the
     * original and reversed strings.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Reverse the string and print original and reversed values.
         */
        String result = reverseString(text);

        System.out.println("Original String: " + text);
        System.out.println("Reversed String: " + result);

        sc.close();
    }
}