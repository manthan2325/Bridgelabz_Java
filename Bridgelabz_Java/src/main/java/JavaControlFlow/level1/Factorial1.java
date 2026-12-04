/*
Problem 15 - Java Control Flow Level 1
Write a program to find the factorial of an integer using a for loop.
Hint => 
1. Take an integer input n from the user and initialize prod = 1.
2. Use a for loop from i = n down to i >= 1, multiplying prod by i.
3. Print the computed factorial prod.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a downward-counting for loop from n to 1 to multiply integers into an accumulator variable.

*/
import java.util.*;

public class Factorial1 {
    /*
     * Main method to read an integer and compute its factorial using a for loop.
     */
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prod = 1;
        /*
         * Multiply prod by each integer from n down to 1.
         */
        for(int i=n;i>=1;i--){
            prod *= i;
        }
        System.out.println(prod);
        sc.close();
    }
}
