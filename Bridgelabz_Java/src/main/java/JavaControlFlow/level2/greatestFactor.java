/*
Problem 9 - Java Control Flow Level 2
Create a program to print the greatest factor of a number beside itself using a loop.
Hint => 
Get an integer input and assign it to the number variable, and define a greatestFactor variable initialized to 1.
Create a for loop that runs backward from i = number - 1 down to i = 1.
Inside the loop, check if number is perfectly divisible by i; if so, assign i to greatestFactor and break the loop.
Display the greatestFactor variable outside the loop.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Iterate downward from number - 1 to 1 and break on the first divisor found, which is guaranteed to be the greatest proper factor.

*/

import java.util.Scanner;

public class greatestFactor {
    /*
     * Main method to read an integer and find its greatest factor
     * other than itself.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read target number and initialize greatestFactor */
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int greatestFactor = 1;

        /* Search downward from number - 1 for the first exact divisor */
        for (int i = number - 1; i >= 1; i--) {

            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        /* Print the greatest factor found */
        System.out.println("Greatest factor = " + greatestFactor);

        sc.close();
    }
}