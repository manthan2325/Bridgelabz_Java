/*
Problem 11 - Java Control Flow Level 1
Write a program to compute the sum of positive integers down to 1 using an infinite while loop with a break condition.
Hint => 
1. Take an integer input n from the user and initialize sum = 0.
2. Start a while(true) loop; break if n == 0 || n < 0.
3. Otherwise add n to sum, decrement n, and print the final sum after the loop.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses an infinite while(true) loop with an explicit break condition when n reaches 0 or below.

*/
import java.util.*;


public class Sum_1 {
    /*
     * Main method to compute the sum from n down to 1 using while(true) and break.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        /*
         * Loop until n becomes zero or negative, accumulating n into sum.
         */
        while(true){
            if(n == 0 || n < 0){
                break;
            }
            sum += n;
            n--;
        }
        System.out.println("Sum: " + sum);
        sc.close();
    }
}
