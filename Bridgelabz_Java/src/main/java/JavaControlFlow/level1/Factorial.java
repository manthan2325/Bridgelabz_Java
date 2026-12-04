/*
Problem 14 - Java Control Flow Level 1
Write a program to find the factorial of an integer using a while loop.
Hint => 
1. Take an integer input n from the user and initialize prod = 1.
2. Loop while n > 0, multiplying prod by n and decrementing n.
3. Print the computed factorial prod.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a while loop that multiplies an accumulator by n and decrements n until n reaches 0.

*/
import java.util.*;

public class Factorial {
    /*
     * Main method to read an integer and compute its factorial using a while loop.
     */
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prod = 1;
        /*
         * Multiply prod by n and decrement n while n is positive.
         */
        while(n > 0){
            prod *= n;
            n--;
        }
        System.out.println(prod);
        sc.close();
    }
}
