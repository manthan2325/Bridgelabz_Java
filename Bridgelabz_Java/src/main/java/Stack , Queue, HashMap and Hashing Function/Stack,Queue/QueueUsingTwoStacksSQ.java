/*
Problem 6 - Stack and Queue Level 1
Write a program to implement a queue using two stacks.
Hint => 
1. Use two stacks inbox and outbox.
2. enqueue() pushes into inbox.
3. dequeue() pops from outbox; if outbox is empty, move all items from inbox to outbox first.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Two-stack queue with lazy reversal; enqueue on inbox, dequeue from outbox; amortized O(1).

*/ 

import java.util.Stack;

public class QueueUsingTwoStacksSQ {
    /* 
     * Multi-line comment:
     * New items are pushed onto inbox. To dequeue, if outbox is empty, every item is popped
     * from inbox and pushed onto outbox, reversing order so the oldest item is on top of outbox.
     * Each element is moved at most once from inbox to outbox, giving amortized O(1) per operation.
     */
    static class QueueTwoStacks {
        Stack<Integer> inbox = new Stack<>();
        Stack<Integer> outbox = new Stack<>();
        void enqueue(int x) { inbox.push(x); }
        int dequeue() {
            if (outbox.isEmpty()) {
                while (!inbox.isEmpty()) outbox.push(inbox.pop());
            }
            if (outbox.isEmpty()) { System.out.println("Queue empty"); return -1; }
            return outbox.pop();
        }
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        QueueTwoStacks q = new QueueTwoStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("Dequeue: " + q.dequeue());
    }
}
