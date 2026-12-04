/*
Problem 3 - Linked List Level 1
Write a program to delete a node with a given value from a singly linked list.
Hint => 
1. Define a Node class and a method deleteByKey(int key).
2. Handle the case where the head itself holds the key by moving head to head.next.
3. Otherwise traverse, find the node before the target, and bypass the target node.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Removes first node matching key; head case handled separately; O(n) time.

*/ 

class Node3 {
    int data;
    Node3 next;
    Node3(int data) { this.data = data; }
}

public class DeleteNodeByKey {
    /* 
     * Multi-line comment:
     * Deletion by key must handle removal of the head node separately.
     * For other nodes, track the previous node and set previous.next = target.next to bypass it.
     * If the key is not found, the list remains unchanged.
     */
    Node3 head;
    void deleteByKey(int key) {
        if (head == null) return;
        if (head.data == key) { head = head.next; return; }
        Node3 temp = head;
        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }
    void display() {
        Node3 temp = head;
        while (temp != null) { System.out.print(temp.data + " "); temp = temp.next; }
        System.out.println();
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        DeleteNodeByKey list = new DeleteNodeByKey();
        list.insertAtEndLocal(10);
        list.insertAtEndLocal(20);
        list.insertAtEndLocal(30);
        list.insertAtEndLocal(40);
        System.out.print("Before deletion: ");
        list.display();
        list.deleteByKey(20);
        System.out.print("After deleting 20: ");
        list.display();
    }
    void insertAtEndLocal(int data) {
        Node3 newNode = new Node3(data);
        if (head == null) { head = newNode; return; }
        Node3 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
}
