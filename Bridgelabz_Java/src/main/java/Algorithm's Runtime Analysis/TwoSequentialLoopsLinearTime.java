/*
Problem 10 - Algorithm's Runtime Analysis Level 1
Write a program with two separate single loops over the same array and determine the overall time complexity.
Hint => 
1. Declare an integer array and initialize it with values.
2. Run one loop to compute the sum, then run a second loop to find the maximum element.
3. Since the loops run sequentially (2n operations) and constants are dropped, the time complexity is O(n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Two sequential single loops perform 2n operations; dropping constants gives linear O(n) runtime.

*/ 

public class TwoSequentialLoopsLinearTime {
    /* 
     * Multi-line comment:
     * This program demonstrates linear time complexity O(n) with sequential loops.
     * Two separate loops each run n times, totaling 2n operations.
     * Constant factors are ignored, so the overall complexity remains O(n).
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {7, 2, 9, 4, 6};
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Sum : " + sum);
        System.out.println("Maximum element : " + max);
        System.out.println("Time Complexity : O(n)");
        System.out.println("Two sequential loops still give linear O(n) runtime.");
    }
}
