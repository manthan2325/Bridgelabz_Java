/*
Problem 8 - Java Control Flow Level 1
Write a program to count down from a given integer to 0 using a while loop and track the iteration count.
Hint => 
1. Take an integer input n from the user and initialize count to 0.
2. Loop while n != 0, incrementing count and decrementing n on each iteration.
3. Print the final count.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a while loop that decrements n until it reaches 0 while incrementing a counter variable.

*/
import java.util.Scanner;

public class Counter {
    /*
     * Main method to read an integer and count iterations down to zero using a while loop.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        /*
         * Decrement n toward 0 while incrementing count on each step.
         */
        while(n != 0){
            count++;
            n--;
        }
        System.out.println("Count: " + count);
    }
}
