/*
Problem 5 - Java Control Flow Level 1
Write a program to check whether a person is eligible to vote based on their age.
Hint => 
1. Take an integer input age from the user.
2. Check if age >= 18 using an if-else statement.
3. Print "Eligible to vote" or "Not Eligible to vote".
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a simple if-else condition to check whether the entered age meets the minimum voting age of 18.

*/
import java.util.*;

public class Vote {
    /*
     * Main method to read the user's age and check voting eligibility.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        /*
         * Verify if age is 18 or older.
         */
        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not Eligible to vote");
        }
        sc.close();
    }
}
