/*
Problem 10 - Java Arrays Level 2
Create a program to take a number as input, find the frequency of each digit in the number
using arrays, and display the frequency of each digit that appears.
Hint => 
1. Take user input for a number.
2. Count the number of digits using Math.abs(number) (handling 0 as 1 digit).
3. Extract each digit and store it in an int array of size digitCount.
4. Define a frequency array of size 10, iterate through the digits array, and increment frequency[digit].
5. Display each digit whose frequency is greater than 0.
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Extracts digits into an array and counts occurrences using a 10-element frequency bucket array.

*/

import java.util.Scanner;

public class DigitFrequency {
    /* Main method to extract digits of a number and count their frequencies */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        /* Count total digits in the absolute value of the input number */
        int temp = Math.abs(number);
        int digitCount = 0;

        if (temp == 0) {
            digitCount = 1;
        } else {
            while (temp > 0) {
                digitCount++;
                temp /= 10;
            }
        }

        int[] digits = new int[digitCount];

        /* Extract each digit into the digits array */
        temp = Math.abs(number);
        for (int i = 0; i < digitCount; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        int[] frequency = new int[10];

        /* Tally the frequency of each digit (0-9) */
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        /* Display digits that appear at least once along with their counts */
        System.out.println("Digit frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + " = " + frequency[i]);
            }
        }

        sc.close();
    }
}
