/*
Problem 10 - Stack and Queue Level 1
Write a program to implement a stack using a single queue.
Hint => 
1. Use a Queue; to push, enqueue the new element then rotate the queue so the new element moves to the front.
2. Rotation: dequeue and enqueue the existing size-1 elements.
3. pop() and peek() operate on the front of the queue; O(n) push, O(1) pop/peek.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Single queue simulates a stack by rotating elements on each push so newest is at front; O(n) push.

*/ 

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingSingleQueue {
    /* 
     * Multi-line comment:
     * A queue alone is FIFO, so to emulate LIFO we rotate the queue on every push:
     * enqueue the new item, then move the previous size-1 items from front to rear.
     * This places the newest item at the front, making pop/peek operate on the front.
     * push costs O(n) due to rotation; pop and peek are O(1).
     */
    static class StackUsingQueue {
        Queue<Integer> q = new LinkedList<>();
        void push(int x) {
            int size = q.size();
            q.add(x);
            for (int i = 0; i < size; i++) {
                q.add(q.poll());
            }
        }
        int pop() {
            if (q.isEmpty()) { System.out.println("Stack empty"); return -1; }
            return q.poll();
        }
        int peek() {
            if (q.isEmpty()) { System.out.println("Stack empty"); return -1; }
            return q.peek();
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        StackUsingQueue s = new StackUsingQueue();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Peek: " + s.peek());
        System.out.println("Pop: " + s.pop());
    }
}
