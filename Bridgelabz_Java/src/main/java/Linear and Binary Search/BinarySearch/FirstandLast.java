/*
Problem 13 - Binary Search Level 1
Write a program to find the first and last occurrence of a target in a sorted array with duplicates using binary search.
Hint => 
1. Declare a sorted array with duplicates and a target value.
2. Use binary search biased left to find first occurrence and biased right to find last occurrence.
3. Print both indices; if not found print -1.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Two binary searches locate leftmost and rightmost index of target; O(log n) each.

*/ 
public class FirstandLast {
/* 
 * Multi-line comment:
 * Finds first and last occurrence of a target in a sorted array with duplicates.
 */

    static int findFirst(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                ans = mid;
                high = mid - 1;      // look for an earlier one
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    static int findLast(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                ans = mid;
                low = mid + 1;       // look for a later one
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
        int[] arr = {1, 2, 2, 3, 4, 5, 6};
        int target = 2;

        System.out.println("First occurrence : " + findFirst(arr, target));  // 1
        System.out.println("Last occurrence  : " + findLast(arr, target));   // 2
    }
}
