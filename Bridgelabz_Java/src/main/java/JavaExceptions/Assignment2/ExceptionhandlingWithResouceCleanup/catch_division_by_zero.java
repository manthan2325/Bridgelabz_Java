/*
 * Problem: Catch division by zero.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;

public class catch_division_by_zero {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { System.out.println(10 / 0); } catch (ArithmeticException error) { System.out.println("Cannot divide by zero"); }
    }
}
