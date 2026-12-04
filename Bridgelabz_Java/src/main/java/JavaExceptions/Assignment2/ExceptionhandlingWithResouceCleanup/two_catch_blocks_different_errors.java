/*
 * Problem: Use two catch blocks for different errors.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;

public class two_catch_blocks_different_errors {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { System.out.println(Integer.parseInt("bad")); } catch (NumberFormatException error) { System.out.println("Bad number"); } catch (ArithmeticException error) { System.out.println("Bad division"); }
    }
}
