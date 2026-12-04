/*
Problem 10 - Linear Search Level 1
Write a program to measure the time taken by linear search to find an element.
Hint => 
1. Take an integer array and a target value as input.
2. Record the start time before linear search and end time after it.
3. Print the index found and the elapsed time in nanoseconds.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Wraps linear search with System.nanoTime() to measure elapsed time; O(n) search.

*/ 

import java.util.Scanner;

public class MeasureLinearSearchTime {
    /* 
     * Multi-line comment:
     * System.nanoTime() captures timestamps before and after the search.
     * The difference gives the elapsed time for the linear scan.
     * Useful to observe how search time grows with larger input sizes.
     */
    static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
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
        System.out.print("Enter target to search : ");
        int target = sc.nextInt();
        long start = System.nanoTime();
        int index = search(arr, target);
        long end = System.nanoTime();
        System.out.println(index != -1 ? "Found at index " + index : "Not found");
        System.out.println("Time taken : " + (end - start) + " ns");
        sc.close();
    }
}
