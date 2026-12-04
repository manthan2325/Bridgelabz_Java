/*
Problem 3 - HashMap Level 1
Write a program to remove an entry from a HashMap using remove().
Hint => 
1. Create a HashMap and populate it with entries.
2. Remove a specific key using remove(key) and print the removed value.
3. Print the map after removal to confirm the entry is gone.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: remove(key) deletes the mapping and returns the previous value, or null if absent; average O(1).

*/ 

import java.util.HashMap;

public class HashMapRemoveEntry {
    /* 
     * Multi-line comment:
     * remove(key) deletes the mapping for the key if present and returns the value that was removed.
     * If the key is absent, it returns null and the map is unchanged.
     * Average-case O(1) time.
     */
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Java", 1);
        map.put("Python", 2);
        map.put("C++", 3);
        Integer removed = map.remove("Python");
        System.out.println("Removed value: " + removed);
        System.out.println("Map after removal: " + map);
    }
}
