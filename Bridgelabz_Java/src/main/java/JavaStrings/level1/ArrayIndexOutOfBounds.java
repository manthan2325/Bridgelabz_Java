/*
Problem 11 - Java String Level 1
Program to demonstrate ArrayIndexOutOfBoundsException and handle it using try-catch.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Access an invalid index (arr.length) in an array to trigger ArrayIndexOutOfBoundsException, then catch and handle it safely in a separate method.

*/

import java.util.*;

public class ArrayIndexOutOfBounds {
    /*
     * Generates ArrayIndexOutOfBoundsException by accessing index arr.length,
     * which is one past the last valid index.
     */
     // Method to generate the exception
    public static void gen(int[] arr){
        System.out.println(arr[arr.length]);
    }

    /*
     * Attempts the same out-of-bounds array access inside a try-catch block
     * and handles ArrayIndexOutOfBoundsException gracefully.
     */
     // Method to handle the exception
    public static void handle(int[] arr) {
        try {
            System.out.println(arr[arr.length]);
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            System.out.println("Array out of Bounds");
        }
    }

    /*
     * Main method: reads array size and elements from the user,
     * then invokes the exception-handling method.
     */
    public static void main(String[] args) {
        // Take number of elements
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        /*
         * Populate the array with n integer inputs from the user.
         */
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        // First call the method that generates the exception
        //gen(arr);
        // Then call the method that handles the exception
        handle(arr);
        sc.close();
    }
}
