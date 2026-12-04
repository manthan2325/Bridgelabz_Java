/*
 * Problem: Process patients by priority.
 * Run this small example and check the output.
 */
import java.util.*;

public class process_patients_by_priority {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Queue<Integer> priorities = new PriorityQueue<>(List.of(3, 1, 2));
        while (!priorities.isEmpty()) System.out.println(priorities.remove());
    }
}
