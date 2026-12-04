/*
 * Problem: Count how many times each word appears.
 * Run this small example and check the output.
 */
import java.util.*;

public class word_frequency_map {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Map<String, Integer> counts = new HashMap<>();
        for (String word : List.of("cat", "dog", "cat")) counts.merge(word, 1, Integer::sum);
        System.out.println(counts);
    }
}
