/*
Problem 5 - Java Control Flow Level 2
Write a program FizzBuzz, take a number as user input, and if it is a positive integer loop from 0 to the number and print the number, but for multiples of 3 print "Fizz" instead of the number, for multiples of 5 print "Buzz", and for multiples of both print "FizzBuzz".
Hint => 
Take an integer n as user input and check if n > 0.
Use a for loop from i = 0 to i <= n.
Check divisibility by both 3 and 5 first, then by 3, then by 5, otherwise print i.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Validate that the input is positive, then use a for loop from 0 to n with an if-else-if chain to print FizzBuzz, Fizz, Buzz, or the number.

*/

import java.util.Scanner;

public class fizzBuzz {
    /*
     * Main method to run FizzBuzz from 0 to n using a for loop.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read upper bound from user */
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        /* Validate positive input before running FizzBuzz loop */
        if (n > 0) {
            /* Check multiples of 15, 3, and 5 in order */
            for (int i = 0; i <= n; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");

                } else if (i % 3 == 0) {
                    System.out.println("Fizz");

                } else if (i % 5 == 0) {
                    System.out.println("Buzz");

                } else {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("enter a valid positive number");

        }
        sc.close();
    }

}