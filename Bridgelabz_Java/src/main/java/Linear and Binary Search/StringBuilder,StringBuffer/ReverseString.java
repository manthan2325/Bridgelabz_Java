/*
Problem 25 - StringBuilder and StringBuffer Level 1
Write a program to reverse a string using StringBuffer.
Hint => 
1. Create a StringBuffer initialized with the input string.
2. Call reverse() on the StringBuffer.
3. Print the reversed string.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuffer.reverse() reverses the sequence in place; thread-safe.

*/ 

public class ReverseString{
/* 
 * Multi-line comment:
 * Reverses a string using StringBuffer reverse method.
 */
    public static void main(String[] args){
        // Use the sample values to show the result.
        StringBuilder sb = new StringBuilder("hello");
        sb.append("World");
        sb.reverse();
        System.out.println("String is : " + sb.toString());
    }
}
