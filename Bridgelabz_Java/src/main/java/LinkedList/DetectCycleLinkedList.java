/*
Problem 8 - Linked List Level 1
Write a program to detect a cycle in a singly linked list using Floyd's cycle detection.
Hint => 
1. Define a Node class and a method hasCycle() using slow and fast pointers.
2. Move slow by one and fast by two; if they meet, a cycle exists.
3. Return true if they meet, false if fast reaches null.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Floyd's tortoise and hare; slow moves 1 step, fast 2; meeting implies a cycle; O(n) time, O(1) space.

*/ 

class Node8 {
    int data;
    Node8 next;
    Node8(int data) { this.data = data; }
}

public class DetectCycleLinkedList {
    /* 
     * Multi-line comment:
     * Floyd's algorithm uses two pointers at different speeds.
     * If a cycle exists, the fast pointer eventually laps the slow pointer and they meet.
     * If fast reaches null, the list ends and there is no cycle.
     */
    Node8 head;
    void insertAtEnd(int data) {
        Node8 newNode = new Node8(data);
        if (head == null) { head = newNode; return; }
        Node8 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    boolean hasCycle() {
        Node8 slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        DetectCycleLinkedList list = new DetectCycleLinkedList();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        System.out.println("Cycle detected (no cycle): " + list.hasCycle());
        // Create a cycle manually for demonstration
        list.head.next.next.next = list.head;
        System.out.println("Cycle detected (with cycle): " + list.hasCycle());
    }
}
