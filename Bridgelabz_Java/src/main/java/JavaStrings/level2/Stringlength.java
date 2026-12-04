/*
String Length Without Built-in length() - Java String Level 2
Program to find and return the length of a string without using the built-in length() method and compare it with length().
Hint => Use an infinite loop with charAt(cnt) and catch StringIndexOutOfBoundsException to determine the string length.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Increments a character counter inside an infinite loop calling charAt() until StringIndexOutOfBoundsException is caught, then compares the count with String.length().

*/

import java.util.*;


public class Stringlength{
    /*
     * Calculates the length of the given String without using length()
     * by probing characters with charAt() until out of bounds.
     */
    public static int func(String s){
        int cnt = 0;
        /* Loop until charAt(cnt) throws StringIndexOutOfBoundsException */
        try {
            while(true){
                s.charAt(cnt);
                cnt++;
            }
        } catch (java.lang.StringIndexOutOfBoundsException e) {
            System.out.println("Out of Bounds");
        }
        return cnt;
    }
    /*
     * Main method to read a string and print its length using both
     * the custom method and the built-in length() method.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int length1 = s.length();
        int length2 = func(s);
        System.out.println("length without method: " + length2);
        System.out.println("length with method: " + length1);
        sc.close();
    }
}
