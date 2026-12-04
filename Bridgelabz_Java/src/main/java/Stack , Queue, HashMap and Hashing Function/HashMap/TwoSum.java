/*
Problem 52 - HashMap Level 1
Write a program to solve the Two Sum problem using a HashMap.
Hint => 
1. Store each value with its index in the HashMap.
2. For current element, check if complement (target - value) is present.
3. Return indices of the two numbers.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Single pass with HashMap maps value to index; O(n) time and space.

*/ 

import java.util.*;

public class TwoSum {
/* 
 * Multi-line comment:
 * Solves Two Sum using a HashMap in one pass.
 */
    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            // Check whether the required number was seen earlier
            if (map.containsKey(complement)) {
                System.out.println(
                    "Indices: " + map.get(complement) + ", " + i
                );
                return;
            }

            // Store number and its index
            map.put(arr[i], i);
        }

        System.out.println("Pair not found");
    }
}
