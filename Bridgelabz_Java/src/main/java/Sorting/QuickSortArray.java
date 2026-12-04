/*
Problem 5 - Sorting Level 1
Write a program to sort an array using Quick Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. Pick a pivot and partition the array so elements smaller than pivot are on the left.
3. Recursively sort the left and right parts; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Pivot-based partitioning with recursive sorting of sub-arrays; average O(n log n) time.

*/ 

import java.util.Arrays;

public class QuickSortArray {
    /* 
     * Multi-line comment:
     * Quick Sort picks a pivot and partitions the array into elements less than and greater than the pivot.
     * It then recursively sorts the two partitions.
     * Average case O(n log n); worst case O(n^2) if pivots are poor, but typically very fast in practice.
     */
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {10, 7, 8, 9, 1, 5};
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
