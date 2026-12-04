/*
Problem 7 - Linked List Level 1
Write a program to reverse a singly linked list.
Hint => 
1. Define a Node class and maintain head.
2. Use three pointers prev, current, next to reverse links iteratively.
3. Set head to prev at the end and display the reversed list.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Iterative reversal with prev/current/next pointers; O(n) time, O(1) space.

*/ 

class Node7 {
    int data;
    Node7 next;
    Node7(int data) { this.data = data; }
}

public class ReverseSinglyLinkedList {
    /* 
     * Multi-line comment:
     * Reverses by flipping each node's next pointer to point to its previous node.
     * Maintains prev, current and next references during the walk.
     * Finally head points to the last node, which becomes the new first node.
     */
    Node7 head;
    void insertAtEnd(int data) {
        Node7 newNode = new Node7(data);
        if (head == null) { head = newNode; return; }
        Node7 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    void reverse() {
        Node7 prev = null, current = head, next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    void display() {
        Node7 temp = head;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        ReverseSinglyLinkedList list = new ReverseSinglyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        System.out.print("Original: ");
        list.display();
        list.reverse();
        System.out.print("Reversed: ");
        list.display();
    }
}
