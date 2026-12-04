/*
Problem 9 - Algorithm's Runtime Analysis Level 1
Write a program to search a target in an array using a loop that halves the remaining search range (binary-style) and determine its time complexity.
Hint => 
1. Declare a sorted integer array and a target value.
2. Repeatedly set high = mid or low = mid based on comparison, halving the range each step.
3. Count the steps; halving the range each time gives O(log n) time complexity.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Halving the search range each iteration yields logarithmic O(log n) runtime relative to array size n.

*/ 

public class BinaryStyleHalvingSearch {
    /* 
     * Multi-line comment:
     * This program demonstrates logarithmic time complexity O(log n).
     * Each iteration reduces the candidate range by half.
     * The number of iterations grows as the logarithm of the input size n.
     */
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[] arr = {5, 15, 25, 35, 45, 55, 65, 75, 85, 95};
        int target = 55;
        int low = 0, high = arr.length - 1, steps = 0;
        int foundIndex = -1;
        while (low <= high) {
            steps++;
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                foundIndex = mid;
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Target " + target + " at index : " + foundIndex);
        System.out.println("Steps taken : " + steps);
        System.out.println("Time Complexity : O(log n)");
    }
}
