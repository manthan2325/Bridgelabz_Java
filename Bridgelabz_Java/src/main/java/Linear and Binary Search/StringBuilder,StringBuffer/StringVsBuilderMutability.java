/*
Problem 9 - StringBuilder and StringBuffer Level 1
Write a program to demonstrate the difference between String, StringBuilder, and StringBuffer mutability.
Hint => 
1. Show that concatenating a String creates a new object (reference changes).
2. Show that appending to StringBuilder keeps the same object (mutable).
3. Print results to illustrate immutability of String vs mutability of builders.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Compares String immutability (new object) with StringBuilder mutability (same object, changed content).

*/ 

public class StringVsBuilderMutability {
    /* 
     * Multi-line comment:
     * String is immutable: concat produces a brand-new String object and the original is unchanged.
     * StringBuilder is mutable: append changes the content of the same object.
     * StringBuffer is like StringBuilder but synchronized/thread-safe.
     * This program demonstrates the object-reference difference after modification.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        String str = "Java";
        str = str + " Programming";
        System.out.println("String result : " + str);
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Programming");
        System.out.println("StringBuilder result : " + sb);
        System.out.println("StringBuilder is mutable; String concatenation creates a new object.");
    }
}
