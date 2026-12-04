/*
Problem 6 - Java Methods Extras
Write a program to take three integer inputs from the user and find the maximum of the three numbers using separate methods.
Hint => 
1. Create a method takeInput(Scanner sc) to read three integers into an array.
2. Create a method findMaximum(int[] numbers) to compare the three values and return the largest.
3. Call both methods from main and display the maximum number.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Modularizes input collection and maximum comparison into dedicated static methods using an integer array to store and compare the three numbers.

*/

import java.util.*;

public class MaximumOfThree {

    /*
     * Prompts the user for three integers and stores them
     * in a 3-element array before returning it.
     */
    public static int[] takeInput(Scanner sc) {

        int[] numbers = new int[3];

        System.out.print("Enter first number: ");
        numbers[0] = sc.nextInt();

        System.out.print("Enter second number: ");
        numbers[1] = sc.nextInt();

        System.out.print("Enter third number: ");
        numbers[2] = sc.nextInt();

        return numbers;
    }

    /*
     * Determines and returns the largest integer among the
     * three elements in the provided array.
     */
    public static int findMaximum(int[] numbers) {

        /*
         * Initialize maximum with the first element and compare
         * against the remaining two elements sequentially.
         */
        int maximum = numbers[0];

        if (numbers[1] > maximum) {
            maximum = numbers[1];
        }

        if (numbers[2] > maximum) {
            maximum = numbers[2];
        }

        return maximum;
    }

    /*
     * Entry point: reads three numbers, computes the maximum,
     * and prints the result to the console.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read the three user-provided integers into an array.
         */
        int[] numbers = takeInput(sc);

        /*
         * Compute the largest value from the array.
         */
        int maximum = findMaximum(numbers);

        /*
         * Output the maximum number and close the Scanner.
         */
        System.out.println("Maximum number: " + maximum);

        sc.close();
    }
}