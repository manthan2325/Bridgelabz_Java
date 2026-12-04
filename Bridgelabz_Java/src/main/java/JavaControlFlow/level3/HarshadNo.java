/*
Problem 4 - Java Control Flow Level 3
Create a program to check if a number taken from the user is a Harshad Number.
Hint => 
A Harshad number is an integer that is divisible by the sum of its digits
(e.g. 21 is divisible by 2 + 1 = 3).
Get an integer input for n, save a copy in m, and initialize sum to 0.
Use a while loop while n != 0 to extract each digit via n % 10, add it to sum,
and remove the last digit via n / 10.
Check if m % sum == 0 and print whether the number is perfectly divisible.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Preserve the original number, sum its digits in a while loop, and check if the original number is divisible by the digit sum.

*/
import java.util.*;

public class HarshadNo {
    /*
     * Main method to read an integer and check whether it is divisible
     * by the sum of its digits (Harshad Number).
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int n = sc.nextInt();
        int m = n;

        /*
         * Extract each digit of n using modulo 10 and accumulate the digit sum
         * while reducing n by integer division by 10.
         */
        while(n != 0){
            int a = n % 10;
            sum += a;
            n = n / 10;
        }

        /*
         * Check if the original number m is evenly divisible by the sum of its digits.
         */
        if(m % sum == 0){
            System.err.println("Number is perfectly divisible");
        }else{
            System.err.println("Number is not divisible");
        }
        sc.close();
    }
}