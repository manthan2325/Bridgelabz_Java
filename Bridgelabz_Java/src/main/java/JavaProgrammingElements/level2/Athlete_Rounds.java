/*
 * Problem: Write a Java program to find the number of rounds an athlete must run.
 * Run the example and check its output.
 */

import java.util.Scanner;

public class Athlete_Rounds {
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side1: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter side2: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter side3: ");
        double side3 = sc.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = 5000 / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");
    }
}