/*
 * Problem: Keep names that start with A using a stream.
 * Run this small example and check the output.
 */
package main.java.Streams;

import java.util.*;

public class keep_names_start_stream {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<String> names = List.of("Asha", "Ravi", "Anu").stream().filter(name -> name.startsWith("A")).toList();
        System.out.println(names);
    }
}
