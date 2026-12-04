/*
Monthly Calendar Display - Java String Level 3
Program to display a formatted calendar for a given month and year.
Hint => Use arrays for month names and days, check leap year for February, compute the starting weekday using the Gregorian calendar formula, and align days with %3d.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Resolves month name, day count (with leap-year adjustment), and starting day of week via Gregorian formula, then prints an aligned calendar grid.

*/

import java.util.*;

public class Calendar {

    /*
     * Returns the full name of the month corresponding to
     * the 1-based month number (1 = January .. 12 = December).
     */
    public static String getMonthName(int month) {

        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        return months[month - 1];
    }

    /*
     * Checks whether the given year is a leap year according
     * to Gregorian calendar rules.
     */
    public static boolean isLeapYear(int year) {

        if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {
            return true;
        }

        return false;
    }

    /*
     * Returns the total number of days in the specified month
     * and year, accounting for 29 days in February on leap years.
     */
    public static int getNumberOfDays(int month, int year) {

        int[] days = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        /* February has 29 days in a leap year */
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }

        return days[month - 1];
    }

    /*
     * Calculates the day of the week (0 = Sunday .. 6 = Saturday)
     * for the 1st of the given month and year using the Gregorian algorithm.
     */
    public static int getFirstDay(int month, int year) {

        int day = 1;

        int y0 = year - (14 - month) / 12;

        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        int m0 = month + 12 * ((14 - month) / 12) - 2;

        int d0 = (day + x + 31 * m0 / 12) % 7;

        return d0;
    }

    /*
     * Prints the month header, weekday labels, leading spaces for
     * the first day, and all days of the month in a weekly grid.
     */
    public static void displayCalendar(int month, int year) {

        String monthName = getMonthName(month);
        int numberOfDays = getNumberOfDays(month, year);
        int firstDay = getFirstDay(month, year);

        /* Print month/year title and weekday header */
        System.out.println("\n      " + monthName + " " + year);
        System.out.println(" Sun Mon Tue Wed Thu Fri Sat");

        /* Print leading indentation before day 1 */
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        /* Print each day of the month and wrap after Saturday */
        for (int day = 1; day <= numberOfDays; day++) {

            System.out.printf("%3d", day);

            /* Break to a new line at the end of each week */
            if ((day + firstDay) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }

    /*
     * Reads month and year inputs from the user and displays
     * the corresponding monthly calendar.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        displayCalendar(month, year);

        sc.close();
    }
}