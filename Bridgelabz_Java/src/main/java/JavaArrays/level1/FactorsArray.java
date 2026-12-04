/*
Problem 2 - Java Arrays Level 1
Create a program to find the factors of a number taken as user input,
store the factors in a dynamically resized array, and display the factors.
Hint => 
Take an integer input for the number.
Initialize maxFactor to 10, create a factors array of size maxFactor, and set index to 0.
Loop from 1 to number and check if number is divisible by i.
If the array is full (index == maxFactor), double maxFactor, copy elements into a temp array, and reassign factors.
Store each factor in the array, increment index, and finally print all stored factors.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterate from 1 to the input number to find divisors and store them in an array that doubles in capacity when full.

*/

import java.util.*;

public class FactorsArray {
    /*
     * Main method to compute and display all factors of a user-entered number.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        /*
         * Find all divisors from 1 to number and resize the factors array if needed.
         */
        for (int i = 1; i <= number; i++) {

            if (number % i == 0) {

                /*
                 * Double the array capacity when the current array reaches its limit.
                 */
                if (index == maxFactor) {

                    maxFactor = maxFactor * 2;

                    int[] temp = new int[maxFactor];

                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    factors = temp;
                }

                factors[index] = i;
                index++;
            }
        }

        System.out.println("Factors of " + number + ":");

        /*
         * Print all collected factors up to the tracked index.
         */
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        sc.close();
    }
}