/*
Problem 9 - Linked List Level 1
Write a program to find the middle element of a singly linked list.
Hint => 
1. Define a Node class and maintain head.
2. Use slow and fast pointers; advance slow by one and fast by two.
3. When fast reaches the end, slow points to the middle element.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Two-pointer technique; when fast reaches end, slow is at the middle; O(n) time, O(1) space.

*/ 

class Node9 {
    int data;
    Node9 next;
    Node9(int data) { this.data = data; }
}

public class FindMiddleElementLinkedList {
    /* 
     * Multi-line comment:
     * The fast pointer moves twice as fast as the slow pointer.
     * By the time fast reaches the end, slow has covered half the distance, i.e., the middle.
     * Works for both even and odd sized lists (returns first middle for even).
     */
    Node9 head;
    void insertAtEnd(int data) {
        Node9 newNode = new Node9(data);
        if (head == null) { head = newNode; return; }
        Node9 temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }
    int findMiddle() {
        Node9 slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }
    public static void main(String[] args) {
        // Repeat until the condition changes.
        FindMiddleElementLinkedList list = new FindMiddleElementLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        System.out.println("Middle element : " + list.findMiddle());
    }
}
