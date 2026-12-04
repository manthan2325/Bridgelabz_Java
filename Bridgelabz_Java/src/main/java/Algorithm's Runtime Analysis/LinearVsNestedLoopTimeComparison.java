/*
Problem 7 - Algorithm's Runtime Analysis Level 1
Write a program to compare the running time of a single loop (O(n)) versus nested loops (O(n^2)) for the same input size.
Hint => 
1. Take an integer n as input representing the input size.
2. Run a single loop n times and record the time; then run nested loops n*n times and record the time.
3. Print both times and observe that nested loops take much longer as n grows.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Measures and compares linear O(n) single-loop vs quadratic O(n^2) nested-loop runtime for the same n.

*/ 

import java.util.Scanner;

public class LinearVsNestedLoopTimeComparison {
    /* 
     * Multi-line comment:
     * This program compares O(n) and O(n^2) runtimes empirically.
     * A single loop performs n operations; nested loops perform n*n operations.
     * The difference becomes significant as the input size n increases.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter input size n : ");
        int n = sc.nextInt();
        long start, end;
        start = System.nanoTime();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += i;
        }
        end = System.nanoTime();
        long linearTime = end - start;
        start = System.nanoTime();
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }
        end = System.nanoTime();
        long quadTime = end - start;
        System.out.println("Single loop (O(n))  time : " + linearTime + " ns, sum = " + sum);
        System.out.println("Nested loops (O(n^2)) time : " + quadTime + " ns, count = " + count);
        sc.close();
    }
}
