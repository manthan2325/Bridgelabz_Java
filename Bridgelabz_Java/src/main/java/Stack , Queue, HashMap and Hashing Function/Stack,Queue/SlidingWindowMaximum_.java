/*
Problem 45 - Stack and Queue Level 1
Write a program to find the maximum in every sliding window of size k using a deque.
Hint => 
1. Declare an array and window size k.
2. Use a deque to store indices of useful elements in current window.
3. Print maximum for each window.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Deque maintains decreasing values; O(n) sliding window maximum.

*/ 
import java.util.*;

public class SlidingWindowMaximum_ {
/* 
 * Multi-line comment:
 * Finds sliding window maximum using a deque.
 */
    static int[] maxSlidingWindow(int[] arr,int k){
        Deque<Integer> dq = new ArrayDeque<>();
        int[] result = new int[arr.length-k+1];
        int index = 0;

        for(int i=0;i<arr.length;i++){

            while(!dq.isEmpty() && dq.peekFirst() <= i-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]){
                dq.pollLast();
            }
            dq.offerLast(i);

            if(i >= k-1){
                result[index] = arr[dq.peekFirst()];
                index++;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] result = maxSlidingWindow(arr, k);

        System.out.println(Arrays.toString(result));
    }
}
