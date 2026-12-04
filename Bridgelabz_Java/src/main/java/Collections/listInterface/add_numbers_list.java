/*
 * Problem: Add the numbers in a List.
 * Run this small example and check the output.
 */
package main.java.Collections.listInterface;

import java.util.*;

public class add_numbers_list {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<Integer> values = List.of(2, 4, 6);
        int sum = 0;
        for (int value : values) sum += value;
        System.out.println(sum);
    }
}
