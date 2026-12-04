/*
Problem 5 - Binary Search Level 1
Write a program to find a peak element in an array (an element greater than or equal to its neighbors) using binary search.
Hint => 
1. Declare an integer array and apply binary search on indices.
2. Compare arr[mid] with its right neighbor; if arr[mid] < arr[mid+1], a peak lies on the right, else on the left.
3. Return the index of a peak element found.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search compares mid with its right neighbor to locate a peak; O(log n) time.

*/ 

public class PeakElementBinarySearch {
    /* 
     * Multi-line comment:
     * A peak element is greater than or equal to its adjacent neighbors.
     * By comparing arr[mid] with arr[mid+1], we can discard the half that cannot contain a peak.
     * Guarantees finding a peak in O(log n) time for any array.
     */
    static int findPeak(int[] arr) {
        int low = 0, high = arr.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {1, 3, 20, 4, 1, 0};
        int peakIndex = findPeak(arr);
        System.out.println("A peak element is " + arr[peakIndex] + " at index : " + peakIndex);
    }
}
