/*
Most Frequent Character - Java String Extras
Program to find the most frequent character in a String using a HashMap.
Hint => Use a HashMap to count character frequencies via charAt(), then iterate over entries to find the maximum.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Populates a HashMap<Character, Integer> with character counts and scans entries to find the highest frequency character.

*/

import java.util.*;

public class MostFrequentCharacter {

    /*
     * Method to find and return the most frequent character in a String.
     */
    public static char findMostFrequent(String text) {

        /*
         * HashMap to store each character and its occurrence count.
         */
        HashMap<Character, Integer> frequency = new HashMap<>();

        /*
         * Count the frequency of each character in the string.
         */
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (frequency.containsKey(ch)) {
                frequency.put(ch, frequency.get(ch) + 1);
            } else {
                frequency.put(ch, 1);
            }
        }

        char mostFrequent = text.charAt(0);
        int maxFrequency = 0;

        /*
         * Iterate through the frequency map to identify the character
         * with the highest count.
         */
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {

            if (entry.getValue() > maxFrequency) {
                maxFrequency = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }

        System.out.println("Frequency: " + maxFrequency);

        return mostFrequent;
    }

    /*
     * Main method to read a string from the user and display its most
     * frequent character.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        /*
         * Find and display the most frequent character.
         */
        char result = findMostFrequent(text);

        System.out.println("Most frequent character: " + result);

        sc.close();
    }
}