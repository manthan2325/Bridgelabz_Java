/*
Problem 7 - HashMap Level 1
Write a program to solve the Two Sum problem using a HashMap.
Hint => 
1. Take an integer array and a target sum as input.
2. For each element, compute complement = target - element and check if it is in the map.
3. If found, print the indices; otherwise store the current element and its index in the map.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Single pass with HashMap mapping value->index; for each element check complement; O(n) time, O(n) space.

*/ 

import java.util.HashMap;

public class TwoSumUsingHashMap {
    /* 
     * Multi-line comment:
     * While scanning the array, store each seen value with its index in the map.
     * For the current element, if target - element was seen earlier, we have a pair.
     * This finds the solution in one pass with O(n) time and O(n) extra space.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                System.out.println("Indices: " + map.get(complement) + " and " + i);
                return;
            }
            map.put(nums[i], i);
        }
        System.out.println("No pair found");
    }
}
