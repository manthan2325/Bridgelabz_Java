/*
 * Problem: Reverse the order of items from a Queue.
 * Run this small example and check the output.
 */
import java.util.*;

public class reverse_order_items_from_queue {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Queue<Integer> queue = new ArrayDeque<>(List.of(1, 2, 3));
        Deque<Integer> stack = new ArrayDeque<>();
        while (!queue.isEmpty()) stack.push(queue.remove());
        while (!stack.isEmpty()) queue.add(stack.pop());
        System.out.println(queue);
    }
}
