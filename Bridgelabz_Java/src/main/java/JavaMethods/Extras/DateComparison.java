/*
Problem 4 - Java Methods Extras
Write a program to compare two dates entered by the user and determine whether the first date is before, after, or equal to the second date.
Hint => 
1. Read two date strings in yyyy-MM-dd format and parse them with LocalDate.parse().
2. Use isBefore(), isAfter(), and isEqual() to compare the two LocalDate instances.
3. Print the corresponding comparison result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Parses both input strings into LocalDate objects and evaluates their chronological order using isBefore(), isAfter(), and isEqual().

*/

import java.time.LocalDate;
import java.util.Scanner;

public class DateComparison {

    /*
     * Reads two dates from the user, parses them into LocalDate objects,
     * and prints whether the first is before, after, or equal to the second.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Read both date strings from standard input.
         */
        System.out.print("Enter first date (yyyy-MM-dd): ");
        String input1 = sc.nextLine();

        System.out.print("Enter second date (yyyy-MM-dd): ");
        String input2 = sc.nextLine();

        /*
         * Parse the input strings into LocalDate instances.
         */
        LocalDate date1 = LocalDate.parse(input1);
        LocalDate date2 = LocalDate.parse(input2);

        /*
         * Compare the chronological order of the two dates.
         */
        if (date1.isBefore(date2)) {
            System.out.println("The first date is before the second date.");
        } else if (date1.isAfter(date2)) {
            System.out.println("The first date is after the second date.");
        } else if (date1.isEqual(date2)) {
            System.out.println("Both dates are the same.");
        }

        sc.close();
    }
}