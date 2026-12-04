/*
Problem 1 - Stack and Queue Level 1
Write a program to demonstrate stack push, pop and peek operations using java.util.Stack.
Hint => 
1. Create a Stack and push a few elements.
2. Peek at the top element without removing it.
3. Pop the top element and print the stack afterwards.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: LIFO stack via java.util.Stack; push/pop/peek are constant-time operations.

*/ 

import java.util.Stack;

public class StackDemoPushPopPeek {
    /* 
     * Multi-line comment:
     * Stack operates on Last-In-First-Out (LIFO) principle.
     * push() adds to the top; peek() reads the top without removing;
     * pop() removes and returns the top element.
     * Each runs in O(1) time.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack: " + stack);
    }
}
