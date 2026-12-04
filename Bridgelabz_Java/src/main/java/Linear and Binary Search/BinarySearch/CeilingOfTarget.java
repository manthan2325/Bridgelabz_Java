/*
Problem 6 - Binary Search Level 1
Write a program to find the ceiling of a target (smallest element greater than or equal to target) in a sorted array.
Hint => 
1. Declare a sorted integer array and a target value.
2. Use binary search; whenever arr[mid] >= target, record mid as a candidate and search the left half.
3. Print the candidate element if found, otherwise say no ceiling exists.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search records the leftmost element >= target as the ceiling; O(log n).

*/ 

public class CeilingOfTarget {
    /* 
     * Multi-line comment:
     * The ceiling of target is the smallest array element that is greater than or equal to target.
     * On each qualifying mid, store it as candidate and continue searching left for a smaller qualifying element.
     * Returns -1 when every element is smaller than the target.
     */
    static int ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {1, 3, 8, 10, 15};
        int target = 12;
        int index = ceiling(arr, target);
        if (index != -1) {
            System.out.println("Ceiling of " + target + " is " + arr[index] + " at index " + index);
        } else {
            System.out.println("No ceiling exists for " + target);
        }
    }
}
