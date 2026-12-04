/*
Problem 3 - Java Methods Extras
Write a program to display the current date in three different formats: dd/MM/yyyy, yyyy-MM-dd, and EEE, MMM dd, yyyy.
Hint => 
1. Obtain the current date using LocalDate.now().
2. Create three DateTimeFormatter instances using DateTimeFormatter.ofPattern() for each target format.
3. Format and print the current date with each formatter using LocalDate.format().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Retrieves the current system date via LocalDate.now() and formats it into three distinct string representations using DateTimeFormatter patterns.

*/

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormatting {

    /*
     * Obtains the current date and prints it in three formatted patterns.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.

        /*
         * Retrieve the current date from the system clock.
         */
        LocalDate currentDate = LocalDate.now();

        /*
         * Define DateTimeFormatter patterns for the three required formats.
         */
        DateTimeFormatter format1 =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter format2 =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");

        DateTimeFormatter format3 =
                DateTimeFormatter.ofPattern("EEE, MMM dd, yyyy");

        /*
         * Format and display the current date using each formatter.
         */
        System.out.println("Format 1: " + currentDate.format(format1));
        System.out.println("Format 2: " + currentDate.format(format2));
        System.out.println("Format 3: " + currentDate.format(format3));
    }
}