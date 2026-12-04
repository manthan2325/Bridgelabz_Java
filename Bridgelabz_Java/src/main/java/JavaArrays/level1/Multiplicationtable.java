/*
Problem 7 - Java Arrays Level 1
Create a program to print the multiplication table of a number from 1 to 10
using an array to store the results.
Hint => 
Take an integer input n and create an integer array arr of size 10.
Loop from 1 to 10 and store n * i at index i - 1.
Loop from 1 to 10 again and print each result from the array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Compute products of n with 1 through 10 into a 10-element array and print each multiplication line.

*/

import java.util.*;

public class Multiplicationtable {
    /*
     * Main method to compute and display the multiplication table of n from 1 to 10.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[10];
        
        /*
         * Store multiplication results for multipliers 1 through 10.
         */
        for(int i=1;i<=10;i++){
            arr[i-1] = n * i;
        }

        /*
         * Print the multiplication table from the stored array values.
         */
        for(int i=1;i<= 10;i++){
            System.out.println(n + " * " + i + "=" + arr[i-1]);
        }
        sc.close();
    }
}