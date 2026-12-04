/*
Problem 9 - HashMap Level 1
Write a program to demonstrate merging two HashMaps.
Hint => 
1. Create two HashMaps with some overlapping and distinct keys.
2. Copy the first map into a result map and putAll() the second map into it.
3. Print the merged map; overlapping keys take the second map's values.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: putAll() copies all mappings from one map into another; later values overwrite earlier ones on key clash.

*/ 

import java.util.HashMap;

public class MergeTwoHashMaps {
    /* 
     * Multi-line comment:
     * putAll() copies every mapping from the source map into the target map.
     * When both maps contain the same key, the source's value overwrites the target's.
     * Useful for combining configurations or datasets keyed by the same identifier.
     */
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);
        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("B", 20);
        map2.put("C", 3);
        HashMap<String, Integer> merged = new HashMap<>(map1);
        merged.putAll(map2);
        System.out.println("Merged map: " + merged);
    }
}
