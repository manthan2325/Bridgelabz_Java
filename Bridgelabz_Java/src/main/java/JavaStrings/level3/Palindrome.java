/*
Palindrome Check (Loop, Recursion, and Arrays) - Java String Level 3
Program to check whether an input String is a palindrome using three different techniques: two-pointer loop, recursion, and character array comparison.
Hint => Compare characters from start and end iteratively, recursively, and by reversing the string into a char array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Implements three palindrome checks—iterative two-pointer comparison, recursive start/end comparison, and reversed character-array comparison—and displays all three results.

*/
import java.util.*;

public class Palindrome {
    /*
     * Checks if the substring s[start..end] is a palindrome using an
     * iterative two-pointer loop moving inward from both ends.
     */
    public static boolean func(String s,int start,int end){
        if(start >= end){
            return false;
        }
        /* Compare symmetric characters from both ends */
        while(start < end){
            if(s.charAt(start) != s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    /*
     * Recursively checks whether s[start..end] is a palindrome by
     * comparing outer characters and recursing on the inner substring.
     */
    public static boolean func1(String s,int start,int end){
        if(start >= end){
            return true;
        }
        if(s.charAt(start) != s.charAt(end)){
            return false;
        }
        return func1(s,start+1,end-1);
    }
    /*
     * Checks whether the input text is a palindrome by reversing it
     * and comparing the original and reversed character arrays.
     */
    public static boolean checkPalindromeUsingArrays(String text) {

        /* Create reverse String using charAt() */
        String reverse = reverseString(text);

        /* Convert both Strings into character arrays */
        char[] originalArray = text.toCharArray();
        char[] reverseArray = reverse.toCharArray();

        /* Compare both arrays element by element */
        for (int i = 0; i < originalArray.length; i++) {

            if (originalArray[i] != reverseArray[i]) {
                return false;
            }
        }

        return true;
    }
    /*
     * Reverses the given text by iterating backward from the last
     * character to the first using charAt().
     */
     public static String reverseString(String text) {

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }

        return reverse;
    }
    /*
     * Checks whether the input text is a palindrome by comparing its
     * character array against the character array of its reversed string.
     */
    public static boolean func2(String text) {

        /* Create reverse String using charAt() */
        String reverse = reverseString(text);

        /* Convert both Strings into character arrays */
        char[] originalArray = text.toCharArray();
        char[] reverseArray = reverse.toCharArray();

        /* Compare both arrays element by element */
        for (int i = 0; i < originalArray.length; i++) {

            if (originalArray[i] != reverseArray[i]) {
                return false;
            }
        }

        return true;
    }
    /*
     * Reads a string from standard input, runs all three palindrome
     * checks, and prints the result of each approach.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
        boolean result1 = func(s,0,n-1);
        boolean result2 = func1(s,0,n-1);
        boolean result3 = func2(s);
         System.out.println("\nPalindrome Check Results:");

        System.out.println("Using Loop: " +
                (result1 ? "Palindrome" : "Not a Palindrome"));

        System.out.println("Using Recursion: " +
                (result2 ? "Palindrome" : "Not a Palindrome"));

        System.out.println("Using Character Arrays: " +
                (result3 ? "Palindrome" : "Not a Palindrome"));

        sc.close();

    }    
}
