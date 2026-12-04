/*
 * Problem: Find the key with the largest value.
 * Run this small example and check the output.
 */
import java.util.*;

public class key_largest_value {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Map<String, Integer> scores = Map.of("A", 7, "B", 9);
        String best = ""; int maximum = Integer.MIN_VALUE;
        for (String key : scores.keySet()) if (scores.get(key) > maximum) { maximum = scores.get(key); best = key; }
        System.out.println(best);
    }
}
