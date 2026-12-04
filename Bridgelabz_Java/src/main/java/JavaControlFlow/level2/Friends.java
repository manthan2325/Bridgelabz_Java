/*
Problem 8 - Java Control Flow Level 2
Create a program to find the youngest friend among Amar, Akbar, and Anthony based on their ages and the tallest among them based on their heights.
Hint => 
Take user input for the age and height of the 3 friends and store them in variables.
Find the smallest of the 3 ages to determine the youngest friend and display it.
Find the largest of the 3 heights to determine the tallest friend and display it.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Read age and height for all three friends, then use two separate if-else-if chains to find the minimum age and maximum height.

*/

import java.util.Scanner;

public class Friends {
    /*
     * Main method to input ages and heights of three friends
     * and determine the youngest and tallest among them.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read age and height for Amar, Akbar, and Anthony */
        System.out.print("Enter Amar's age: ");
        int amarAge = sc.nextInt();

        System.out.print("Enter Amar's height: ");
        double amarHeight = sc.nextDouble();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = sc.nextInt();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = sc.nextDouble();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = sc.nextInt();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = sc.nextDouble();

        /* Determine the youngest friend by comparing ages */
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest friend: Amar");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest friend: Akbar");
        } else {
            System.out.println("Youngest friend: Anthony");
        }

        /* Determine the tallest friend by comparing heights */
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest friend: Amar");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest friend: Akbar");
        } else {
            System.out.println("Tallest friend: Anthony");
        }

        sc.close();
    }
}