/*
Problem 13 - Java Control Flow Level 1
Write a program to compute a loop-based sum and the formula-based sum n * (n + 1) / 2, and compare both results.
Hint => 
1. Take an integer input n from the user; if n < 0, print the invalid message.
2. Otherwise compute b = n * (n + 1) / 2 and compute a using a for loop from 0 to n (note: i is also incremented inside the loop body).
3. Compare a and b and print whether both methods give the same result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Validates non-negative input, computes an iterative sum and the arithmetic formula sum, and checks if they are equal.

*/
import java.util.*;

public class CheckNaturalNo1{
    /*
     * Main method to compare loop-based and formula-based natural number sums.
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
            /*
             * Accumulate i into a in a for loop from 0 to n.
             */
            for(int i=0;i<=n;i++){
                a += i;
                i++;
            }
            /*
             * Check if the loop sum and formula sum match.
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