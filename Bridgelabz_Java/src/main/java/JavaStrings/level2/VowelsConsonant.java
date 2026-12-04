/*
Vowel and Consonant Counter - Java String Level 2
Program to count the number of vowels and consonants in a given String using charAt() and ASCII case conversion.
Hint => Convert uppercase characters to lowercase via ASCII values, classify each character, and return vowel and consonant counts in an int array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Normalizes uppercase letters using ASCII offset (+32), classifies each character via charAt(), and accumulates vowel and consonant counts in a 2-element int array.

*/

import java.util.*;
public class VowelsConsonant {
    /*
     * Checks whether a character is a vowel, consonant, or not a letter
     * after converting uppercase letters to lowercase via ASCII values.
     */
    public static String check(char ch){
        /* Convert uppercase letter to lowercase using ASCII offset */
        if(ch >= 'A' && ch <= 'Z'){
            ch = (char)(ch + 32);
        }
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u'){
            return "Vowels";
        }
        if(ch >= 'a'&& ch <= 'z'){
            return "Consonant";
        }
        return "Not a letter";
    }
    /*
     * Iterates through the text using charAt() and returns an int array
     * containing [vowelCount, consonantCount].
     */
    public static int[] findvc(String text){
        int n = text.length();
        int vowels  = 0;
        int consonants = 0;
        for(int i=0;i<n;i++){
            char ch = text.charAt(i);
            String result = check(ch);
            if(result.equals("Vowels")){
                vowels++;
            }else if(result.equals("Consonant")){
                consonants++;
            }
        }
        return new int[]{vowels,consonants};
    }
    /*
     * Main method to read input text, count vowels and consonants,
     * and print the counts.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take complete text as input
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Find vowel and consonant counts
        int[] result = findvc(text);

        System.out.println("\nNumber of Vowels: " + result[0]);
        System.out.println("Number of Consonants: " + result[1]);

        sc.close();
    }
}
