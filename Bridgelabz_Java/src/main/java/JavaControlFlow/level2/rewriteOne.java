/*
Problem 2 - Java Control Flow Level 2
Rewrite the Leap Year program to determine whether a year is a Leap Year using a single if condition with logical && and || operators.
Hint => 
Take year as integer input from the user.
Check in a single if condition that year >= 1582 AND ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0).
Print whether the year is a Leap Year or not a Leap Year.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Combine Gregorian range validation and leap year divisibility rules into a single boolean expression using && and ||.

*/

import java.util.Scanner;

public class rewriteOne {
    /*
     * Main method to check leap year using a single combined if condition.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read year from user input */
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        /* Evaluate Gregorian range and leap year rules in one condition */
        if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            System.out.println("Year is a Leap Year");
        } else {
            System.out.println("Year is not a Leap Year");
        }

        sc.close();
    }
}