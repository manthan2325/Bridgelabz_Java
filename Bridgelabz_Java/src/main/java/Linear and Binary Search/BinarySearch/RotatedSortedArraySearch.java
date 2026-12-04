/*
Problem 9 - Binary Search Level 1
Write a program to search for a target in a rotated sorted array using binary search.
Hint => 
1. Declare a rotated sorted array (e.g., {4,5,6,7,0,1,2}) and a target value.
2. Determine which half (left or right of mid) is sorted and check whether the target lies within that sorted half.
3. Narrow the search to the half that can contain the target; return index or -1.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Modified binary search identifies the sorted half and discards the other; O(log n).

*/ 

public class RotatedSortedArraySearch {
    /* 
     * Multi-line comment:
     * In a rotated sorted array, one half around mid is always sorted.
     * We check if the target lies inside the sorted half; if yes we search there, else in the other half.
     * Handles the rotation pivot while keeping O(log n) runtime.
     */
    static int search(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int index = search(arr, target);
        if (index != -1) {
            System.out.println("Element found at index : " + index);
        } else {
            System.out.println("Element not found.");
        }
    }
}
