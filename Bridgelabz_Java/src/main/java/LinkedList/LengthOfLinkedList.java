/*
Problem 6 - Linked List Level 1
Write a program to find the length of a singly linked list.
Hint => 
1. Define a Node class and maintain head.
2. Traverse the list counting nodes until temp becomes null.
3. Print the count.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Traversal increments a counter per node; returns the list length; O(n) time.

*/ 

class Node6 {
    int data;
    Node6 next;
    Node6(int data) { this.data = data; }
}

public class LengthOfLinkedList {
    /* 
     * Multi-line comment:
     * Length is computed by counting each node visited during a full traversal.
     * Returns 0 for an empty list.
     * O(n) time and O(1) extra space.
     */
    Node6 head;
    void insertAtEnd(int data) {
        Node6 newNode = new Node6(data);
        if (head == null) { head = newNode; return; }
        Node6 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    int length() {
        int count = 0;
        Node6 temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        LengthOfLinkedList list = new LengthOfLinkedList();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        list.insertAtEnd(4);
        System.out.println("Length of linked list : " + list.length());
    }
}
