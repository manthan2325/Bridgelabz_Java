/*
Problem 1 - Java Arrays Level 1
Create a program to take the age of n students as input, store them in an array,
and check whether each student can vote (age >= 18) or cannot vote.
Hint => 
Read the number of students n and create an integer array of size n.
Use a loop to read and store each student's age in the array.
Iterate through the array and check if each age is greater than or equal to 18.
Print whether the student with the age can vote or cannot vote.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Store student ages in a 1D integer array and iterate over the array to check voting eligibility (>= 18).

*/

import java.util.*;

public class Age {
    /*
     * Main method to read student ages and determine voting eligibility.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        /*
         * Read n student ages from standard input and store them in the array.
         */
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        /*
         * Check voting eligibility for each student age in the array.
         */
        for(int i=0;i<n;i++){
            if(arr[i] >= 18){
                System.err.println("The student with the age can vote");
            }else{
                System.err.println("The student with the age cannot vote");
            }
        }
        sc.close();
    }
}
