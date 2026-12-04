/*
Problem 5 - Java Control Flow Level 3
Create a program to calculate the day of the week for a given date (month, day, year).
Hint => 
Take integer inputs for month (m), day (d), and year (y) from the user.
Apply the Gregorian calendar formulas:
  y0 = y - (14 - m) / 12
  x = y0 + (y0 / 4) - (y0 / 100) + (y0 / 400)
  m0 = m + 12 * ((14 - m) / 12) - 2
  day = (d + x + (31 * m0 / 12)) % 7
Print the resulting day index (0 for Sunday, 1 for Monday, ..., 6 for Saturday).
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Compute the day of the week index (0-6) directly from month, day, and year using Gregorian calendar arithmetic.

*/

import java.util.Scanner;

public class DayOfWeek {
    /*
     * Main method to read month, day, and year inputs and compute
     * the corresponding day of the week (0 = Sunday to 6 = Saturday).
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /*
         * Read month, day, and year values from standard input.
         */
        System.out.println("enter m(month: ");
        int m = sc.nextInt();

        System.out.println("enter d (day): ");
        int d = sc.nextInt();

        System.out.println("enter y (year): ");
        int y = sc.nextInt();

        /*
         * Apply the Gregorian calendar formula to determine the day index (0-6).
         */
        int y0 = y - (14 - m) / 12;
        int x = y0 + (y0 / 4) - (y0 / 100) + (y0 / 400);
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int day = (d + x + (31 * m0 / 12)) % 7;

        /*
         * Output the calculated day of the week and close the scanner.
         */
        System.out.println(day);
        sc.close();
    }
}