/*
Problem 3 - StringBuilder and StringBuffer Level 1
Write a program to insert and delete characters in a StringBuilder.
Hint => 
1. Create a StringBuilder with a sample string.
2. Use insert() to add a substring at a specific position.
3. Use deleteCharAt() or delete() to remove characters and print the final string.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: insert() adds text at an index and deleteCharAt() removes a character; O(n) per operation due to shifting.

*/ 

public class InsertDeleteStringBuilder {
    /* 
     * Multi-line comment:
     * insert(offset, str) shifts existing characters to make room for the inserted text.
     * deleteCharAt(index) removes the character at the given position and shifts the rest left.
     * Both operations may move characters, costing O(n) in the worst case.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder("Java");
        sb.insert(4, " Programming");
        System.out.println("After insert : " + sb);
        sb.deleteCharAt(4);
        System.out.println("After deleteCharAt(4) : " + sb);
    }
}
