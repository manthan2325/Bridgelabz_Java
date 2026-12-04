/*
Problem 16 - Binary Search Level 1
Write a program to find the smallest element in a rotated sorted array using binary search.
Hint => 
1. Declare a rotated sorted integer array.
2. Use binary search comparing mid with high to find the rotation pivot (smallest element).
3. Return the smallest element value.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Binary search identifies the pivot point where rotation occurred; O(log n).

*/



public class Smallestele
{
	public static void main(String[] args) {
	    // Repeat until the condition changes.
	   int[] arr = {3,4,5,1,2};
	   int n = arr.length;
	   int low = 0;
	   int high = n-1;
	   int index = -1;
	   while(low < high){
	       int mid = (low + high) / 2;
	       if(arr[mid] > arr[high]){
	           low = mid + 1;
	       }else{
	           high = mid;
	       }
	   }
	   index = low;
	   System.out.println("The index is : " + index);
	}
}
