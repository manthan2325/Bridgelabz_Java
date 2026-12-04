/*
Problem 7 - Java Methods Extras
Write a program to check whether a given integer is a prime number using a separate method.
Hint => 
1. Create a method isPrime(int number) that returns true if the number is prime and false otherwise.
2. Return false for any number less than or equal to 1.
3. Test divisibility from 2 up to the square root of the number (i * i <= number).
4. Call isPrime from main and display whether the number is prime.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Tests trial division from 2 up to sqrt(number) inside isPrime(int) and returns early if any factor divides the number evenly.

*/

import java.util.*;

public class PrimeNumberChecker {

    /*
     * Checks whether the given integer is prime by testing
     * divisibility from 2 up to the square root of the number.
     */
    public static boolean isPrime(int number) {

        /*
         * Numbers less than or equal to 1 are not prime by definition.
         */
        if (number <= 1) {
            return false;
        }

        /*
         * Check for any divisor i where i * i <= number;
         * if found, the number is composite.
         */
        for (int i = 2; i * i <= number; i++) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    /*
     * Entry point: reads an integer from the user, checks if it
     * is prime, and prints the result.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /*
         * Call the prime check method.
         */
        boolean result = isPrime(number);

        /*
         * Print whether the entered number is prime and close Scanner.
         */
        if (result) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }

        sc.close();
    }
}