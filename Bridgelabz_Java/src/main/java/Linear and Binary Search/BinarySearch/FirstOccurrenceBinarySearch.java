/*
Problem 2 - Binary Search Level 1
Write a program to find the first occurrence of a target in a sorted array containing duplicates.
Hint => 
1. Declare a sorted array with duplicates and a target value.
2. When arr[mid] equals target, store mid as the answer and continue searching the left half.
3. After the loop, print the earliest index where the target appears.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Left-biased binary search records the match and keeps searching lower indices; O(log n).

*/ 

public class FirstOccurrenceBinarySearch {
    /* 
     * Multi-line comment:
     * When a match is found, instead of stopping, the search narrows to the left half.
     * This guarantees the lowest index of the target in a sorted array with duplicates.
     * Time complexity remains logarithmic in the array size.
     */
    static int firstOccurrence(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                ans = mid;
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {1, 2, 2, 2, 3, 4, 4, 5};
        int target = 2;
        int index = firstOccurrence(arr, target);
        System.out.println("First occurrence of " + target + " is at index : " + index);
    }
}
