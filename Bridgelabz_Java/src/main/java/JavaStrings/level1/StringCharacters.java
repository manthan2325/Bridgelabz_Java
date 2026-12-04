/*
Problem 6 - Java String Level 1
Program to return all characters in a string using a user-defined method and compare with toCharArray().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Extract each character of the string into a char array using charAt(), then compare it element-by-element against the built-in toCharArray() result.

*/

import java.util.*;

public class StringCharacters {
    /*
     * Converts a string into a character array manually by iterating
     * through each index and copying characters using charAt().
     */
    // Method to return characters without using toCharArray()
    public static char[] func1(String s){
        int n = s.length();
        char[] result = new char[n];
        for(int i=0;i<n;i++){
            result[i] = s.charAt(i);
        }
        return result;
    }

    /*
     * Compares two character arrays element by element and returns true
     * if they have the same length and identical characters.
     */
    // Method to compare two character arrays
    public static boolean func(char[] str1,char[] str2){
        if(str1.length != str2.length){
            return false;
        }
        for(int i=0;i<str1.length;i++){
            if(str1[i] != str2[i]){
                return false;
            }
        }
        return true;
    }

    /*
     * Main method: reads a string, extracts characters using both manual
     * and built-in methods, compares the arrays, and prints the result.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take string input
        String s = sc.next();
        // Get characters using user-defined method
        char[] manual = func1(s);
         // Get characters using built-in toCharArray()
        char[] method = s.toCharArray();
        // Compare both arrays
        boolean comp = func(manual,method);
        if(comp){
            System.out.println("Both Characters are Equal");
        }else{
            System.out.println("Both characters are not Equal");
        }
        sc.close();
    }
}
