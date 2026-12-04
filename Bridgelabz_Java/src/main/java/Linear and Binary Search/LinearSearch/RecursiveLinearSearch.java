/*
Problem 8 - Linear Search Level 1
Write a recursive program to perform linear search on an array.
Hint => 
1. Define a recursive method linearSearch(arr, target, index).
2. Base case: if index equals array length return -1; if arr[index] equals target return index.
3. Otherwise recurse with index + 1.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Recursive linear search advances the index one step per call; O(n) time and O(n) stack depth.

*/ 

public class RecursiveLinearSearch {
    /* 
     * Multi-line comment:
     * The recursive method checks the current index and then moves to the next index.
     * Stops successfully when the element matches, or fails when the index passes the array length.
     * Uses the call stack to iterate, so depth is O(n) in the worst case.
     */
    static int search(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return search(arr, target, index + 1);
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int[] arr = {7, 14, 21, 28, 35};
        int target = 21;
        int index = search(arr, target, 0);
        System.out.println(index != -1 ? "Found at index " + index : "Not found");
    }
}
