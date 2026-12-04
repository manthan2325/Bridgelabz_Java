/*
Problem 8 - Sorting Level 1
Write a program to sort an integer array in ascending order using Arrays.sort and print it.
Hint => 
1. Take an integer array as input.
2. Call Arrays.sort(arr) which uses a tuned dual-pivot QuickSort.
3. Print the sorted array using Arrays.toString().
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Delegates to java.util.Arrays.sort (dual-pivot QuickSort); O(n log n) average time.

*/ 

import java.util.Arrays;

public class ArraysSortPrimitives {
    /* 
     * Multi-line comment:
     * Arrays.sort for primitives uses dual-pivot QuickSort, which is O(n log n) on average.
     * It is a convenient, well-tested library method for sorting arrays.
     * Arrays.toString() formats the array for printing.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int[] arr = {5, 3, 8, 1, 9, 2};
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
