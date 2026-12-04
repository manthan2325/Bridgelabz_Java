/*
Problem 12 - Algorithm's Runtime Analysis Level 1
Write a program to compute the runtime of linear search and binary search using System.nanoTime and compare which is faster.
Hint => 
1. Declare a sorted integer array and a target value.
2. Record start time before linear search, call the method, record end time.
3. Repeat for binary search and print both durations to compare.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Measures execution time of linear and binary search using nanoTime; binary search is faster on sorted data.

*/ 
import java.util.*;

public class LinearBinary {
/* 
 * Multi-line comment:
 * Compares linear vs binary search runtime using System.nanoTime on a sorted array.
 */
    static int LinearSearch(int[] arr,int target){
      int n = arr.length;
      for(int i=0;i<n;i++){
        if(arr[i] == target){
          return i;
        }
      }
      return -1;
    }
    static int BinarySearch(int[] arr,int target){
      int n = arr.length;
      int low = 0;
      int high = n-1;
      while(low <= high){
        int mid = (low + high) /2;
        if(arr[mid] == target){
          return mid;
        }
        else if(target < arr[mid]){
          high = mid -1;
        }else{
          low = mid + 1;
        }
      }
      return -1;
    }
    public static void main(String[] args) {
        // Go through the values one by one.
      int[] arr = {1,3,4,6,8,9};
      int target = 6;

      long start = System.nanoTime();
      LinearSearch(arr,target);
      long end = System.nanoTime();
      long final1 = end - start;

      long start1 = System.nanoTime();
      BinarySearch(arr,target);
      long end1 = System.nanoTime();

      long final2 = end1 -start1;

      System.out.println("Time for linear search is : " + final1);
      System.out.println("Time for Binary search is : " + final2);
    }
}
