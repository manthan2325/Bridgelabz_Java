/*
Problem 3 - Binary Search Level 1
Write a program to find the last occurrence of a target in a sorted array containing duplicates.
Hint => 
1. Declare a sorted array with duplicates and a target value.
2. When arr[mid] equals target, store mid as the answer and continue searching the right half.
3. After the loop, print the latest index where the target appears.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Right-biased binary search records the match and keeps searching higher indices; O(log n).

*/ 

public class LastOccurrenceBinarySearch {
    /* 
     * Multi-line comment:
     * When a match is found, the search narrows to the right half instead of stopping.
     * This finds the highest index of the target in a sorted array with duplicates.
     * Time complexity remains O(log n).
     */
    static int lastOccurrence(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                ans = mid;
                low = mid + 1;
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
        int index = lastOccurrence(arr, target);
        System.out.println("Last occurrence of " + target + " is at index : " + index);
    }
}
