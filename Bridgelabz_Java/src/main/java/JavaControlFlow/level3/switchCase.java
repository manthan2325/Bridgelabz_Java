/*
Problem 6 - Java Control Flow Level 3
Write a program to create a calculator using switch...case.
Hint => 
Create two double variables named first and second and a String variable named op.
Get input values for all three variables from the user.
The operator input can be one of "+", "-", "*", or "/".
Use a switch...case statement on op to perform the corresponding arithmetic
operation and print the result, or print "Invalid Operator" in the default case.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Read two double operands and an operator string, then dispatch the arithmetic operation using a switch-case statement.

*/

import java.util.Scanner;

public class switchCase {
    /*
     * Main method to read two numbers and an operator, then perform
     * basic arithmetic using a switch-case statement.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /*
         * Prompt for and read the two operands and the arithmetic operator.
         */
        System.out.print("Enter first number: ");
        double first = sc.nextDouble();

        System.out.print("Enter second number: ");
        double second = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        String op = sc.next();

        /*
         * Select and execute the matching arithmetic operation based on op,
         * or handle unsupported operators in the default branch.
         */
        switch (op) {

            case "+":
                System.out.println("Result = " + (first + second));

                break;

            case "-":

                System.out.println("Result = " + (first - second));
                break;

            case "*":

                System.out.println("Result = " + (first * second));

                break;

            case "/":
                System.out.println("Result = " + (first / second));
                break;

            default:

                System.out.println("Invalid Operator");
        }

        sc.close();
    }
}