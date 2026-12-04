/*
Problem 51 - HashMap Level 1
Write a program to find a pair of elements that sum to a target using a HashMap.
Hint => 
1. Store elements in a HashMap as you iterate.
2. For each element, check if target - element exists in the map.
3. Print the pair if found.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: HashMap stores seen values; finds complement in one pass; O(n).

*/ 

import java.util.*;

public class PairSum {
/* 
 * Multi-line comment:
 * Finds a pair summing to target using a HashMap.
 */
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            // Check if the required number was seen earlier
            if (map.containsKey(complement)) {
                System.out.println(
                    "Pair found: " + complement + ", " + arr[i]
                );
                return;
            }

            // Store the current number and its index
            map.put(arr[i], i);
        }

        System.out.println("Pair not found");
    }
}
