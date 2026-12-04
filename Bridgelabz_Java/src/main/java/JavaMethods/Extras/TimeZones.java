/*
Problem 1 - Java Methods Extras
Write a program to display the current date and time in GMT, IST, and PST using ZonedDateTime and ZoneId.
Hint => 
1. Import java.time.ZoneId and java.time.ZonedDateTime.
2. Call ZonedDateTime.now(ZoneId.of(...)) for "GMT", "Asia/Kolkata", and "America/Los_Angeles".
3. Print each ZonedDateTime value to the console.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses java.time.ZonedDateTime.now() with ZoneId instances for GMT, Asia/Kolkata (IST), and America/Los_Angeles (PST) to obtain and print current times.

*/

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TimeZones {

    /*
     * Entry point: retrieves and displays the current date and time
     * for GMT, IST, and PST time zones.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.

        /*
         * Obtain the current ZonedDateTime for GMT, IST (Asia/Kolkata),
         * and PST (America/Los_Angeles).
         */
        ZonedDateTime gmtTime =
                ZonedDateTime.now(ZoneId.of("GMT"));

        ZonedDateTime istTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime pstTime =
                ZonedDateTime.now(ZoneId.of("America/Los_Angeles"));

        /*
         * Print the formatted ZonedDateTime values for each time zone.
         */
        System.out.println("Current Time in GMT: " + gmtTime);
        System.out.println("Current Time in IST: " + istTime);
        System.out.println("Current Time in PST: " + pstTime);
    }
}