/*
Problem 7 - Java String Level 1
Program to demonstrate NullPointerException and handle it using try-catch.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Invoke length() on a null String reference to trigger NullPointerException, then catch and handle it safely in a separate method.

*/

import java.util.*;

public class NullPointerException {
    /*
     * Generates NullPointerException by calling length() on a null String reference.
     */
    // Method to generate NullPointerException
    public static void genexception(){
        String text = null;
        System.out.println(text.length());
    }

    /*
     * Calls length() on a null String inside a try-catch block
     * to catch and handle NullPointerException.
     */
    // Method to handle NullPointerException
    public static void handleexception(){
        String text = null;

        try {
            System.out.println(text.length());
        } catch (java.lang.NullPointerException e) {
            System.out.println("Exception handled:");
        }
    }

    /*
     * Main method: invokes handleexception() to demonstrate NullPointerException handling.
     */
    public static void main(String[] args) {
        // First call the method that generates the exception
        // genexception();

        // After refactoring, call the method that handles the exception
        handleexception();
    }
}
