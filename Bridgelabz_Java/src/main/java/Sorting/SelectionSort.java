/*
Problem 42 - Sorting Level 1
Write a program to sort an array using Selection Sort.
Hint => 
1. Declare an integer array.
2. Find the minimum in unsorted part and swap with first unsorted.
3. Repeat until array is sorted.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Selection Sort repeatedly selects the minimum; O(n^2).

*/ 
import java.util.Arrays;

public class SelectionSort {
/* 
 * Multi-line comment:
 * Sorts an array using the Selection Sort algorithm.
 */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {5,3,1,8,4,2,6,7,9};
        int n  = arr.length;

        for(int i=0;i<n-1;i++){
            int mini = i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[mini]){
                    mini = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[mini];
            arr[mini] = temp;
        }
        System.out.println("sorted array is : " + Arrays.toString(arr));
    }
}
/*Best, average, and worst time: \(O(n^2)\)their correct positions.


Auxiliary space: \(O(1)\) */
