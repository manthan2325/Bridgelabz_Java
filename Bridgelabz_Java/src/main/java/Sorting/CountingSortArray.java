/*
Problem 6 - Sorting Level 1
Write a program to sort an array using Counting Sort and print the sorted array.
Hint => 
1. Take an integer array of non-negative numbers as input.
2. Find the maximum value and create a count array of size max+1.
3. Store frequencies, compute prefix sums, and place elements into the output array; print it.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Counts occurrences of each value then places them in order; O(n + k) time where k is the value range.

*/ 

import java.util.Arrays;

public class CountingSortArray {
    /* 
     * Multi-line comment:
     * Counting Sort counts how many times each distinct value appears, then uses prefix sums
     * to determine each element's final position. It is not comparison-based.
     * Runs in O(n + k) time where k is the range of input values; efficient when k is small.
     */
    static void countingSort(int[] arr) {
        if (arr.length == 0) return;
        int max = arr[0];
        for (int v : arr) if (v > max) max = v;
        int[] count = new int[max + 1];
        for (int v : arr) count[v]++;
        int index = 0;
        for (int v = 0; v <= max; v++) {
            while (count[v]-- > 0) {
                arr[index++] = v;
            }
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {4, 2, 2, 8, 3, 3, 1};
        countingSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
