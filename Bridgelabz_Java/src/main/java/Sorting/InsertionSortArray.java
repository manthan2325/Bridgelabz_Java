/*
Problem 3 - Sorting Level 1
Write a program to sort an array using Insertion Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. Consider elements one by one and insert each into its correct position among the already-sorted elements.
3. Shift larger elements one position to the right to make space; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Builds the sorted prefix by inserting each new element into its correct place; O(n^2) time.

*/ 

import java.util.Arrays;

public class InsertionSortArray {
    /* 
     * Multi-line comment:
     * Insertion Sort builds the final sorted array one item at a time.
     * It takes each element and places it into the correct position within the sorted prefix.
     * Efficient for small or nearly sorted data; O(n^2) worst-case time.
     */
    static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {12, 11, 13, 5, 6};
        insertionSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
