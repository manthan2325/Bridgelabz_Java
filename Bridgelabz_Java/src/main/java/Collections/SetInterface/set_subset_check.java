/*
 * Problem: Check whether one Set is a subset of another.
 * Run this small example and check the output.
 */
import java.util.*;

public class set_subset_check {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Set<Integer> larger = Set.of(1, 2, 3);
        System.out.println(larger.containsAll(Set.of(1, 2)));
    }
}
