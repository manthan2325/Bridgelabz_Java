/*
 * Problem: Remove repeated values from a List.
 * Run this small example and check the output.
 */
package main.java.Collections.listInterface;

import java.util.*;

public class remove_repeated_values_from_list {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<Integer> values = List.of(2, 3, 2, 4, 3);
        List<Integer> unique = new ArrayList<>();
        for (int value : values) if (!unique.contains(value)) unique.add(value);
        System.out.println(unique);
    }
}
