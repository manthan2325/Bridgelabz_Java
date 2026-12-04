/*
Problem 36 - Sorting Level 1
Write a program to sort an array using Bubble Sort.
Hint => 
1. Declare an integer array with unsorted values.
2. Repeatedly swap adjacent elements if they are in wrong order.
3. Print the sorted array after all passes.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Bubble Sort bubbles the largest element to the end each pass; O(n^2).

*/ 
import java.util.Arrays;

public class BubbleSort {
/* 
 * Multi-line comment:
 * Sorts an array using the Bubble Sort algorithm.
 */
    public static void main(String[] args) {
        // Go through the values one by one.
        
        int[] arr = {5,3,1,8,4};
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag = false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
            if(!flag){
                break;
            }
        }
        System.out.println("Sorted array is : " + Arrays.toString(arr));
    }
}
