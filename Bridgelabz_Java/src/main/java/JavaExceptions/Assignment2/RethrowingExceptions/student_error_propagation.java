/*
 * Problem: Catch an invalid student value in one method and report it to the caller.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.RethrowingExceptions;

public class student_error_propagation {
    static void check(int value) {
        try {
            if (value < 0) throw new IllegalArgumentException("negative value");
        } catch (IllegalArgumentException error) {
            throw new IllegalArgumentException("Student: " + error.getMessage(), error);
        }
    }
    public static void main(String[] args) {
        // The caller handles the error after it is rethrown.
        try { check(-1); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }
}
