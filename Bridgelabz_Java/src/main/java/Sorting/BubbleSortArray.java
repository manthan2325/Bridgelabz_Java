/*
Problem 1 - Sorting Level 1
Write a program to sort an array using Bubble Sort and print the sorted array.
Hint => 
1. Take an integer array as input.
2. Repeatedly swap adjacent elements if they are in the wrong order.
3. After each pass the largest unsorted element bubbles to the end; print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Repeatedly swaps adjacent out-of-order elements; largest element settles at the end each pass; O(n^2) time.

*/ 

import java.util.Arrays;

public class BubbleSortArray {
    /* 
     * Multi-line comment:
     * Bubble Sort compares adjacent elements and swaps them when out of order.
     * After every full pass, the largest remaining element moves to its final position.
     * Simple but inefficient with O(n^2) time complexity in average and worst cases.
     */
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        bubbleSort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
