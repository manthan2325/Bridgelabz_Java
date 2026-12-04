/*
Problem 24 - StringBuilder and StringBuffer Level 1
Write a program to remove duplicate characters from a string using StringBuilder.
Hint => 
1. Create a StringBuilder with the input string.
2. Traverse characters and append only first occurrence to result.
3. Print the string without duplicates.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Tracks seen characters and builds result with StringBuilder; O(n^2) worst case.

*/ 


import java.util.HashSet;

public class Duplicatechar
{
	/* 
	 * Multi-line comment:
	 * Removes duplicate characters from a string using StringBuilder.
	 */
	public static void main(String[] args) {
	    // Go through the values one by one.
	    String s = "Hello";
	    int n = s.length();
	    StringBuilder sb = new StringBuilder();
	    HashSet<Character> st = new HashSet<>();
	    for(int i=0;i<n;i++){
	        if(!st.contains(s.charAt(i))){
				st.add(s.charAt(i));
	            sb.append(s.charAt(i));
	        }
	    }
	    System.out.println("String is : " + sb.toString());
	}
}
