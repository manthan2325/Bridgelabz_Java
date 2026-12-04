/*
Problem 7 - Binary Search Level 1
Write a program to find the floor of a target (largest element less than or equal to target) in a sorted array.
Hint => 
1. Declare a sorted integer array and a target value.
2. Use binary search; whenever arr[mid] <= target, record mid as a candidate and search the right half.
3. Print the candidate element if found, otherwise say no floor exists.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search records the rightmost element <= target as the floor; O(log n).

*/ 

public class FloorOfTarget {
    /* 
     * Multi-line comment:
     * The floor of target is the largest array element that is less than or equal to target.
     * On each qualifying mid, store it as candidate and continue searching right for a larger qualifying element.
     * Returns -1 when every element is greater than the target.
     */
    static int floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1, ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {1, 3, 8, 10, 15};
        int target = 12;
        int index = floor(arr, target);
        if (index != -1) {
            System.out.println("Floor of " + target + " is " + arr[index] + " at index " + index);
        } else {
            System.out.println("No floor exists for " + target);
        }
    }
}
