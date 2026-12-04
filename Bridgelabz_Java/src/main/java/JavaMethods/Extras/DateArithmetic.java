/*
Problem 2 - Java Methods Extras
Write a program that takes a date input from the user, adds 7 days, 1 month, and 2 years to it, then subtracts 3 weeks, and displays the final date.
Hint => 
1. Read the date string in yyyy-mm-dd format and parse it using LocalDate.parse().
2. Chain or apply plusDays(7), plusMonths(1), plusYears(2), and minusWeeks(3) on the LocalDate instance.
3. Print the resulting LocalDate.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Parses the user's date string into an immutable LocalDate object and sequentially applies plusDays, plusMonths, plusYears, and minusWeeks to compute the final date.

*/

import java.time.LocalDate;
import java.util.Scanner;

public class DateArithmetic {

    /*
     * Reads a date from the user, performs sequential date arithmetic
     * operations, and prints the resulting date.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read the date string and parse it into a LocalDate instance.
         */
        System.out.print("Enter date (yyyy-mm-dd): ");
        String input = sc.nextLine();

        LocalDate date = LocalDate.parse(input);

        /*
         * Sequentially add 7 days, 1 month, 2 years, and subtract 3 weeks.
         */
        date = date.plusDays(7);

        date = date.plusMonths(1);

        date = date.plusYears(2);

        date = date.minusWeeks(3);

        /*
         * Output the final computed date.
         */
        System.out.println("Final date: " + date);

        sc.close();
    }
}