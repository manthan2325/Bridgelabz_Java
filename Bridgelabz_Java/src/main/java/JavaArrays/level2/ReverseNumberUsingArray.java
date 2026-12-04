/*
Problem 5 - Java Arrays Level 2
Create a program to take a number as input, store its digits in an array,
copy the digits in reverse order into another array, and display the reversed number.
Hint => 
1. Take user input for an integer number.
2. Count the number of digits using Math.abs(number) (treating 0 as 1 digit).
3. Extract and store the digits in their original order in an array.
4. Create a second array and copy the digits in reverse order.
5. Display the reversed digits (preserving a leading '-' if the input was negative).
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Counts digits, stores them in an int array in original order, reverses into a second array, and prints the result.

*/

import java.util.Scanner;

public class ReverseNumberUsingArray {
    /* Main method to extract digits, reverse them using a second array, and print the reversed number */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /* Store the absolute value to handle negative inputs uniformly */
        int temp = Math.abs(number);

        /* Count the total number of digits */
        int digitCount = 0;

        if (temp == 0) {
            digitCount = 1;
        } else {
            while (temp > 0) {
                digitCount++;
                temp /= 10;
            }
        }

        int[] digits = new int[digitCount];

        /* Populate the digits array in original left-to-right order */
        temp = Math.abs(number);

        for (int i = digitCount - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        int[] reverse = new int[digitCount];

        /* Copy elements from digits into reverse in reversed order */
        for (int i = 0; i < digitCount; i++) {
            reverse[i] = digits[digitCount - 1 - i];
        }

        /* Print the reversed number, preserving negative sign if applicable */
        System.out.print("Reverse of the number: ");

        if (number < 0) {
            System.out.print("-");
        }

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        System.out.println();

        sc.close();
    }
}