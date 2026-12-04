/*
 * Problem: Find the union of two Sets.
 * Run this small example and check the output.
 */
import java.util.*;

public class union_two_sets {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Set<Integer> result = new HashSet<>(Set.of(1, 2));
        result.addAll(Set.of(2, 3));
        System.out.println(result);
    }
}
