/*
Problem 5 - HashMap Level 1
Write a program to iterate over all keys of a HashMap using keySet().
Hint => 
1. Create a HashMap and populate it with entries.
2. Get the key set using keySet() and loop over it with an enhanced for loop.
3. Print each key.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: keySet() returns a view of keys; enhanced for loop prints each key; iteration order not guaranteed.

*/ 

import java.util.HashMap;
import java.util.Set;

public class HashMapIterateKeys {
    /* 
     * Multi-line comment:
     * keySet() provides a Set view containing every key in the map.
     * An enhanced for loop visits each key once.
     * Since HashMap is not ordered, keys may appear in any order across runs.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Red", 1);
        map.put("Green", 2);
        map.put("Blue", 3);
        Set<String> keys = map.keySet();
        System.out.println("Keys in map:");
        for (String key : keys) {
            System.out.println(key);
        }
    }
}
