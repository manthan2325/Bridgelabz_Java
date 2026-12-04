/*
Problem 3 - Java Control Flow Level 3
Create a program to count the number of digits in an integer.
Hint => 
Get an integer input for n and initialize count to 0.
Use a while loop to iterate while n is not equal to 0.
Increment count by 1 and remove the last digit using n = n / 10 in each iteration.
Finally, print count to display the total number of digits.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Repeatedly divide the integer by 10 in a while loop, incrementing a counter until the number reaches 0.

*/
import java.util.*;

public class Count {
    /*
     * Main method to read an integer and print the count of its digits.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        /*
         * Count digits by repeatedly removing the last digit via integer division
         * by 10 until n becomes 0.
         */
        while(n != 0){
            count++;
            n = n / 10;
        }

        /*
         * Print the total digit count and close the scanner.
         */
        System.err.println(count);
        sc.close();
    } 
}
