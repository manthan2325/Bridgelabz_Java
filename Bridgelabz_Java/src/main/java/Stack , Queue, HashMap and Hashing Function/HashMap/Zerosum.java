/*
Problem 53 - HashMap Level 1
Write a program to find a subarray with zero sum using a HashMap.
Hint => 
1. Compute prefix sums and store them in a HashMap.
2. If a prefix sum repeats or is zero, a zero-sum subarray exists.
3. Print the subarray indices.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Prefix sums in HashMap detect zero-sum subarray; O(n).

*/ 
import java.util.*;

public class Zerosum {
/* 
 * Multi-line comment:
 * Finds a zero-sum subarray using prefix sums and HashMap.
 */
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] arr = {1,2,-3,3,-1};
        HashMap<Integer, List<Integer>> map = new HashMap<>();

        map.put(0,new ArrayList<>());
        map.get(0).add(-1);

        int sum = 0;

        for(int i=0;i<arr.length;i++){
            sum += arr[i];

            if(map.containsKey(sum)){
                for(int prev: map.get(sum)){
                    for(int j=prev+1;j<=i;j++){
                        System.out.print(arr[j] + " ");
                    }
                }
            }
            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }
    }
}
