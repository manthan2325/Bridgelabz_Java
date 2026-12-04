/*
Problem 8 - HashMap Level 1
Write a program to count the frequency of each element in an array using a HashMap.
Hint => 
1. Take an integer array as input.
2. For each element, get its current count from the map (default 0) and put count+1.
3. Print each element with its frequency.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Maps each distinct value to its occurrence count using getOrDefault; O(n) time.

*/ 

import java.util.HashMap;
import java.util.Map;

public class CountElementFrequencyHashMap {
    /* 
     * Multi-line comment:
     * The map stores each distinct array element as key and its frequency as value.
     * getOrDefault(key, 0) returns the current count or 0 if unseen.
     * After one pass, print every element with how many times it appeared.
     * O(n) time and O(k) space where k is the number of distinct elements.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {1, 2, 2, 3, 1, 4, 2};
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int v : arr) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            System.out.println(entry.getKey() + " occurs " + entry.getValue() + " time(s)");
        }
    }
}
