/*
 * Problem: Find values present only in the first Set.
 * Run this small example and check the output.
 */
import java.util.*;

public class values_present_only_first_set {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Set<Integer> result = new HashSet<>(Set.of(1, 2, 3));
        result.removeAll(Set.of(2, 4));
        System.out.println(result);
    }
}
