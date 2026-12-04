/*
 * Problem: Reverse the order of a List.
 * Run this small example and check the output.
 */
package main.java.Collections.listInterface;

import java.util.*;

public class reverse_order_list {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        List<String> names = new ArrayList<>(List.of("Asha", "Ravi", "Mira"));
        Collections.reverse(names);
        System.out.println(names);
    }
}
