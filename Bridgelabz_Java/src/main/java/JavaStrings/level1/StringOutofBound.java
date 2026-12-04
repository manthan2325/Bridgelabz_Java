/*
Problem 8 - Java String Level 1
Program to demonstrate StringIndexOutOfBoundsException and handle it using try-catch.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Access charAt(text.length()) to trigger StringIndexOutOfBoundsException, then catch and handle it safely in a separate method.

*/

import java.util.Scanner;

public class StringOutofBound {
    /*
     * Generates StringIndexOutOfBoundsException by accessing the index
     * equal to text.length(), which is out of bounds.
     */
    // Method to generate StringIndexOutOfBoundsException
    public static void genexception(String text){
        System.out.println(text.charAt(text.length()));
    }

    /*
     * Attempts the same out-of-bounds charAt() access inside a try-catch block
     * and handles StringIndexOutOfBoundsException.
     */
    // Method to handle StringIndexOutOfBoundsException
    public static void handlexception(String text){
         try {
            // Accessing an index beyond the length of the String
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException handled.");
        }
    }

    /*
     * Main method: reads a string from the user and calls both the exception-generating
     * and exception-handling methods.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        // First call the method that generates the exception

        genexception(s);
        // Then call the method that handles the exception
        handlexception(s);
        sc.close();
    }
}
