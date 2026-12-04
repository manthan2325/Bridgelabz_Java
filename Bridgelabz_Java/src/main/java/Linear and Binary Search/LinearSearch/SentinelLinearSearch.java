/*
Problem 7 - Linear Search Level 1
Write a program to perform linear search using a sentinel value at the end of the array.
Hint => 
1. Take an integer array and a target value; copy the array and append the target as a sentinel at the end.
2. Search the array without bounds checking until the target is found.
3. If found before the sentinel position, print its index; otherwise report not found.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Sentinel linear search appends the target to avoid bounds checks; O(n) time.

*/ 

public class SentinelLinearSearch {
    /* 
     * Multi-line comment:
     * A sentinel copy of the target is placed at the end so the loop always terminates on a match.
     * After the loop, if the match index is within the original length, the target existed.
     * Eliminates the per-iteration bounds check for slightly faster searching.
     */
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {10, 20, 30, 40, 50};
        int target = 30;
        int n = arr.length;
        int[] temp = new int[n + 1];
        System.arraycopy(arr, 0, temp, 0, n);
        temp[n] = target;
        int i = 0;
        while (temp[i] != target) {
            i++;
        }
        if (i < n) {
            System.out.println("Element found at index : " + i);
        } else {
            System.out.println("Element not found.");
        }
    }
}
