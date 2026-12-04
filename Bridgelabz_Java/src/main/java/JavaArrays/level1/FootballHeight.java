/*
Problem 4 - Java Arrays Level 1
Create a program to find the mean height of 11 players in a football team.
Hint => 
Create a double array named heights of size 11 and initialize sum to 0.0.
Read 11 double values from the user into the heights array.
Loop through the array to accumulate the total sum of heights.
Divide the sum by 11 to compute the mean height and print the result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Store 11 player heights in a double array, sum all elements, and divide by 11 to find the mean.

*/

import java.util.*;

public class FootballHeight {
    /*
     * Main method to read 11 player heights and calculate their mean height.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        double[] heights = new double[11];
        double sum = 0.0;

        /*
         * Read heights of all 11 players from user input.
         */
        for (int i = 0; i < heights.length; i++) {
            heights[i] = sc.nextDouble();
        }

        /*
         * Accumulate the sum of all player heights.
         */
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        double mean = sum / 11;

        System.out.println("Mean height of the football team = " + mean);

        sc.close();
    }
}