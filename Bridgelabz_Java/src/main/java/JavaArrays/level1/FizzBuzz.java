/*
Problem 3 - Java Arrays Level 1
Write a FizzBuzz program that takes an integer n, checks if it is positive,
loops from 0 to n, stores "FizzBuzz", "Fizz", or "Buzz" in a String array
for multiples of 3 and/or 5, and prints each element of the array.
Hint => 
Read an integer n and create a String array of size n + 1.
If n > 0, loop from 0 to n and assign "FizzBuzz" for multiples of both 3 and 5,
"Fizz" for multiples of 3, and "Buzz" for multiples of 5.
Loop through the array from 0 to n and print each stored element.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Populate a String array of size n + 1 with FizzBuzz labels for multiples of 3 and 5, then print all entries.

*/

import java.util.*;

public class FizzBuzz {
    /*
     * Main method to compute and display FizzBuzz results for 0 through n.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n+1];

        /*
         * Populate the array with FizzBuzz, Fizz, or Buzz when n is positive.
         */
        if(n > 0){
            for(int i=0;i<=n;i++){
                if(i % 3 ==0 && i % 5 == 0){
                    arr[i] = "FizzBuzz";
                }else if(i % 3 == 0){
                    arr[i] = "Fizz";
                }else if(i % 5 == 0){
                    arr[i] = "Buzz";
                }else{
                    continue;
                }
             }
        }

        /*
         * Print every element from the FizzBuzz array.
         */
        for(int i=0;i<=n;i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
