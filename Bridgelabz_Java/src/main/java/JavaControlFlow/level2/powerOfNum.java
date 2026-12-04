/*
Problem 10 - Java Control Flow Level 2
Create a program to find the power of a number.
Hint => 
Get integer input for two variables named number and power.
Create a result variable with an initial value of 1.
Run a for loop from i = 1 to i <= power.
In each iteration of the loop, multiply result by number and assign it back to result, then print the final result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Initialize result to 1 and multiply it by number power times using a for loop.

*/

import java.util.Scanner;

public class powerOfNum {
    /*
     * Main method to read a base number and exponent, then compute
     * and print the power using repeated multiplication.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read base number and exponent from user */
        System.out.print("Enter number: ");
        int number = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();
        int result = 1;

        /* Multiply result by number for power iterations */
        for (int i = 1; i <= power; i++) {
            result = number * result;

        }
        System.out.println("Result = " + result);
        sc.close();
    }
}