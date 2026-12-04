/*
Problem 12 - Java Control Flow Level 2
Create a program to find all the multiples of a number taken as user input below or equal to 100.
Hint => 
Get input value for a variable named number.
Run a for loop backward from i = 100 down to i = 1.
Inside the loop, skip values where i is not divisible by number using continue, otherwise print i.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Loop backward from 100 to 1, skipping non-multiples with continue and printing every value divisible by the input number.

*/

import java.util.Scanner;

public class multiples {
    /*
     * Main method to read a number and print all its multiples
     * from 100 down to 1.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read the base number from user input */
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /* Iterate from 100 down to 1 and print multiples of number */
        for (int i = 100; i >= 1; i--) {

            if (i % number != 0) {
                continue;
            }

            System.out.println(i);
        }

        sc.close();
    }
}