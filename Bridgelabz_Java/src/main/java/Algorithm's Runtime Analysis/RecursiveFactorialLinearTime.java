/*
Problem 8 - Algorithm's Runtime Analysis Level 1
Write a program to compute the factorial of a number using recursion and determine its time complexity.
Hint => 
1. Write a recursive method fact(n) that returns n * fact(n-1) with base case fact(0)=1.
2. Call the method for a small value of n (for example n = 5) to keep output manageable.
3. The recursion makes n calls, so the time complexity is O(n) (number of calls grows linearly with n).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Recursive factorial makes n recursive calls; linear O(n) number of calls relative to input n.

*/ 

public class RecursiveFactorialLinearTime {
    /* 
     * Multi-line comment:
     * This program demonstrates linear time complexity O(n) via recursion depth.
     * Factorial recursion makes one call per integer from n down to 0.
     * The number of recursive calls grows linearly with the input n.
     */
    static int fact(int n) {
        if (n == 0) {
            return 1;
        }
        return n * fact(n - 1);
    }
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int n = 5;
        int result = fact(n);
        System.out.println("Factorial of " + n + " = " + result);
        System.out.println("Time Complexity : O(n)");
        System.out.println("The recursion makes n calls, linear in input size n.");
    }
}
