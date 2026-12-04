/*
Problem 1 - Algorithm's Runtime Analysis Level 1
Write a program to compute the sum of an integer array using a single for loop and determine its time complexity.
Hint => 
1. Declare an integer array and initialize it with some values.
2. Use a for loop to iterate over each element and accumulate the sum.
3. The loop runs once over n elements, so the time complexity is O(n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Iterates once over the array accumulating the sum; a single loop over n inputs gives linear O(n) runtime.

*/ 

public class ArraySumLinearTime {
    /* 
     * Multi-line comment:
     * This program demonstrates linear time complexity O(n).
     * A single for loop visits each array element exactly once.
     * As the input size n grows, the runtime grows proportionally to n.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {10, 20, 30, 40, 50};
        int sum = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum of array elements : " + sum);
        System.out.println("Time Complexity : O(n)");
        System.out.println("The loop runs n times, hence linear runtime.");
    }
}
