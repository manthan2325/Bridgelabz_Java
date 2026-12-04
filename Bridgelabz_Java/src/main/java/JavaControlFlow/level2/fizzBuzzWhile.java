/*
Problem 6 - Java Control Flow Level 2
Rewrite the FizzBuzz program using a while loop to print numbers from 0 to n, replacing multiples of 3 with "Fizz", multiples of 5 with "Buzz", and multiples of both with "FizzBuzz".
Hint => 
Take an integer n as user input and initialize a counter i = 0.
Check if n > 0 and run a while loop while i <= n.
Inside the loop, check divisibility by 3 and 5, 3 alone, and 5 alone, and increment i in each iteration.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Validate positive input and use a while loop with an incrementing counter i from 0 to n to evaluate FizzBuzz conditions.

*/

import java.util.Scanner;

public class fizzBuzzWhile {
    /*
     * Main method to run FizzBuzz from 0 to n using a while loop.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read upper bound and initialize loop counter */
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int i = 0;

        /* Validate positive input before running while loop */
        if (n > 0) {
            /* Evaluate FizzBuzz conditions for each i from 0 to n */
            while (i <= n) {
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");

                } else if (i % 3 == 0) {
                    System.out.println("Fizz");

                } else if (i % 5 == 0) {
                    System.out.println("Buzz");

                } else {
                    System.out.println(i);
                }

                i++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }
        sc.close();
    }

}