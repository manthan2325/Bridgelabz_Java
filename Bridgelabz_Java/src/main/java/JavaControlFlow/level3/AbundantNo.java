/*
Problem 1 - Java Control Flow Level 3
Create a program to check if a number is an Abundant Number.
Hint => 
An abundant number is an integer in which the sum of all its proper divisors
is greater than the number itself (e.g. for 12: 1 + 2 + 3 + 4 + 6 = 16 > 12).
Get an integer input for n and initialize sum to 0.
Use a for loop from i = 1 to i < n and add i to sum whenever n % i == 0.
After the loop, check if sum > n and print whether it is an Abundant Number.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterate through all integers from 1 to n - 1, sum all proper divisors of n, and check if the sum exceeds n.

*/
import java.util.*;


public class AbundantNo {
    /*
     * Main method to read an integer from the user and determine
     * whether it is an Abundant Number.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        /*
         * Loop through all potential proper divisors from 1 up to n - 1
         * and accumulate those that divide n evenly.
         */
        for(int i=1;i<n;i++){
            if(n % i == 0){
                sum += i;
            }
        }

        /*
         * Compare the sum of proper divisors against the original number
         * to print whether the number is abundant.
         */
        if(sum > n){
            System.err.println("It is a Abundant No");
        }else{
            System.err.println("It is not a Abundant No");
        }
        sc.close();
    }
}
