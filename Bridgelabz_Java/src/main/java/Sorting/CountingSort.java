/*
Problem 37 - Sorting Level 1
Write a program to sort an array using Counting Sort.
Hint => 
1. Declare an integer array of non-negative values.
2. Count frequencies of each value and compute positions.
3. Place elements into output array and print.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Counting Sort counts occurrences then places elements; O(n + k).

*/ 
import java.util.Arrays;

public class CountingSort {
/* 
 * Multi-line comment:
 * Sorts an array using the Counting Sort algorithm.
 */
    static void countingsort(int[] arr){
        int n = arr.length;
        int max = 18;
        int min = 10;
        int range = max - min + 1;

        int[] count = new int[range];
        int[] output = new int[arr.length];

        for(int i=0;i<n;i++){
            int num = arr[i] - min;
            count[num]++;
        }
        for(int i=1;i<range;i++){
            count[i] += count[i-1];
        }
        for(int i=arr.length-1;i>=0;i--){
            int age = arr[i];
            int index = age - min;

            output[count[index] - 1] = age;
            count[index]--;
        }
        for(int i=0;i<arr.length;i++){
            arr[i] = output[i];
        }
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {14,10,12,14,11,12,10,18};

        countingsort(arr);
        System.out.println("Sorted array is : " + Arrays.toString(arr));
    }
}
