/*
 * Problem: Find the largest number in a List.
 * Run this small example and check the output.
 */
package main.java.Collections.listInterface;

import java.util.*;

public class largest_number_list {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<Integer> values = List.of(4, 9, 2);
        int largest = values.get(0);
        for (int value : values) if (value > largest) largest = value;
        System.out.println(largest);
    }
}
