/*
Problem 11 - Java Methods Extras
Write a program to convert temperatures between Fahrenheit and Celsius based on the user's menu choice using separate conversion methods.
Hint => 
1. Create a method fahrenheitToCelsius(double fahrenheit) using (fahrenheit - 32) * 5 / 9.
2. Create a method celsiusToFahrenheit(double celsius) using (celsius * 9 / 5) + 32.
3. Prompt the user for a conversion choice (1 or 2) and a temperature value, then display the converted result.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Encapsulates both conversion formulas in dedicated static methods and dispatches based on the user's numeric menu selection.

*/

import java.util.*;

public class TemperatureConverter {

    /*
     * Converts a temperature from Fahrenheit to Celsius.
     */
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    /*
     * Converts a temperature from Celsius to Fahrenheit.
     */
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    /*
     * Entry point: presents conversion options, reads user input,
     * invokes the selected conversion method, and prints the result.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Fahrenheit to Celsius");
        System.out.println("2. Celsius to Fahrenheit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temperature = sc.nextDouble();

        /*
         * Perform the requested conversion or report an invalid choice.
         */
        if (choice == 1) {

            double result = fahrenheitToCelsius(temperature);

            System.out.println("Temperature in Celsius: " + result);

        } else if (choice == 2) {

            double result = celsiusToFahrenheit(temperature);

            System.out.println("Temperature in Fahrenheit: " + result);

        } else {

            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}