/*
Problem 10 - Java String Level 1
Program to demonstrate NumberFormatException when parsing a non-numeric string to an integer.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Call Integer.parseInt() on user input to trigger NumberFormatException when non-numeric, and handle it with try-catch blocks.

*/

import java.util.*;

public class NumberException{
    /*
     * Parses the given string as an integer without exception handling,
     * throwing NumberFormatException if the string is not a valid integer.
     */
    public static void gen(String s){
        int num = Integer.parseInt(s);
        System.out.println("Number" + num);
    }

    /*
     * Attempts to parse the string as an integer inside a try-catch block,
     * catching NumberFormatException and fallback RuntimeException.
     */
    public static void handle(String s){
        try {
            int num = Integer.parseInt(s);
            System.out.println("Number: "+ num);
        } catch (java.lang.NumberFormatException e) {
            System.out.println("NumberFormatException handled");
        } catch(java.lang.RuntimeException e){
            System.out.println("RuntimeException handled.");
        }
    }

    /*
     * Main method: reads a string from the user and passes it to handle()
     * to demonstrate NumberFormatException handling.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        //gen(s);

        handle(s);
        sc.close();
    }
}
