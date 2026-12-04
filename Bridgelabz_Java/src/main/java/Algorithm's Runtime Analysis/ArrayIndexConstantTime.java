/*
Problem 4 - Algorithm's Runtime Analysis Level 1
Write a program to access an element of an array by index and determine its time complexity.
Hint => 
1. Declare an integer array and initialize it with some values.
2. Access the element at a specific index directly using arr[index].
3. Array index access takes constant time, so the time complexity is O(1).
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Direct array index access is a single operation independent of array size, giving constant O(1) runtime.

*/ 

public class ArrayIndexConstantTime {
    /* 
     * Multi-line comment:
     * This program demonstrates constant time complexity O(1).
     * Accessing an array element by index is a single operation.
     * The runtime does not change with the input size n.
     */
    public static void main(String[] args) {
        // Use the sample values to show the result.
        int[] arr = {100, 200, 300, 400, 500};
        int index = 2;
        int value = arr[index];
        System.out.println("Element at index " + index + " is : " + value);
        System.out.println("Time Complexity : O(1)");
        System.out.println("Index access takes constant time regardless of array size.");
    }
}
