/*
Problem 2 - Java Control Flow Level 3
Create a program to check if a number is an Armstrong number or not.
Hint => 
An Armstrong number is a number whose sum of cubes of each digit equals the
original number (e.g. 153 = 1^3 + 5^3 + 3^3).
Get an integer input and initialize sum to 0.
Use a while loop until the number becomes 0, extracting the last digit with % 10,
cubing it using Math.pow, adding it to sum, and removing the last digit with / 10.
Finally, compare sum with the number and print the result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Extract each digit using modulo 10 and integer division, accumulate the cubes of digits, and compare the sum with the number.

*/
import java.util.*;

public class ArmstrongNo {
    /*
     * Main method to read an integer, compute the sum of cubes of its digits,
     * and print whether it is an Armstrong number.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int originalNo = sc.nextInt();
        int sum = 0;

        /*
         * Loop through each digit of the number by taking modulo 10,
         * cubing the digit, adding it to sum, and dividing by 10.
         */
        while(originalNo != 0){
            int a = originalNo % 10;
            int b = (int) Math.pow(a,3);
            sum += b;
            originalNo = originalNo / 10;
        }

        /*
         * Compare the accumulated sum of cubed digits against the number
         * and output the result.
         */
        if(sum == originalNo){
            System.err.println("This is a ArmStrong no");
        }else{
            System.err.println("This is not a Armstrong no");
        }
        sc.close();
    }
}