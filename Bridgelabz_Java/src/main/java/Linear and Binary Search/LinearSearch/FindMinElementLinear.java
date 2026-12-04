/*
Problem 2 - Linear Search Level 1
Write a program to find the minimum element in an array using linear search.
Hint => 
1. Take an integer array as input.
2. Initialize min with the first element and compare it with every other element.
3. Update min whenever a smaller element is found and print the result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear scan tracks the smallest value seen; returns the minimum element; O(n).

*/ 

import java.util.Scanner;

public class FindMinElementLinear {
    /* 
     * Multi-line comment:
     * Linear search can also find the minimum by keeping the smallest value seen so far.
     * Each element is compared once with the current minimum.
     * Runs in O(n) time and uses O(1) extra space.
     */
    static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size n : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Minimum element : " + findMin(arr));
        sc.close();
    }
}
