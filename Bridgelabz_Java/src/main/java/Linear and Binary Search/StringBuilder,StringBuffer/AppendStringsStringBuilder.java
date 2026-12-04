/*
Problem 1 - StringBuilder and StringBuffer Level 1
Write a program to demonstrate appending strings using StringBuilder and print the result.
Hint => 
1. Create a StringBuilder object.
2. Use append() to add multiple strings and numbers to it.
3. Convert to String using toString() and print the final result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuilder.append() builds a mutable string; toString() returns the result; O(n) for the build.

*/ 

public class AppendStringsStringBuilder {
    /* 
     * Multi-line comment:
     * StringBuilder is a mutable sequence of characters ideal for building strings in a single thread.
     * append() adds content without creating a new object each time.
     * toString() produces the final immutable String.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder();
        sb.append("Hello ");
        sb.append("Bridgelabz ");
        sb.append(2026);
        System.out.println("Result : " + sb.toString());
    }
}
