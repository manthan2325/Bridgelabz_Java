/*
Problem 1 - Linear Search Level 1
Write a program to search for a target element in an array using linear search and return its index or -1.
Hint => 
1. Take an integer array and a target value as input.
2. Traverse the array comparing each element with the target.
3. Return the current index on match; return -1 if the loop completes without a match.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Sequential scan returns the first matching index, else -1; O(n) time, O(1) space.

*/ 

import java.util.Scanner;

public class LinearSearchIndexOrMinusOne {
    /* 
     * Multi-line comment:
     * Linear search examines elements one by one from the start of the array.
     * It is simple and works on both sorted and unsorted data.
     * Worst case runs in O(n) time when the target is absent or last.
     */
    static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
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
        System.out.print("Enter target to search : ");
        int target = sc.nextInt();
        int index = search(arr, target);
        System.out.println(index != -1 ? "Found at index " + index : "Not found");
        sc.close();
    }
}
