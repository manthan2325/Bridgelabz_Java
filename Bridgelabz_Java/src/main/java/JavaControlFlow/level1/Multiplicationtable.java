/*
Problem 18 - Java Control Flow Level 1
Write a program to print the multiplication table of a given number from 0 to 10.
Hint => 
1. Take an integer input n from the user.
2. Use a for loop from i = 0 to i <= 10.
3. Print n * i = (i * n) on each iteration.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses a for loop from 0 to 10 to compute and display each line of the multiplication table for n.

*/
import java.util.*;


public class Multiplicationtable {
    /*
     * Main method to read an integer n and print its multiplication table from 0 to 10.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        /*
         * Print the product of n and i for i from 0 to 10.
         */
        for(int i=0;i<=10;i++){
            System.out.println(n + " * " + i + " = " + i*n);
        }   
        sc.close();
    }
}
