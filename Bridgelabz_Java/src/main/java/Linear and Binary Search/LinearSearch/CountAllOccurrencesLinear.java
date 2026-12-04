/*
Problem 5 - Linear Search Level 1
Write a program to count all occurrences of a target element in an array using linear search.
Hint => 
1. Take an integer array and a target value as input.
2. Traverse the array and increment a counter each time an element matches the target.
3. Print the counter after the traversal ends.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear scan tallies every matching element; O(n) time and O(1) space.

*/ 

import java.util.Scanner;

public class CountAllOccurrencesLinear {
    /* 
     * Multi-line comment:
     * Visits every element once and increments the counter on each match.
     * Returns the total frequency of the target in the array.
     * Returns 0 when the target does not appear.
     */
    static int countOccurrences(int[] arr, int target) {
        int count = 0;
        for (int value : arr) {
            if (value == target) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size n : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter target to count : ");
        int target = sc.nextInt();
        System.out.println(target + " appears " + countOccurrences(arr, target) + " time(s).");
        sc.close();
    }
}
