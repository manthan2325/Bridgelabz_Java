/*
 * Problem: Look at the next item without removing it.
 * Run this small example and check the output.
 */
import java.util.*;

public class peek_next_queue_item {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Queue<String> tasks = new ArrayDeque<>(List.of("Print", "Save"));
        System.out.println(tasks.peek());
        System.out.println(tasks.size());
    }
}
