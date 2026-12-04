/*
Problem 10 - Java Arrays Level 1
Write a program to store multiple positive integers up to a maximum of 10
or until the user enters 0 or a negative number, then display all stored
numbers and their total sum.
Hint => 
Create an ArrayList<Integer> arr and an index variable initialized to 0.
Use an infinite while(true) loop to read integers from the user.
Break if the entered number is <= 0 or if index reaches 10.
Otherwise, add the number to arr and increment index.
Loop from 0 to index - 1 to print each number, accumulate total, and display the sum.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Collect up to 10 positive integers in an ArrayList until a non-positive sentinel is entered, then sum and print them.

*/

import java.util.*;

public class StoreMultiple {
    /*
     * Main method to read up to 10 positive integers, display them, and print their sum.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> arr = new ArrayList<>();
        int index = 0;

        /*
         * Read positive integers until a non-positive value or 10-element limit is reached.
         */
        while(true) {

            int num = sc.nextInt();

            if(num <= 0) {
                break;
            }

            if(index == 10) {
                break;
            }

            arr.add(num);
            index++;
        }

        int total = 0;

        /*
         * Print each stored number and accumulate the total sum.
         */
        for(int i = 0; i < index; i++) {
            System.out.println(arr.get(i));
            total += arr.get(i);
        }

        System.out.println("Total = " + total);

        sc.close();
    }
}