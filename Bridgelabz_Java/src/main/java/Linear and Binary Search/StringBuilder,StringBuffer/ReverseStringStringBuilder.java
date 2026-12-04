/*
Problem 2 - StringBuilder and StringBuffer Level 1
Write a program to reverse a string using StringBuilder's reverse() method.
Hint => 
1. Create a StringBuilder initialized with an input string.
2. Call reverse() on the StringBuilder.
3. Print the reversed string using toString().
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuilder.reverse() reverses the character sequence in place; O(n) time.

*/ 

public class ReverseStringStringBuilder {
    /* 
     * Multi-line comment:
     * reverse() modifies the character sequence in place without allocating a new StringBuilder.
     * Efficient and concise way to reverse a string compared to manual character swapping.
     * Prints the reversed form of the original input.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        String input = "OpenCode";
        StringBuilder sb = new StringBuilder(input);
        sb.reverse();
        System.out.println("Original : " + input);
        System.out.println("Reversed : " + sb.toString());
    }
}
