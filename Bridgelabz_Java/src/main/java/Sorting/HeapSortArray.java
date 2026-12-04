/*
Problem 7 - Sorting Level 1
Write a program to sort an array using Heap Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. Build a max heap from the array.
3. Repeatedly extract the maximum (root) and place it at the end, then heapify the reduced heap; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Builds a max heap then repeatedly extracts the root to the end; O(n log n) time, O(1) space.

*/ 

import java.util.Arrays;

public class HeapSortArray {
    /* 
     * Multi-line comment:
     * Heap Sort builds a max heap so the largest element is at the root.
     * It swaps the root with the last element, reduces the heap size, and heapifies again.
     * Repeating this extracts elements in descending order into the array tail, yielding ascending order.
     * O(n log n) time and O(1) extra space.
     */
    static void heapify(int[] arr, int n, int i) {
        int largest = i, left = 2 * i + 1, right = 2 * i + 2;
        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }
    static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {12, 11, 13, 5, 6, 7};
        heapSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
