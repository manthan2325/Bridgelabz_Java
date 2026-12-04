/*
Problem 50 - HashMap Level 1
Write a program to find the longest consecutive sequence in an array using a HashMap.
Hint => 
1. Store all array elements in a HashMap.
2. For each element, if it is the start of a sequence, count consecutive elements.
3. Return the maximum sequence length.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: HashMap enables O(1) lookups; finds longest consecutive run in O(n).

*/ 

import java.util.*;

public class LongestConsecutive {
/* 
 * Multi-line comment:
 * Finds longest consecutive sequence using a HashMap.
 */
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();

        // Store all elements in the set
        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int start = 0;

        for (int num : set) {

            // Start only if num is the first element
            // of a consecutive sequence
            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                // Count consecutive elements
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                if (length > maxLength) {
                    maxLength = length;
                    start = num;
                }
            }
        }

        System.out.println(
            "Longest consecutive sequence length: " + maxLength
        );

        System.out.print("Sequence: ");
        for (int i = 0; i < maxLength; i++) {
            System.out.print((start + i) + " ");
        }
    }
}
