/*
Problem 10 - Java Control Flow Level 1
Write a program to compute the sum by decrementing a positive number using a while loop.
Hint => 
1. Take a double input n from the user; if n <= 0, print a prompt and return.
2. Initialize sum = 0.0 and use a while loop (n != 0 || n > 0) to add n to sum and decrement n.
3. Print the resulting sum.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Validates that the input is positive, then uses a while loop to accumulate the sum while decrementing n.

*/
import java.util.*;

public class Sum {
    /*
     * Main method to validate a positive double and accumulate its decremented sum.
     */
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        /*
         * Return early if n is non-positive.
         */
        if(n < 0 || n == 0){
            System.out.println("Please enter a positive number");
            return;
        }
        double sum = 0.0;
        /*
         * Accumulate n into sum and decrement n while n is positive or non-zero.
         */
        while(n != 0 || n > 0){
            sum += n;
            n--;
        }
        System.out.println("Sum: " + sum);
        sc.close();
    }
}
