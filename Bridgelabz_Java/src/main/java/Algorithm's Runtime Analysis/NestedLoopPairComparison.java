/*
Problem 2 - Algorithm's Runtime Analysis Level 1
Write a program that uses nested loops to compare every pair of elements in an array and determine its time complexity.
Hint => 
1. Declare an integer array and initialize it with some values.
2. Use an outer loop and an inner loop to compare each pair (i, j) where j > i.
3. The nested loops run n*(n-1)/2 times, so the time complexity is O(n^2).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses two nested loops over the array; each element pair is examined once, giving quadratic O(n^2) runtime.

*/ 

public class NestedLoopPairComparison {
    /* 
     * Multi-line comment:
     * This program demonstrates quadratic time complexity O(n^2).
     * Two nested loops iterate over all pairs of array elements.
     * The number of operations grows proportionally to n squared.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {3, 1, 4, 1, 5};
        int n = arr.length;
        int comparisons = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate pair found at indices " + i + " and " + j);
                }
            }
        }
        System.out.println("Total comparisons made : " + comparisons);
        System.out.println("Time Complexity : O(n^2)");
    }
}
