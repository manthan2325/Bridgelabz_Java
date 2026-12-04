/*
Problem 5 - Stack and Queue Level 1
Write a program to reverse a stack using recursion.
Hint => 
1. Create a Stack and push some elements.
2. Recursively pop all elements, hold them in the call stack, then insert each at the bottom.
3. print the reversed stack.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Recursion pops all elements then inserts each at the bottom using a helper; O(n^2) time, O(n) recursion stack.

*/ 

import java.util.Stack;

public class ReverseStackUsingRecursion {
    /* 
     * Multi-line comment:
     * The stack is emptied recursively while holding elements in the call stack.
     * Each element is then inserted at the bottom of the remaining stack using insertAtBottom.
     * This reverses the stack in place using O(n) recursion depth and O(n^2) time.
     */
    static void insertAtBottom(Stack<Integer> stack, int x) {
        if (stack.isEmpty()) {
            stack.push(x);
            return;
        }
        int temp = stack.pop();
        insertAtBottom(stack, x);
        stack.push(temp);
    }
    static void reverseStack(Stack<Integer> stack) {
        if (!stack.isEmpty()) {
            int temp = stack.pop();
            reverseStack(stack);
            insertAtBottom(stack, temp);
        }
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println("Original stack: " + stack);
        reverseStack(stack);
        System.out.println("Reversed stack: " + stack);
    }
}
