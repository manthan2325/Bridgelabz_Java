/*
Problem 9 - Stack and Queue Level 1
Write a program to print the first non-repeating character in a stream using a queue.
Hint => 
1. Maintain a queue of characters and a frequency array of size 256.
2. For each incoming character, increment its frequency and enqueue it.
3. While the queue's front has frequency > 1, dequeue it; the front is the first non-repeating char.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Queue holds candidate characters in arrival order; discard front while repeated; O(1) amortized per char.

*/ 

import java.util.LinkedList;
import java.util.Queue;

public class FirstNonRepeatingCharQueue {
    /* 
     * Multi-line comment:
     * A frequency array tracks how many times each character has appeared.
     * The queue stores characters in arrival order; characters whose frequency exceeds 1
     * are removed from the front. The front of the queue is the first non-repeating character.
     * Each character enters and leaves the queue at most once, giving amortized O(1) per character.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        String stream = "aabcddcef";
        int[] freq = new int[256];
        Queue<Character> q = new LinkedList<>();
        System.out.print("First non-repeating after each char: ");
        for (char c : stream.toCharArray()) {
            freq[c]++;
            q.add(c);
            while (!q.isEmpty() && freq[q.peek()] > 1) {
                q.poll();
            }
            System.out.print(q.isEmpty() ? "-1 " : q.peek());
        }
        System.out.println();
    }
}
