/*
 * Problem: Add even numbers using a stream.
 * Run this small example and check the output.
 */
package main.java.Streams;

import java.util.*;

public class add_even_numbers_stream {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        int sum = List.of(1, 2, 3, 4).stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }
}
