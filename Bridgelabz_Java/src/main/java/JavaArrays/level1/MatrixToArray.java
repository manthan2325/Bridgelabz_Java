/*
Problem 5 - Java Arrays Level 1
Create a Java program to read a 2D array (matrix) and copy its elements
into a 1D array, then display the 1D array.
Hint => 
Take user input for rows and columns and create a 2D array matrix.
Use nested loops to read each element into the 2D matrix.
Create a 1D array of size rows * columns and initialize index to 0.
Traverse the 2D matrix row by row, copying each element into the 1D array and incrementing index.
Display all elements of the resulting 1D array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Flatten a rows-by-columns 2D integer matrix into a 1D array using row-major traversal with a tracking index.

*/

import java.util.*;

public class MatrixToArray {
    /*
     * Main method to read a 2D matrix, flatten it into a 1D array, and print the result.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int columns = sc.nextInt();

        int[][] matrix = new int[rows][columns];

        /*
         * Read elements into the 2D matrix.
         */
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int[] array = new int[rows * columns];

        int index = 0;

        /*
         * Copy each element from the 2D matrix into the 1D array in row-major order.
         */
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        System.out.println("1D Array:");

        /*
         * Display all elements of the flattened 1D array.
         */
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        sc.close();
    }
}