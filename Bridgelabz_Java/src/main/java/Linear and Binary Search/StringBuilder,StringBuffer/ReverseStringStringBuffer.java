/*
Problem 7 - StringBuilder and StringBuffer Level 1
Write a program to reverse a string using StringBuffer.
Hint => 
1. Create a StringBuffer initialized with an input string.
2. Call reverse() on the StringBuffer.
3. Print the reversed string.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuffer.reverse() reverses the sequence in place; thread-safe alternative to StringBuilder.reverse().

*/ 

public class ReverseStringStringBuffer {
    /* 
     * Multi-line comment:
     * StringBuffer.reverse() reverses the character sequence in place.
     * Unlike StringBuilder, StringBuffer is synchronized and safe for use across multiple threads.
     * Prints the reversed form of the original input string.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        String input = "Bridgelabz";
        StringBuffer sb = new StringBuffer(input);
        sb.reverse();
        System.out.println("Original : " + input);
        System.out.println("Reversed : " + sb);
    }
}
