/*
Problem 11 - Java Control Flow Level 2
Create a program to find the factors of a number taken as user input.
Hint => 
Get the input value for a variable named number.
Run a for loop from i = 1 to i < number.
In each iteration of the loop, check if number is perfectly divisible by i.
If true, print the value of i.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterate from 1 up to number - 1 using a for loop and print every integer that divides number with zero remainder.

*/

import java.util.Scanner;

public class factors {
    /*
     * Main method to read an integer and print all its proper factors.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read the target number from user input */
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /* Loop from 1 to number - 1 and print divisors of number */
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}