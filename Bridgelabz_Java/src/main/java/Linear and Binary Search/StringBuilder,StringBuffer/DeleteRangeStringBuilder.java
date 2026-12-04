/*
Problem 10 - StringBuilder and StringBuffer Level 1
Write a program to delete a range of characters from a StringBuilder using delete().
Hint => 
1. Create a StringBuilder with a sample string.
2. Use delete(start, end) to remove characters from index start up to end-1.
3. Print the string after deletion.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: delete(start, end) removes the character range [start, end); remaining characters shift left; O(n).

*/ 

public class DeleteRangeStringBuilder {
    /* 
     * Multi-line comment:
     * delete(start, end) removes characters in the half-open interval [start, end).
     * All characters after the deleted region shift toward the front of the buffer.
     * Effectively removes a substring in one operation on the mutable buffer.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder("Hello World");
        sb.delete(5, 11);
        System.out.println("After delete(5, 11) : " + sb);
    }
}
