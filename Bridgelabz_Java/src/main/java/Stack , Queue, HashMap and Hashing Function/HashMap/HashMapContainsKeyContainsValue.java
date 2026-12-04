/*
Problem 2 - HashMap Level 1
Write a program to check if a key or value exists in a HashMap using containsKey and containsValue.
Hint => 
1. Create a HashMap and populate it with entries.
2. Use containsKey() to test for a key and containsValue() to test for a value.
3. Print the results of both checks.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: containsKey checks key presence, containsValue checks value presence; average O(1) / O(n).

*/ 

import java.util.HashMap;

public class HashMapContainsKeyContainsValue {
    /* 
     * Multi-line comment:
     * containsKey() returns true if the map has a mapping for the specified key.
     * containsValue() returns true if one or more keys map to the specified value.
     * containsKey is average O(1); containsValue may scan values, O(n) in the worst case.
     */
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println("Contains key B: " + map.containsKey("B"));
        System.out.println("Contains key Z: " + map.containsKey("Z"));
        System.out.println("Contains value 2: " + map.containsValue(2));
        System.out.println("Contains value 9: " + map.containsValue(9));
    }
}
