/*
Problem 6 - Algorithm's Runtime Analysis Level 1
Write a program to compute the n-th Fibonacci number using plain recursion and determine its time complexity.
Hint => 
1. Write a recursive method fib(n) that returns fib(n-1) + fib(n-2) with base cases fib(0)=0, fib(1)=1.
2. Call the method for a small value of n (for example n = 10) to avoid long running time.
3. Each call branches into two calls, so the time complexity is exponential O(2^n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Naive recursion branches into two sub-calls per step; exponential O(2^n) runtime grows very fast with n.

*/ 

public class RecursiveFibonacciExponentialTime {
    /* 
     * Multi-line comment:
     * This program demonstrates exponential time complexity O(2^n).
     * Recursive Fibonacci without memoization recomputes the same values many times.
     * The number of calls roughly doubles for each increment of n.
     */
    static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int n = 10;
        long start = System.nanoTime();
        int result = fib(n);
        long end = System.nanoTime();
        System.out.println("Fibonacci(" + n + ") = " + result);
        System.out.println("Time taken (nanoseconds) : " + (end - start));
        System.out.println("Time Complexity : O(2^n)");
        System.out.println("Naive recursion has exponential runtime with n.");
    }
}
