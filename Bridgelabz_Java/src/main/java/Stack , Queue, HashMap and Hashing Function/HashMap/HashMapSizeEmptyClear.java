/*
Problem 4 - HashMap Level 1
Write a program to find the size of a HashMap and check if it is empty.
Hint => 
1. Create a HashMap and populate it with a few entries.
2. Print size() and isEmpty() before and after clearing the map.
3. Use clear() to remove all mappings.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: size() returns entry count; isEmpty() checks zero entries; clear() empties the map; O(1)/O(n).

*/ 

import java.util.HashMap;

public class HashMapSizeEmptyClear {
    /* 
     * Multi-line comment:
     * size() returns the number of key-value mappings currently in the map.
     * isEmpty() returns true when there are no mappings.
     * clear() removes all mappings, after which size() is 0 and isEmpty() is true.
     */
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("X", 10);
        map.put("Y", 20);
        System.out.println("Size: " + map.size() + ", Empty: " + map.isEmpty());
        map.clear();
        System.out.println("After clear - Size: " + map.size() + ", Empty: " + map.isEmpty());
    }
}
