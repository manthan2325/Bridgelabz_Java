/*
 * Problem: Remove duplicate words with a Set.
 * Run this small example and check the output.
 */
import java.util.*;

public class remove_duplicate_words_set {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Set<String> words = new LinkedHashSet<>(List.of("java", "sql", "java"));
        System.out.println(words);
    }
}
