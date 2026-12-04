/*
Problem 10 - Linked List Level 1
Write a program to insert a node at a specific position in a singly linked list.
Hint => 
1. Define a Node class and a method insertAtPosition(int data, int position).
2. If position is 1, insert at the beginning; otherwise traverse to position-1 and link the new node.
3. Handle invalid positions by printing an error message.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Inserts at a 1-based position by stopping one node before and relinking; O(n) time.

*/ 

class Node10 {
    int data;
    Node10 next;
    Node10(int data) { this.data = data; }
}

public class InsertAtPositionLinkedList {
    /* 
     * Multi-line comment:
     * To insert at position p (1-based), stop at node p-1, set newNode.next = temp.next,
     * then temp.next = newNode. Position 1 is handled as a head insertion.
     * Positions beyond the list length are reported as invalid.
     */
    Node10 head;
    void insertAtPosition(int data, int position) {
        Node10 newNode = new Node10(data);
        if (position <= 0) { System.out.println("Invalid position"); return; }
        if (position == 1) { newNode.next = head; head = newNode; return; }
        Node10 temp = head;
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) { System.out.println("Position out of range"); return; }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    void display() {
        Node10 temp = head;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        InsertAtPositionLinkedList list = new InsertAtPositionLinkedList();
        list.insertAtPosition(10, 1);
        list.insertAtPosition(20, 2);
        list.insertAtPosition(15, 2);
        System.out.print("Linked List: ");
        list.display();
    }
}
