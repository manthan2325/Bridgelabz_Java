/*
Problem 4 - Java Control Flow Level 2
Write a program to check if the given number is a prime number or not.
Hint => 
Prime number checks apply to numbers greater than 1; numbers <= 1 are not prime.
Use a boolean variable isPrime initialized to true.
Loop from 2 to number - 1 and check if number % i == 0; if true, set isPrime to false and break out of the loop.
Print whether the number is prime based on isPrime.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Handle numbers <= 1 as non-prime, then test divisibility from 2 to number - 1 using a for loop with early break.

*/

import java.util.Scanner;

public class primeCheck {
    /*
     * Main method to read an integer and check whether it is prime.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read integer input and initialize prime flag */
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        boolean isPrime = true;

        /* Numbers <= 1 are not prime; otherwise test divisors from 2 to number - 1 */
        if (number <= 1) {
            isPrime = false;

        } else {
            for (int i = 2; i < number; i++) {

                if (number % i == 0) {
                    isPrime = false;
                    break;

                }
            }
        }

        /* Display prime check result */
        if (isPrime) {

            System.out.println(number + " is a Prime Number");
        } else {

            System.out.println(number + " is not a Prime Number");
        }

        sc.close();
    }
}