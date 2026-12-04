/*
Problem 6 - Java Arrays Level 2
Create a program to find the Body Mass Index (BMI) and weight status of multiple persons
using 1D arrays and display each person's height, weight, BMI, and status.
Hint => 
1. Take input for the number of persons.
2. Create separate 1D arrays to store weight, height, BMI, and weight status.
3. Read and validate positive weight (kg) and height (m) for each person.
4. Calculate BMI = weight / (height * height) and classify status (Underweight, Normal, Overweight, Obese).
5. Display height, weight, BMI, and weight status for each person.
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Uses parallel 1D arrays for weight, height, BMI, and weight status with do-while input validation.

*/

import java.util.Scanner;

public class BMIUsingArrays {
    /* Main method to read person measurements, compute BMI and status, and display results */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        /* Read and validate positive weight and height inputs for each person */
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1));

            do {
                System.out.print("Enter weight in kg: ");
                weight[i] = sc.nextDouble();

                if (weight[i] <= 0) {
                    System.out.println("Please enter a positive weight.");
                }
            } while (weight[i] <= 0);

            do {
                System.out.print("Enter height in meters: ");
                height[i] = sc.nextDouble();

                if (height[i] <= 0) {
                    System.out.println("Please enter a positive height.");
                }
            } while (height[i] <= 0);
        }

        /* Calculate BMI for each person and determine their weight status category */
        for (int i = 0; i < number; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);

            if (bmi[i] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        /* Display height, weight, BMI, and weight status for every person */
        System.out.println("\nPerson Details");
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1)
                    + " | Height: " + height[i] + " m"
                    + " | Weight: " + weight[i] + " kg"
                    + " | BMI: " + bmi[i]
                    + " | Status: " + weightStatus[i]);
        }

        sc.close();
    }
}
