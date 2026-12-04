/*
Problem 6 - Java Arrays Level 1
Create a program to find the multiplication table of a number entered by
the user from 6 to 9, store the results in an array, and display them.
Hint => 
Take an integer input and store it in number.
Create an integer array multiplicationResult of size 4 to store results for multipliers 6 to 9.
Use a loop from 6 to 9 to compute number * i and store it at index i - 6.
Loop from 6 to 9 again to print each entry in the format number * i = result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Store multiplication products for multipliers 6 through 9 in a 4-element array and print the formatted table.

*/

import java.util.*;

public class MultiplicationTable6To9 {
    /*
     * Main method to compute and display the multiplication table from 6 to 9.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        int[] multiplicationResult = new int[4];

        /*
         * Compute and store multiplication results for multipliers 6 through 9.
         */
        for(int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        /*
         * Display the stored multiplication table from 6 to 9.
         */
        for(int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]);
        }

        sc.close();
    }
}