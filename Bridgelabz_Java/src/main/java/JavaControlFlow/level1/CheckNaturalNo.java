/*
Problem 12 - Java Control Flow Level 1
Write a program to compute the sum of n natural numbers using both a for loop and the formula n * (n + 1) / 2, and compare the results.
Hint => 
1. Take an integer input n from the user; if n < 0, print the invalid message.
2. Otherwise compute b = n * (n + 1) / 2 and compute a by summing 1 to n in a for loop.
3. Compare a and b and print whether both methods give the same result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Validates non-negative input, calculates the sum iteratively with a for loop and analytically with n*(n+1)/2, then compares both values.

*/
import java.util.*;

public class CheckNaturalNo{
    /*
     * Main method to compare iterative and formula-based natural number sums.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        /*
         * Reject negative inputs before computing sums.
         */
        if(n < 0){
            System.out.println("Not a prime Number");
        }else{
            int a = 0;
            int b = n * (n + 1) / 2;
            int i = 1;
            /*
             * Accumulate the sum from 1 to n using a for loop.
             */
            for(i=1;i <= n;i++){
                a += i;
            }
            /*
             * Verify that both computed sums match.
             */
            if(a == b){
                System.out.println("Sum of Natural Numbers from both methods are same");
            }else{
                System.out.println("Sum of Natural Numbers from both methods are not same");
            }
        }
        sc.close();
    }
}