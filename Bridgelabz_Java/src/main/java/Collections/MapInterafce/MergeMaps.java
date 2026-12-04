/*
 * Problem: Solve the Merge Maps problem using a Java collection.
 * Run the example and check its output.
 */

import java.util.*;

public class MergeMaps {

    static Map<String, Integer> merge(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new TreeMap<>(map1);   // copy of map1

        for (Map.Entry<String, Integer> entry : map2.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();

            if (result.containsKey(key)) {
                result.put(key, result.get(key) + value);   // key exists: add values
            } else {
                result.put(key, value);                      // new key: just add it
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Go through the values one by one.
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("B", 3);
        map2.put("C", 4);

        System.out.println("Map1: " + map1);
        System.out.println("Map2: " + map2);
        System.out.println("Output: " + merge(map1, map2));
    }
}