/*
Problem 21 - Linear Search Level 1
Write a program to search for a negative number in an array using linear search.
Hint => 
1. Declare an integer array with positive and negative values.
2. Traverse the array and check if any element is less than 0.
3. Print the first negative number found or a message if none.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear scan checks each element for negativity; O(n) time.

*/ 
/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.io.FileReader;
import java.io.BufferedReader;

public class NegativeNo
{
	public static void main(String[] args) {
	    // Go through the values one by one.
	    int[] arr = {1,0,1,2,4,5,-4,-3};
	    int n = arr.length;
	    for(int i=0;i<n;i++){
	        if(arr[i] < 0){
	            System.out.println("The index is" + i);
	            break;
	        }
	    }
	    System.out.println("No negative number");
	}
}
