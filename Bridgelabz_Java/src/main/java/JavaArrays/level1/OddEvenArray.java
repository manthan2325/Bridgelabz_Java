/*
Problem 9 - Java Arrays Level 1
Create a program to separate odd and even numbers between 1 and a user-entered
natural number into two arrays, and print both arrays.
Hint => 
Read an integer number and validate that it is greater than 0; otherwise print an error and return.
Create odd and even arrays of size number / 2 + 1 along with oddIndex and evenIndex initialized to 0.
Loop from 1 to number, placing even values into even[] and odd values into odd[] while incrementing their indexes.
Print all stored odd numbers and even numbers using their respective index counts.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Partition integers from 1 to n into separate odd and even arrays using parity checks and separate index counters.

*/

import java.util.*;

public class OddEvenArray {
    /*
     * Main method to separate and display odd and even numbers from 1 to number.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();

        /*
         * Validate that the input is a natural number (> 0).
         */
        if (number <= 0) {
            System.out.println("Error: Please enter a natural number.");
            return;
        }

        int[] odd = new int[number / 2 + 1];
        int[] even = new int[number / 2 + 1];

        int oddIndex = 0;
        int evenIndex = 0;

        /*
         * Partition numbers from 1 to number into even and odd arrays.
         */
        for (int i = 1; i <= number; i++) {

            if (i % 2 == 0) {
                even[evenIndex] = i;
                evenIndex++;
            } else {
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        System.out.println("Odd numbers:");

        /*
         * Print all collected odd numbers.
         */
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }

        System.out.println();

        System.out.println("Even numbers:");

        /*
         * Print all collected even numbers.
         */
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }

        sc.close();
    }
}