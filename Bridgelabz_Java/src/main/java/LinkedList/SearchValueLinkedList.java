/*
Problem 4 - Linked List Level 1
Write a program to search for a value in a singly linked list.
Hint => 
1. Define a Node class and a method search(int key) returning boolean.
2. Traverse from head; return true if any node's data equals the key.
3. Return false if the end is reached without a match.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear traversal returns true on first match, false if absent; O(n) time.

*/ 

class Node4 {
    int data;
    Node4 next;
    Node4(int data) { this.data = data; }
}

public class SearchValueLinkedList {
    /* 
     * Multi-line comment:
     * Search walks the list node by node comparing data with the key.
     * Returns true immediately upon finding the key.
     * O(n) time in the worst case when the key is absent or at the end.
     */
    Node4 head;
    void insertAtEnd(int data) {
        Node4 newNode = new Node4(data);
        if (head == null) { head = newNode; return; }
        Node4 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    boolean search(int key) {
        Node4 temp = head;
        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        SearchValueLinkedList list = new SearchValueLinkedList();
        list.insertAtEnd(5);
        list.insertAtEnd(15);
        list.insertAtEnd(25);
        System.out.println("Search 15 : " + list.search(15));
        System.out.println("Search 100 : " + list.search(100));
    }
}
