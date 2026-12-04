/*
Problem 7 - Java Arrays Level 2
Create a program using a multi-dimensional 2D array to store weight, height, and BMI for multiple persons,
determine each person's weight status, and display their details.
Hint => 
1. Take user input for the number of persons.
2. Create a 2D double array personData[number][3] (for weight, height, BMI) and a String array weightStatus[number].
3. Take positive input for weight (kg) and height (m) for each person using validation loops.
4. Calculate BMI = weight / (height * height), store it in column 2, and determine weight status.
5. Display height, weight, BMI, and weight status for each person.
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Uses a 2D double array to store weight, height, and calculated BMI per person alongside a 1D String array for weight status.

*/

import java.util.Scanner;

public class BMIUsing2DArray {
    /* Main method to collect person data, compute BMI in a 2D array, and print results */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        /* Read and validate positive weight and height for each person */
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1));

            do {
                System.out.print("Enter weight in kg: ");
                personData[i][0] = sc.nextDouble();

                if (personData[i][0] <= 0) {
                    System.out.println("Please enter a positive weight.");
                }
            } while (personData[i][0] <= 0);

            do {
                System.out.print("Enter height in meters: ");
                personData[i][1] = sc.nextDouble();

                if (personData[i][1] <= 0) {
                    System.out.println("Please enter a positive height.");
                }
            } while (personData[i][1] <= 0);
        }

        /* Compute BMI in personData[i][2] and classify weight status */
        for (int i = 0; i < number; i++) {
            personData[i][2] = personData[i][0]
                    / (personData[i][1] * personData[i][1]);

            if (personData[i][2] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        /* Display height, weight, BMI, and weight status for all persons */
        System.out.println("\nPerson Details");
        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1)
                    + " | Height: " + personData[i][1] + " m"
                    + " | Weight: " + personData[i][0] + " kg"
                    + " | BMI: " + personData[i][2]
                    + " | Status: " + weightStatus[i]);
        }

        sc.close();
    }
}
