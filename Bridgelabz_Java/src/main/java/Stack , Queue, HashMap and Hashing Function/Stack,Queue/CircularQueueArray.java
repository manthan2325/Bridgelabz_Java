/*
Problem 4 - Stack and Queue Level 1
Write a program to implement a circular queue using an array.
Hint => 
1. Define an array, front, rear, size and capacity.
2. enqueue() inserts at (rear+1)%capacity if not full; updates rear and size.
3. dequeue() removes from front; front = (front+1)%capacity; updates size.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Circular array queue with modular indexing; reuses empty slots; O(1) enqueue/dequeue.

*/ 

public class CircularQueueArray {
    /* 
     * Multi-line comment:
     * A circular queue treats the array as a ring using modulo arithmetic.
     * rear advances as (rear+1)%capacity and front as (front+1)%capacity.
     * This reuses space freed at the front, unlike a linear queue.
     * O(1) time for enqueue and dequeue.
     */
    static class CircularQueue {
        int[] arr;
        int front, rear, size, capacity;
        CircularQueue(int capacity) {
            this.capacity = capacity;
            arr = new int[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }
        void enqueue(int val) {
            if (size == capacity) { System.out.println("Queue full"); return; }
            rear = (rear + 1) % capacity;
            arr[rear] = val;
            size++;
        }
        int dequeue() {
            if (size == 0) { System.out.println("Queue empty"); return -1; }
            int val = arr[front];
            front = (front + 1) % capacity;
            size--;
            return val;
        }
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        CircularQueue q = new CircularQueue(3);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println("Dequeued: " + q.dequeue());
        q.enqueue(4);
        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());
    }
}
