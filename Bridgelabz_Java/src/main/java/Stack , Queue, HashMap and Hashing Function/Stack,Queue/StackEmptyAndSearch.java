/*
Problem 3 - Stack and Queue Level 1
Write a program to check if a stack is empty and to search an element in it.
Hint => 
1. Create a Stack and push some elements.
2. Use empty() to check whether the stack has elements.
3. Use search(element) to get the 1-based position from the top and print it.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Stack.empty() reports emptiness; Stack.search(e) returns distance from top; O(n) search.

*/ 

import java.util.Stack;

public class StackEmptyAndSearch {
    /* 
     * Multi-line comment:
     * empty() returns true when no elements are on the stack.
     * search(Object o) returns the 1-based position from the top where the element is found,
     * or -1 if the element is absent. Search scans from top to bottom, O(n).
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Is empty: " + stack.empty());
        System.out.println("Position of 20 from top: " + stack.search(20));
        System.out.println("Position of 99 from top: " + stack.search(99));
    }
}
