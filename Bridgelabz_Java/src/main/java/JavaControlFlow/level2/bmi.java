/*
Problem 7 - Java Control Flow Level 2
Create a program to find the BMI of a person and determine their weight status.
Hint => 
Take user input in double for the weight (in kg) and height (in cm) of the person.
Convert height from cm to meters by dividing by 100.
Calculate BMI using the formula BMI = weight / (height * height).
Use if-else-if statements to determine the weight status (Underweight, Normal, Overweight, or Obese).
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Read weight in kg and height in cm, convert height to meters, compute BMI, and classify weight status using an if-else-if ladder.

*/

import java.util.Scanner;

public class bmi {
    /*
     * Main method to read weight and height, compute BMI,
     * and display the corresponding weight status.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /* Read weight (kg) and height (cm) from the user */
        System.out.print("Enter weight kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height cm: ");
        double heightcm = sc.nextDouble();

        // Convert height from cm to meter
        double height = heightcm / 100;

        // Calculate BMI
        double bmi = weight / (height * height);

        System.out.println("BMI = " + bmi);

        /* Classify BMI into weight status categories */
        if (bmi <= 18.4) {
            System.out.println("Status = Underweight");
        } else if (bmi <= 24.9) {
            System.out.println("Status = Normal");
        } else if (bmi <= 39.9) {
            System.out.println("Status = Overweight");
        } else {
            System.out.println("Status = Obese");
        }

        sc.close();
    }
}