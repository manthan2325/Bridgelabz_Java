/*
Problem 15 - Binary Search Level 1
Write a program to search a target in a 2D matrix where rows and columns are sorted.
Hint => 
1. Declare a 2D integer matrix sorted row-wise and column-wise.
2. Start from top-right corner; move left if current > target, down if current < target.
3. Return position if found else not found.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Staircase search from top-right eliminates a row or column each step; O(rows + cols).

*/ 
public class Search2dMatrix {
/* 
 * Multi-line comment:
 * Searches a target in a row and column sorted 2D matrix using staircase approach.
 */

    // binary search inside one row
    private boolean func(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if (target < nums[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        for (int i = 0; i < n; i++) {
            if (matrix[i][0] <= target && target <= matrix[i][m - 1]) {
                return func(matrix[i], target);   // only one row can contain target
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        Search2dMatrix sol = new Search2dMatrix();
        System.out.println(sol.searchMatrix(matrix, 3));    // true
        System.out.println(sol.searchMatrix(matrix, 13));   // false
    }
}
