/*
Problem 4 - Linear Search Level 1
Write a program to search for a target string in a String array using linear search.
Hint => 
1. Declare a String array and a target string.
2. Use equals() to compare each element with the target during traversal.
3. Print the index of the first match or a not-found message.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Linear search over a String array using equals comparison; O(n) time.

*/ 

public class SearchStringInArrayLinearLS {
    /* 
     * Multi-line comment:
     * String comparison uses equals() to check exact content match.
     * Returns the first index where the target string appears.
     * Works on unsorted String arrays too.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        String[] fruits = {"apple", "banana", "mango", "orange", "grape"};
        String target = "mango";
        int index = -1;
        for (int i = 0; i < fruits.length; i++) {
            if (fruits[i].equals(target)) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            System.out.println("\"" + target + "\" found at index : " + index);
        } else {
            System.out.println("\"" + target + "\" not found.");
        }
    }
}
