/*
Problem 4 - Java Control Flow Level 1
Write a program to check if a number is a natural number and compute the sum of n natural numbers.
Hint => 
1. Take an integer input n from the user.
2. If n < 0, print that it is not a natural number.
3. Otherwise, calculate the sum using n * (n + 1) / 2 and print the result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Validates non-negative input with an if-else check and computes the sum in O(1) time using the arithmetic series formula.

*/
import java.util.*;

public class NaturalNo {
    /*
     * Main method to validate a natural number and compute the sum up to n.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        /*
         * Check if n is negative; otherwise compute the sum using n * (n + 1) / 2.
         */
        if(n < 0){
            System.out.println("Not a Natural Number");;
        }else{
            sum = n * (n + 1) / 2;
            System.out.println("Sum of Natural Numbers upto " + n + " is: " + sum);
        }
        sc.close();
    }
}
