/*
Problem 4 - Sorting Level 1
Write a program to sort an array using Merge Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. Recursively divide the array into two halves until each sub-array has one element.
3. Merge the sorted halves back together in sorted order; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Divide-and-conquer: split into halves, sort recursively, then merge; O(n log n) time.

*/ 

import java.util.Arrays;

public class MergeSortArray {
    /* 
     * Multi-line comment:
     * Merge Sort is a divide-and-conquer algorithm that splits the array in half,
     * recursively sorts each half, and merges the two sorted halves.
     * Guarantees O(n log n) time but uses O(n) extra space for merging.
     */
    static void mergeSort(int[] arr) {
        if (arr.length <= 1) return;
        int mid = arr.length / 2;
        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];
        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);
        mergeSort(left);
        mergeSort(right);
        merge(arr, left, right);
    }
    static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) arr[k++] = left[i++];
            else arr[k++] = right[j++];
        }
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        mergeSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
