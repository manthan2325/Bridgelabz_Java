/*
Problem 1 - Java Control Flow Level 2
Write a LeapYear program that takes a year as input and outputs whether the year is a Leap Year or not a Leap Year using multiple if-else statements.
Hint => 
Ensure the year is >= 1582, corresponding to the Gregorian calendar.
A Leap Year is divisible by 4 and not 100, unless it is also divisible by 400 (e.g., 1800 is not a Leap Year and 2000 is a Leap Year).
Use multiple if-else-if statements to check year < 1582, divisible by 400, divisible by 100, and divisible by 4 in order.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Validate Gregorian calendar range (>= 1582) and evaluate leap year divisibility rules using an ordered if-else-if chain.

*/

import java.util.Scanner;

public class LeapYear {
    /*
     * Main method to read a year and determine if it is a leap year
     * using multiple if-else statements.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read year from user input */
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        /* Check Gregorian calendar minimum year and divisibility rules */
        if (year < 1582) {
            System.out.println("Please enter a year >= 1582.");
        } else if (year % 400 == 0) {
            System.out.println("Year is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println("Year is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println("Year is a Leap Year");
        } else {
            System.out.println("Year is not a Leap Year");
        }

        sc.close();
    }
}