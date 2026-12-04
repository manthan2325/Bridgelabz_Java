/*
Problem 2 - Sorting Level 1
Write a program to sort an array using Selection Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. For each position, find the minimum element in the remaining unsorted part.
3. Swap the minimum element with the element at the current position; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Repeatedly selects the minimum from the unsorted suffix and swaps it into place; O(n^2) time.

*/ 

import java.util.Arrays;

public class SelectionSortArray {
    /* 
     * Multi-line comment:
     * Selection Sort divides the array into sorted and unsorted parts.
     * It repeatedly finds the minimum of the unsorted part and swaps it to the sorted boundary.
     * Performs O(n^2) comparisons but only O(n) swaps.
     */
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {64, 25, 12, 22, 11};
        selectionSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
