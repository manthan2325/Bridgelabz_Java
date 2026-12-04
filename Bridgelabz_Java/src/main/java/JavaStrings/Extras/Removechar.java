/*
Remove Character - Java String Extras
Program to remove all occurrences of a specific character from a given String.
Hint => Iterate through the String using charAt() and append characters that do not match the target character.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Scans the input string character by character and builds a new string excluding all occurrences of the target character.

*/

import java.util.*;

public class Removechar {

    /*
     * Method to remove all occurrences of a specified character from a String.
     */
    public static String removeCharacter(String text, char removeChar) {

        String result = "";

        /*
         * Traverse each character and append it to result only if it
         * differs from removeChar.
         */
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch != removeChar) {
                result = result + ch;
            }
        }

        return result;
    }

    /*
     * Main method to read a string and target character, then display
     * the modified string.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter character to remove: ");
        char removeChar = sc.next().charAt(0);

        /*
         * Remove the specified character and print the modified string.
         */
        String result = removeCharacter(text, removeChar);

        System.out.println("Modified String: " + result);

        sc.close();
    }
}