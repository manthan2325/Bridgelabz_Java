/*
Character Type Checker - Java String Level 2
Program to find whether each character in a given String is a Vowel, Consonant, or Not a Letter, and display the result in tabular format.
Hint => Convert uppercase characters to lowercase using ASCII values, check each character using charAt(), and store character-type pairs in a 2D String array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterates through each character using charAt(), normalizes uppercase letters via ASCII offset (+32), classifies each character, and stores results in a 2D array for tabular output.

*/

import java.util.*;

public class CharacterType {

    /*
     * Checks whether a given character is a Vowel, Consonant, or Not a Letter.
     * Uppercase letters are converted to lowercase using ASCII arithmetic.
     */
    public static String checkCharacter(char ch) {

        /* Convert uppercase letter to lowercase using ASCII values */
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
        }

        /* Check if the character is a vowel */
        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u') {
            return "Vowel";
        }

        /* Check if the character is a consonant */
        if (ch >= 'a' && ch <= 'z') {
            return "Consonant";
        }

        /* Character is not a letter */
        return "Not a Letter";
    }

    /*
     * Iterates over every character in the input text using charAt()
     * and returns a 2D String array storing each character and its type.
     */
    public static String[][] findCharacterTypes(String text) {

        String[][] result = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            result[i][0] = String.valueOf(ch);
            result[i][1] = checkCharacter(ch);
        }

        return result;
    }

    /*
     * Displays the 2D array of characters and their types in a formatted table.
     */
    public static void displayTable(String[][] result) {

        System.out.println("\nCharacter\tType");
        System.out.println("-------------------------");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t" + result[i][1]);
        }
    }

    /*
     * Main method to read user input, classify characters, and display the table.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Find the type of each character
        String[][] result = findCharacterTypes(text);

        // Display the result
        displayTable(result);

        sc.close();
    }
}