/*
 * Problem: Demonstrate how Unecked Excpetion can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment1;


import java.util.InputMismatchException;
import java.util.Scanner;

public class UneckedExcpetion {
    public static void main(String[] args) {
        // Read the input before working out the answer.
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            System.out.println("Result: " + (a / b));

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } catch (InputMismatchException e) {
            System.out.println("Please enter valid integers.");
        }
    }
}