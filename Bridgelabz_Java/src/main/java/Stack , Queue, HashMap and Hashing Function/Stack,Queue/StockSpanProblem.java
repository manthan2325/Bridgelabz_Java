/*
Problem 7 - Stack and Queue Level 1
Write a program to solve the Stock Span problem using a stack.
Hint => 
1. Take an array of daily stock prices.
2. For each day, pop from the stack while the price at the stack's top index is less than today's price.
3. The span is i - stack.peek() if stack not empty, else i + 1; push today's index onto the stack.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Monotonic decreasing stack of indices; span = distance to previous greater price; O(n) time.

*/ 

import java.util.Arrays;
import java.util.Stack;

public class StockSpanProblem {
    /* 
     * Multi-line comment:
     * Stock span for day i is the number of consecutive days before i (including i)
     * with price less than or equal to price[i].
     * A stack keeps indices with decreasing prices; for each day we pop weaker prices
     * and compute the gap to the nearest greater price on the left.
     * O(n) time since each index is pushed and popped once.
     */
    static int[] calculateSpan(int[] price) {
        int n = price.length;
        int[] span = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && price[st.peek()] <= price[i]) {
                st.pop();
            }
            span[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        return span;
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        int[] span = calculateSpan(price);
        System.out.println("Stock spans: " + Arrays.toString(span));
    }
}
