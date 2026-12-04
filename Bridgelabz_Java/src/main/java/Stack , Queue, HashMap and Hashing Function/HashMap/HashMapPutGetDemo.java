/*
Problem 1 - HashMap Level 1
Write a program to demonstrate HashMap put and get operations.
Hint => 
1. Create a HashMap with String keys and Integer values.
2. Insert key-value pairs using put().
3. Retrieve values using get() and print them.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: HashMap put/get use hashing for average O(1) insertion and retrieval by key.

*/ 

import java.util.HashMap;

public class HashMapPutGetDemo {
    /* 
     * Multi-line comment:
     * HashMap stores key-value pairs in a hash table.
     * put(key, value) inserts or replaces a mapping; get(key) returns the mapped value or null.
     * Average-case O(1) time for both operations when hash codes distribute well.
     */
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Apple", 100);
        map.put("Banana", 150);
        map.put("Cherry", 200);
        System.out.println("Price of Banana: " + map.get("Banana"));
        System.out.println("Price of Apple: " + map.get("Apple"));
        System.out.println("Full map: " + map);
    }
}
