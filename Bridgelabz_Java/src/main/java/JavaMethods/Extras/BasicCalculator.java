/*
Problem 12 - Java Methods Extras
Write a program to perform basic mathematical operations (addition, subtraction, multiplication, and division) based on the user's choice using separate methods.
Hint => 
1. Create separate static methods for addition, subtraction, multiplication, and division taking two double parameters.
2. Read two numbers and an operation choice from the user.
3. Use a switch statement to invoke the corresponding method, checking for division by zero before dividing.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Modularizes each arithmetic operation into its own static method and uses a switch statement in main to dispatch the selected operation with a zero-divisor guard.

*/

import java.util.*;

public class BasicCalculator {

    /*
     * Returns the sum of two double values.
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /*
     * Returns the difference between two double values (a - b).
     */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /*
     * Returns the product of two double values.
     */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /*
     * Returns the quotient of two double values (a / b).
     */
    public static double divide(double a, double b) {
        return a / b;
    }

    /*
     * Reads two numbers and an operation choice from the user,
     * then executes the selected arithmetic operation.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        /*
         * Prompt the user for two numeric operands.
         */
        System.out.print("Enter first number: ");
        double number1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = sc.nextDouble();

        /*
         * Display the operation menu and read the user's choice.
         */
        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double result;

        /*
         * Dispatch the chosen operation using a switch statement.
         */
        switch (choice) {

            case 1:
                result = add(number1, number2);
                System.out.println("Result: " + result);
                break;

            case 2:
                result = subtract(number1, number2);
                System.out.println("Result: " + result);
                break;

            case 3:
                result = multiply(number1, number2);
                System.out.println("Result: " + result);
                break;

            case 4:
                /*
                 * Guard against division by zero before calling divide().
                 */
                if (number2 == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    result = divide(number1, number2);
                    System.out.println("Result: " + result);
                }
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}