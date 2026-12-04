/*
Problem 23 - StringBuilder and StringBuffer Level 1
Write a program to append strings using StringBuilder.
Hint => 
1. Create a StringBuilder object.
2. Use append() to add multiple strings.
3. Print the result using toString().
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuilder.append mutates the buffer; efficient string building.

*/ 
public class AppendString
{
	public static void main(String[] args) {
	    // Go through the values one by one.
	    String s = "Hello";
	    int n = s.length();
	    StringBuffer sb = new StringBuffer();
	    for(int i=0;i<n;i++){
	        sb.append(s.charAt(i));
	    }
	    System.out.println("String is : " + sb.toString());
	}
}
