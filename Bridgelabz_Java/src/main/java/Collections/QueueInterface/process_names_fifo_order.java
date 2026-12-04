/*
 * Problem: Process names in first-in, first-out order.
 * Run this small example and check the output.
 */
import java.util.*;

public class process_names_fifo_order {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Queue<String> names = new ArrayDeque<>(List.of("Asha", "Ravi"));
        while (!names.isEmpty()) System.out.println(names.remove());
    }
}
