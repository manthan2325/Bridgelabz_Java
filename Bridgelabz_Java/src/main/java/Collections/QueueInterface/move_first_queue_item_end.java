/*
 * Problem: Move the first Queue item to the end.
 * Run this small example and check the output.
 */
import java.util.*;

public class move_first_queue_item_end {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Queue<Integer> queue = new ArrayDeque<>(List.of(1, 2, 3));
        queue.add(queue.remove());
        System.out.println(queue);
    }
}
