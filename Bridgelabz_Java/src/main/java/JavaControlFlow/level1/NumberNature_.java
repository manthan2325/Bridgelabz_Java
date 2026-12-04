/*
Problem 6 - Java Control Flow Level 1
Write a program to check whether a given number is positive, negative, or zero.
Hint => 
1. Take an integer input n from the user.
2. Use if-else if-else to check n > 0, n < 0, and the remaining zero case.
3. Print whether the number is positive, negative, or zero.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses an if-else if-else conditional chain to classify an integer as positive, negative, or zero.

*/
import java.util.*;


public class NumberNature_ {
    /*
     * Main method to read an integer and determine its sign.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        /*
         * Classify n as positive, negative, or zero.
         */
        if (n > 0) {
            System.out.println("Positive Number");
        } else if (n < 0) {
            System.out.println("Negative Number");
        } else {
            System.out.println("Zero");
        }
        sc.close();
    }
}
