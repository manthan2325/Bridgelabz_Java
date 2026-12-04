/*
Problem 10 - Binary Search Level 1
Write a program to count the total occurrences of a target in a sorted array using binary search.
Hint => 
1. Declare a sorted array with duplicates and a target value.
2. Find the first and last occurrence of the target using two binary searches.
3. The count is lastOccurrence - firstOccurrence + 1; if first occurrence is -1, count is 0.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Two binary searches locate first and last index; count = last - first + 1; O(log n).

*/ 

public class CountTotalOccurrencesBinary {
    /* 
     * Multi-line comment:
     * First finds the leftmost index of the target, then the rightmost index.
     * If the target exists, total occurrences = last index - first index + 1.
     * Both searches run in O(log n), giving an efficient count for sorted arrays with duplicates.
     */
    static int first(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) { ans = mid; high = mid - 1; }
            else if (arr[mid] < target) { low = mid + 1; }
            else { high = mid - 1; }
        }
        return ans;
    }
    static int last(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) { ans = mid; low = mid + 1; }
            else if (arr[mid] < target) { low = mid + 1; }
            else { high = mid - 1; }
        }
        return ans;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {1, 2, 2, 2, 3, 4};
        int target = 2;
        int f = first(arr, target), l = last(arr, target);
        int count = (f == -1) ? 0 : (l - f + 1);
        System.out.println("Total occurrences of " + target + " : " + count);
    }
}
