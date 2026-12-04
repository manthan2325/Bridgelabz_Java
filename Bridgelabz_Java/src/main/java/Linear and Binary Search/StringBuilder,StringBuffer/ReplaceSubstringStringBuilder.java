/*
Problem 8 - StringBuilder and StringBuffer Level 1
Write a program to replace a substring in a StringBuilder using replace().
Hint => 
1. Create a StringBuilder with a sample sentence.
2. Use replace(start, end, str) to substitute a portion of the text.
3. Print the modified string.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: replace(start, end, str) removes characters in [start, end) and inserts str; O(n) due to shifting.

*/ 

public class ReplaceSubstringStringBuilder {
    /* 
     * Multi-line comment:
     * replace(start, end, str) deletes the characters from start up to end-1 and inserts str at start.
     * Characters after the replaced region are shifted to accommodate the new length.
     * Useful for targeted edits inside a mutable string buffer.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder("I like Java");
        sb.replace(7, 10, "Python");
        System.out.println("Modified : " + sb);
    }
}
