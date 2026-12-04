/*
Problem 3 - Algorithm's Runtime Analysis Level 1
Write a program to search a target in a sorted array using binary search and determine its time complexity.
Hint => 
1. Declare a sorted integer array and a target value to search.
2. Maintain low and high pointers and repeatedly check the middle element.
3. Each iteration halves the search space, so the time complexity is O(log n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search halves the search interval each step; logarithmic O(log n) runtime relative to array size n.

*/ 

public class BinarySearchLogTime {
    /* 
     * Multi-line comment:
     * This program demonstrates logarithmic time complexity O(log n).
     * Binary search discards half of the remaining elements each iteration.
     * The number of steps grows logarithmically with the input size n.
     */
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 56};
        int target = 23;
        int low = 0, high = arr.length - 1, steps = 0;
        boolean found = false;
        while (low <= high) {
            steps++;
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                found = true;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Target " + target + " found : " + found);
        System.out.println("Steps taken : " + steps);
        System.out.println("Time Complexity : O(log n)");
    }
}
