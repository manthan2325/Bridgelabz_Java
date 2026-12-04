/*
Problem 9 - Sorting Level 1
Write a program to sort an array of strings alphabetically and print it.
Hint => 
1. Take a String array as input.
2. Call Arrays.sort(arr) which uses the natural ordering of strings.
3. Print the sorted string array.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Arrays.sort on String array sorts lexicographically by natural ordering; O(n log n) comparisons.

*/ 

import java.util.Arrays;

public class SortStringsAlphabetically {
    /* 
     * Multi-line comment:
     * Strings implement Comparable, so Arrays.sort orders them lexicographically (dictionary order).
     * Case-sensitive: uppercase letters come before lowercase in Unicode order.
     * Useful for arranging names or words alphabetically.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        String[] names = {"Bridgelabz", "Apple", "manthan", "Java", "Code"};
        Arrays.sort(names);
        System.out.println("Sorted strings: " + Arrays.toString(names));
    }
}
