/*
Problem 6 - Linear Search Level 1
Write a program to search an element using linear search and print its position in 1-based form.
Hint => 
1. Take an integer array and a target value as input.
2. Loop through the array; when arr[i] equals target, print position i+1 and stop.
3. If no match is found by the end, print "Element not found".
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear scan reports the first match as a 1-based position; O(n) time.

*/ 

import java.util.Scanner;

public class LinearSearchOneBasedPositionLS {
    /* 
     * Multi-line comment:
     * Position is printed as i+1 so the first element is position 1, not index 0.
     * Stops at the first match to report the earliest position.
     * Gives a clear not-found message when the target is absent.
     */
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
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                System.out.println("Position : " + (i + 1));
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element not found.");
        }
        sc.close();
    }
}
