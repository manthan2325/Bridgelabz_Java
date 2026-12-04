/*
Problem 41 - Sorting Level 1
Write a program to sort an array using Quick Sort.
Hint => 
1. Declare an integer array.
2. Pick a pivot and partition elements around it.
3. Recursively sort sub-arrays and print result.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Quick Sort partitions around a pivot; average O(n log n).

*/ 
import java.util.Arrays;

public class QuickSort {
/* 
 * Multi-line comment:
 * Sorts an array using the Quick Sort algorithm.
 */
    static int partition(int[] arr,int low,int high){
        int pivot = arr[high];
        int i = low - 1;
        for(int j=low;j<high;j++){
            if(arr[j] <= pivot){
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
    
        return i+1;
    }
    static void quicksort(int low,int high,int[] arr){
        if(low < high){
            int index = partition(arr,low,high);

            quicksort(low, index-1, arr);
            quicksort(index+1, high, arr);

        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {6,3,5,8,9,7};
        int n = arr.length;
        quicksort(0,n-1,arr);

        System.out.println("Sorted array is : " + Arrays.toString(arr));
    }
}
/*Case	Time complexity
Best	\(O(n\log n)\)
Average	\(O(n\log n)\)
Worst	\(O(n^2)\)
Auxiliary space	\(O(\log n)\) average recursion stack */
