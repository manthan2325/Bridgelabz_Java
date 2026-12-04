/*
Problem 8 - Binary Search Level 1
Write a recursive program to implement binary search on a sorted array.
Hint => 
1. Define a recursive method binarySearch(arr, target, low, high).
2. Base case: if low > high return -1; compute mid and compare with target.
3. Recurse into the left half if target < arr[mid], else into the right half; return mid on match.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Recursive binary search halves the range each call; O(log n) time and O(log n) stack space.

*/ 

public class RecursiveBinarySearchMethod {
    /* 
     * Multi-line comment:
     * The recursive version passes shrinking low/high bounds down each call.
     * It stops when the range is empty (target absent) or when arr[mid] equals the target.
     * Each level of recursion processes half the previous range.
     */
    static int search(int[] arr, int target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) {
            return mid;
        } else if (target < arr[mid]) {
            return search(arr, target, low, mid - 1);
        } else {
            return search(arr, target, mid + 1, high);
        }
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int[] arr = {5, 10, 15, 20, 25, 30};
        int target = 20;
        int index = search(arr, target, 0, arr.length - 1);
        if (index != -1) {
            System.out.println("Element found at index : " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}
