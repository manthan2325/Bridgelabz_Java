/*
Problem 2 - Stack and Queue Level 1
Write a program to demonstrate queue add, poll and peek operations using java.util.Queue.
Hint => 
1. Create a Queue backed by LinkedList and add a few elements.
2. Peek at the front element without removing it.
3. Poll the front element and print the queue afterwards.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: FIFO queue via java.util.Queue(LinkedList); add/poll/peek are constant-time operations.

*/ 

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemoAddPollPeek {
    /* 
     * Multi-line comment:
     * Queue operates on First-In-First-Out (FIFO) principle.
     * add() inserts at the rear; peek() reads the front without removing;
     * poll() removes and returns the front element (null if empty).
     * Each runs in O(1) time.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        Queue<String> queue = new LinkedList<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("Queue: " + queue);
    }
}
