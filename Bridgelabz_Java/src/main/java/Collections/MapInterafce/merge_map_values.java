/*
 * Problem: Add values from one Map to another.
 * Run this small example and check the output.
 */
import java.util.*;

public class merge_map_values {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Map<String, Integer> scores = new HashMap<>(Map.of("A", 2));
        scores.putAll(Map.of("B", 3));
        System.out.println(scores);
    }
}
