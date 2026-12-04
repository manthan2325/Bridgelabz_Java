/*
Problem 8 - Java Methods Extras
Write a program to generate and print the Fibonacci sequence up to a specified number of terms entered by the user using a separate method.
Hint => 
1. Read the number of terms from the user in main.
2. Create a static method that initializes the first two terms to 0 and 1.
3. Loop for the given number of terms, printing the current term and updating the previous two terms.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iteratively computes and prints each Fibonacci term in a dedicated static method by maintaining the two most recent values.

*/

import java.util.*;

public class FibonacciSequence {

    /*
     * Generates and prints the Fibonacci sequence up to the specified number of terms.
     */
    public static void generateFibonacci(int terms) {

        int first = 0;
        int second = 1;

        /*
         * Print the current term and advance the pair of previous terms on each iteration.
         */
        for (int i = 1; i <= terms; i++) {

            System.out.print(first + " ");

            int next = first + second;

            first = second;
            second = next;
        }

        System.out.println();
    }

    /*
     * Reads the desired number of terms from the user and prints the sequence.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read the term count and invoke generateFibonacci().
         */
        System.out.print("Enter number of terms: ");
        int terms = sc.nextInt();

        generateFibonacci(terms);

        sc.close();
    }
}