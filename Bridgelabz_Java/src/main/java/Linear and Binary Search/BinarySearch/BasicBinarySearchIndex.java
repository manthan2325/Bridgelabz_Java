/*
Problem 1 - Binary Search Level 1
Write a program to implement basic binary search on a sorted array and return the index of the target or -1.
Hint => 
1. Declare a sorted integer array and a target value.
2. Maintain low and high indices and compute mid = low + (high-low)/2.
3. Compare arr[mid] with target and shrink the range until the target is found or the range is empty.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Standard iterative binary search on a sorted array; O(log n) time, O(1) space.

*/ 

public class BasicBinarySearchIndex {
    /* 
     * Multi-line comment:
     * Binary search repeatedly divides the sorted search interval in half.
     * Requires the input array to be sorted in ascending order.
     * Returns the index of the target if present, otherwise returns -1.
     */
    static int search(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        int target = 40;
        int index = search(arr, target);
        if (index != -1) {
            System.out.println("Element found at index : " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}
