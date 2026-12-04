/*
Problem 10 - Sorting Level 1
Write a program to compare Bubble Sort and Selection Sort by printing the sorted array from both.
Hint => 
1. Take two identical integer arrays as input.
2. Sort one using Bubble Sort and the other using Selection Sort.
3. Print both sorted arrays to show they produce the same result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Sorts copies with Bubble Sort and Selection Sort; both O(n^2) and yield identical sorted output.

*/ 

import java.util.Arrays;

public class CompareBubbleVsSelectionSort {
    /* 
     * Multi-line comment:
     * Applies Bubble Sort and Selection Sort to identical copies of the input.
     * Both are simple O(n^2) comparison sorts and produce the same ascending order.
     * Demonstrates that different algorithms can achieve the same sorted result.
     */
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j]; arr[j] = arr[j + 1]; arr[j + 1] = t;
                }
            }
        }
    }
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) if (arr[j] < arr[min]) min = j;
            int t = arr[min]; arr[min] = arr[i]; arr[i] = t;
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] a = {64, 34, 25, 12, 22, 11, 90};
        int[] b = a.clone();
        bubbleSort(a);
        selectionSort(b);
        System.out.println("Bubble Sort : " + Arrays.toString(a));
        System.out.println("Selection Sort: " + Arrays.toString(b));
    }
}
