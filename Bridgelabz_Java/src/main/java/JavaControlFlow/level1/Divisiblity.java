/*
Problem 1 - Java Control Flow Level 1
Write a program to check if a number is divisible by 5.
Hint => 
1. Take an integer input n from the user using Scanner.
2. Check if n % 5 == 0 using an if-else statement.
3. Print whether the number is divisible by 5 or not.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses the modulo operator (%) inside an if-else block to check if the remainder when divided by 5 is zero.

*/
import java.util.*;

public class Divisiblity {
    /*
     * Main method to read an integer and check its divisibility by 5.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        /*
         * Check if the remainder of n divided by 5 is 0.
         */
        if (n % 5 == 0) {
            System.out.println("Divisible by 5");
        } else {
            System.out.println("Not Divisible by 5");
        }
        sc.close();
    }
}