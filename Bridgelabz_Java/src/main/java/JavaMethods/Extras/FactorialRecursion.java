/*
Problem 10 - Java Methods Extras
Write a program to calculate the factorial of a number using a recursive method, with separate methods for taking input and displaying the result.
Hint => 
1. Create a method to read an integer from the user using Scanner.
2. Create a recursive method returning long with base cases for 0 and 1 returning 1, and recursive case n * calculateFactorial(n - 1).
3. Create a method to print the factorial result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Separates input reading, recursive factorial computation, and output display into dedicated static methods.

*/

import java.util.*;

public class FactorialRecursion {

    /*
     * Prompts the user and returns the integer input.
     */
    public static int takeInput(Scanner sc) {

        System.out.print("Enter a number: ");
        return sc.nextInt();
    }

    /*
     * Recursively computes the factorial of the given non-negative integer.
     */
    public static long calculateFactorial(int number) {

        /*
         * Base condition: factorial of 0 or 1 is 1.
         */
        if (number == 0 || number == 1) {
            return 1;
        }

        /*
         * Recursive step: n! = n * (n - 1)!.
         */
        return number * calculateFactorial(number - 1);
    }

    /*
     * Displays the computed factorial for the given number.
     */
    public static void displayResult(int number, long factorial) {

        System.out.println("Factorial of " + number + " = " + factorial);
    }

    /*
     * Coordinates reading input, computing the factorial, and displaying the result.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read input, compute factorial recursively, and display the result.
         */
        int number = takeInput(sc);

        long factorial = calculateFactorial(number);

        displayResult(number, factorial);

        sc.close();
    }
}