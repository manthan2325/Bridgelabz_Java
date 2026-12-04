/*
Problem 6 - HashMap Level 1
Write a program to iterate over all values of a HashMap using values().
Hint => 
1. Create a HashMap and populate it with entries.
2. Get the values collection using values() and loop over it.
3. Print each value.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: values() returns a Collection view of values; enhanced for loop prints each value; duplicates possible.

*/ 

import java.util.Collection;
import java.util.HashMap;

public class HashMapIterateValues {
    /* 
     * Multi-line comment:
     * values() provides a Collection view of all values mapped in the map.
     * Multiple keys may map to the same value, so duplicate values can appear.
     * Iteration order is not guaranteed because HashMap is unordered.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 10);
        map.put("B", 20);
        map.put("C", 10);
        Collection<Integer> values = map.values();
        System.out.println("Values in map:");
        for (Integer v : values) {
            System.out.println(v);
        }
    }
}
