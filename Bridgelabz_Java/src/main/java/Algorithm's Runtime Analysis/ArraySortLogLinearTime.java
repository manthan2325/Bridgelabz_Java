/*
Problem 5 - Algorithm's Runtime Analysis Level 1
Write a program to simulate a log-linear operation by sorting a copy of the array using a simple merge-like pass and report its time complexity.
Hint => 
1. Declare an integer array and create a copy of it.
2. Sort the copied array using Arrays.sort (which uses a log-linear algorithm).
3. The sorting step dominates, so the time complexity is O(n log n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses Arrays.sort, a dual-pivot quicksort/mergesort variant, giving O(n log n) log-linear runtime.

*/ 

import java.util.Arrays;

public class ArraySortLogLinearTime {
    /* 
     * Multi-line comment:
     * This program demonstrates log-linear time complexity O(n log n).
     * Sorting n elements with an efficient algorithm takes n log n operations.
     * The runtime grows proportionally to n multiplied by log n.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int[] arr = {40, 10, 30, 20, 50};
        int[] copy = arr.clone();
        Arrays.sort(copy);
        System.out.println("Original array : " + Arrays.toString(arr));
        System.out.println("Sorted array   : " + Arrays.toString(copy));
        System.out.println("Time Complexity : O(n log n)");
        System.out.println("Efficient sorting grows as n log n with input size n.");
    }
}
