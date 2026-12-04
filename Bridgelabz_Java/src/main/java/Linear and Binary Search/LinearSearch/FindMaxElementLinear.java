/*
Problem 3 - Linear Search Level 1
Write a program to find the maximum element in an array using linear search.
Hint => 
1. Take an integer array as input.
2. Initialize max with the first element and compare it with every other element.
3. Update max whenever a larger element is found and print the result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear scan tracks the largest value seen; returns the maximum element; O(n).

*/ 

import java.util.Scanner;

public class FindMaxElementLinear {
    /* 
     * Multi-line comment:
     * Linear search can find the maximum by retaining the largest value seen so far.
     * Each element is compared once with the current maximum.
     * Runs in O(n) time and uses O(1) extra space.
     */
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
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
        System.out.println("Maximum element : " + findMax(arr));
        sc.close();
    }
}
