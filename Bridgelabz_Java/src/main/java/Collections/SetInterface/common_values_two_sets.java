/*
 * Problem: Find the common values in two Sets.
 * Run this small example and check the output.
 */
import java.util.*;

public class common_values_two_sets {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Set<Integer> result = new HashSet<>(Set.of(1, 2, 3));
        result.retainAll(Set.of(2, 3, 4));
        System.out.println(result);
    }
}
