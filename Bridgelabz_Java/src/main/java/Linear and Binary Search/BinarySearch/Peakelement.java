/*
Problem 14 - Binary Search Level 1
Write a program to find a peak element in an array using binary search.
Hint => 
1. Declare an integer array.
2. Use binary search comparing mid with its right neighbor to decide which half contains a peak.
3. Return the index of a peak element.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search discards the half that cannot contain a peak; O(log n) time.

*/ 


public class Peakelement
{
	public static void main(String[] args) {
	    // Repeat until the condition changes.
	   int[] arr = {3,4,5,1,2};
	   int n = arr.length;
	   int low = 0;
	   int high = n-1;
	   while(low < high){
	       int mid = (low + high) / 2;
	       if(arr[mid] < arr[mid + 1]){
	           low = mid + 1;
	       }else{
	           high = mid;
	       }
	   }
	   System.out.println("the peak element is : " + arr[low]);
	}
}
