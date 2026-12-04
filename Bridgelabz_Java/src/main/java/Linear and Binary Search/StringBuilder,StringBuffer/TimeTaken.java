/*
Problem 26 - StringBuilder and StringBuffer Level 1
Write a program to measure time taken for string concatenation using StringBuilder vs String.
Hint => 
1. Record start time, concatenate using String in a loop, record end time.
2. Repeat with StringBuilder.append in a loop.
3. Print both times and compare.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuilder avoids creating intermediate immutable strings; faster for loops.

*/ 


public class TimeTaken
{
	public static void main(String[] args) {
	    // Go through the values one by one.
	    String s = "a";
	    int n = 1000000;
	    StringBuilder sb = new StringBuilder();
	    StringBuffer sb1 = new StringBuffer();
	    long start = System.nanoTime();
	    for(int i=0;i<n;i++){
	        sb.append(s);
	    }
	    long end = System.nanoTime() - start;
	    long start1 = System.nanoTime();
	    for(int i=0;i<n;i++){
	        sb1.append(s);
	    }
	    long end1 = System.nanoTime() - start1;
	    System.out.println("Time taken by StringBuilder is : " + end);
	    System.out.println("Time taken by StringBuffer is : " + end1);
	    
	}
}
