/*
Problem 9 - Linear Search Level 1
Write a program to search multiple targets in an array using linear search and print each target's index.
Hint => 
1. Take an integer array and a list of target values.
2. For each target, run a linear scan and record the first matching index.
3. Print each target with its found index or a not-found note.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Runs linear search once per target; O(k*n) time for k targets over an n-sized array.

*/ 

import java.util.Scanner;

public class SearchMultipleTargetsLinear {
    /* 
     * Multi-line comment:
     * Repeats linear search for every target value supplied by the user.
     * Each target gets the index of its first occurrence or a not-found result.
     * Total work is proportional to the number of targets times the array size.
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
        System.out.print("Enter number of targets : ");
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            System.out.print("Enter target " + (i + 1) + " : ");
            int target = sc.nextInt();
            int index = search(arr, target);
            System.out.println("Target " + target + " -> " + (index != -1 ? "index " + index : "not found"));
        }
        sc.close();
    }
}
