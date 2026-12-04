/*
 * Problem: Count the even values in a List.
 * Run this small example and check the output.
 */
package main.java.Collections.listInterface;

import java.util.*;

public class count_even_values_list {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<Integer> values = List.of(1, 2, 3, 4, 6);
        int count = 0;
        for (int value : values) if (value % 2 == 0) count++;
        System.out.println(count);
    }
}
