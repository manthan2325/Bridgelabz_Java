/*
Problem 7 - Java Control Flow Level 1
Write a program to check if a given month falls in the Spring Season.
Hint => 
1. Take an integer input month from the user.
2. Check if month is between 3 and 5 inclusive (month >= 3 && month <= 5).
3. Print "Spring Season" if true, otherwise print "Not Spring Season".
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a range check with logical AND (&&) inside an if-else statement to determine if the month is in Spring (months 3 to 5).

*/
import java.util.*;

public class SpringSeason {
    /*
     * Main method to read a month number and check if it is Spring Season.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();
        /*
         * Check if month falls in the range 3 to 5 (March to May).
         */
        if (month >= 3 && month <= 5) {
            System.out.println("Spring Season");
        } else {
            System.out.println("Not Spring Season");
        }
        sc.close();
    }
}
