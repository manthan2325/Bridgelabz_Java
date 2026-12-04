/*
Problem 8 - Java Arrays Level 1
Write a program to take user input for n numbers, check whether each number
is positive, negative, or zero (and for positive numbers, check even or odd),
and finally compare the first and last elements of the array.
Hint => 
Read n and create an integer array arr of size n, then read n integers into it.
Loop through the array: for positive numbers print whether they are even or odd;
for negative numbers print Negative Number; for zero print 0.
Compare arr[0] and arr[n - 1] and print whether the first is greater, last is greater, or both are equal.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Store n integers in an array, classify each element by sign and parity, and compare the first and last elements.

*/

import java.util.*;

public class NumberNature {
    /*
     * Main method to classify array elements by sign/parity and compare endpoints.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr  = new int[n];

        /*
         * Read n integers from user input into the array.
         */
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        /*
         * Classify each number as positive (even/odd), negative, or zero.
         */
        for(int i=0;i<n;i++){
            if(arr[i] > 0){
                System.out.println("Positive Number");
                if(arr[i] % 2 == 0){
                    System.out.println("Even Number");
                }else{
                    System.out.println("Odd Number");
                }
            }else if(arr[i] < 0){
                System.out.println("Negative Number");
            }else{
                System.out.println("0");
            }
        }

        /*
         * Compare the first and last elements of the array.
         */
        int first = arr[0];
        int last = arr[n-1];
        if(first > last){
            System.out.println("First element is Greater");
        }else if(first < last){
            System.out.println("Last element is greater");
        }else{
            System.out.println("Both Elements are equal");
        }
        sc.close();
    }
}
