/*
Problem 1 - Linked List Level 1
Write a program to create a singly linked list and insert nodes at the end.
Hint => 
1. Define a Node class with data and next fields.
2. Maintain a head pointer; for each new node, traverse to the last node and link the new node.
3. Display the list by traversing from head to the end.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Node class with data/next; insert at end traverses to tail then links; O(n) per insertion, O(n) display.

*/ 

class Node {
    int data;
    Node next;
    Node(int data) { this.data = data; }
}

public class SinglyLinkedListInsertEnd {
    /* 
     * Multi-line comment:
     * A singly linked list consists of nodes where each node points to the next node.
     * Inserting at the end requires walking to the last node (O(n)) then linking.
     * Display walks from head printing each node's data until next is null.
     */
    Node head;
    void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        SinglyLinkedListInsertEnd list = new SinglyLinkedListInsertEnd();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        System.out.print("Linked List: ");
        list.display();
    }
}
