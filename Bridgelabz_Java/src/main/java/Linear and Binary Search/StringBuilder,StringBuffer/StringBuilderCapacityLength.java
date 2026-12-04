/*
Problem 6 - StringBuilder and StringBuffer Level 1
Write a program to display the capacity and length of a StringBuilder.
Hint => 
1. Create a StringBuilder and append some text to it.
2. Print length() (number of characters) and capacity() (current internal buffer size).
3. Append more text beyond capacity and print length and capacity again to observe growth.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: length() returns character count; capacity() returns buffer size; capacity auto-grows as needed.

*/ 

public class StringBuilderCapacityLength {
    /* 
     * Multi-line comment:
     * length() is the number of characters currently in the builder.
     * capacity() is the size of the internal character buffer (defaults to 16 plus initial content).
     * When content exceeds capacity, the buffer expands automatically, typically by growing.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Initial length : " + sb.length() + ", capacity : " + sb.capacity());
        sb.append(" World, this is a longer string to test capacity growth");
        System.out.println("After append length : " + sb.length() + ", capacity : " + sb.capacity());
    }
}
