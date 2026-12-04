/*
 * Problem: Print an error message without hiding the exception type.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;

public class exception_type_in_error_message {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { Integer.parseInt("wrong"); } catch (NumberFormatException error) { System.out.println(error.getClass().getSimpleName() + ": " + error.getMessage()); }
    }
}
