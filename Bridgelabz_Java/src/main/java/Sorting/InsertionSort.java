/*
Problem 39 - Sorting Level 1
Write a program to sort an array using Insertion Sort.
Hint => 
1. Declare an integer array.
2. Insert each element into its correct position in the sorted prefix.
3. Print the sorted array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Insertion Sort builds sorted prefix one element at a time; O(n^2).

*/ 
import java.util.Arrays;

public class InsertionSort {
/* 
 * Multi-line comment:
 * Sorts an array using the Insertion Sort algorithm.
 */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {5,3,2,4,1};
        int n = arr.length;
        for(int i=1;i<n;i++){
            int key = arr[i];
            int j = i-1;
            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        System.out.println("Sorted array is : " + Arrays.toString(arr));
    }
}
