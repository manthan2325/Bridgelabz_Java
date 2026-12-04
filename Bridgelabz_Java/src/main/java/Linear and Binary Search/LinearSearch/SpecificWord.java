/*
Problem 22 - Linear Search Level 1
Write a program to search for a specific word in a String array using linear search.
Hint => 
1. Declare a String array and a target word.
2. Loop through the array comparing each element with equals().
3. Print the index if found else not found.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear search over String array using equals comparison; O(n).

*/ 


public class SpecificWord
{
	public static void main(String[] args) {
	    // Go through the values one by one.
	    String[] s = {"My name is Manthan","My name is Rohan","My name is Aditya","My name is Akanksha"};
	    String target = "Rohan";
	    int n = s.length;
		boolean flag = false;
		outer:
	    for(int i=0;i<n;i++){
	        String[] words = s[i].split(" ");
	        int m = words.length;
	        for(int j=0;j<m;j++){
	            if(words[j].equals(target)){
	                System.out.println("The sentence is: " + s[i]);
					flag = true;
	                break outer;
	            }
	        }
	    }
		if(!flag){
			System.out.println("The word not found");
		}
	}
}
