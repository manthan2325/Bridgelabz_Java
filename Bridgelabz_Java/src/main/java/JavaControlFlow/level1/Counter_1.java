/*
Problem 9 - Java Control Flow Level 1
Write a program to count from 1 up to a given integer using a for loop.
Hint => 
1. Take an integer input n from the user and initialize count to 0.
2. Use a for loop from i = 1 to i <= n, incrementing count on each iteration.
3. Print the final count.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a for loop iterating from 1 to n to increment a counter variable and display the total count.

*/
import java.util.*;

public class Counter_1 {
    /*
     * Main method to read an integer and count iterations from 1 to n using a for loop.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        /*
         * Iterate from 1 to n, incrementing count on each step.
         */
        for(int i = 1; i <= n; i++){
            count++;
        }
        System.out.println("Count: " + count);
    }
}
