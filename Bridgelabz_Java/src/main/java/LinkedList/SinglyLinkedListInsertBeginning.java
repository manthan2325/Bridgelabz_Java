/*
Problem 2 - Linked List Level 1
Write a program to insert a node at the beginning of a singly linked list.
Hint => 
1. Define a Node class with data and next fields.
2. Create a new node, set its next to the current head, then update head to the new node.
3. Display the list to verify the new node is first.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Insert at beginning links new node to old head and moves head; O(1) time.

*/ 

class Node2 {
    int data;
    Node2 next;
    Node2(int data) { this.data = data; }
}

public class SinglyLinkedListInsertBeginning {
    /* 
     * Multi-line comment:
     * Inserting at the beginning is O(1): the new node's next points to the current head,
     * then head is updated to reference the new node.
     * No traversal is needed regardless of list length.
     */
    Node2 head;
    void insertAtBeginning(int data) {
        Node2 newNode = new Node2(data);
        newNode.next = head;
        head = newNode;
    }
    void display() {
        Node2 temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        SinglyLinkedListInsertBeginning list = new SinglyLinkedListInsertBeginning();
        list.insertAtBeginning(30);
        list.insertAtBeginning(20);
        list.insertAtBeginning(10);
        System.out.print("Linked List: ");
        list.display();
    }
}
