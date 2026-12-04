/*
Problem 4 - Binary Search Level 1
Write a program to search for a target in a 2D matrix where each row and column is sorted.
Hint => 
1. Start from the top-right corner of the matrix.
2. If the current element equals the target, return its position; if it is greater, move left; if smaller, move down.
3. Continue until the target is found or the boundaries are crossed.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Staircase search from top-right corner of a row/column sorted matrix; O(rows + cols) time.

*/ 

public class Sorted2DMatrixSearch {
    /* 
     * Multi-line comment:
     * Starting at the top-right corner lets us eliminate a row or column at each step.
     * Moving left excludes the current column; moving down excludes the current row.
     * Efficient O(m + n) search for a matrix sorted row-wise and column-wise.
     */
    public static void main(String[] args) {
        // Repeat until the condition changes.
        int[][] matrix = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };
        int target = 5;
        int row = 0, col = matrix[0].length - 1;
        boolean found = false;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                found = true;
                break;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        if (found) {
            System.out.println("Element " + target + " found at row " + row + " col " + col);
        } else {
            System.out.println("Element not found.");
        }
    }
}
